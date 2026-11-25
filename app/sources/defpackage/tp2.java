package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tp2 implements fgn {
    public static final tp2 a = new tp2();
    public static final evc b;
    public static final evc c;

    static {
        p82 p82VarB = p82.b();
        p82VarB.a = (byte) 1;
        b = new evc("logSource", u.x(u.v(qnr.class, p82VarB.a())));
        p82 p82VarB2 = p82.b();
        p82VarB2.a = (byte) 2;
        c = new evc("logEventDropped", u.x(u.v(qnr.class, p82VarB2.a())));
    }

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        lfj lfjVar = (lfj) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.a(b, lfjVar.a);
        ggnVar.a(c, lfjVar.b);
    }
}
