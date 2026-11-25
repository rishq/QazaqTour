package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class eo2 implements fgn {
    public static final eo2 a = new eo2();
    public static final evc b = evc.a("sdkVersion");
    public static final evc c = evc.a("gmpAppId");
    public static final evc d = evc.a("platform");
    public static final evc e = evc.a("installationUuid");
    public static final evc f = evc.a("firebaseInstallationId");
    public static final evc g = evc.a("firebaseAuthenticationToken");
    public static final evc h = evc.a("appQualitySessionId");
    public static final evc i = evc.a("buildVersion");
    public static final evc j = evc.a("displayVersion");
    public static final evc k = evc.a("session");
    public static final evc l = evc.a("ndkPayload");
    public static final evc m = evc.a("appExitInfo");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        dr6 dr6Var = (dr6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, ((gr2) dr6Var).b);
        gr2 gr2Var = (gr2) dr6Var;
        ggnVar.a(c, gr2Var.c);
        ggnVar.e(d, gr2Var.d);
        ggnVar.a(e, gr2Var.e);
        ggnVar.a(f, gr2Var.f);
        ggnVar.a(g, gr2Var.g);
        ggnVar.a(h, gr2Var.h);
        ggnVar.a(i, gr2Var.i);
        ggnVar.a(j, gr2Var.j);
        ggnVar.a(k, gr2Var.k);
        ggnVar.a(l, gr2Var.l);
        ggnVar.a(m, gr2Var.m);
    }
}
