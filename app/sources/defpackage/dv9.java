package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class dv9 {
    public static final double a(double d, cv9 cv9Var, cv9 cv9Var2) {
        cv9Var.getClass();
        cv9Var2.getClass();
        long jConvert = cv9Var2.getTimeUnit$kotlin_stdlib().convert(1L, cv9Var.getTimeUnit$kotlin_stdlib());
        return jConvert > 0 ? d * jConvert : d / cv9Var.getTimeUnit$kotlin_stdlib().convert(1L, cv9Var2.getTimeUnit$kotlin_stdlib());
    }
}
