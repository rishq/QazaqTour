package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class aq2 implements fgn {
    public static final aq2 a = new aq2();
    public static final evc b = evc.a("rolloutId");
    public static final evc c = evc.a("variantId");
    public static final evc d = evc.a("parameterKey");
    public static final evc e = evc.a("parameterValue");
    public static final evc f = evc.a("templateVersion");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        rut rutVar = (rut) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, ((qu2) rutVar).a);
        qu2 qu2Var = (qu2) rutVar;
        ggnVar.a(c, qu2Var.b);
        ggnVar.a(d, qu2Var.c);
        ggnVar.a(e, qu2Var.d);
        ggnVar.g(f, qu2Var.e);
    }
}
