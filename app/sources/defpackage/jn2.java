package defpackage;

import com.appsflyer.AdRevenueScheme;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jn2 implements fgn {
    public static final jn2 a = new jn2();
    public static final evc b = evc.a("sdkVersion");
    public static final evc c = evc.a("model");
    public static final evc d = evc.a("hardware");
    public static final evc e = evc.a("device");
    public static final evc f = evc.a("product");
    public static final evc g = evc.a("osBuild");
    public static final evc h = evc.a("manufacturer");
    public static final evc i = evc.a("fingerprint");
    public static final evc j = evc.a("locale");
    public static final evc k = evc.a(AdRevenueScheme.COUNTRY);
    public static final evc l = evc.a("mccMnc");
    public static final evc m = evc.a("applicationBuild");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        g31 g31Var = (g31) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, ((sq2) g31Var).a);
        sq2 sq2Var = (sq2) g31Var;
        ggnVar.a(c, sq2Var.b);
        ggnVar.a(d, sq2Var.c);
        ggnVar.a(e, sq2Var.d);
        ggnVar.a(f, sq2Var.e);
        ggnVar.a(g, sq2Var.f);
        ggnVar.a(h, sq2Var.g);
        ggnVar.a(i, sq2Var.h);
        ggnVar.a(j, sq2Var.i);
        ggnVar.a(k, sq2Var.j);
        ggnVar.a(l, sq2Var.k);
        ggnVar.a(m, sq2Var.l);
    }
}
