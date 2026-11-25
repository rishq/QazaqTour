package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gp1 {
    public static final gp1 READY;
    public static final gp1 RENDERED;
    public static final gp1 RESUMED;
    public static final /* synthetic */ gp1[] b;
    public static final /* synthetic */ yra c;

    static {
        gp1 gp1Var = new gp1("RESUMED", 0);
        RESUMED = gp1Var;
        gp1 gp1Var2 = new gp1("RENDERED", 1);
        RENDERED = gp1Var2;
        gp1 gp1Var3 = new gp1("READY", 2);
        READY = gp1Var3;
        gp1[] gp1VarArr = {gp1Var, gp1Var2, gp1Var3};
        b = gp1VarArr;
        c = new yra(gp1VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static gp1 valueOf(String str) {
        return (gp1) Enum.valueOf(gp1.class, str);
    }

    public static gp1[] values() {
        return (gp1[]) b.clone();
    }
}
