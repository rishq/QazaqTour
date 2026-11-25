package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public interface ub10 {
    default ub10 a(vok vokVar) {
        vokVar.getClass();
        int i = tb10.a[vokVar.ordinal()];
        if (i == 1) {
            return new mc4(b());
        }
        if (i == 2) {
            return new o9c(c());
        }
        k530.a();
        return null;
    }

    double b();

    default double c() {
        return (b() * 1.8d) + 32.0d;
    }

    double getValue();
}
