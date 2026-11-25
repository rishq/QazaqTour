package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q41 {
    public static final q41 SHOW_ORIGINAL;
    public static final q41 SHOW_TRANSLATED;
    public static final /* synthetic */ q41[] b;
    public static final /* synthetic */ yra c;

    static {
        q41 q41Var = new q41("SHOW_ORIGINAL", 0);
        SHOW_ORIGINAL = q41Var;
        q41 q41Var2 = new q41("SHOW_TRANSLATED", 1);
        SHOW_TRANSLATED = q41Var2;
        q41[] q41VarArr = {q41Var, q41Var2};
        b = q41VarArr;
        c = new yra(q41VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static q41 valueOf(String str) {
        return (q41) Enum.valueOf(q41.class, str);
    }

    public static q41[] values() {
        return (q41[]) b.clone();
    }
}
