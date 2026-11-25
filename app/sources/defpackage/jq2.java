package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jq2 implements fgn {
    public static final jq2 a = new jq2();
    public static final evc b = evc.a("performance");
    public static final evc c = evc.a("crashlytics");
    public static final evc d = evc.a("sessionSamplingRate");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        g78 g78Var = (g78) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, g78Var.a);
        ggnVar.a(c, g78Var.b);
        ggnVar.f(d, g78Var.c);
    }
}
