package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ko2 implements fgn {
    public static final ko2 a = new ko2();
    public static final evc b = evc.a("generator");
    public static final evc c = evc.a("identifier");
    public static final evc d = evc.a("appQualitySessionId");
    public static final evc e = evc.a("startedAt");
    public static final evc f = evc.a("endedAt");
    public static final evc g = evc.a("crashed");
    public static final evc h = evc.a("app");
    public static final evc i = evc.a("user");
    public static final evc j = evc.a("os");
    public static final evc k = evc.a("device");
    public static final evc l = evc.a("events");
    public static final evc m = evc.a("generatorType");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        cr6 cr6Var = (cr6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, ((rr2) cr6Var).a);
        rr2 rr2Var = (rr2) cr6Var;
        ggnVar.a(c, rr2Var.b.getBytes(dr6.a));
        ggnVar.a(d, rr2Var.c);
        ggnVar.g(e, rr2Var.d);
        ggnVar.a(f, rr2Var.e);
        ggnVar.d(g, rr2Var.f);
        ggnVar.a(h, rr2Var.g);
        ggnVar.a(i, rr2Var.h);
        ggnVar.a(j, rr2Var.i);
        ggnVar.a(k, rr2Var.j);
        ggnVar.a(l, rr2Var.k);
        ggnVar.e(m, rr2Var.l);
    }
}
