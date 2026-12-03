import kr.moonseungjun.anomalousclasses.state.PactPassiveRules;

public final class PactPassiveRulesVerifier {
    static void same(double expected, double actual) {
        if (!Double.isFinite(actual) || Math.abs(expected-actual)>1e-6)
            throw new AssertionError(expected+" != "+actual);
    }
    public static void main(String[] args) {
        same(1,PactPassiveRules.healthFactor(0));
        same(1,PactPassiveRules.levelPower(1));
        same(1.2,PactPassiveRules.levelPower(25));
        same(1.675,PactPassiveRules.levelPower(100));
        same(1+.005*299+.020*(Math.sqrt(300)-1),PactPassiveRules.levelPower(300));
        same(7*(1+.005*299+.020*(Math.sqrt(300)-1)),
                7*PactPassiveRules.levelPower(300));
        same(3.5,PactPassiveRules.wardReduction(10,.35,10*PactPassiveRules.levelPower(300)));
        same(10*PactPassiveRules.levelPower(300),
                PactPassiveRules.wardReduction(1000,.35,10*PactPassiveRules.levelPower(300)));
        same(1.135,PactPassiveRules.healthFactor(30));
        same(1.15,PactPassiveRules.attackFactor(30));
        same(.925,PactPassiveRules.resistanceFactor(30));
        same(1.15,PactPassiveRules.directFactor(30));
        same(1.15,PactPassiveRules.wovenFactor(30));
        same(1.2875,PactPassiveRules.relationPower(1.25,30));
        same(.75,PactPassiveRules.relationPower(.75,30));
        same(1,PactPassiveRules.relationPower(1,30));
        same(1.2875,PactPassiveRules.deepenedBlessing(1.25,30));
        same(1,PactPassiveRules.deepenedBlessing(1,30));
        same(1.12,PactPassiveRules.dualFactor(30,true));
        same(1,PactPassiveRules.dualFactor(30,false));
        same(9100,PactPassiveRules.cooldownMillis(10,30,1));
        same(10000,PactPassiveRules.cooldownMillis(10,30,4));
        same(1,PactPassiveRules.directFactor(-1));
        same(1.15,PactPassiveRules.directFactor(100));
        same(.48875,.425*PactPassiveRules.attackFactor(30));
        same(0,PactPassiveRules.rank(null,"power_condensation"));
        same(3.5,PactPassiveRules.wardReduction(10,.35,10));
        same(3.5,PactPassiveRules.wardReduction(10,.35,14));
        same(10,PactPassiveRules.wardReduction(100,.35,10));
        same(14,PactPassiveRules.wardReduction(100,.35,14));
        same(0,PactPassiveRules.wardReduction(100,.35,0));
        same(0,PactPassiveRules.wardReduction(-1,.35,14));
        if(PactPassiveRules.wovenWindow(30)<=PactPassiveRules.wovenWindow(1)
                || PactPassiveRules.dualWindow(30)<=PactPassiveRules.dualWindow(1))
            throw new AssertionError("Milestone windows");
        System.out.println("Pact passive coefficients and boundary checks: PASS");
    }
}
