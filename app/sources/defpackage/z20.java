package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class z20 {
    public static final u20 a;
    public static final e20 b;
    public static final e20 c;
    public static final u20 d;
    public static final e20 e;

    static {
        m10 m10Var = new m10("plus-standard", new n20(new z10(1), 35990000L, "$35.99*", "USD"));
        a = new u20("com.qazaqtour.plus.int", m10Var);
        new x20("com.qazaqtour.plus.int", m10Var, new n20(new q10(7), 0L, "$0.00", "USD"), "freetrial");
        new x20("com.qazaqtour.plus.int", m10Var, new n20(new q10(14), 0L, "$0.00", "USD"), "freetrial14");
        new e20("com.qazaqtour.plus.int", m10Var, new n20(new z10(1), 17990000L, "$17.99*", "USD"), "introprice");
        b = new e20("com.qazaqtour.plus.int", m10Var, new n20(new z10(1), 25190000L, "$25.19*", "USD"), "retention-in-app-30");
        c = new e20("com.qazaqtour.plus.int", m10Var, new n20(new z10(1), 24990000L, "$24.99*", "USD"), "rei-member-discount-30");
        m10 m10Var2 = new m10("peak-standard", new n20(new z10(1), 79990000L, "$79.99*", "USD"));
        d = new u20("com.qazaqtour.peak.int", m10Var2);
        new x20("com.qazaqtour.peak.int", m10Var2, new n20(new q10(7), 0L, "$0.00", "USD"), "freetrial");
        new x20("com.qazaqtour.peak.int", m10Var2, new n20(new t10(1), 0L, "$0.00", "USD"), "freetrial1m");
        new e20("com.qazaqtour.peak.int", m10Var2, new n20(new z10(1), 60000000L, "$60.00*", "USD"), "introprice");
        new e20("com.qazaqtour.peak.int", m10Var2, new n20(new z10(1), 55990000L, "$55.99*", "USD"), "retention-in-app-30");
        e = new e20("com.qazaqtour.peak.int", m10Var2, new n20(new z10(1), 49990000L, "$49.99*", "USD"), "rei-member-discount-37");
    }
}
