package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class c44 {
    public static final c44 HEADING_UP;
    public static final c44 NONE;
    public static final c44 NORTH_UP;
    public static final /* synthetic */ c44[] b;
    public static final /* synthetic */ yra c;

    static {
        c44 c44Var = new c44("NONE", 0);
        NONE = c44Var;
        c44 c44Var2 = new c44("NORTH_UP", 1);
        NORTH_UP = c44Var2;
        c44 c44Var3 = new c44("HEADING_UP", 2);
        HEADING_UP = c44Var3;
        c44[] c44VarArr = {c44Var, c44Var2, c44Var3};
        b = c44VarArr;
        c = new yra(c44VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static c44 valueOf(String str) {
        return (c44) Enum.valueOf(c44.class, str);
    }

    public static c44[] values() {
        return (c44[]) b.clone();
    }
}
