package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vv {
    public static final vv ReduceElevation;
    public static final vv ShortenRoute;
    public static final vv TakeScenicRoute;
    public static final /* synthetic */ vv[] b;
    public static final /* synthetic */ yra c;

    static {
        vv vvVar = new vv("ShortenRoute", 0);
        ShortenRoute = vvVar;
        vv vvVar2 = new vv("ReduceElevation", 1);
        ReduceElevation = vvVar2;
        vv vvVar3 = new vv("TakeScenicRoute", 2);
        TakeScenicRoute = vvVar3;
        vv[] vvVarArr = {vvVar, vvVar2, vvVar3};
        b = vvVarArr;
        c = new yra(vvVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static vv valueOf(String str) {
        return (vv) Enum.valueOf(vv.class, str);
    }

    public static vv[] values() {
        return (vv[]) b.clone();
    }
}
