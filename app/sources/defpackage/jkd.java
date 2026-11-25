package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jkd {
    public static final jkd CustomRouteDetails;
    public static final jkd TemporaryCustomRoute;
    public static final jkd Trail;
    public static final /* synthetic */ jkd[] b;
    public static final /* synthetic */ yra c;

    static {
        jkd jkdVar = new jkd("Trail", 0);
        Trail = jkdVar;
        jkd jkdVar2 = new jkd("TemporaryCustomRoute", 1);
        TemporaryCustomRoute = jkdVar2;
        jkd jkdVar3 = new jkd("CustomRouteDetails", 2);
        CustomRouteDetails = jkdVar3;
        jkd[] jkdVarArr = {jkdVar, jkdVar2, jkdVar3};
        b = jkdVarArr;
        c = new yra(jkdVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static jkd valueOf(String str) {
        return (jkd) Enum.valueOf(jkd.class, str);
    }

    public static jkd[] values() {
        return (jkd[]) b.clone();
    }
}
