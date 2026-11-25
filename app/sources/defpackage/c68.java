package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class c68 implements fhm, c110, o07, d9m {
    public static final c68 Disabled;
    public static final c68 FreeUser;
    public static final c68 GenericError;
    public static final c68 NetworkFailure;
    public static final c68 NoRoute;
    public static final /* synthetic */ c68[] b;
    public static final /* synthetic */ yra c;

    static {
        c68 c68Var = new c68("NetworkFailure", 0);
        NetworkFailure = c68Var;
        c68 c68Var2 = new c68("GenericError", 1);
        GenericError = c68Var2;
        c68 c68Var3 = new c68("NoRoute", 2);
        NoRoute = c68Var3;
        c68 c68Var4 = new c68("FreeUser", 3);
        FreeUser = c68Var4;
        c68 c68Var5 = new c68("Disabled", 4);
        Disabled = c68Var5;
        c68[] c68VarArr = {c68Var, c68Var2, c68Var3, c68Var4, c68Var5};
        b = c68VarArr;
        c = new yra(c68VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static c68 valueOf(String str) {
        return (c68) Enum.valueOf(c68.class, str);
    }

    public static c68[] values() {
        return (c68[]) b.clone();
    }
}
