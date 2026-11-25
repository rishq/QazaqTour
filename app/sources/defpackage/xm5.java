package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xm5 {
    public static final xm5 ISOLATED_STABLE_IDS;
    public static final xm5 NO_STABLE_IDS;
    public static final xm5 SHARED_STABLE_IDS;
    public static final /* synthetic */ xm5[] b;

    static {
        xm5 xm5Var = new xm5("NO_STABLE_IDS", 0);
        NO_STABLE_IDS = xm5Var;
        xm5 xm5Var2 = new xm5("ISOLATED_STABLE_IDS", 1);
        ISOLATED_STABLE_IDS = xm5Var2;
        xm5 xm5Var3 = new xm5("SHARED_STABLE_IDS", 2);
        SHARED_STABLE_IDS = xm5Var3;
        b = new xm5[]{xm5Var, xm5Var2, xm5Var3};
    }

    public static xm5 valueOf(String str) {
        return (xm5) Enum.valueOf(xm5.class, str);
    }

    public static xm5[] values() {
        return (xm5[]) b.clone();
    }
}
