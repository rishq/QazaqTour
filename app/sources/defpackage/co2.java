package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class co2 implements fgn {
    public static final co2 a = new co2();
    public static final evc b = evc.a("pid");
    public static final evc c = evc.a("processName");
    public static final evc d = evc.a("reasonCode");
    public static final evc e = evc.a("importance");
    public static final evc f = evc.a("pss");
    public static final evc g = evc.a("rss");
    public static final evc h = evc.a("timestamp");
    public static final evc i = evc.a("traceFile");
    public static final evc j = evc.a("buildIdMappingForArch");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        fq6 fq6Var = (fq6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.e(b, ((jr2) fq6Var).a);
        jr2 jr2Var = (jr2) fq6Var;
        ggnVar.a(c, jr2Var.b);
        ggnVar.e(d, jr2Var.c);
        ggnVar.e(e, jr2Var.d);
        ggnVar.g(f, jr2Var.e);
        ggnVar.g(g, jr2Var.f);
        ggnVar.g(h, jr2Var.g);
        ggnVar.a(i, jr2Var.h);
        ggnVar.a(j, jr2Var.i);
    }
}
