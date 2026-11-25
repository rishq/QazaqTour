package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o79 {
    public static final o79 STABLE;
    public static final o79 UNSTABLE;
    public static final /* synthetic */ o79[] b;

    static {
        o79 o79Var = new o79("STABLE", 0);
        STABLE = o79Var;
        o79 o79Var2 = new o79("UNSTABLE", 1);
        UNSTABLE = o79Var2;
        b = new o79[]{o79Var, o79Var2};
    }

    public static o79 valueOf(String str) {
        return (o79) Enum.valueOf(o79.class, str);
    }

    public static o79[] values() {
        return (o79[]) b.clone();
    }
}
