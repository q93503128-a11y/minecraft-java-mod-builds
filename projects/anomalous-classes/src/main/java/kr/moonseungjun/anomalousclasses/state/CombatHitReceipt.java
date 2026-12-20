package kr.moonseungjun.anomalousclasses.state;

import java.util.ArrayDeque;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

/** Synchronous hit provenance: secondary damage is not a new attack proc. */
public final class CombatHitReceipt {
    private CombatHitReceipt() {}
    private static final ThreadLocal<Tracker> ACTIVE = new ThreadLocal<>();
    public static final class Tracker {
        private static final class Hit {
            final Object victim, source;
            final boolean secondary;
            float applied;
            Hit(Object victim, Object source, boolean secondary) {
                this.victim = victim; this.source = source; this.secondary = secondary;
            }
        }
        private final ArrayDeque<Hit> hits = new ArrayDeque<>();
        public float measure(Object victim, Object source, boolean secondary, Runnable action) {
            Hit hit = new Hit(victim, source, secondary);
            hits.push(hit);
            try { action.run(); return hit.applied; }
            finally { hits.pop(); }
        }
        public void record(Object victim, Object source, float amount) {
            if (!Float.isFinite(amount) || amount <= 0) return;
            for (Hit hit : hits) {
                if (hit.victim == victim && hit.source == source) {
                    hit.applied += amount;
                    return;
                }
            }
        }
        public boolean secondary(Object victim, Object source) {
            for (Hit hit : hits)
                if (hit.victim == victim && hit.source == source) return hit.secondary;
            return false;
        }
        public boolean empty() { return hits.isEmpty(); }
    }
    public static float hurt(LivingEntity target, DamageSource source, float amount, boolean secondary) {
        if (target == null || source == null || !target.isAlive() || amount <= 0 || !Float.isFinite(amount))
            return 0;
        Tracker tracker = ACTIVE.get();
        if (tracker == null) { tracker = new Tracker(); ACTIVE.set(tracker); }
        try {
            return tracker.measure(target, source, secondary, () -> target.hurt(source, amount));
        } finally {
            if (tracker.empty()) ACTIVE.remove();
        }
    }
    public static boolean isSecondary(LivingDamageEvent.Post event) {
        Tracker tracker = ACTIVE.get();
        return tracker != null && tracker.secondary(event.getEntity(), event.getSource());
    }
    public static void onPost(LivingDamageEvent.Post event) {
        Tracker tracker = ACTIVE.get();
        if (tracker != null) tracker.record(event.getEntity(), event.getSource(), event.getNewDamage());
    }
}
