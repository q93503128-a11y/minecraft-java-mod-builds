package kr.moonseungjun.anomalousclasses.state;

/**
 * Deterministic swarm-count arithmetic. Numbers are first-playtest candidates,
 * not finalized balance. A logical organism is not a server AI entity.
 */
public final class SwarmRules {
    private SwarmRules() {}

    /** Role updates run on world-time 10-tick boundaries, not entity age. */
    public static boolean rolePulseDue(long worldTick, int interval) {
        return worldTick >= 0 && interval > 0 && worldTick % interval == 0;
    }

    public record Split(int attack, int guard, int lift, int regroup) {
        public int total() { return attack + guard + lift + regroup; }
    }

    public static int maximum(int level) {
        int safe = Math.max(1, level);
        if (safe <= 25) return 16 + (safe - 1) * 32 / 24;
        if (safe <= 100) return 48 + (safe - 25) * 32 / 75;
        if (safe <= 300) return 80 + (safe - 100) * 32 / 200;
        if (safe <= 500) return 112 + (safe - 300) * 16 / 200;
        // Logical organisms only: still at most one physical proxy per role.
        return 128 + (int)Math.floor(2 * (Math.sqrt(safe) - Math.sqrt(500)));
    }

    /** Documented trial anchors for the full colony's nominal one-second attack. */
    public static double fullAttackBaseDps(int level) {
        int l = Math.max(1, level);
        if (l <= 25) return 5 + (l - 1) * 5.0 / 24;
        if (l <= 100) return 10 + (l - 25) * 12.0 / 75;
        if (l <= 300) return 22 + (l - 100) * 22.0 / 200;
        if (l <= 500) return 44 + (l - 300) * 18.0 / 200;
        return 62 + .09 * (l - 500);
    }

    public static double nominalAttackDps(int attackers, int level) {
        if (attackers <= 0) return 0;
        return fullAttackBaseDps(level)
                * Math.sqrt(Math.min(1.0, (double)attackers / maximum(level)));
    }

    public static Split distribute(int alive, int lift, int regroup, int attackPercent) {
        if (alive < 0 || lift < 0 || regroup < 0 || lift + regroup > alive
                || attackPercent < 0 || attackPercent > 100)
            throw new IllegalArgumentException("invalid swarm allocation");
        int available = alive - lift - regroup;
        int attack = (int) ((long) available * attackPercent / 100L);
        return new Split(attack, available - attack, lift, regroup);
    }

    /** Sacrifice is paid solely from physically deployed attack organisms. */
    public static int sacrificeCost(int attackers) {
        return attackers <= 0 ? 0 : Math.max(1, (attackers + 3) / 4);
    }

    public static float rushDamage(int attackers, int level) {
        if (attackers <= 0) return 0F;
        return (float) Math.min(34.0, 2.0 + Math.sqrt(attackers) * 1.25
                + Math.min(2000, Math.max(1, level)) * .045);
    }

    public static float sacrificeDamage(int consumed, int level) {
        if (consumed <= 0) return 0F;
        return (float) Math.min(60.0, 2.0 + consumed * 2.35
                + Math.min(2000, Math.max(1, level)) * .05);
    }

    public static double unitDurability(int level) {
        return 2.0 + Math.max(1, level) * 0.025;
    }

    public static int casualties(float damage, int level, int available) {
        if (!(damage > 0.0F) || available <= 0) return 0;
        double resistance = unitDurability(level);
        return Math.min(available, Math.max(1, (int) Math.ceil(damage / resistance)));
    }
}
