package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class dg1 {
    public static final dg1 CALL_BY_NAME;
    public static final dg1 POSITIONAL_CALL;
    public static final /* synthetic */ dg1[] b;

    static {
        dg1 dg1Var = new dg1("CALL_BY_NAME", 0);
        CALL_BY_NAME = dg1Var;
        dg1 dg1Var2 = new dg1("POSITIONAL_CALL", 1);
        POSITIONAL_CALL = dg1Var2;
        b = new dg1[]{dg1Var, dg1Var2};
    }

    public static dg1 valueOf(String str) {
        return (dg1) Enum.valueOf(dg1.class, str);
    }

    public static dg1[] values() {
        return (dg1[]) b.clone();
    }
}
