package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qo2 implements fgn {
    public static final qo2 a = new qo2();
    public static final evc b = evc.a("name");
    public static final evc c = evc.a("importance");
    public static final evc d = evc.a("frames");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        qq6 qq6Var = (qq6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, ((ds2) qq6Var).a);
        ds2 ds2Var = (ds2) qq6Var;
        ggnVar.e(c, ds2Var.b);
        ggnVar.a(d, ds2Var.c);
    }
}
