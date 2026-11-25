package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qp2 implements fgn {
    public static final qp2 a = new qp2();
    public static final evc b;
    public static final evc c;
    public static final evc d;
    public static final evc e;

    static {
        p82 p82VarB = p82.b();
        p82VarB.a = (byte) 1;
        b = new evc("window", u.x(u.v(qnr.class, p82VarB.a())));
        p82 p82VarB2 = p82.b();
        p82VarB2.a = (byte) 2;
        c = new evc("logSourceMetrics", u.x(u.v(qnr.class, p82VarB2.a())));
        p82 p82VarB3 = p82.b();
        p82VarB3.a = (byte) 3;
        d = new evc("globalMetrics", u.x(u.v(qnr.class, p82VarB3.a())));
        p82 p82VarB4 = p82.b();
        p82VarB4.a = (byte) 4;
        e = new evc("appNamespace", u.x(u.v(qnr.class, p82VarB4.a())));
    }

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        hq4 hq4Var = (hq4) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, hq4Var.a);
        ggnVar.a(c, hq4Var.b);
        ggnVar.a(d, hq4Var.c);
        ggnVar.a(e, hq4Var.d);
    }
}
