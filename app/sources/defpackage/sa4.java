package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sa4 {
    public static final sa4 Bottom;
    public static final sa4 None;
    public static final sa4 TopAndBottom;
    public static final /* synthetic */ sa4[] b;
    public static final /* synthetic */ yra c;

    static {
        sa4 sa4Var = new sa4("None", 0);
        None = sa4Var;
        sa4 sa4Var2 = new sa4("Bottom", 1);
        Bottom = sa4Var2;
        sa4 sa4Var3 = new sa4("TopAndBottom", 2);
        TopAndBottom = sa4Var3;
        sa4[] sa4VarArr = {sa4Var, sa4Var2, sa4Var3};
        b = sa4VarArr;
        c = new yra(sa4VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static sa4 valueOf(String str) {
        return (sa4) Enum.valueOf(sa4.class, str);
    }

    public static sa4[] values() {
        return (sa4[]) b.clone();
    }
}
