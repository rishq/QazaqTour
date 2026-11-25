package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bq2 implements fgn {
    public static final bq2 a = new bq2();
    public static final evc b = evc.a("rolloutId");
    public static final evc c = evc.a("parameterKey");
    public static final evc d = evc.a("parameterValue");
    public static final evc e = evc.a("variantId");
    public static final evc f = evc.a("templateVersion");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        sut sutVar = (sut) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, ((ru2) sutVar).b);
        ru2 ru2Var = (ru2) sutVar;
        ggnVar.a(c, ru2Var.c);
        ggnVar.a(d, ru2Var.d);
        ggnVar.a(e, ru2Var.e);
        ggnVar.g(f, ru2Var.f);
    }
}
