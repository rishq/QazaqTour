package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qn2 implements fgn {
    public static final qn2 a = new qn2();
    public static final evc b = evc.a("eventTimeMs");
    public static final evc c = evc.a("eventCode");
    public static final evc d = evc.a("complianceData");
    public static final evc e = evc.a("eventUptimeMs");
    public static final evc f = evc.a("sourceExtension");
    public static final evc g = evc.a("sourceExtensionJsonProto3");
    public static final evc h = evc.a("timezoneOffsetSeconds");
    public static final evc i = evc.a("networkConnectionInfo");
    public static final evc j = evc.a("experimentIds");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        ddj ddjVar = (ddj) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.g(b, ((xt2) ddjVar).a);
        xt2 xt2Var = (xt2) ddjVar;
        ggnVar.a(c, xt2Var.b);
        ggnVar.a(d, xt2Var.c);
        ggnVar.g(e, xt2Var.d);
        ggnVar.a(f, xt2Var.e);
        ggnVar.a(g, xt2Var.f);
        ggnVar.g(h, xt2Var.g);
        ggnVar.a(i, xt2Var.h);
        ggnVar.a(j, xt2Var.i);
    }
}
