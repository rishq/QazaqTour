package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rc5 {
    public static final rc5 AUTO;
    public static final rc5 BYTE;
    public static final rc5 NUMERIC;
    public static final rc5 TEXT;
    public static final /* synthetic */ rc5[] b;

    static {
        rc5 rc5Var = new rc5("AUTO", 0);
        AUTO = rc5Var;
        rc5 rc5Var2 = new rc5("TEXT", 1);
        TEXT = rc5Var2;
        rc5 rc5Var3 = new rc5("BYTE", 2);
        BYTE = rc5Var3;
        rc5 rc5Var4 = new rc5("NUMERIC", 3);
        NUMERIC = rc5Var4;
        b = new rc5[]{rc5Var, rc5Var2, rc5Var3, rc5Var4};
    }

    public static rc5 valueOf(String str) {
        return (rc5) Enum.valueOf(rc5.class, str);
    }

    public static rc5[] values() {
        return (rc5[]) b.clone();
    }
}
