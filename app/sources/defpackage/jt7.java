package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jt7 {
    public static final jt7 PhotoTour;
    public static final jt7 RoutePreview;
    public static final /* synthetic */ jt7[] b;
    public static final /* synthetic */ yra c;

    static {
        jt7 jt7Var = new jt7("RoutePreview", 0);
        RoutePreview = jt7Var;
        jt7 jt7Var2 = new jt7("PhotoTour", 1);
        PhotoTour = jt7Var2;
        jt7[] jt7VarArr = {jt7Var, jt7Var2};
        b = jt7VarArr;
        c = new yra(jt7VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static jt7 valueOf(String str) {
        return (jt7) Enum.valueOf(jt7.class, str);
    }

    public static jt7[] values() {
        return (jt7[]) b.clone();
    }
}
