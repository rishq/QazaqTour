package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lo2 implements fgn {
    public static final lo2 a = new lo2();
    public static final evc b = evc.a("execution");
    public static final evc c = evc.a("customAttributes");
    public static final evc d = evc.a("internalKeys");
    public static final evc e = evc.a("background");
    public static final evc f = evc.a("currentProcessDetails");
    public static final evc g = evc.a("appProcessDetails");
    public static final evc h = evc.a("uiOrientation");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        tq6 tq6Var = (tq6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, ((yr2) tq6Var).a);
        yr2 yr2Var = (yr2) tq6Var;
        ggnVar.a(c, yr2Var.b);
        ggnVar.a(d, yr2Var.c);
        ggnVar.a(e, yr2Var.d);
        ggnVar.a(f, yr2Var.e);
        ggnVar.a(g, yr2Var.f);
        ggnVar.e(h, yr2Var.g);
    }
}
