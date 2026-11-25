package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xie {
    public static final xie ANY;
    public static final xie LATITUDE;
    public static final xie LONGITUDE;
    public static final /* synthetic */ xie[] b;
    public static final /* synthetic */ yra c;

    static {
        xie xieVar = new xie("ANY", 0);
        ANY = xieVar;
        xie xieVar2 = new xie("LATITUDE", 1);
        LATITUDE = xieVar2;
        xie xieVar3 = new xie("LONGITUDE", 2);
        LONGITUDE = xieVar3;
        xie[] xieVarArr = {xieVar, xieVar2, xieVar3};
        b = xieVarArr;
        c = new yra(xieVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static xie valueOf(String str) {
        return (xie) Enum.valueOf(xie.class, str);
    }

    public static xie[] values() {
        return (xie[]) b.clone();
    }
}
