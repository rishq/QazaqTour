package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'ConditionsFromNavigator' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zgo implements aho {
    public static final zgo ConditionsFromNavigator;
    public static final zgo ConditionsFromTrailPage;
    public static final /* synthetic */ zgo[] e;
    public static final /* synthetic */ yra f;
    public final z2r b;
    public final UpsellTrigger.Feature.Paywall c;
    public final UpsellTrigger.Feature.Paywall d;

    static {
        mee meeVar = mee.b;
        z2r z2rVar = z2r.AdvancedConditions;
        zgo zgoVar = new zgo("ConditionsFromNavigator", 0, z2rVar, UpsellTrigger.Feature.Paywall.AdvancedConditionsOverlaySelected, UpsellTrigger.Feature.Paywall.AdvancedConditionsPreviewEnded);
        ConditionsFromNavigator = zgoVar;
        zgo zgoVar2 = new zgo("ConditionsFromTrailPage", 1, z2rVar, UpsellTrigger.Feature.Paywall.AdvancedConditionsTrailCardTapped, UpsellTrigger.Feature.Paywall.AdvancedConditionsTrailCardPreviewEnded);
        ConditionsFromTrailPage = zgoVar2;
        zgo[] zgoVarArr = {zgoVar, zgoVar2};
        e = zgoVarArr;
        f = new yra(zgoVarArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zgo(String str, int i, z2r z2rVar, UpsellTrigger.Feature.Paywall paywall, UpsellTrigger.Feature.Paywall paywall2) {
        super(str, i);
        mee meeVar = mee.b;
        this.b = z2rVar;
        this.c = paywall;
        this.d = paywall2;
    }

    public static wra getEntries() {
        return f;
    }

    public static zgo valueOf(String str) {
        return (zgo) Enum.valueOf(zgo.class, str);
    }

    public static zgo[] values() {
        return (zgo[]) e.clone();
    }

    public UpsellTrigger.Feature.Paywall getPaywallTrigger() {
        return this.c;
    }

    @Override // defpackage.aho
    public z2r getPremiumOverlayType() {
        return this.b;
    }

    public final UpsellTrigger.Feature.Paywall getPreviewEndedTrigger() {
        return this.d;
    }

    public pee getFeature() {
        return mee.b;
    }
}
