package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i8j {
    public static j8j a(id20 id20Var) {
        double dM = id20Var.m();
        double dAtan2 = (Math.atan2(id20Var.l(1), id20Var.l(0)) * 180.0d) / 3.141592653589793d;
        double dAsin = (Math.asin(id20Var.l(2) / dM) * 180.0d) / 3.141592653589793d;
        return new j8j(dAsin, dAtan2, dM - nn1.u(dAsin));
    }

    public final egh serializer() {
        return h8j.a;
    }
}
