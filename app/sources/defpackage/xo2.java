package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xo2 implements fgn {
    public static final xo2 a = new xo2();
    public static final evc b = evc.a("rolloutId");
    public static final evc c = evc.a("variantId");

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        wq6 wq6Var = (wq6) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, ((ns2) wq6Var).a);
        ggnVar.a(c, ((ns2) wq6Var).b);
    }
}
