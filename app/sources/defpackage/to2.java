package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class to2 implements fgn {
    public static final to2 a = new to2();
    public static final evc b = evc.a("batteryLevel");
    public static final evc c = evc.a("batteryVelocity");
    public static final evc d = evc.a("proximityOn");
    public static final evc e = evc.a("orientation");
    public static final evc f = evc.a("ramUsed");
    public static final evc g = evc.a("diskUsed");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        uq6 uq6Var = (uq6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, ((js2) uq6Var).a);
        js2 js2Var = (js2) uq6Var;
        ggnVar.e(c, js2Var.b);
        ggnVar.d(d, js2Var.c);
        ggnVar.e(e, js2Var.d);
        ggnVar.g(f, js2Var.e);
        ggnVar.g(g, js2Var.f);
    }
}
