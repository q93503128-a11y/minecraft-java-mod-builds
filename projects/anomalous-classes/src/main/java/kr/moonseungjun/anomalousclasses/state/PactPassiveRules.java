package kr.moonseungjun.anomalousclasses.state;

/** Existing nine Pact graph skills. Only their documented target receives each bonus. */
public final class PactPassiveRules {
    private PactPassiveRules() {}

    /** Each patron/effect owns its reuse window, even against the same victim. */
    public static final class ExtraHitCooldowns {
        private record Key(String effect, java.util.UUID target) {}
        private final java.util.Map<Key,Long> readyAt = new java.util.HashMap<>();
        public boolean tryUse(String effect, java.util.UUID target, long now, int cooldown) {
            Key key = new Key(effect, target);
            if (now < readyAt.getOrDefault(key, 0L)) return false;
            readyAt.put(key, now + cooldown);
            return true;
        }
        public void prune(long now) {
            readyAt.entrySet().removeIf(entry -> entry.getValue() <= now);
        }
    }

    public static int rank(PlayerClassProfile profile, String id) {
        if (profile == null || profile.currentClass().orElse(null) != ClassId.PACT_CASTER) return 0;
        var skill = GraphSkillTreeCatalog.tree(ClassId.PACT_CASTER).skills().get(id);
        if (skill == null) return 0;
        var owned = profile.progress(ClassId.PACT_CASTER).purchasedNodes();
        int ranks = 0;
        for (var stage : skill.segments()) {
            if (owned.contains(stage.majorNodeId()))
                ranks += stage.oldRankTo() - stage.oldRankFrom() + 1;
        }
        return clampRank(ranks);
    }
    private static int clampRank(int rank) { return Math.max(0, Math.min(30, rank)); }
    /** Existing PactPower(L) dry-run baseline; only damage and flat shield capacity. */
    public static double levelPower(int level) {
        double l = Math.max(1, level);
        return 1.0 + .005 * (l - 1) + .020 * (Math.sqrt(l) - 1);
    }
    public static double healthFactor(int rank) { return 1 + .0045 * clampRank(rank); }
    public static double attackFactor(int rank) { return 1 + .005 * clampRank(rank); }
    public static double resistanceFactor(int rank) { return 1 - .0025 * clampRank(rank); }
    public static double directFactor(int rank) { return 1 + .005 * clampRank(rank); }
    public static double wovenFactor(int rank) { return 1 + .005 * clampRank(rank); }
    public static double relationPower(double baseFactor, int rank) {
        return baseFactor + Math.max(0, baseFactor - 1) * .005 * clampRank(rank);
    }
    public static double deepenedBlessing(double baseFactor, int rank) {
        return baseFactor + Math.max(0, baseFactor - 1) * .005 * clampRank(rank);
    }
    /** Scale the flat protection cap, not the original percentage of incoming damage. */
    public static double wardReduction(double incoming, double fraction, double cap) {
        if (!Double.isFinite(incoming) || !Double.isFinite(fraction) || !Double.isFinite(cap)
                || incoming <= 0 || fraction <= 0 || cap <= 0) return 0;
        return Math.min(cap, incoming * Math.min(1, fraction));
    }
    public static double dualFactor(int rank, boolean distinctRecentContract) {
        return distinctRecentContract ? 1 + .004 * clampRank(rank) : 1;
    }
    /** Tier four remains conservatively exempt pending ultimate/cooldown classification. */
    public static long cooldownMillis(int seconds, int rank, int tier) {
        long original = Math.max(0, seconds) * 1000L;
        return tier >= 4 ? original : Math.round(original * (1 - .003 * clampRank(rank)));
    }
    // Technical trial defaults, not new user-approved balance constants.
    public static int wovenWindow(int rank) { return 60 + 10 * (clampRank(rank) / 10); }
    public static int dualWindow(int rank) { return 80 + 10 * (clampRank(rank) / 10); }
    public static final int WOVEN_REUSE_TICKS = 60;
}
