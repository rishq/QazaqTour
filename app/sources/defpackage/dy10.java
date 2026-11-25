package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dy10 implements ey10 {
    public static final dy10 Follow;
    public static final dy10 Following;
    public static final dy10 Loading;
    public static final dy10 Requested;
    public static final /* synthetic */ dy10[] b;
    public static final /* synthetic */ yra c;

    static {
        dy10 dy10Var = new dy10("Follow", 0);
        Follow = dy10Var;
        dy10 dy10Var2 = new dy10("Following", 1);
        Following = dy10Var2;
        dy10 dy10Var3 = new dy10("Loading", 2);
        Loading = dy10Var3;
        dy10 dy10Var4 = new dy10("Requested", 3);
        Requested = dy10Var4;
        dy10[] dy10VarArr = {dy10Var, dy10Var2, dy10Var3, dy10Var4};
        b = dy10VarArr;
        c = new yra(dy10VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static dy10 valueOf(String str) {
        return (dy10) Enum.valueOf(dy10.class, str);
    }

    public static dy10[] values() {
        return (dy10[]) b.clone();
    }
}
