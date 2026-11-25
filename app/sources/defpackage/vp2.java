package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vp2 implements fgn {
    public static final vp2 a = new vp2();
    public static final evc b;

    static {
        p82 p82VarB = p82.b();
        p82VarB.a = (byte) 1;
        b = new evc("messagingClientEvent", u.x(u.v(qnr.class, p82VarB.a())));
    }

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        ((ggn) obj2).a(b, ((b2l) obj).a);
    }
}
