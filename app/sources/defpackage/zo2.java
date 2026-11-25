package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zo2 implements fgn {
    public static final zo2 a = new zo2();
    public static final evc b = evc.a("platform");
    public static final evc c = evc.a("version");
    public static final evc d = evc.a("buildVersion");
    public static final evc e = evc.a("jailbroken");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        ar6 ar6Var = (ar6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.e(b, ((qs2) ar6Var).a);
        qs2 qs2Var = (qs2) ar6Var;
        ggnVar.a(c, qs2Var.b);
        ggnVar.a(d, qs2Var.c);
        ggnVar.d(e, qs2Var.d);
    }
}
