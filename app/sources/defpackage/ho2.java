package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ho2 implements fgn {
    public static final ho2 a = new ho2();
    public static final evc b = evc.a("identifier");
    public static final evc c = evc.a("version");
    public static final evc d = evc.a("displayVersion");
    public static final evc e = evc.a("organization");
    public static final evc f = evc.a("installationUuid");
    public static final evc g = evc.a("developmentPlatform");
    public static final evc h = evc.a("developmentPlatformVersion");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        kq6 kq6Var = (kq6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, ((sr2) kq6Var).a);
        sr2 sr2Var = (sr2) kq6Var;
        ggnVar.a(c, sr2Var.b);
        ggnVar.a(d, sr2Var.c);
        ggnVar.a(e, null);
        ggnVar.a(f, sr2Var.d);
        ggnVar.a(g, sr2Var.e);
        ggnVar.a(h, sr2Var.f);
    }
}
