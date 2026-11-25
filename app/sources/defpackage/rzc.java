package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rzc {
    public static final rzc CollapsedTrail;
    public static final rzc NationalPark;
    public static final rzc Poi;
    public static final rzc RegionalPark;
    public static final rzc Trail;
    public static final rzc Unknown;
    public static final /* synthetic */ rzc[] b;
    public static final /* synthetic */ yra c;

    static {
        rzc rzcVar = new rzc("Trail", 0);
        Trail = rzcVar;
        rzc rzcVar2 = new rzc("CollapsedTrail", 1);
        CollapsedTrail = rzcVar2;
        rzc rzcVar3 = new rzc("NationalPark", 2);
        NationalPark = rzcVar3;
        rzc rzcVar4 = new rzc("RegionalPark", 3);
        RegionalPark = rzcVar4;
        rzc rzcVar5 = new rzc("Poi", 4);
        Poi = rzcVar5;
        rzc rzcVar6 = new rzc("Unknown", 5);
        Unknown = rzcVar6;
        rzc[] rzcVarArr = {rzcVar, rzcVar2, rzcVar3, rzcVar4, rzcVar5, rzcVar6};
        b = rzcVarArr;
        c = new yra(rzcVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static rzc valueOf(String str) {
        return (rzc) Enum.valueOf(rzc.class, str);
    }

    public static rzc[] values() {
        return (rzc[]) b.clone();
    }
}
