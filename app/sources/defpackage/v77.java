package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v77 {
    public static final v77 Default;
    public static final v77 PrivateOrRemovedRoute;
    public static final /* synthetic */ v77[] b;
    public static final /* synthetic */ yra c;

    static {
        v77 v77Var = new v77("Default", 0);
        Default = v77Var;
        v77 v77Var2 = new v77("PrivateOrRemovedRoute", 1);
        PrivateOrRemovedRoute = v77Var2;
        v77[] v77VarArr = {v77Var, v77Var2};
        b = v77VarArr;
        c = new yra(v77VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static v77 valueOf(String str) {
        return (v77) Enum.valueOf(v77.class, str);
    }

    public static v77[] values() {
        return (v77[]) b.clone();
    }
}
