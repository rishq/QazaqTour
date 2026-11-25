package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class no2 implements fgn {
    public static final no2 a = new no2();
    public static final evc b = evc.a("threads");
    public static final evc c = evc.a("exception");
    public static final evc d = evc.a("appExitInfo");
    public static final evc e = evc.a("signal");
    public static final evc f = evc.a("binaries");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        rq6 rq6Var = (rq6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, ((zr2) rq6Var).a);
        zr2 zr2Var = (zr2) rq6Var;
        ggnVar.a(c, zr2Var.b);
        ggnVar.a(d, zr2Var.c);
        ggnVar.a(e, zr2Var.d);
        ggnVar.a(f, zr2Var.e);
    }
}
