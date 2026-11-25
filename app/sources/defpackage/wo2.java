package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wo2 implements fgn {
    public static final wo2 a = new wo2();
    public static final evc b = evc.a("rolloutVariant");
    public static final evc c = evc.a("parameterKey");
    public static final evc d = evc.a("parameterValue");
    public static final evc e = evc.a("templateVersion");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        xq6 xq6Var = (xq6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, ((ms2) xq6Var).a);
        ms2 ms2Var = (ms2) xq6Var;
        ggnVar.a(c, ms2Var.b);
        ggnVar.a(d, ms2Var.c);
        ggnVar.g(e, ms2Var.d);
    }
}
