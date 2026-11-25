package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzey;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class av40 {
    public static av40 L0;
    public final tl60 A;
    public final rl60 A0;
    public final rl60 B;
    public final v540 B0;
    public final rl60 C;
    public final rl60 C0;
    public final ov40 D;
    public final by40 D0;
    public final rl60 E;
    public final rl60 E0;
    public final rl60 F;
    public final rl60 F0;
    public final rl60 G;
    public final rl60 G0;
    public final rl60 H;
    public final rl60 H0;
    public final rl60 I;
    public final rl60 I0;
    public final rl60 J;
    public final rl60 J0;
    public final rl60 K;
    public final rl60 K0;
    public final rl60 L;
    public final rl60 M;
    public final rl60 N;
    public final rl60 O;
    public final tu40 P;
    public final rl60 Q;
    public final hu40 R;
    public final rl60 S;
    public final rl60 T;
    public final rl60 U;
    public final rl60 V;
    public final am50 W;
    public final rl60 X;
    public final rl60 Y;
    public final zk50 Z;
    public final gu40 a;
    public final rl60 a0;
    public final av40 b = this;
    public final lm50 b0;
    public final rl60 c;
    public final rl60 c0;
    public final rl60 d;
    public final wm50 d0;
    public final rl60 e;
    public final rl60 e0;
    public final rl60 f;
    public final rl60 f0;
    public final iu40 g;
    public final rl60 g0;
    public final rl60 h;
    public final rl60 h0;
    public final rl60 i;
    public final qk50 i0;
    public final su40 j;
    public final rl60 j0;
    public final rl60 k;
    public final zj50 k0;
    public final rl60 l;
    public final rl60 l0;
    public final rl60 m;
    public final wk50 m0;
    public final rl60 n;
    public final rl60 n0;
    public final rl60 o;
    public final rl60 o0;
    public final rl60 p;
    public final sl50 p0;
    public final rl60 q;
    public final rl60 q0;
    public final rl60 r;
    public final rl60 r0;
    public final rl60 s;
    public final rl60 s0;
    public final rl60 t;
    public final rl60 t0;
    public final pu40 u;
    public final sv40 u0;
    public final rl60 v;
    public final rl60 v0;
    public final rl60 w;
    public final rl60 w0;
    public final rl60 x;
    public final rl60 x0;
    public final rl60 y;
    public final ru40 y0;
    public final rl60 z;
    public final uu40 z0;

    public av40(gu40 gu40Var, wku wkuVar) {
        this.a = gu40Var;
        rl60 rl60VarB = rl60.b(wq60.r);
        this.c = rl60VarB;
        rl60 rl60VarB2 = rl60.b(new u950(rl60.b(gn1.h), HttpConstants.CR));
        this.d = rl60VarB2;
        this.e = rl60.b(wv7.l);
        rl60 rl60VarB3 = rl60.b(new lq50((byte) 1));
        this.f = rl60VarB3;
        iu40 iu40Var = new iu40(gu40Var);
        this.g = iu40Var;
        byte b = 3;
        fs40 fs40Var = new fs40(iu40Var, b);
        rl60 rl60VarB4 = rl60.b(o2o.q);
        this.h = rl60VarB4;
        rl60 rl60VarB5 = rl60.b(new ho40(fs40Var, rl60VarB4, (byte) 18));
        this.i = rl60VarB5;
        su40 su40Var = new su40(gu40Var);
        this.j = su40Var;
        rl60 rl60VarB6 = rl60.b(new ou40(rl60VarB5, b));
        this.k = rl60VarB6;
        rl60 rl60VarB7 = rl60.b(new i650((byte) 19));
        this.l = rl60VarB7;
        ju40 ju40Var = new ju40(gu40Var, (byte) 0);
        rl60 rl60VarB8 = rl60.b(new v540(b));
        this.m = rl60VarB8;
        wl60 wl60VarA = yl60.a(new ou40(rl60.b(new ju40(gu40Var, b)), (byte) 5));
        rl60 rl60VarB9 = rl60.b(new bi40(wl60VarA, (wl60) new oz6(iu40Var, su40Var, (byte) 0), (wl60) iu40Var, (byte) 10));
        this.n = rl60VarB9;
        rl60 rl60VarB10 = rl60.b(new rx40(rl60VarB8, rl60VarB9, (byte) 6));
        rl60 rl60VarB11 = rl60.b(nat.u);
        this.o = rl60VarB11;
        rl60 rl60VarB12 = rl60.b(new ou40(rl60VarB11, (byte) 1));
        int i = xl60.c;
        List list = Collections.EMPTY_LIST;
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(rl60VarB12);
        x050 x050Var = new x050(new xl60(list, arrayList), (byte) 16);
        rl60 rl60VarB13 = rl60.b(new yz40(iu40Var, su40Var, rl60VarB4, (byte) 2));
        this.p = rl60VarB13;
        rl60 rl60VarB14 = rl60.b(new ae40(rl60VarB, iu40Var, ju40Var, rl60VarB5, rl60VarB2, rl60VarB10, su40Var, x050Var, rl60VarB13));
        this.q = rl60VarB14;
        rl60 rl60VarB15 = rl60.b(new v540((byte) 8));
        this.r = rl60VarB15;
        rl60 rl60VarB16 = rl60.b(new i650((byte) 7));
        this.s = rl60VarB16;
        rl60 rl60VarB17 = rl60.b(new oz6(iu40Var, su40Var, (byte) 1));
        rl60 rl60VarB18 = rl60.b(new fs40(iu40Var, (byte) 5));
        rl60 rl60VarB19 = rl60.b(new fs40(iu40Var, (byte) 4));
        rl60 rl60VarB20 = rl60.b(new rx40(rl60VarB14, rl60VarB4, (byte) 7));
        rl60 rl60VarB21 = rl60.b(new bi40(iu40Var, ju40Var, rl60VarB17));
        this.t = rl60VarB21;
        pu40 pu40Var = new pu40(iu40Var);
        this.u = pu40Var;
        rl60 rl60VarB22 = rl60.b(new o650(rl60VarB17, rl60VarB18, rl60VarB19, iu40Var, su40Var, rl60VarB20, rl60VarB21, pu40Var));
        this.v = rl60VarB22;
        ju40 ju40Var2 = new ju40(gu40Var, (byte) 1);
        rl60 rl60VarB23 = rl60.b(new yz40(iu40Var, rl60VarB13, su40Var));
        this.w = rl60VarB23;
        rl60 rl60VarB24 = rl60.b(new u950(rl60VarB9, (byte) 4));
        this.x = rl60VarB24;
        this.y = rl60.b(new rv40(iu40Var, su40Var, rl60VarB5, rl60VarB6, rl60VarB7, rl60VarB14, rl60VarB15, rl60VarB16, rl60VarB22, ju40Var2, rl60VarB13, fs40Var, rl60VarB23, rl60VarB24));
        this.z = rl60.b(new u950(rl60.b(new kb40(rl60.b(new kb40(iu40Var, su40Var, rl60VarB2, rl60VarB3)), new u950(rl60VarB24, (byte) 16), iu40Var, rl60VarB3)), (byte) 15));
        tl60 tl60VarA = tl60.a(this);
        this.A = tl60VarA;
        rl60 rl60VarB25 = rl60.b(new ju40(gu40Var, (byte) 2));
        this.B = rl60VarB25;
        byte b2 = 0;
        rl60 rl60VarB26 = rl60.b(new ou40(rl60VarB25, b2));
        this.C = rl60VarB26;
        ov40 ov40Var = new ov40(wkuVar);
        this.D = ov40Var;
        rl60 rl60VarB27 = rl60.b(new fs40(iu40Var, (byte) 6));
        this.E = rl60VarB27;
        rl60 rl60VarB28 = rl60.b(pjf.p);
        rl60 rl60VarB29 = rl60.b(new u950(rl60VarB27, (byte) 14));
        this.F = rl60VarB29;
        rl60 rl60VarB30 = rl60.b(new ar40(iu40Var, rl60VarB28, wl60VarA, rl60VarB29, rl60VarB13));
        this.G = rl60VarB30;
        rl60 rl60VarB31 = rl60.b(new kb40(iu40Var, rl60VarB27, wl60VarA, rl60VarB24));
        this.H = rl60VarB31;
        rl60 rl60VarB32 = rl60.b(new u950(rl60VarB26, (byte) 11));
        this.I = rl60VarB32;
        rl60 rl60VarB33 = rl60.b(new ou40(rl60.b(new ae40(iu40Var, rl60VarB, rl60VarB26, su40Var, ov40Var, rl60VarB27, rl60VarB30, rl60VarB24, rl60VarB31, rl60VarB32)), (byte) 4));
        this.J = rl60VarB33;
        byte b3 = 1;
        rl60 rl60VarB34 = rl60.b(new qu40(iu40Var, rl60VarB9, b3));
        rl60 rl60VarB35 = rl60.b(new oz6(iu40Var, su40Var, (byte) 2));
        this.K = rl60.b(new e440(tl60VarA, iu40Var, rl60VarB26, rl60VarB33, rl60VarB2, rl60VarB9, rl60VarB30, su40Var, new kb40(rl60VarB2, rl60VarB34, rl60VarB35, rl60VarB9, (byte) 0), rl60VarB32, rl60VarB34, rl60VarB35));
        byte b4 = 17;
        this.L = rl60.b(new u950(rl60VarB9, b4));
        this.M = rl60.b(eg4.q);
        this.N = rl60.b(new fs40(iu40Var, b2));
        rl60 rl60VarB36 = rl60.b(new v540(b3));
        this.O = rl60VarB36;
        this.P = new tu40(rl60VarB36);
        this.Q = rl60.b(new u950(rl60VarB3, (byte) 5));
        this.R = new hu40(rl60VarB36);
        rl60 rl60VarB37 = rl60.b(new fs40(iu40Var, b3));
        this.S = rl60VarB37;
        rl60 rl60VarB38 = rl60.b(new qu40(iu40Var, rl60VarB37, b2));
        this.T = rl60VarB38;
        byte b5 = 10;
        this.U = rl60.b(new bi40((wl60) new fs40(iu40Var, b5), (wl60) rl60VarB3, (wl60) rl60VarB24, (byte) 16));
        this.V = rl60.b(tb20.h);
        am50 am50Var = new am50(rl60VarB37, rl60VarB38, iu40Var);
        this.W = am50Var;
        this.X = rl60.b(new bi40((wl60) am50Var, (wl60) rl60VarB3, (wl60) rl60VarB24, (byte) 22));
        this.Y = rl60.b(uf30.j);
        zk50 zk50Var = new zk50(iu40Var);
        this.Z = zk50Var;
        this.a0 = rl60.b(new bi40((wl60) zk50Var, (wl60) rl60VarB3, (wl60) rl60VarB24, (byte) 20));
        lm50 lm50Var = new lm50(iu40Var, su40Var, pu40Var);
        this.b0 = lm50Var;
        this.c0 = rl60.b(new bi40((wl60) lm50Var, (wl60) rl60VarB3, (wl60) rl60VarB24, (byte) 23));
        wm50 wm50Var = new wm50(iu40Var);
        this.d0 = wm50Var;
        this.e0 = rl60.b(new bi40((wl60) wm50Var, (wl60) rl60VarB3, (wl60) rl60VarB24, (byte) 24));
        this.f0 = rl60.b(new bi40((wl60) new fs40(iu40Var, (byte) 8), (wl60) rl60VarB3, (wl60) rl60VarB24, (byte) 14));
        byte b6 = 9;
        this.g0 = rl60.b(new rx40(rl60VarB3, rl60VarB24, b6));
        this.h0 = rl60.b(new rx40(rl60VarB3, rl60VarB24, b5));
        qk50 qk50Var = new qk50(rl60VarB36);
        this.i0 = qk50Var;
        this.j0 = rl60.b(new bi40((wl60) qk50Var, (wl60) rl60VarB3, (wl60) rl60VarB24, (byte) 18));
        zj50 zj50Var = new zj50(iu40Var);
        this.k0 = zj50Var;
        this.l0 = rl60.b(new bi40((wl60) zj50Var, (wl60) rl60VarB3, (wl60) rl60VarB24, b4));
        wk50 wk50Var = new wk50(su40Var);
        this.m0 = wk50Var;
        this.n0 = rl60.b(new bi40((wl60) wk50Var, (wl60) rl60VarB3, (wl60) rl60VarB24, (byte) 19));
        rl60 rl60VarB39 = rl60.b(new v540((byte) 2));
        this.o0 = rl60VarB39;
        sl50 sl50Var = new sl50(iu40Var, rl60VarB39);
        this.p0 = sl50Var;
        this.q0 = rl60.b(new bi40((wl60) sl50Var, (wl60) rl60VarB3, (wl60) rl60VarB24, (byte) 21));
        this.r0 = rl60.b(oie.g);
        rl60 rl60VarB40 = rl60.b(new ju40(gu40Var, (byte) 4));
        this.s0 = rl60VarB40;
        this.t0 = rl60.b(new bi40((wl60) new fs40(iu40Var, b6), (wl60) rl60VarB3, (wl60) rl60VarB24, (byte) 15));
        this.u0 = new sv40(iu40Var);
        this.v0 = rl60.b(e250.f);
        this.w0 = rl60.b(ta20.x);
        this.x0 = rl60.b(new ou40(rl60VarB5, (byte) 2));
        this.y0 = new ru40(tl60VarA);
        this.z0 = new uu40(iu40Var, rl60VarB13);
        this.A0 = rl60.b(ln1.k);
        this.B0 = new v540((byte) 6);
        this.C0 = rl60.b(new yz40(iu40Var, su40Var, rl60VarB13, (byte) 1));
        this.D0 = new by40(rl60VarB2, rl60VarB3);
        this.E0 = rl60.b(kf60.u);
        this.F0 = rl60.b(nh60.f);
        this.G0 = rl60.b(new fs40(iu40Var, (byte) 2));
        this.H0 = rl60.b(new b050(rl60VarB24, (byte) 27));
        this.I0 = rl60.b(j62.k);
        this.J0 = rl60.b(new ar40((wl60) iu40Var, (wl60) rl60VarB40, (wl60) rl60VarB38, (wl60) rl60.b(new fs40(iu40Var, (byte) 7)), (wl60) rl60VarB2, (byte) 0));
        this.K0 = rl60.b(new fs40(iu40Var, (byte) 11));
    }

    public static av40 b(Context context, ui40 ui40Var, int i) {
        SharedPreferences sharedPreferences;
        synchronized (av40.class) {
            try {
                av40 av40Var = L0;
                if (av40Var != null) {
                    return av40Var;
                }
                g470 g470Var = g470.A;
                g470Var.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                xa40.a(context);
                if (((Boolean) wb40.e.e()).booleanValue() && (sharedPreferences = context.getSharedPreferences("admob", 0)) != null) {
                    sharedPreferences.edit().putInt("init_without_write", wgj.Z(context, "init_without_write") + 1).commit();
                }
                mq50 mq50VarG = mq50.G(context);
                boolean zE = m170.e((Context) mq50VarG.c);
                VersionInfoParcel versionInfoParcel = new VersionInfoParcel(250505300, i, 0, true, zE);
                if (((Boolean) dc40.c.e()).booleanValue()) {
                    h150 h150Var = (h150) mq50VarG.d;
                    zzey liteSdkVersion = null;
                    if (h150Var != null) {
                        try {
                            liteSdkVersion = h150Var.getLiteSdkVersion();
                        } catch (RemoteException unused) {
                        }
                    }
                    if (liteSdkVersion != null) {
                        versionInfoParcel = new VersionInfoParcel(250505300, liteSdkVersion.c, 0, true, zE);
                    }
                }
                mq50VarG.H(ui40Var);
                gu40 gu40Var = new gu40();
                gu40Var.a = versionInfoParcel;
                gu40Var.d = new WeakReference(context);
                gu40Var.b = context.getApplicationContext() != null ? context.getApplicationContext() : context;
                gu40Var.c = jCurrentTimeMillis;
                gu40 gu40Var2 = new gu40();
                gu40Var2.a = gu40Var.a;
                gu40Var2.b = gu40Var.b;
                gu40Var2.d = gu40Var.d;
                gu40Var2.c = gu40Var.c;
                av40 av40Var2 = new av40(gu40Var2, new wku((byte) 18));
                g470Var.g.f(context, versionInfoParcel);
                g470Var.i.J(context);
                g470Var.c.B(context);
                g470Var.c.A(context);
                q350.b(context);
                g470Var.f.B(context);
                g470Var.x.c(context);
                ((qr40) av40Var2.N.g()).a();
                ko40.K(context);
                qa40 qa40Var = xa40.Q5;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                    if (!((Boolean) qb40Var.c.a(xa40.z0)).booleanValue()) {
                        i840 i840Var = new i840(new wgw(context, (byte) 15));
                        ne20 ne20Var = new ne20(new qe50(context), (pp40) av40Var2.e.g(), (byte) 19);
                        tnt tntVar = new tnt();
                        tntVar.c = context;
                        tntVar.d = versionInfoParcel;
                        tntVar.b = i840Var;
                        try {
                            ne20Var.w(new gj(tntVar, g470Var.g.d().k()));
                        } catch (Exception e) {
                            zvz.T("Error in offline signals database startup: ".concat(String.valueOf(e.getMessage())));
                        }
                    }
                }
                L0 = av40Var2;
                return av40Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Executor a() {
        return (Executor) this.c.g();
    }

    public final is50 c() {
        return (is50) this.p.g();
    }
}
