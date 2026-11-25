package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kz60 {
    public static final qm60 a;
    public static final qm60 b;
    public static final qm60 c;
    public static final qm60 d;
    public static final qm60 e;
    public static final qm60 f;

    static {
        rc2 rc2Var = new rc2(im60.a("com.google.android.gms.measurement"), "", "", true, true);
        a = rc2Var.s("measurement.test.boolean_flag", false);
        b = rc2Var.q(-1L, "measurement.test.cached_long_flag");
        Double dValueOf = Double.valueOf(-3.0d);
        Object obj = qm60.g;
        c = new qm60(rc2Var, "measurement.test.double_flag", dValueOf, (byte) 1);
        d = rc2Var.q(-2L, "measurement.test.int_flag");
        e = rc2Var.q(-1L, "measurement.test.long_flag");
        f = rc2Var.r("measurement.test.string_flag", "---");
    }
}
