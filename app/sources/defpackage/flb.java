package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class flb {
    public static final flb FullLoading;
    public static final flb Loaded;
    public static final flb SortLoading;
    public static final /* synthetic */ flb[] b;
    public static final /* synthetic */ yra c;

    static {
        flb flbVar = new flb("Loaded", 0);
        Loaded = flbVar;
        flb flbVar2 = new flb("FullLoading", 1);
        FullLoading = flbVar2;
        flb flbVar3 = new flb("SortLoading", 2);
        SortLoading = flbVar3;
        flb[] flbVarArr = {flbVar, flbVar2, flbVar3};
        b = flbVarArr;
        c = new yra(flbVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static flb valueOf(String str) {
        return (flb) Enum.valueOf(flb.class, str);
    }

    public static flb[] values() {
        return (flb[]) b.clone();
    }
}
