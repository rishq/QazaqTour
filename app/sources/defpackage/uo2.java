package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uo2 implements fgn {
    public static final uo2 a = new uo2();
    public static final evc b = evc.a("timestamp");
    public static final evc c = evc.a(LinkHeader.Parameters.Type);
    public static final evc d = evc.a("app");
    public static final evc e = evc.a("device");
    public static final evc f = evc.a("log");
    public static final evc g = evc.a("rollouts");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        zq6 zq6Var = (zq6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.g(b, ((xr2) zq6Var).a);
        xr2 xr2Var = (xr2) zq6Var;
        ggnVar.a(c, xr2Var.b);
        ggnVar.a(d, xr2Var.c);
        ggnVar.a(e, xr2Var.d);
        ggnVar.a(f, xr2Var.e);
        ggnVar.a(g, xr2Var.f);
    }
}
