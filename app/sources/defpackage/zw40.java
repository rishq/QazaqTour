package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zw40 implements sl60 {
    public final /* synthetic */ byte a;
    public final wl60 b;
    public final wl60 c;
    public final wl60 d;
    public final wl60 e;
    public final wl60 f;
    public final wl60 g;

    public zw40(rl60 rl60Var, rl60 rl60Var2, lz40 lz40Var, lz40 lz40Var2, rl60 rl60Var3, rl60 rl60Var4) {
        this.a = (byte) 10;
        this.b = rl60Var;
        this.c = rl60Var2;
        this.e = lz40Var;
        this.g = lz40Var2;
        this.f = rl60Var3;
        this.d = rl60Var4;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        byte b2 = 0;
        wl60 wl60Var = this.d;
        wl60 wl60Var2 = this.f;
        wl60 wl60Var3 = this.g;
        wl60 wl60Var4 = this.e;
        wl60 wl60Var5 = this.c;
        wl60 wl60Var6 = this.b;
        switch (b) {
            case 0:
                Context contextA = ((iu40) wl60Var6).a();
                mp60 mp60VarG = ((hu40) wl60Var5).g();
                mg50 mg50Var = (mg50) ((rl60) wl60Var2).g();
                l950 l950Var = (l950) ((rl60) wl60Var3).g();
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                return new yw40(contextA, mp60VarG, mg50Var, l950Var, pp40Var, (pp40) wl60Var.g(), (ScheduledExecutorService) wl60Var4.g());
            case 1:
                return new c050(((iu40) wl60Var6).a(), ((q050) wl60Var5).a(), ((su40) wl60Var).a(), ((hu40) wl60Var4).g(), (pb50) wl60Var2.g(), (is50) wl60Var3.g());
            case 2:
                av40 av40Var = (av40) wl60Var6.g();
                m050 m050VarN = ((o050) wl60Var).b.n();
                b350 b350Var = ((w350) wl60Var4).b;
                i550 i550Var = (i550) ((sf40) wl60Var3).b;
                c250 c250VarG = ((by40) wl60Var5).g();
                ci50 ci50Var = (ci50) ((rl60) wl60Var2).g();
                av40 av40Var2 = av40Var.b;
                m050 m050Var = new m050(m050VarN);
                gfz gfzVar = null;
                xi50 xi50Var = new xi50(gfzVar, b2);
                byte b3 = 14;
                ne20 ne20Var = new ne20(c250VarG, gfzVar, b3);
                gfz gfzVar2 = new gfz(gfzVar, b3);
                byte b4 = 22;
                if (((Boolean) qb40.d.c.a(xa40.C3)).booleanValue()) {
                    gfzVar = new gfz(b4);
                    gfzVar.c = ci50Var;
                }
                av50.c(b350.class, b350Var);
                if (gfzVar == null) {
                    gfzVar = new gfz(b4);
                }
                av50.c(i550.class, i550Var);
                fz40 fz40Var = (fz40) new fv40(av40Var2, gfzVar2, i550Var, new kdw((byte) 23), b350Var, m050Var, gfzVar, xi50Var, ne20Var, null, null).L.g();
                av50.b(fz40Var);
                return fz40Var;
            case 3:
                Context contextA2 = ((iu40) wl60Var6).a();
                dq50 dq50VarA = ((q050) wl60Var5).a();
                ho40 ho40Var = (ho40) wl60Var2;
                pp40 pp40Var2 = qp40.b;
                av50.b(pp40Var2);
                pp40 pp40Var3 = qp40.a;
                av50.b(pp40Var3);
                gi40 gi40Var = new gi40(pp40Var2, pp40Var3, new ed50((Context) ((u950) ho40Var.b).b.g(), pp40Var3, (byte) 0), false, rl60.a((ar40) ho40Var.c), (byte) 9);
                av50.b(pp40Var3);
                return new bd50(contextA2, dq50VarA, gi40Var, pp40Var3, (ScheduledExecutorService) wl60Var.g(), (te50) wl60Var4.g(), (hs50) wl60Var3.g());
            case 4:
                return new wh50((av40) wl60Var6.g(), (i550) ((sf40) wl60Var5).b, ((o050) wl60Var).b.n(), ((w350) wl60Var4).b, (ci50) ((rl60) wl60Var2).g(), (rg50) ((rl60) wl60Var3).g());
            case 5:
                return new wh50((av40) wl60Var6.g(), ((o050) wl60Var5).b.n(), ((yi50) wl60Var).b, ((w350) wl60Var4).b, (ci50) ((rl60) wl60Var2).g(), (rg50) ((rl60) wl60Var3).g());
            case 6:
                return new wh50((av40) wl60Var6.g(), ((o050) wl60Var5).b.n(), ((w350) wl60Var).b, (aq50) ((o050) wl60Var4).b.d, (ci50) ((rl60) wl60Var2).g(), (rg50) ((rl60) wl60Var3).g());
            case 7:
                mp60 mp60VarG2 = ((hu40) wl60Var6).g();
                Context contextA3 = ((iu40) wl60Var5).a();
                pp40 pp40Var4 = qp40.a;
                av50.b(pp40Var4);
                return new xm50(mp60VarG2, contextA3, pp40Var4, (ScheduledExecutorService) wl60Var.g(), new fn3(((iu40) ((ya50) wl60Var2).b).a()), ((q050) wl60Var4).a(), ((su40) wl60Var3).a());
            case 8:
                return new tn50((Context) ((tl60) wl60Var4).a, (Executor) wl60Var6.g(), (av40) wl60Var5.g(), ((mo50) wl60Var3).a(), (sn50) ((rl60) wl60Var2).g(), new cq50(), ((su40) wl60Var).a());
            case 9:
                return new ap50((Context) ((tl60) wl60Var).a, (Executor) wl60Var6.g(), (av40) wl60Var5.g(), ((mo50) wl60Var4).a(), (vo50) ((rl60) wl60Var2).g(), new cq50(), (aq50) ((rl60) wl60Var3).g());
            default:
                return new hq50((it50) wl60Var6.g(), (gt50) wl60Var5.g(), ((lz40) wl60Var4).a(), ((lz40) wl60Var3).b.A(), (yw40) ((rl60) wl60Var2).g(), (hs50) wl60Var.g());
        }
    }

    public zw40(iu40 iu40Var, hu40 hu40Var, rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3, rl60 rl60Var4) {
        this.a = (byte) 0;
        this.b = iu40Var;
        this.c = hu40Var;
        this.f = rl60Var;
        this.g = rl60Var2;
        this.d = rl60Var3;
        this.e = rl60Var4;
    }

    public zw40(iu40 iu40Var, q050 q050Var, ho40 ho40Var, rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3) {
        this.a = (byte) 3;
        this.b = iu40Var;
        this.c = q050Var;
        this.f = ho40Var;
        this.d = rl60Var;
        this.e = rl60Var2;
        this.g = rl60Var3;
    }

    public zw40(hu40 hu40Var, iu40 iu40Var, rl60 rl60Var, ya50 ya50Var, q050 q050Var, su40 su40Var) {
        this.a = (byte) 7;
        this.b = hu40Var;
        this.c = iu40Var;
        this.d = rl60Var;
        this.f = ya50Var;
        this.e = q050Var;
        this.g = su40Var;
    }

    public /* synthetic */ zw40(sl60 sl60Var, sl60 sl60Var2, sl60 sl60Var3, sl60 sl60Var4, rl60 rl60Var, rl60 rl60Var2, byte b) {
        this.a = b;
        this.b = sl60Var;
        this.c = sl60Var2;
        this.d = sl60Var3;
        this.e = sl60Var4;
        this.f = rl60Var;
        this.g = rl60Var2;
    }

    public zw40(tl60 tl60Var, o050 o050Var, w350 w350Var, sf40 sf40Var, by40 by40Var, rl60 rl60Var) {
        this.a = (byte) 2;
        this.b = tl60Var;
        this.d = o050Var;
        this.e = w350Var;
        this.g = sf40Var;
        this.c = by40Var;
        this.f = rl60Var;
    }

    public zw40(tl60 tl60Var, rl60 rl60Var, tl60 tl60Var2, mo50 mo50Var, rl60 rl60Var2, su40 su40Var) {
        this.a = (byte) 8;
        this.e = tl60Var;
        this.b = rl60Var;
        this.c = tl60Var2;
        this.g = mo50Var;
        this.f = rl60Var2;
        this.d = su40Var;
    }

    public zw40(tl60 tl60Var, rl60 rl60Var, tl60 tl60Var2, mo50 mo50Var, rl60 rl60Var2, rl60 rl60Var3) {
        this.a = (byte) 9;
        this.d = tl60Var;
        this.b = rl60Var;
        this.c = tl60Var2;
        this.e = mo50Var;
        this.f = rl60Var2;
        this.g = rl60Var3;
    }
}
