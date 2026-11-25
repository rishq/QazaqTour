package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bo2 implements fgn {
    public static final bo2 a = new bo2();
    public static final evc b = evc.a("arch");
    public static final evc c = evc.a("libraryName");
    public static final evc d = evc.a("buildId");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        eq6 eq6Var = (eq6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, ((lr2) eq6Var).a);
        lr2 lr2Var = (lr2) eq6Var;
        ggnVar.a(c, lr2Var.b);
        ggnVar.a(d, lr2Var.c);
    }
}
