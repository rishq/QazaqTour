package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class szg {
    public static final szg LookaheadMeasurement;
    public static final szg LookaheadPlacement;
    public static final szg Measurement;
    public static final szg Placement;
    public static final /* synthetic */ szg[] b;
    public static final /* synthetic */ yra c;

    static {
        szg szgVar = new szg("LookaheadMeasurement", 0);
        LookaheadMeasurement = szgVar;
        szg szgVar2 = new szg("LookaheadPlacement", 1);
        LookaheadPlacement = szgVar2;
        szg szgVar3 = new szg("Measurement", 2);
        Measurement = szgVar3;
        szg szgVar4 = new szg("Placement", 3);
        Placement = szgVar4;
        szg[] szgVarArr = {szgVar, szgVar2, szgVar3, szgVar4};
        b = szgVarArr;
        c = new yra(szgVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static szg valueOf(String str) {
        return (szg) Enum.valueOf(szg.class, str);
    }

    public static szg[] values() {
        return (szg[]) b.clone();
    }
}
