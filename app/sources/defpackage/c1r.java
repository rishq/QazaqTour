package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c1r {
    public static final c1r InsufficientSpace;
    public static final c1r UnableToUnzip;
    public static final /* synthetic */ c1r[] b;
    public static final /* synthetic */ yra c;

    static {
        c1r c1rVar = new c1r("InsufficientSpace", 0);
        InsufficientSpace = c1rVar;
        c1r c1rVar2 = new c1r("UnableToUnzip", 1);
        UnableToUnzip = c1rVar2;
        c1r[] c1rVarArr = {c1rVar, c1rVar2};
        b = c1rVarArr;
        c = new yra(c1rVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static c1r valueOf(String str) {
        return (c1r) Enum.valueOf(c1r.class, str);
    }

    public static c1r[] values() {
        return (c1r[]) b.clone();
    }
}
