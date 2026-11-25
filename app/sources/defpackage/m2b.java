package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.core.app.NotificationManagerCompat;
import androidx.media3.common.IllegalSeekPositionException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.ExoTimeoutException;
import androidx.media3.exoplayer.image.ImageOutput;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m2b implements ExoPlayer, zhq {
    public final eig A;
    public final short B;
    public final uy2 C;
    public final vhi D;
    public final l2b E;
    public final i550 F;
    public final i550 G;
    public int H;
    public boolean I;
    public int J;
    public int K;
    public boolean L;
    public boolean M;
    public cgg N;
    public final r0v O;
    public daw P;
    public vhq Q;
    public pqk R;
    public Object S;
    public Surface T;
    public SurfaceHolder U;
    public axw V;
    public boolean W;
    public TextureView X;
    public int Y;
    public chw Z;
    public final tuy a;
    public pc2 a0;
    public final zez b;
    public float b0;
    public final vhq c;
    public boolean c0;
    public final wo5 d;
    public e07 d0;
    public final Context e;
    public final boolean e0;
    public final m2b f;
    public boolean f0;
    public final f63[] g;
    public final int g0;
    public final f63[] h;
    public boolean h0;
    public final ds8 i;
    public pi20 i0;
    public final n3y j;
    public final short j0;
    public final d2b k;
    public final short k0;
    public final v2b l;
    public final short l0;
    public final q7c m;
    public pqk m0;
    public final CopyOnWriteArraySet n;
    public ihq n0;
    public final suy o;
    public int o0;
    public final ArrayList p;
    public long p0;
    public final boolean q;
    public final zqk r;
    public final cl8 s;
    public final Looper t;
    public final nl8 u;
    public final h3y v;
    public final g2b w;
    public final h2b x;
    public final rc2 y;
    public final mq20 z;

    static {
        iqk.a("media3.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m2b(x1b x1bVar) {
        Handler.Callback callback;
        Context context = x1bVar.a;
        Looper looper = x1bVar.g;
        this.a = new tuy();
        this.d = new wo5(0);
        try {
            sm30.y("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.11.1] [" + va20.a + "]");
            h3y h3yVar = h3y.a;
            this.e = context.getApplicationContext();
            this.s = new cl8(h3yVar);
            this.g0 = NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
            this.a0 = pc2.c;
            this.Y = 1;
            this.c0 = false;
            this.B = (short) 2000;
            g2b g2bVar = new g2b(this);
            this.w = g2bVar;
            this.x = new h2b();
            f63[] f63VarArrD = ((tb60) x1bVar.b.get()).D(new Handler(looper), g2bVar, g2bVar, g2bVar, g2bVar);
            this.g = f63VarArrD;
            ln1.F(f63VarArrD.length > 0);
            this.h = new f63[f63VarArrD.length];
            int i = 0;
            while (true) {
                f63[] f63VarArr = this.h;
                if (i >= f63VarArr.length) {
                    break;
                }
                byte b = this.g[i].c;
                f63VarArr[i] = null;
                i++;
            }
            ds8 ds8Var = (ds8) x1bVar.d.get();
            this.i = ds8Var;
            this.r = (zqk) x1bVar.c.get();
            nl8 nl8Var = (nl8) x1bVar.f.get();
            this.u = nl8Var;
            this.q = true;
            wav wavVar = x1bVar.h;
            this.j0 = (short) 5000;
            this.k0 = (short) 15000;
            this.l0 = (short) 3000;
            this.O = x1bVar.i;
            this.t = looper;
            this.v = h3yVar;
            this.f = this;
            this.m = new q7c(new CopyOnWriteArraySet(), looper, looper.getThread(), h3yVar, new d2b(this), true);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            this.n = copyOnWriteArraySet;
            this.p = new ArrayList();
            this.P = new daw();
            f63[] f63VarArr2 = this.g;
            zez zezVar = new zez(new x1t[f63VarArr2.length], new x2b[f63VarArr2.length], lfz.b, (Object) null);
            this.b = zezVar;
            this.o = new suy();
            uhq uhqVar = new uhq();
            h6d h6dVar = uhqVar.a;
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32};
            int i2 = 0;
            for (int i3 = 20; i2 < i3; i3 = 20) {
                h6dVar.a(iArr[i2]);
                i2++;
            }
            uhqVar.a(29, true);
            i6d i6dVarB = h6dVar.b();
            this.c = new vhq(i6dVarB);
            h6d h6dVar2 = new uhq().a;
            SparseBooleanArray sparseBooleanArray = i6dVarB.a;
            for (int i4 = 0; i4 < sparseBooleanArray.size(); i4++) {
                ln1.z(i4, sparseBooleanArray.size());
                h6dVar2.a(sparseBooleanArray.keyAt(i4));
            }
            h6dVar2.a(4);
            h6dVar2.a(10);
            this.Q = new vhq(h6dVar2.b());
            this.j = h3yVar.a(looper, null);
            d2b d2bVar = new d2b(this);
            this.k = d2bVar;
            this.n0 = ihq.k(zezVar);
            this.s.P(this, looper);
            tiq tiqVar = new tiq("");
            v2b v2bVar = new v2b(this.e, this.g, this.h, ds8Var, zezVar, (qo8) x1bVar.e.get(), nl8Var, this.H, this.I, this.s, wavVar, x1bVar.j, looper, d2bVar, tiqVar, this.x);
            n3y n3yVar = v2bVar.h;
            Looper looper2 = v2bVar.j;
            this.l = v2bVar;
            this.b0 = 1.0f;
            this.H = 0;
            pqk pqkVar = pqk.C;
            this.R = pqkVar;
            this.m0 = pqkVar;
            this.o0 = -1;
            this.d0 = e07.c;
            this.e0 = true;
            cl8 cl8Var = this.s;
            q7c q7cVar = this.m;
            cl8Var.getClass();
            q7cVar.a(cl8Var);
            nl8Var.a(new Handler(looper), this.s);
            copyOnWriteArraySet.add(this.w);
            int i5 = Build.VERSION.SDK_INT;
            byte b2 = 16;
            if (i5 >= 31) {
                callback = null;
                h3yVar.a(looper2, null).e(new h1(this.e, this, tiqVar, b2));
            } else {
                callback = null;
            }
            d2b d2bVar2 = new d2b(this);
            uy2 uy2Var = new uy2();
            uy2Var.b = new n3y(new Handler(looper2, callback));
            uy2Var.c = new n3y(new Handler(looper, callback));
            uy2Var.e = 0;
            uy2Var.f = 0;
            uy2Var.d = d2bVar2;
            this.C = uy2Var;
            uy2Var.l(new ig5((Object) this, (byte) 24));
            rc2 rc2Var = new rc2(context, looper2, looper, this.w);
            this.y = rc2Var;
            rc2Var.l();
            boolean z = (x1bVar.k == Integer.MAX_VALUE || x1bVar.l == Integer.MAX_VALUE) ? false : true;
            mq20 mq20Var = new mq20(context, looper2);
            this.z = mq20Var;
            if (mq20Var.b != z) {
                mq20Var.b = z;
                mq20Var.a(z, mq20Var.c);
            }
            this.A = new eig(context, looper2);
            int i6 = ja9.c;
            this.i0 = pi20.d;
            this.Z = chw.c;
            this.E = i5 >= 34 ? new l2b(this, context) : callback;
            this.F = new i550((byte) 28);
            this.G = new i550((byte) 28);
            this.D = new vhi(this, this.w, this.v, x1bVar.k, x1bVar.l);
            n3yVar.c(38, this.O).b();
            pc2 pc2Var = this.a0;
            n3yVar.getClass();
            m3y m3yVarD = n3y.d();
            m3yVarD.a = n3yVar.a.obtainMessage(31, 0, 0, pc2Var);
            m3yVarD.b();
            I(1, 3, this.a0);
            I(2, 4, Integer.valueOf(this.Y));
            I(2, 5, 0);
            I(1, 9, Boolean.valueOf(this.c0));
            I(6, 8, this.x);
            I(-1, 16, Integer.valueOf(this.g0));
        } finally {
            this.d.c();
        }
    }

    public static long s(ihq ihqVar) {
        tuy tuyVar = new tuy();
        suy suyVar = new suy();
        ihqVar.a.g(ihqVar.b.a, suyVar);
        long j = ihqVar.c;
        return j == -9223372036854775807L ? ihqVar.a.m(suyVar.c, tuyVar, 0L).k : suyVar.e + j;
    }

    public static ihq y(ihq ihqVar, int i) {
        ihq ihqVarH = ihqVar.h(i);
        return (i == 1 || i == 4) ? ihqVarH.b(false) : ihqVarH;
    }

    public final Pair A(avy avyVar, int i, long j) {
        if (avyVar.p()) {
            this.o0 = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.p0 = j;
            return null;
        }
        if (i == -1 || i >= avyVar.o()) {
            i = avyVar.a(this.I);
            j = va20.c0(avyVar.m(i, this.a, 0L).k);
        }
        return avyVar.i(this.a, this.o, i, va20.Q(j));
    }

    public final void B(int i, int i2) {
        chw chwVar = this.Z;
        if (i == chwVar.a && i2 == chwVar.b) {
            return;
        }
        this.Z = new chw(i, i2);
        this.m.f(24, new e2b(i, i2));
        I(2, 14, new chw(i, i2));
    }

    public final void C() {
        X();
        ihq ihqVar = this.n0;
        if (ihqVar.e != 1) {
            return;
        }
        ihq ihqVarF = ihqVar.f(null);
        ihq ihqVarY = y(ihqVarF, ihqVarF.a.p() ? 4 : 2);
        this.J++;
        this.l.h.a(29).b();
        V(ihqVarY, 1, false, 5, -9223372036854775807L, -1, false);
    }

    public final void D(xhq xhqVar) {
        X();
        xhqVar.getClass();
        q7c q7cVar = this.m;
        if (q7cVar.b) {
            ln1.F(Thread.currentThread() == ((Thread) q7cVar.c));
        }
        CopyOnWriteArraySet<xpi> copyOnWriteArraySet = (CopyOnWriteArraySet) q7cVar.f;
        for (xpi xpiVar : copyOnWriteArraySet) {
            if (xpiVar.a.equals(xhqVar)) {
                wpi wpiVar = (wpi) q7cVar.e;
                xpiVar.d = true;
                if (wpiVar != null && xpiVar.c) {
                    xpiVar.c = false;
                    wpiVar.e(xpiVar.a, xpiVar.b.b());
                }
                copyOnWriteArraySet.remove(xpiVar);
            }
        }
    }

    public final void E() {
        axw axwVar = this.V;
        g2b g2bVar = this.w;
        if (axwVar != null) {
            wiq wiqVarC = c(this.x);
            ln1.F(!wiqVarC.f);
            wiqVarC.c = (short) 10000;
            ln1.F(!wiqVarC.f);
            wiqVarC.d = null;
            wiqVarC.b();
            this.V.b.remove(g2bVar);
            this.V = null;
        }
        TextureView textureView = this.X;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != g2bVar) {
                sm30.I("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.X.setSurfaceTextureListener(null);
            }
            this.X = null;
        }
        SurfaceHolder surfaceHolder = this.U;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(g2bVar);
            this.U = null;
        }
    }

    public final void F(int i, long j, boolean z) {
        X();
        if (i == -1) {
            return;
        }
        ln1.w(i >= 0);
        avy avyVar = this.n0.a;
        if (avyVar.p() || i < avyVar.o()) {
            cl8 cl8Var = this.s;
            if (!cl8Var.j) {
                fz0 fz0VarO = cl8Var.o();
                cl8Var.j = true;
                cl8Var.O(fz0VarO, -1, new oa6((byte) 27));
            }
            this.J++;
            if (x()) {
                sm30.I("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                s2b s2bVar = new s2b(this.n0);
                s2bVar.a(1);
                m2b m2bVar = this.k.b;
                m2bVar.j.e(new om8(m2bVar, s2bVar, (byte) 17));
                return;
            }
            ihq ihqVarH = this.n0;
            int i2 = ihqVarH.e;
            if (i2 == 3 || (i2 == 4 && !avyVar.p())) {
                ihqVarH = this.n0.h(2);
            }
            int iH = h();
            ihq ihqVarZ = z(ihqVarH, avyVar, A(avyVar, i, j));
            this.l.h.c(3, new u2b(avyVar, i, va20.Q(j))).b();
            V(ihqVarZ, 0, true, 1, k(ihqVarZ), iH, z);
        }
    }

    public final void G() {
        int iE;
        int iE2;
        if (l().p() || x()) {
            X();
            return;
        }
        avy avyVarL = l();
        if (avyVarL.p()) {
            iE = -1;
        } else {
            int iH = h();
            X();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            X();
            iE = avyVarL.e(iH, i, this.I);
        }
        if (iE == -1) {
            if (v()) {
                avy avyVarL2 = l();
                if (!avyVarL2.p() && avyVarL2.m(h(), this.a, 0L).h) {
                    F(h(), -9223372036854775807L, false);
                    return;
                }
            }
            X();
            return;
        }
        avy avyVarL3 = l();
        if (avyVarL3.p()) {
            iE2 = -1;
        } else {
            int iH2 = h();
            X();
            int i2 = this.H;
            if (i2 == 1) {
                i2 = 0;
            }
            X();
            iE2 = avyVarL3.e(iH2, i2, this.I);
        }
        if (iE2 == -1) {
            X();
        } else if (iE2 == h()) {
            F(h(), -9223372036854775807L, true);
        } else {
            F(iE2, -9223372036854775807L, false);
        }
    }

    public final void H() {
        int iK;
        int iK2;
        int iK3;
        if (l().p() || x()) {
            X();
            return;
        }
        avy avyVarL = l();
        if (avyVarL.p()) {
            iK = -1;
        } else {
            int iH = h();
            X();
            int i = this.H;
            if (i == 1) {
                i = 0;
            }
            X();
            iK = avyVarL.k(iH, i, this.I);
        }
        boolean z = iK != -1;
        if (v()) {
            avy avyVarL2 = l();
            if (avyVarL2.p() || !avyVarL2.m(h(), this.a, 0L).g) {
                if (!z) {
                    X();
                    return;
                }
                avy avyVarL3 = l();
                if (avyVarL3.p()) {
                    iK3 = -1;
                } else {
                    int iH2 = h();
                    X();
                    int i2 = this.H;
                    if (i2 == 1) {
                        i2 = 0;
                    }
                    X();
                    iK3 = avyVarL3.k(iH2, i2, this.I);
                }
                if (iK3 == -1) {
                    X();
                    return;
                } else if (iK3 == h()) {
                    F(h(), -9223372036854775807L, true);
                    return;
                } else {
                    F(iK3, -9223372036854775807L, false);
                    return;
                }
            }
        }
        if (z) {
            long j = j();
            X();
            if (j <= this.l0) {
                avy avyVarL4 = l();
                if (avyVarL4.p()) {
                    iK2 = -1;
                } else {
                    int iH3 = h();
                    X();
                    int i3 = this.H;
                    if (i3 == 1) {
                        i3 = 0;
                    }
                    X();
                    iK2 = avyVarL4.k(iH3, i3, this.I);
                }
                if (iK2 == -1) {
                    X();
                    return;
                } else if (iK2 == h()) {
                    F(h(), -9223372036854775807L, true);
                    return;
                } else {
                    F(iK2, -9223372036854775807L, false);
                    return;
                }
            }
        }
        F(h(), 0L, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I(int i, int i2, Object obj) {
        for (f63 f63Var : this.g) {
            if (i == -1 || f63Var.c == i) {
                wiq wiqVarC = c(f63Var);
                ln1.F(!wiqVarC.f);
                wiqVarC.c = i2;
                ln1.F(!wiqVarC.f);
                wiqVarC.d = obj;
                wiqVarC.b();
            }
        }
        for (f63 f63Var2 : this.h) {
            if (f63Var2 != null && (i == -1 || f63Var2.c == i)) {
                wiq wiqVarC2 = c(f63Var2);
                ln1.F(!wiqVarC2.f);
                wiqVarC2.c = i2;
                ln1.F(!wiqVarC2.f);
                wiqVarC2.d = obj;
                wiqVarC2.b();
            }
        }
    }

    public final void J(hqk hqkVar) {
        cqs cqsVarZ = sfg.z(hqkVar);
        X();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < cqsVarZ.e; i++) {
            arrayList.add(this.r.c((hqk) cqsVarZ.get(i)));
        }
        K(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x009c  */
    public final void K(List list) {
        X();
        n(this.n0);
        j();
        this.J++;
        ArrayList arrayList = this.p;
        arrayList.clear();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            nrk nrkVar = new nrk((d53) list.get(i), this.q);
            arrayList2.add(nrkVar);
            arrayList.add(i, new i2b(nrkVar.b, nrkVar.a));
        }
        daw dawVar = this.P;
        int size = arrayList2.size();
        dawVar.getClass();
        this.P = new daw(new Random(dawVar.a.nextLong())).a(size);
        kjq kjqVar = new kjq(arrayList, this.P);
        boolean zP = kjqVar.p();
        int i2 = kjqVar.d;
        if (!zP && -1 >= i2) {
            throw new IllegalSeekPositionException();
        }
        int iA = kjqVar.a(this.I);
        ihq ihqVarZ = z(this.n0, kjqVar, A(kjqVar, iA, -9223372036854775807L));
        int i3 = ihqVarZ.e;
        if (i3 == 1) {
            i3 = 1;
        } else if (kjqVar.p()) {
            i3 = 4;
        } else if (iA != -1) {
            if (iA >= i2) {
                i3 = 4;
            } else {
                i3 = 2;
            }
        }
        ihq ihqVarY = y(ihqVarZ, i3);
        this.l.h.c(17, new r2b(arrayList2, this.P, iA, va20.Q(-9223372036854775807L))).b();
        V(ihqVarY, 0, (this.n0.b.a.equals(ihqVarY.b.a) || this.n0.a.p()) ? false : true, 4, k(ihqVarY), -1, false);
    }

    public final void L(SurfaceHolder surfaceHolder) {
        this.W = false;
        this.U = surfaceHolder;
        surfaceHolder.addCallback(this.w);
        Surface surface = this.U.getSurface();
        if (surface == null || !surface.isValid()) {
            B(0, 0);
        } else {
            Rect surfaceFrame = this.U.getSurfaceFrame();
            B(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    public final void M(boolean z) {
        X();
        U(1, z);
    }

    public final void N(int i) {
        X();
        if (this.H != i) {
            this.H = i;
            this.l.h.b(11, i, 0).b();
            c2b c2bVar = new c2b(i, (byte) 0);
            q7c q7cVar = this.m;
            q7cVar.d(8, c2bVar);
            T();
            q7cVar.b();
        }
    }

    public final void O(yez yezVar) {
        yez yezVarA;
        X();
        ds8 ds8Var = this.i;
        ds8Var.getClass();
        yez yezVarT = t();
        if (this.M) {
            this.N = yezVar.w;
            cgg cggVar = this.O.a;
            xez xezVarA = yezVar.a();
            oc10 it = cggVar.iterator();
            while (it.hasNext()) {
                xezVarA.i(((Integer) it.next()).intValue(), true);
            }
            yezVarA = xezVarA.a();
        } else {
            yezVarA = yezVar;
        }
        if (!yezVarA.equals(ds8Var.e)) {
            ds8Var.l(yezVarA);
        }
        if (yezVarT.equals(yezVar)) {
            return;
        }
        this.m.f(19, new au6(yezVar, (byte) 20));
    }

    public final void P(Object obj) {
        Object obj2 = this.S;
        boolean zB = true;
        boolean z = (obj2 == null || obj2 == obj) ? false : true;
        long j = z ? this.B : -9223372036854775807L;
        v2b v2bVar = this.l;
        if (!v2bVar.H && v2bVar.j.getThread().isAlive()) {
            wo5 wo5Var = new wo5(0);
            v2bVar.h.c(30, new Pair(obj, wo5Var)).b();
            if (j != -9223372036854775807L) {
                zB = wo5Var.b(j);
            }
        }
        if (z) {
            Object obj3 = this.S;
            Surface surface = this.T;
            if (obj3 == surface) {
                surface.release();
                this.T = null;
            }
        }
        this.S = obj;
        if (zB) {
            return;
        }
        S(new ExoPlaybackException(2, new ExoTimeoutException("Detaching surface timed out."), 1003));
    }

    public final void Q(SurfaceView surfaceView) {
        X();
        if (surfaceView instanceof fh20) {
            E();
            P(surfaceView);
            L(surfaceView.getHolder());
            return;
        }
        boolean z = surfaceView instanceof axw;
        g2b g2bVar = this.w;
        if (z) {
            E();
            this.V = (axw) surfaceView;
            wiq wiqVarC = c(this.x);
            ln1.F(!wiqVarC.f);
            wiqVarC.c = (short) 10000;
            axw axwVar = this.V;
            ln1.F(true ^ wiqVarC.f);
            wiqVarC.d = axwVar;
            wiqVarC.b();
            this.V.b.add(g2bVar);
            P(this.V.getVideoSurface());
            L(surfaceView.getHolder());
            return;
        }
        SurfaceHolder holder = surfaceView == null ? null : surfaceView.getHolder();
        X();
        if (holder == null) {
            b();
            return;
        }
        E();
        this.W = true;
        this.U = holder;
        holder.addCallback(g2bVar);
        Surface surface = holder.getSurface();
        if (surface == null || !surface.isValid()) {
            P(null);
            B(0, 0);
        } else {
            P(surface);
            Rect surfaceFrame = holder.getSurfaceFrame();
            B(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    public final void R(float f) {
        X();
        final float fI = va20.i(f, 0.0f, 1.0f);
        if (this.b0 == fI) {
            return;
        }
        this.b0 = fI;
        this.l.h.c(32, Float.valueOf(fI)).b();
        this.m.f(22, new vpi() { // from class: b2b
            @Override // defpackage.vpi
            public final void invoke(Object obj) {
                ((xhq) obj).D(fI);
            }
        });
    }

    public final void S(ExoPlaybackException exoPlaybackException) {
        ihq ihqVar = this.n0;
        ihq ihqVarC = ihqVar.c(ihqVar.b);
        ihqVarC.q = ihqVarC.s;
        ihqVarC.r = 0L;
        ihq ihqVarF = y(ihqVarC, 1).f(exoPlaybackException);
        this.J++;
        this.l.h.a(6).b();
        V(ihqVarF, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void T() {
        int iK;
        int iE;
        h6d h6dVar;
        vhq vhqVar = this.Q;
        String str = va20.a;
        m2b m2bVar = this.f;
        boolean zX = m2bVar.x();
        tuy tuyVar = m2bVar.a;
        avy avyVarL = m2bVar.l();
        boolean z = !avyVarL.p() && avyVarL.m(m2bVar.h(), tuyVar, 0L).g;
        avy avyVarL2 = m2bVar.l();
        if (avyVarL2.p()) {
            iK = -1;
        } else {
            int iH = m2bVar.h();
            m2bVar.X();
            int i = m2bVar.H;
            if (i == 1) {
                i = 0;
            }
            m2bVar.X();
            iK = avyVarL2.k(iH, i, m2bVar.I);
        }
        boolean z2 = iK != -1;
        avy avyVarL3 = m2bVar.l();
        if (avyVarL3.p()) {
            iE = -1;
        } else {
            int iH2 = m2bVar.h();
            m2bVar.X();
            int i2 = m2bVar.H;
            if (i2 == 1) {
                i2 = 0;
            }
            m2bVar.X();
            iE = avyVarL3.e(iH2, i2, m2bVar.I);
        }
        boolean z3 = iE != -1;
        boolean zV = m2bVar.v();
        avy avyVarL4 = m2bVar.l();
        boolean z4 = !avyVarL4.p() && avyVarL4.m(m2bVar.h(), tuyVar, 0L).h;
        boolean zP = m2bVar.l().p();
        uhq uhqVar = new uhq();
        SparseBooleanArray sparseBooleanArray = this.c.a.a;
        int i3 = 0;
        while (true) {
            int size = sparseBooleanArray.size();
            h6dVar = uhqVar.a;
            if (i3 >= size) {
                break;
            }
            ln1.z(i3, sparseBooleanArray.size());
            h6dVar.a(sparseBooleanArray.keyAt(i3));
            i3++;
        }
        boolean z5 = !zX;
        uhqVar.a(4, z5);
        uhqVar.a(5, z && !zX);
        uhqVar.a(6, z2 && !zX);
        uhqVar.a(7, !zP && (z2 || !zV || z) && !zX);
        uhqVar.a(8, z3 && !zX);
        uhqVar.a(9, !zP && (z3 || (zV && z4)) && !zX);
        uhqVar.a(10, z5);
        uhqVar.a(11, z && !zX);
        uhqVar.a(12, z && !zX);
        vhq vhqVar2 = new vhq(h6dVar.b());
        this.Q = vhqVar2;
        if (vhqVar2.equals(vhqVar)) {
            return;
        }
        this.m.d(13, new d2b(this));
    }

    public final void U(int i, boolean z) {
        int i2;
        if (this.M) {
            i2 = 4;
        } else {
            i2 = (this.n0.n != 1 || z) ? 0 : 1;
        }
        ihq ihqVarA = this.n0;
        if (ihqVarA.l == z && ihqVarA.n == i2 && ihqVarA.m == i) {
            return;
        }
        this.J++;
        if (ihqVarA.p) {
            ihqVarA = ihqVarA.a();
        }
        ihq ihqVarE = ihqVarA.e(i, i2, z);
        this.l.h.b(1, z ? 1 : 0, i | (i2 << 4)).b();
        V(ihqVarE, 0, false, 5, -9223372036854775807L, -1, false);
    }

    public final void V(final ihq ihqVar, int i, boolean z, int i2, long j, int i3, boolean z2) {
        Pair pair;
        int i4;
        hqk hqkVar;
        final byte b;
        int i5;
        int i6;
        Object obj;
        hqk hqkVar2;
        Object obj2;
        long jS;
        long jS2;
        Object obj3;
        hqk hqkVar3;
        Object obj4;
        ihq ihqVar2 = this.n0;
        this.n0 = ihqVar;
        if (!ihqVar.a.p()) {
            ln1.E(String.format(Locale.US, "periodUid %s not found in timeline %s with size %d", ihqVar.b.a, ihqVar.a.getClass().getName(), Integer.valueOf(ihqVar.a.o())), ihqVar.a.b(ihqVar.b.a) != -1);
        }
        boolean zEquals = ihqVar2.a.equals(ihqVar.a);
        tuy tuyVar = this.a;
        suy suyVar = this.o;
        avy avyVar = ihqVar2.a;
        ark arkVar = ihqVar2.b;
        avy avyVar2 = ihqVar.a;
        ark arkVar2 = ihqVar.b;
        if (avyVar2.p() && avyVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
        } else if (avyVar2.p() != avyVar.p()) {
            pair = new Pair(Boolean.TRUE, 3);
        } else if (!avyVar.m(avyVar.g(arkVar.a, suyVar).c, tuyVar, 0L).a.equals(avyVar2.m(avyVar2.g(arkVar2.a, suyVar).c, tuyVar, 0L).a)) {
            if (z && i2 == 0) {
                i4 = 1;
            } else if (z && i2 == 1) {
                i4 = 2;
            } else {
                if (zEquals) {
                    ea20.q();
                    return;
                }
                i4 = 3;
            }
            pair = new Pair(Boolean.TRUE, Integer.valueOf(i4));
        } else if (z && i2 == 0 && arkVar.d < arkVar2.d) {
            pair = new Pair(Boolean.TRUE, 0);
        } else {
            pair = (z && i2 == 1 && z2) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
        }
        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
        int iIntValue = ((Integer) pair.second).intValue();
        if (zBooleanValue) {
            hqkVar = ihqVar.a.p() ? null : ihqVar.a.m(ihqVar.a.g(ihqVar.b.a, this.o).c, this.a, 0L).b;
            this.m0 = pqk.C;
        } else {
            hqkVar = null;
        }
        if (zBooleanValue || !ihqVar2.j.equals(ihqVar.j)) {
            s18 s18VarA = this.m0.a();
            List list = ihqVar.j;
            for (int i7 = 0; i7 < list.size(); i7++) {
                f2l f2lVar = (f2l) list.get(i7);
                int i8 = 0;
                while (true) {
                    e2l[] e2lVarArr = f2lVar.a;
                    if (i8 < e2lVarArr.length) {
                        e2lVarArr[i8].b(s18VarA);
                        i8++;
                    }
                }
            }
            this.m0 = new pqk(s18VarA);
        }
        pqk pqkVarA = a();
        boolean zEquals2 = pqkVarA.equals(this.R);
        this.R = pqkVarA;
        boolean z3 = ihqVar2.l != ihqVar.l;
        boolean z4 = ihqVar2.e != ihqVar.e;
        if (z4 || z3) {
            W();
        }
        boolean z5 = ihqVar2.g != ihqVar.g;
        if (!zEquals) {
            this.m.d(0, new f2b(ihqVar, i));
        }
        if (z) {
            suy suyVar2 = new suy();
            if (ihqVar2.a.p()) {
                i5 = i3;
                i6 = i5;
                obj = null;
                hqkVar2 = null;
                obj2 = null;
            } else {
                Object obj5 = ihqVar2.b.a;
                ihqVar2.a.g(obj5, suyVar2);
                int i9 = suyVar2.c;
                int iB = ihqVar2.a.b(obj5);
                obj = ihqVar2.a.m(i9, this.a, 0L).a;
                hqkVar2 = this.a.b;
                obj2 = obj5;
                i5 = i9;
                i6 = iB;
            }
            ark arkVar3 = ihqVar2.b;
            if (i2 == 0) {
                boolean zC = arkVar3.c();
                ark arkVar4 = ihqVar2.b;
                if (zC) {
                    jS = suyVar2.a(arkVar4.b, arkVar4.c);
                    jS2 = s(ihqVar2);
                } else {
                    jS = arkVar4.e != -1 ? s(this.n0) : suyVar2.e + suyVar2.d;
                    jS2 = jS;
                }
            } else if (arkVar3.c()) {
                jS = ihqVar2.s;
                jS2 = s(ihqVar2);
            } else {
                jS = suyVar2.e + ihqVar2.s;
                jS2 = jS;
            }
            long jC0 = va20.c0(jS);
            long jC1 = va20.c0(jS2);
            ark arkVar5 = ihqVar2.b;
            yhq yhqVar = new yhq(obj, i5, hqkVar2, obj2, i6, jC0, jC1, arkVar5.b, arkVar5.c);
            tuy tuyVar2 = this.a;
            int iH = h();
            int i10 = i();
            if (this.n0.a.p()) {
                obj3 = null;
                hqkVar3 = null;
                obj4 = null;
            } else {
                ihq ihqVar3 = this.n0;
                Object obj6 = ihqVar3.b.a;
                ihqVar3.a.g(obj6, this.o);
                i10 = this.n0.a.b(obj6);
                Object obj7 = this.n0.a.m(iH, tuyVar2, 0L).a;
                hqkVar3 = tuyVar2.b;
                obj4 = obj6;
                obj3 = obj7;
            }
            int i11 = i10;
            long jC2 = va20.c0(j);
            long jC3 = this.n0.b.c() ? va20.c0(s(this.n0)) : jC2;
            ark arkVar6 = this.n0.b;
            this.m.d(11, new oa2(i2, yhqVar, new yhq(obj3, iH, hqkVar3, obj4, i11, jC2, jC3, arkVar6.b, arkVar6.c)));
        } else {
            z3 = z3;
            zEquals2 = zEquals2;
            zBooleanValue = zBooleanValue;
        }
        if (zBooleanValue) {
            this.m.d(1, new kz3(iIntValue, hqkVar));
        }
        if (ihqVar2.f != ihqVar.f) {
            final byte b2 = 9;
            this.m.d(10, new vpi() { // from class: a2b
                @Override // defpackage.vpi
                public final void invoke(Object obj8) {
                    byte b3 = b2;
                    ihq ihqVar4 = ihqVar;
                    xhq xhqVar = (xhq) obj8;
                    switch (b3) {
                        case 0:
                            xhqVar.w(ihqVar4.f);
                            break;
                        case 1:
                            xhqVar.F((lfz) ihqVar4.i.g);
                            break;
                        case 2:
                            boolean z6 = ihqVar4.g;
                            xhqVar.getClass();
                            xhqVar.A(ihqVar4.g);
                            break;
                        case 3:
                            xhqVar.I(ihqVar4.e, ihqVar4.l);
                            break;
                        case 4:
                            xhqVar.g(ihqVar4.e);
                            break;
                        case 5:
                            xhqVar.C(ihqVar4.m, ihqVar4.l);
                            break;
                        case 6:
                            xhqVar.c(ihqVar4.n);
                            break;
                        case 7:
                            xhqVar.M(ihqVar4.m());
                            break;
                        case 8:
                            xhqVar.J(ihqVar4.o);
                            break;
                        default:
                            xhqVar.L(ihqVar4.f);
                            break;
                    }
                }
            });
            if (ihqVar.f != null) {
                final byte b3 = 0;
                this.m.d(10, new vpi() { // from class: a2b
                    @Override // defpackage.vpi
                    public final void invoke(Object obj8) {
                        byte b4 = b3;
                        ihq ihqVar4 = ihqVar;
                        xhq xhqVar = (xhq) obj8;
                        switch (b4) {
                            case 0:
                                xhqVar.w(ihqVar4.f);
                                break;
                            case 1:
                                xhqVar.F((lfz) ihqVar4.i.g);
                                break;
                            case 2:
                                boolean z6 = ihqVar4.g;
                                xhqVar.getClass();
                                xhqVar.A(ihqVar4.g);
                                break;
                            case 3:
                                xhqVar.I(ihqVar4.e, ihqVar4.l);
                                break;
                            case 4:
                                xhqVar.g(ihqVar4.e);
                                break;
                            case 5:
                                xhqVar.C(ihqVar4.m, ihqVar4.l);
                                break;
                            case 6:
                                xhqVar.c(ihqVar4.n);
                                break;
                            case 7:
                                xhqVar.M(ihqVar4.m());
                                break;
                            case 8:
                                xhqVar.J(ihqVar4.o);
                                break;
                            default:
                                xhqVar.L(ihqVar4.f);
                                break;
                        }
                    }
                });
            }
        }
        zez zezVar = ihqVar2.i;
        zez zezVar2 = ihqVar.i;
        if (zezVar != zezVar2) {
            ds8 ds8Var = this.i;
            Object obj8 = zezVar2.d;
            ds8Var.getClass();
            final byte b4 = 1;
            this.m.d(2, new vpi() { // from class: a2b
                @Override // defpackage.vpi
                public final void invoke(Object obj9) {
                    byte b5 = b4;
                    ihq ihqVar4 = ihqVar;
                    xhq xhqVar = (xhq) obj9;
                    switch (b5) {
                        case 0:
                            xhqVar.w(ihqVar4.f);
                            break;
                        case 1:
                            xhqVar.F((lfz) ihqVar4.i.g);
                            break;
                        case 2:
                            boolean z6 = ihqVar4.g;
                            xhqVar.getClass();
                            xhqVar.A(ihqVar4.g);
                            break;
                        case 3:
                            xhqVar.I(ihqVar4.e, ihqVar4.l);
                            break;
                        case 4:
                            xhqVar.g(ihqVar4.e);
                            break;
                        case 5:
                            xhqVar.C(ihqVar4.m, ihqVar4.l);
                            break;
                        case 6:
                            xhqVar.c(ihqVar4.n);
                            break;
                        case 7:
                            xhqVar.M(ihqVar4.m());
                            break;
                        case 8:
                            xhqVar.J(ihqVar4.o);
                            break;
                        default:
                            xhqVar.L(ihqVar4.f);
                            break;
                    }
                }
            });
        }
        if (!zEquals2) {
            this.m.d(14, new au6(this.R, (byte) 19));
        }
        if (z5) {
            q7c q7cVar = this.m;
            final byte b5 = 2;
            vpi vpiVar = new vpi() { // from class: a2b
                @Override // defpackage.vpi
                public final void invoke(Object obj9) {
                    byte b6 = b5;
                    ihq ihqVar4 = ihqVar;
                    xhq xhqVar = (xhq) obj9;
                    switch (b6) {
                        case 0:
                            xhqVar.w(ihqVar4.f);
                            break;
                        case 1:
                            xhqVar.F((lfz) ihqVar4.i.g);
                            break;
                        case 2:
                            boolean z6 = ihqVar4.g;
                            xhqVar.getClass();
                            xhqVar.A(ihqVar4.g);
                            break;
                        case 3:
                            xhqVar.I(ihqVar4.e, ihqVar4.l);
                            break;
                        case 4:
                            xhqVar.g(ihqVar4.e);
                            break;
                        case 5:
                            xhqVar.C(ihqVar4.m, ihqVar4.l);
                            break;
                        case 6:
                            xhqVar.c(ihqVar4.n);
                            break;
                        case 7:
                            xhqVar.M(ihqVar4.m());
                            break;
                        case 8:
                            xhqVar.J(ihqVar4.o);
                            break;
                        default:
                            xhqVar.L(ihqVar4.f);
                            break;
                    }
                }
            };
            b = 3;
            q7cVar.d(3, vpiVar);
        } else {
            b = 3;
        }
        if (z4 || z3) {
            this.m.d(-1, new vpi() { // from class: a2b
                @Override // defpackage.vpi
                public final void invoke(Object obj9) {
                    byte b6 = b;
                    ihq ihqVar4 = ihqVar;
                    xhq xhqVar = (xhq) obj9;
                    switch (b6) {
                        case 0:
                            xhqVar.w(ihqVar4.f);
                            break;
                        case 1:
                            xhqVar.F((lfz) ihqVar4.i.g);
                            break;
                        case 2:
                            boolean z6 = ihqVar4.g;
                            xhqVar.getClass();
                            xhqVar.A(ihqVar4.g);
                            break;
                        case 3:
                            xhqVar.I(ihqVar4.e, ihqVar4.l);
                            break;
                        case 4:
                            xhqVar.g(ihqVar4.e);
                            break;
                        case 5:
                            xhqVar.C(ihqVar4.m, ihqVar4.l);
                            break;
                        case 6:
                            xhqVar.c(ihqVar4.n);
                            break;
                        case 7:
                            xhqVar.M(ihqVar4.m());
                            break;
                        case 8:
                            xhqVar.J(ihqVar4.o);
                            break;
                        default:
                            xhqVar.L(ihqVar4.f);
                            break;
                    }
                }
            });
        }
        if (z4) {
            final byte b6 = 4;
            this.m.d(4, new vpi() { // from class: a2b
                @Override // defpackage.vpi
                public final void invoke(Object obj9) {
                    byte b7 = b6;
                    ihq ihqVar4 = ihqVar;
                    xhq xhqVar = (xhq) obj9;
                    switch (b7) {
                        case 0:
                            xhqVar.w(ihqVar4.f);
                            break;
                        case 1:
                            xhqVar.F((lfz) ihqVar4.i.g);
                            break;
                        case 2:
                            boolean z6 = ihqVar4.g;
                            xhqVar.getClass();
                            xhqVar.A(ihqVar4.g);
                            break;
                        case 3:
                            xhqVar.I(ihqVar4.e, ihqVar4.l);
                            break;
                        case 4:
                            xhqVar.g(ihqVar4.e);
                            break;
                        case 5:
                            xhqVar.C(ihqVar4.m, ihqVar4.l);
                            break;
                        case 6:
                            xhqVar.c(ihqVar4.n);
                            break;
                        case 7:
                            xhqVar.M(ihqVar4.m());
                            break;
                        case 8:
                            xhqVar.J(ihqVar4.o);
                            break;
                        default:
                            xhqVar.L(ihqVar4.f);
                            break;
                    }
                }
            });
        }
        if (z3 || ihqVar2.m != ihqVar.m) {
            final byte b7 = 5;
            this.m.d(5, new vpi() { // from class: a2b
                @Override // defpackage.vpi
                public final void invoke(Object obj9) {
                    byte b8 = b7;
                    ihq ihqVar4 = ihqVar;
                    xhq xhqVar = (xhq) obj9;
                    switch (b8) {
                        case 0:
                            xhqVar.w(ihqVar4.f);
                            break;
                        case 1:
                            xhqVar.F((lfz) ihqVar4.i.g);
                            break;
                        case 2:
                            boolean z6 = ihqVar4.g;
                            xhqVar.getClass();
                            xhqVar.A(ihqVar4.g);
                            break;
                        case 3:
                            xhqVar.I(ihqVar4.e, ihqVar4.l);
                            break;
                        case 4:
                            xhqVar.g(ihqVar4.e);
                            break;
                        case 5:
                            xhqVar.C(ihqVar4.m, ihqVar4.l);
                            break;
                        case 6:
                            xhqVar.c(ihqVar4.n);
                            break;
                        case 7:
                            xhqVar.M(ihqVar4.m());
                            break;
                        case 8:
                            xhqVar.J(ihqVar4.o);
                            break;
                        default:
                            xhqVar.L(ihqVar4.f);
                            break;
                    }
                }
            });
        }
        if (ihqVar2.n != ihqVar.n) {
            final byte b8 = 6;
            this.m.d(6, new vpi() { // from class: a2b
                @Override // defpackage.vpi
                public final void invoke(Object obj9) {
                    byte b9 = b8;
                    ihq ihqVar4 = ihqVar;
                    xhq xhqVar = (xhq) obj9;
                    switch (b9) {
                        case 0:
                            xhqVar.w(ihqVar4.f);
                            break;
                        case 1:
                            xhqVar.F((lfz) ihqVar4.i.g);
                            break;
                        case 2:
                            boolean z6 = ihqVar4.g;
                            xhqVar.getClass();
                            xhqVar.A(ihqVar4.g);
                            break;
                        case 3:
                            xhqVar.I(ihqVar4.e, ihqVar4.l);
                            break;
                        case 4:
                            xhqVar.g(ihqVar4.e);
                            break;
                        case 5:
                            xhqVar.C(ihqVar4.m, ihqVar4.l);
                            break;
                        case 6:
                            xhqVar.c(ihqVar4.n);
                            break;
                        case 7:
                            xhqVar.M(ihqVar4.m());
                            break;
                        case 8:
                            xhqVar.J(ihqVar4.o);
                            break;
                        default:
                            xhqVar.L(ihqVar4.f);
                            break;
                    }
                }
            });
        }
        if (ihqVar2.m() != ihqVar.m()) {
            final byte b9 = 7;
            this.m.d(7, new vpi() { // from class: a2b
                @Override // defpackage.vpi
                public final void invoke(Object obj9) {
                    byte b10 = b9;
                    ihq ihqVar4 = ihqVar;
                    xhq xhqVar = (xhq) obj9;
                    switch (b10) {
                        case 0:
                            xhqVar.w(ihqVar4.f);
                            break;
                        case 1:
                            xhqVar.F((lfz) ihqVar4.i.g);
                            break;
                        case 2:
                            boolean z6 = ihqVar4.g;
                            xhqVar.getClass();
                            xhqVar.A(ihqVar4.g);
                            break;
                        case 3:
                            xhqVar.I(ihqVar4.e, ihqVar4.l);
                            break;
                        case 4:
                            xhqVar.g(ihqVar4.e);
                            break;
                        case 5:
                            xhqVar.C(ihqVar4.m, ihqVar4.l);
                            break;
                        case 6:
                            xhqVar.c(ihqVar4.n);
                            break;
                        case 7:
                            xhqVar.M(ihqVar4.m());
                            break;
                        case 8:
                            xhqVar.J(ihqVar4.o);
                            break;
                        default:
                            xhqVar.L(ihqVar4.f);
                            break;
                    }
                }
            });
        }
        if (!ihqVar2.o.equals(ihqVar.o)) {
            final byte b10 = 8;
            this.m.d(12, new vpi() { // from class: a2b
                @Override // defpackage.vpi
                public final void invoke(Object obj9) {
                    byte b11 = b10;
                    ihq ihqVar4 = ihqVar;
                    xhq xhqVar = (xhq) obj9;
                    switch (b11) {
                        case 0:
                            xhqVar.w(ihqVar4.f);
                            break;
                        case 1:
                            xhqVar.F((lfz) ihqVar4.i.g);
                            break;
                        case 2:
                            boolean z6 = ihqVar4.g;
                            xhqVar.getClass();
                            xhqVar.A(ihqVar4.g);
                            break;
                        case 3:
                            xhqVar.I(ihqVar4.e, ihqVar4.l);
                            break;
                        case 4:
                            xhqVar.g(ihqVar4.e);
                            break;
                        case 5:
                            xhqVar.C(ihqVar4.m, ihqVar4.l);
                            break;
                        case 6:
                            xhqVar.c(ihqVar4.n);
                            break;
                        case 7:
                            xhqVar.M(ihqVar4.m());
                            break;
                        case 8:
                            xhqVar.J(ihqVar4.o);
                            break;
                        default:
                            xhqVar.L(ihqVar4.f);
                            break;
                    }
                }
            });
        }
        T();
        this.m.b();
        if (ihqVar2.p != ihqVar.p) {
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                ((g2b) it.next()).b.W();
            }
        }
    }

    public final void W() {
        int iQ = q();
        eig eigVar = this.A;
        mq20 mq20Var = this.z;
        boolean z = false;
        if (iQ != 1) {
            if (iQ == 2 || iQ == 3) {
                X();
                boolean z2 = this.n0.p;
                if (p() && !z2) {
                    z = true;
                }
                mq20Var.b(z);
                eigVar.f(p());
                return;
            }
            if (iQ != 4) {
                ea20.q();
                return;
            }
        }
        mq20Var.b(false);
        eigVar.f(false);
    }

    public final void X() {
        this.d.a();
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.t;
        if (threadCurrentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            String str = va20.a;
            Locale locale = Locale.US;
            String strK = u.k("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.e0) {
                k530.f(strK);
            } else {
                sm30.J("ExoPlayerImpl", strK, this.f0 ? null : new IllegalStateException());
                this.f0 = true;
            }
        }
    }

    public final pqk a() {
        avy avyVarL = l();
        if (avyVarL.p()) {
            return this.m0;
        }
        hqk hqkVar = avyVarL.m(h(), this.a, 0L).b;
        s18 s18VarA = this.m0.a();
        pqk pqkVar = hqkVar.d;
        if (pqkVar != null) {
            sfg sfgVar = pqkVar.B;
            byte[] bArr = pqkVar.f;
            CharSequence charSequence = pqkVar.a;
            if (charSequence != null) {
                s18VarA.c = charSequence;
            }
            CharSequence charSequence2 = pqkVar.b;
            if (charSequence2 != null) {
                s18VarA.d = charSequence2;
            }
            CharSequence charSequence3 = pqkVar.c;
            if (charSequence3 != null) {
                s18VarA.e = charSequence3;
            }
            CharSequence charSequence4 = pqkVar.d;
            if (charSequence4 != null) {
                s18VarA.f = charSequence4;
            }
            CharSequence charSequence5 = pqkVar.e;
            if (charSequence5 != null) {
                s18VarA.g = charSequence5;
            }
            if (bArr != null) {
                Integer num = pqkVar.g;
                s18VarA.h = bArr == null ? null : (byte[]) bArr.clone();
                s18VarA.i = num;
                pqk pqkVar2 = pqk.C;
            }
            Integer num2 = pqkVar.h;
            if (num2 != null) {
                s18VarA.j = num2;
            }
            Integer num3 = pqkVar.i;
            if (num3 != null) {
                s18VarA.k = num3;
            }
            Integer num4 = pqkVar.j;
            if (num4 != null) {
                s18VarA.l = num4;
            }
            Boolean bool = pqkVar.k;
            if (bool != null) {
                s18VarA.m = bool;
            }
            Integer num5 = pqkVar.l;
            if (num5 != null) {
                s18VarA.n = num5;
            }
            Integer num6 = pqkVar.m;
            if (num6 != null) {
                s18VarA.n = num6;
            }
            Integer num7 = pqkVar.n;
            if (num7 != null) {
                s18VarA.o = num7;
            }
            Integer num8 = pqkVar.o;
            if (num8 != null) {
                s18VarA.p = num8;
            }
            Integer num9 = pqkVar.p;
            if (num9 != null) {
                s18VarA.q = num9;
            }
            Integer num10 = pqkVar.q;
            if (num10 != null) {
                s18VarA.r = num10;
            }
            Integer num11 = pqkVar.r;
            if (num11 != null) {
                s18VarA.s = num11;
            }
            CharSequence charSequence6 = pqkVar.s;
            if (charSequence6 != null) {
                s18VarA.t = charSequence6;
            }
            CharSequence charSequence7 = pqkVar.t;
            if (charSequence7 != null) {
                s18VarA.u = charSequence7;
            }
            CharSequence charSequence8 = pqkVar.u;
            if (charSequence8 != null) {
                s18VarA.v = charSequence8;
            }
            CharSequence charSequence9 = pqkVar.v;
            if (charSequence9 != null) {
                s18VarA.w = charSequence9;
            }
            Integer num12 = pqkVar.w;
            if (num12 != null) {
                s18VarA.x = num12;
            }
            Integer num13 = pqkVar.x;
            if (num13 != null) {
                s18VarA.y = num13;
            }
            CharSequence charSequence10 = pqkVar.y;
            if (charSequence10 != null) {
                s18VarA.z = charSequence10;
            }
            CharSequence charSequence11 = pqkVar.z;
            if (charSequence11 != null) {
                s18VarA.A = charSequence11;
            }
            Integer num14 = pqkVar.A;
            if (num14 != null) {
                s18VarA.B = num14;
            }
            if (!sfgVar.isEmpty()) {
                s18VarA.C = sfg.u(sfgVar);
            }
        }
        return new pqk(s18VarA);
    }

    public final void b() {
        X();
        E();
        P(null);
        B(0, 0);
    }

    public final wiq c(viq viqVar) {
        int iN = n(this.n0);
        avy avyVar = this.n0.a;
        if (iN == -1) {
            iN = 0;
        }
        v2b v2bVar = this.l;
        return new wiq(v2bVar, viqVar, avyVar, iN, v2bVar.j);
    }

    public final long d() {
        X();
        if (this.n0.a.p()) {
            return this.p0;
        }
        ihq ihqVar = this.n0;
        long j = 0;
        if (ihqVar.k.d != ihqVar.b.d) {
            return va20.c0(ihqVar.a.m(h(), this.a, 0L).l);
        }
        long j2 = ihqVar.q;
        if (this.n0.k.c()) {
            ihq ihqVar2 = this.n0;
            ihqVar2.a.g(ihqVar2.k.a, this.o).d(this.n0.k.b);
        } else {
            j = j2;
        }
        ihq ihqVar3 = this.n0;
        avy avyVar = ihqVar3.a;
        Object obj = ihqVar3.k.a;
        suy suyVar = this.o;
        avyVar.g(obj, suyVar);
        return va20.c0(j + suyVar.e);
    }

    public final long e(ihq ihqVar) {
        ark arkVar = ihqVar.b;
        long j = ihqVar.c;
        avy avyVar = ihqVar.a;
        if (!arkVar.c()) {
            return va20.c0(k(ihqVar));
        }
        Object obj = ihqVar.b.a;
        suy suyVar = this.o;
        avyVar.g(obj, suyVar);
        if (j == -9223372036854775807L) {
            return va20.c0(avyVar.m(n(ihqVar), this.a, 0L).k);
        }
        return va20.c0(j) + va20.c0(suyVar.e);
    }

    public final int f() {
        X();
        if (x()) {
            return this.n0.b.b;
        }
        return -1;
    }

    public final int g() {
        X();
        if (x()) {
            return this.n0.b.c;
        }
        return -1;
    }

    public final int h() {
        X();
        int iN = n(this.n0);
        if (iN == -1) {
            return 0;
        }
        return iN;
    }

    public final int i() {
        X();
        if (!this.n0.a.p()) {
            ihq ihqVar = this.n0;
            return ihqVar.a.b(ihqVar.b.a);
        }
        int i = this.o0;
        if (i == -1) {
            return 0;
        }
        return i;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final boolean isScrubbingModeEnabled() {
        X();
        return this.M;
    }

    public final long j() {
        X();
        return va20.c0(k(this.n0));
    }

    public final long k(ihq ihqVar) {
        if (ihqVar.a.p()) {
            return va20.Q(this.p0);
        }
        long jL = ihqVar.p ? ihqVar.l() : ihqVar.s;
        if (ihqVar.b.c()) {
            return jL;
        }
        avy avyVar = ihqVar.a;
        Object obj = ihqVar.b.a;
        suy suyVar = this.o;
        avyVar.g(obj, suyVar);
        return jL + suyVar.e;
    }

    public final avy l() {
        X();
        return this.n0.a;
    }

    public final lfz m() {
        X();
        return (lfz) this.n0.i.g;
    }

    public final int n(ihq ihqVar) {
        return ihqVar.a.p() ? this.o0 : ihqVar.a.g(ihqVar.b.a, this.o).c;
    }

    public final long o() {
        X();
        if (!x()) {
            avy avyVarL = l();
            if (avyVarL.p()) {
                return -9223372036854775807L;
            }
            return va20.c0(avyVarL.m(h(), this.a, 0L).l);
        }
        ihq ihqVar = this.n0;
        ark arkVar = ihqVar.b;
        avy avyVar = ihqVar.a;
        Object obj = arkVar.a;
        suy suyVar = this.o;
        avyVar.g(obj, suyVar);
        return va20.c0(suyVar.a(arkVar.b, arkVar.c));
    }

    public final boolean p() {
        X();
        return this.n0.l;
    }

    public final int q() {
        X();
        return this.n0.e;
    }

    public final int r() {
        X();
        return this.n0.n;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setImageOutput(ImageOutput imageOutput) {
        X();
        I(4, 15, imageOutput);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public final void setScrubbingModeEnabled(boolean z) {
        yez yezVarA;
        X();
        if (z == this.M) {
            return;
        }
        this.M = z;
        r0v r0vVar = this.O;
        if (!r0vVar.a.isEmpty()) {
            ds8 ds8Var = this.i;
            ds8Var.getClass();
            yr8 yr8Var = ds8Var.e;
            if (z) {
                this.N = yr8Var.w;
                cgg cggVar = r0vVar.a;
                xez xezVarA = yr8Var.a();
                oc10 it = cggVar.iterator();
                while (it.hasNext()) {
                    xezVarA.i(((Integer) it.next()).intValue(), true);
                }
                yezVarA = xezVarA.a();
            } else {
                yr8Var.getClass();
                xr8 xr8Var = new xr8(yr8Var);
                xr8Var.j(this.N);
                yr8 yr8Var2 = new yr8(xr8Var);
                this.N = null;
                yezVarA = yr8Var2;
            }
            if (!yezVarA.equals(yr8Var)) {
                ds8Var.l(yezVarA);
            }
        }
        this.l.h.c(36, Boolean.valueOf(z)).b();
        ihq ihqVar = this.n0;
        U(ihqVar.m, ihqVar.l);
    }

    public final yez t() {
        X();
        yr8 yr8Var = this.i.e;
        if (!this.M) {
            return yr8Var;
        }
        yr8Var.getClass();
        xr8 xr8Var = new xr8(yr8Var);
        xr8Var.j(this.N);
        return new yr8(xr8Var);
    }

    public final boolean u(int i) {
        X();
        return this.Q.a.a.get(i);
    }

    public final boolean v() {
        avy avyVarL = l();
        return !avyVarL.p() && avyVarL.m(h(), this.a, 0L).a();
    }

    public final boolean w() {
        return q() == 3 && p() && r() == 0;
    }

    public final boolean x() {
        X();
        return this.n0.b.c();
    }

    public final ihq z(ihq ihqVar, avy avyVar, Pair pair) {
        List list;
        ln1.w(avyVar.p() || pair != null);
        avy avyVar2 = ihqVar.a;
        long jE = e(ihqVar);
        ihq ihqVarJ = ihqVar.j(avyVar);
        if (avyVar.p()) {
            ark arkVar = ihq.u;
            long jQ = va20.Q(this.p0);
            hbz hbzVar = hbz.d;
            zez zezVar = this.b;
            ofg ofgVar = sfg.c;
            ihq ihqVarC = ihqVarJ.d(arkVar, jQ, jQ, jQ, 0L, hbzVar, zezVar, cqs.f).c(arkVar);
            ihqVarC.q = ihqVarC.s;
            return ihqVarC;
        }
        Object obj = ihqVarJ.b.a;
        String str = va20.a;
        boolean zEquals = obj.equals(pair.first);
        ark arkVar2 = !zEquals ? new ark(pair.first) : ihqVarJ.b;
        long jLongValue = ((Long) pair.second).longValue();
        long jQ2 = va20.Q(jE);
        if (!avyVar2.p()) {
            jQ2 -= avyVar2.g(obj, this.o).e;
            if (zEquals && jQ2 - jLongValue == 1 && jQ2 == avyVar2.g(obj, this.o).d) {
                jQ2--;
            }
        }
        if (!zEquals || jLongValue < jQ2) {
            ark arkVar3 = arkVar2;
            ln1.F(!arkVar3.c());
            hbz hbzVar2 = !zEquals ? hbz.d : ihqVarJ.h;
            zez zezVar2 = !zEquals ? this.b : ihqVarJ.i;
            if (zEquals) {
                list = ihqVarJ.j;
            } else {
                ofg ofgVar2 = sfg.c;
                list = cqs.f;
            }
            ihq ihqVarC2 = ihqVarJ.d(arkVar3, jLongValue, jLongValue, jLongValue, 0L, hbzVar2, zezVar2, list).c(arkVar3);
            ihqVarC2.q = jLongValue;
            return ihqVarC2;
        }
        if (jLongValue != jQ2) {
            ark arkVar4 = arkVar2;
            ln1.F(!arkVar4.c());
            long jMax = Math.max(0L, ihqVarJ.r - (jLongValue - jQ2));
            long j = ihqVarJ.q;
            if (ihqVarJ.k.equals(ihqVarJ.b)) {
                j = jLongValue + jMax;
            }
            ihq ihqVarD = ihqVarJ.d(arkVar4, jLongValue, jLongValue, jLongValue, jMax, ihqVarJ.h, ihqVarJ.i, ihqVarJ.j);
            ihqVarD.q = j;
            return ihqVarD;
        }
        int iB = avyVar.b(ihqVarJ.k.a);
        if (iB != -1 && avyVar.f(iB, this.o, false).c == avyVar.g(arkVar2.a, this.o).c) {
            return ihqVarJ;
        }
        avyVar.g(arkVar2.a, this.o);
        boolean zC = arkVar2.c();
        suy suyVar = this.o;
        long jA = zC ? suyVar.a(arkVar2.b, arkVar2.c) : suyVar.d;
        ark arkVar5 = arkVar2;
        ihq ihqVarC3 = ihqVarJ.d(arkVar5, ihqVarJ.s, ihqVarJ.s, ihqVarJ.d, jA - ihqVarJ.s, ihqVarJ.h, ihqVarJ.i, ihqVarJ.j).c(arkVar5);
        ihqVarC3.q = jA;
        return ihqVarC3;
    }
}
