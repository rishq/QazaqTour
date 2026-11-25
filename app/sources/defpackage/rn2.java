package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rn2 implements fgn {
    public static final rn2 a = new rn2();
    public static final evc b = evc.a("requestTimeMs");
    public static final evc c = evc.a("requestUptimeMs");
    public static final evc d = evc.a("clientInfo");
    public static final evc e = evc.a("logSource");
    public static final evc f = evc.a("logSourceName");
    public static final evc g = evc.a("logEvent");
    public static final evc h = evc.a("qosTier");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        ffj ffjVar = (ffj) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.g(b, ((zt2) ffjVar).a);
        zt2 zt2Var = (zt2) ffjVar;
        ggnVar.g(c, zt2Var.b);
        ggnVar.a(d, zt2Var.c);
        ggnVar.a(e, zt2Var.d);
        ggnVar.a(f, zt2Var.e);
        ggnVar.a(g, zt2Var.f);
        ggnVar.a(h, zt2Var.g);
    }
}
