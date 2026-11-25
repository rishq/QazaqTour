package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jo2 implements fgn {
    public static final jo2 a = new jo2();
    public static final evc b = evc.a("arch");
    public static final evc c = evc.a("model");
    public static final evc d = evc.a("cores");
    public static final evc e = evc.a("ram");
    public static final evc f = evc.a("diskSpace");
    public static final evc g = evc.a("simulator");
    public static final evc h = evc.a("state");
    public static final evc i = evc.a("manufacturer");
    public static final evc j = evc.a("modelClass");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        lq6 lq6Var = (lq6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.e(b, ((vr2) lq6Var).a);
        vr2 vr2Var = (vr2) lq6Var;
        ggnVar.a(c, vr2Var.b);
        ggnVar.e(d, vr2Var.c);
        ggnVar.g(e, vr2Var.d);
        ggnVar.g(f, vr2Var.e);
        ggnVar.d(g, vr2Var.f);
        ggnVar.e(h, vr2Var.g);
        ggnVar.a(i, vr2Var.h);
        ggnVar.a(j, vr2Var.i);
    }
}
