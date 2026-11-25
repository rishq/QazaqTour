package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class up2 implements fgn {
    public static final up2 a = new up2();
    public static final evc b;
    public static final evc c;
    public static final evc d;
    public static final evc e;
    public static final evc f;
    public static final evc g;
    public static final evc h;
    public static final evc i;
    public static final evc j;
    public static final evc k;
    public static final evc l;
    public static final evc m;
    public static final evc n;
    public static final evc o;
    public static final evc p;

    static {
        p82 p82VarB = p82.b();
        p82VarB.a = (byte) 1;
        b = new evc("projectNumber", u.x(u.v(qnr.class, p82VarB.a())));
        p82 p82VarB2 = p82.b();
        p82VarB2.a = (byte) 2;
        c = new evc("messageId", u.x(u.v(qnr.class, p82VarB2.a())));
        p82 p82VarB3 = p82.b();
        p82VarB3.a = (byte) 3;
        d = new evc("instanceId", u.x(u.v(qnr.class, p82VarB3.a())));
        p82 p82VarB4 = p82.b();
        p82VarB4.a = (byte) 4;
        e = new evc("messageType", u.x(u.v(qnr.class, p82VarB4.a())));
        p82 p82VarB5 = p82.b();
        p82VarB5.a = (byte) 5;
        f = new evc("sdkPlatform", u.x(u.v(qnr.class, p82VarB5.a())));
        p82 p82VarB6 = p82.b();
        p82VarB6.a = (byte) 6;
        g = new evc("packageName", u.x(u.v(qnr.class, p82VarB6.a())));
        p82 p82VarB7 = p82.b();
        p82VarB7.a = (byte) 7;
        h = new evc("collapseKey", u.x(u.v(qnr.class, p82VarB7.a())));
        p82 p82VarB8 = p82.b();
        p82VarB8.a = (byte) 8;
        i = new evc("priority", u.x(u.v(qnr.class, p82VarB8.a())));
        p82 p82VarB9 = p82.b();
        p82VarB9.a = (byte) 9;
        j = new evc(RtspHeaders.Values.TTL, u.x(u.v(qnr.class, p82VarB9.a())));
        p82 p82VarB10 = p82.b();
        p82VarB10.a = (byte) 10;
        k = new evc("topic", u.x(u.v(qnr.class, p82VarB10.a())));
        p82 p82VarB11 = p82.b();
        p82VarB11.a = (byte) 11;
        l = new evc("bulkId", u.x(u.v(qnr.class, p82VarB11.a())));
        p82 p82VarB12 = p82.b();
        p82VarB12.a = (byte) 12;
        m = new evc("event", u.x(u.v(qnr.class, p82VarB12.a())));
        p82 p82VarB13 = p82.b();
        p82VarB13.a = HttpConstants.CR;
        n = new evc("analyticsLabel", u.x(u.v(qnr.class, p82VarB13.a())));
        p82 p82VarB14 = p82.b();
        p82VarB14.a = (byte) 14;
        o = new evc("campaignId", u.x(u.v(qnr.class, p82VarB14.a())));
        p82 p82VarB15 = p82.b();
        p82VarB15.a = (byte) 15;
        p = new evc("composerLabel", u.x(u.v(qnr.class, p82VarB15.a())));
    }

    @Override // defpackage.raa
    public final void a(Object obj, Object obj2) {
        a2l a2lVar = (a2l) obj;
        ggn ggnVar = (ggn) obj2;
        ggnVar.g(b, a2lVar.a);
        ggnVar.a(c, a2lVar.b);
        ggnVar.a(d, a2lVar.c);
        ggnVar.a(e, a2lVar.d);
        ggnVar.a(f, a2lVar.e);
        ggnVar.a(g, a2lVar.f);
        ggnVar.a(h, a2lVar.g);
        ggnVar.e(i, a2lVar.h);
        ggnVar.e(j, a2lVar.i);
        ggnVar.a(k, a2lVar.j);
        ggnVar.g(l, 0L);
        ggnVar.a(m, a2lVar.k);
        ggnVar.a(n, a2lVar.l);
        ggnVar.g(o, 0L);
        ggnVar.a(p, a2lVar.m);
    }
}
