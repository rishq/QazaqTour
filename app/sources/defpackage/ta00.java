package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'RainyTrailCondition' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ta00 {
    public static final ta00 LowCellService;
    public static final ta00 ManyTurns;
    public static final ta00 RainyTrailCondition;
    public static final ta00 SnowyTrailCondition;
    public static final /* synthetic */ ta00[] d;
    public static final /* synthetic */ yra e;
    public final bge b;
    public final UpsellTrigger c;

    static {
        ta00 ta00Var = new ta00("LowCellService", 0, afe.b, UpsellTrigger.Feature.Paywall.NavigatorTrailInfoModalSpottyServiceCta);
        LowCellService = ta00Var;
        ta00 ta00Var2 = new ta00("ManyTurns", 1, age.b, UpsellTrigger.Feature.Paywall.NavigatorTrailInfoModalManyTurnsCta);
        ManyTurns = ta00Var2;
        mee meeVar = mee.b;
        UpsellTrigger.Feature.Paywall paywall = UpsellTrigger.Feature.Paywall.NavigatorTrailInfoModalConditionsCta;
        ta00 ta00Var3 = new ta00("RainyTrailCondition", 2, meeVar, paywall);
        RainyTrailCondition = ta00Var3;
        ta00 ta00Var4 = new ta00("SnowyTrailCondition", 3, meeVar, paywall);
        SnowyTrailCondition = ta00Var4;
        ta00[] ta00VarArr = {ta00Var, ta00Var2, ta00Var3, ta00Var4};
        d = ta00VarArr;
        e = new yra(ta00VarArr);
    }

    public ta00(String str, int i, bge bgeVar, UpsellTrigger.Feature.Paywall paywall) {
        super(str, i);
        this.b = bgeVar;
        this.c = paywall;
    }

    public static wra getEntries() {
        return e;
    }

    public static ta00 valueOf(String str) {
        return (ta00) Enum.valueOf(ta00.class, str);
    }

    public static ta00[] values() {
        return (ta00[]) d.clone();
    }

    public final bge getGatedAppFeature() {
        return this.b;
    }

    public final UpsellTrigger getUpsellTrigger() {
        return this.c;
    }
}
