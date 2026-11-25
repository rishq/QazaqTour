package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class kuq {
    public static final juq Companion;
    public static final kuq DEFAULT_LOCATION;
    public static final kuq ELEVATION;
    public static final kuq ELEVATION_ONE_DIMENSION;
    public static final kuq LAT_LNG;
    public static final xvh b;
    public static final /* synthetic */ kuq[] c;
    public static final /* synthetic */ yra d;

    static {
        kuq kuqVar = new kuq("LAT_LNG", 0);
        LAT_LNG = kuqVar;
        kuq kuqVar2 = new kuq("ELEVATION", 1);
        ELEVATION = kuqVar2;
        kuq kuqVar3 = new kuq("ELEVATION_ONE_DIMENSION", 2);
        ELEVATION_ONE_DIMENSION = kuqVar3;
        kuq kuqVar4 = new kuq("DEFAULT_LOCATION", 3);
        DEFAULT_LOCATION = kuqVar4;
        kuq[] kuqVarArr = {kuqVar, kuqVar2, kuqVar3, kuqVar4};
        c = kuqVarArr;
        d = new yra(kuqVarArr);
        Companion = new juq();
        b = myh.a(f2i.PUBLICATION, new ryp((byte) 17));
    }

    public static wra getEntries() {
        return d;
    }

    public static kuq valueOf(String str) {
        return (kuq) Enum.valueOf(kuq.class, str);
    }

    public static kuq[] values() {
        return (kuq[]) c.clone();
    }
}
