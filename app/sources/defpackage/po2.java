package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class po2 implements fgn {
    public static final po2 a = new po2();
    public static final evc b = evc.a("name");
    public static final evc c = evc.a("code");
    public static final evc d = evc.a("address");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        oq6 oq6Var = (oq6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, ((cs2) oq6Var).a);
        cs2 cs2Var = (cs2) oq6Var;
        ggnVar.a(c, cs2Var.b);
        ggnVar.g(d, cs2Var.c);
    }
}
