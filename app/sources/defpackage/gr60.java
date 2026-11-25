package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import com.google.android.gms.internal.ads.zzaz;
import com.google.android.gms.internal.ads.zzfs;
import com.google.android.gms.internal.ads.zzhs;
import com.google.android.gms.internal.ads.zzqr;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gr60 implements Handler.Callback, x270 {
    public static final long W = vi50.w(10000);
    public boolean A;
    public boolean C;
    public boolean D;
    public boolean F;
    public boolean I;
    public int J;
    public zq60 K;
    public long L;
    public long M;
    public int N;
    public boolean O;
    public zzhs P;
    public ao60 R;
    public boolean T;
    public final sk40 U;
    public final pm60 V;
    public final y1t[] b;
    public final gm60[] c;
    public final boolean[] d;
    public final z570 e;
    public final zez f;
    public final mr60 g;
    public final o670 h;
    public final ch50 i;
    public final jhq j;
    public final Looper k;
    public final nh40 l;
    public final tg40 m;
    public final long n;
    public final jx2 o;
    public final ArrayList p;
    public final we50 q;
    public final xqk r;
    public final ork s;
    public final ix60 t;
    public final ow60 u;
    public final ch50 v;
    public final boolean w;
    public zt60 x;
    public at60 y;
    public s2b z;
    public long S = -9223372036854775807L;
    public int G = 0;
    public boolean H = false;
    public boolean B = false;
    public long Q = -9223372036854775807L;
    public long E = -9223372036854775807L;

    public gr60(gm60[] gm60VarArr, gm60[] gm60VarArr2, z570 z570Var, zez zezVar, mr60 mr60Var, o670 o670Var, ow60 ow60Var, zt60 zt60Var, pm60 pm60Var, Looper looper, we50 we50Var, sk40 sk40Var, ix60 ix60Var, ao60 ao60Var) {
        Looper looper2;
        this.U = sk40Var;
        this.e = z570Var;
        this.f = zezVar;
        this.g = mr60Var;
        this.h = o670Var;
        boolean z = false;
        this.x = zt60Var;
        this.V = pm60Var;
        this.q = we50Var;
        this.t = ix60Var;
        this.R = ao60Var;
        this.u = ow60Var;
        this.n = mr60Var.g();
        cg40 cg40Var = ci40.a;
        at60 at60VarG = at60.g(zezVar);
        this.y = at60VarG;
        this.z = new s2b(at60VarG);
        int length = gm60VarArr.length;
        this.c = new gm60[2];
        this.d = new boolean[2];
        z570Var.getClass();
        this.b = new y1t[2];
        boolean z2 = false;
        for (int i = 0; i < 2; i++) {
            gm60 gm60Var = gm60VarArr[i];
            gm60Var.f = i;
            gm60Var.g = ix60Var;
            gm60Var.h = we50Var;
            gm60[] gm60VarArr3 = this.c;
            gm60Var.getClass();
            gm60VarArr3[i] = gm60Var;
            gm60 gm60Var2 = this.c[i];
            synchronized (gm60Var2.b) {
                gm60Var2.r = z570Var;
            }
            gm60 gm60Var3 = gm60VarArr2[i];
            if (gm60Var3 != null) {
                gm60Var3.f = i + 2;
                gm60Var3.g = ix60Var;
                gm60Var3.h = we50Var;
                z2 = true;
            }
            this.b[i] = new y1t(i, gm60VarArr[i], gm60Var3);
        }
        this.w = z2;
        jx2 jx2Var = new jx2();
        jx2Var.b = this;
        a2x a2xVar = new a2x();
        a2xVar.e = ra40.d;
        jx2Var.e = a2xVar;
        jx2Var.c = true;
        this.o = jx2Var;
        this.p = new ArrayList();
        this.l = new nh40();
        this.m = new tg40();
        z570Var.a = this;
        z570Var.b = o670Var;
        this.O = true;
        ch50 ch50VarA = we50Var.a(looper, null);
        this.v = ch50VarA;
        this.r = new xqk(ow60Var, ch50VarA, new ym60((Object) this, (byte) 3), ao60Var);
        this.s = new ork(this, ow60Var, ch50VarA, ix60Var);
        jhq jhqVar = new jhq((byte) 1);
        this.j = jhqVar;
        synchronized (jhqVar.a) {
            try {
                looper2 = jhqVar.b;
                if (looper2 == null) {
                    if (jhqVar.d == 0 && jhqVar.c == null) {
                        z = true;
                    }
                    i150.f(z);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    jhqVar.c = handlerThread;
                    handlerThread.start();
                    looper2 = jhqVar.c.getLooper();
                    jhqVar.b = looper2;
                }
                jhqVar.d++;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.k = looper2;
        this.i = we50Var.a(looper2, this);
    }

    public static final boolean O(ls60 ls60Var) {
        if (ls60Var != null) {
            try {
                y270 y270Var = ls60Var.a;
                if (ls60Var.e) {
                    o470[] o470VarArr = ls60Var.c;
                    for (int i = 0; i < 2; i++) {
                        o470 o470Var = o470VarArr[i];
                        if (o470Var != null) {
                            o470Var.k();
                        }
                    }
                } else {
                    y270Var.a();
                }
                if ((!ls60Var.e ? 0L : y270Var.i()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public static int P(nh40 nh40Var, tg40 tg40Var, int i, boolean z, Object obj, ci40 ci40Var, ci40 ci40Var2) {
        ci40 ci40Var3 = ci40Var;
        Object obj2 = ci40Var3.e(ci40Var3.n(obj, tg40Var).c, nh40Var, 0L).a;
        for (int i2 = 0; i2 < ci40Var2.c(); i2++) {
            if (ci40Var2.e(i2, nh40Var, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int iA = ci40Var3.a(obj);
        int iB = ci40Var3.b();
        int iA2 = -1;
        int i3 = 0;
        while (i3 < iB && iA2 == -1) {
            ci40 ci40Var4 = ci40Var3;
            int i4 = ci40Var4.i(iA, tg40Var, nh40Var, i, z);
            if (i4 == -1) {
                iA2 = -1;
                break;
            }
            iA2 = ci40Var2.a(ci40Var4.f(i4));
            i3++;
            ci40Var3 = ci40Var4;
            iA = i4;
        }
        if (iA2 == -1) {
            return -1;
        }
        return ci40Var2.d(iA2, tg40Var, false).c;
    }

    public static Pair a(ci40 ci40Var, zq60 zq60Var, int i, boolean z, nh40 nh40Var, tg40 tg40Var) {
        ci40 ci40Var2 = zq60Var.a;
        if (ci40Var.o()) {
            return null;
        }
        ci40 ci40Var3 = true == ci40Var2.o() ? ci40Var : ci40Var2;
        try {
            Pair pairL = ci40Var3.l(nh40Var, tg40Var, zq60Var.b, zq60Var.c);
            if (!ci40Var.equals(ci40Var3)) {
                int iA = ci40Var.a(pairL.first);
                Object obj = pairL.first;
                if (iA == -1) {
                    int iP = P(nh40Var, tg40Var, i, z, obj, ci40Var3, ci40Var);
                    if (iP != -1) {
                        return ci40Var.l(nh40Var, tg40Var, iP, -9223372036854775807L);
                    }
                    return null;
                }
                if (ci40Var3.n(obj, tg40Var).e && ci40Var3.e(tg40Var.c, nh40Var, 0L).k == ci40Var3.a(pairL.first)) {
                    return ci40Var.l(nh40Var, tg40Var, ci40Var.n(pairL.first, tg40Var).c, zq60Var.c);
                }
            }
            return pairL;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public final void A(int i) {
        at60 at60Var = this.y;
        if (at60Var.e != i) {
            if (i != 2) {
                this.Q = -9223372036854775807L;
            }
            this.y = at60Var.e(i);
        }
    }

    public final void B() {
        ls60 ls60Var = (ls60) this.r.l;
        if (ls60Var == null) {
            return;
        }
        zez zezVar = ls60Var.o;
        for (int i = 0; i < 2; i++) {
            if (zezVar.J(i)) {
                this.b[i].E();
            }
        }
    }

    public final void C(boolean z, boolean z2) {
        t(z || !this.I, false, true, false);
        this.z.b(z2 ? 1 : 0);
        this.g.i(this.t);
        A(1);
    }

    public final void D() {
        jx2 jx2Var = this.o;
        jx2Var.d = false;
        a2x a2xVar = (a2x) jx2Var.e;
        if (a2xVar.b) {
            a2xVar.g(a2xVar.b());
            a2xVar.b = false;
        }
        for (int i = 0; i < 2; i++) {
            y1t y1tVar = this.b[i];
            gm60 gm60Var = (gm60) y1tVar.e;
            if (y1t.y(gm60Var)) {
                y1t.z(gm60Var);
            }
            gm60 gm60Var2 = (gm60) y1tVar.f;
            if (gm60Var2 != null && gm60Var2.i != 0) {
                y1t.z(gm60Var2);
            }
        }
    }

    public final void E() {
        ls60 ls60Var = (ls60) this.r.o;
        boolean z = this.F || (ls60Var != null && ls60Var.a.s());
        at60 at60Var = this.y;
        if (z != at60Var.g) {
            this.y = new at60(at60Var.a, at60Var.b, at60Var.c, at60Var.d, at60Var.e, at60Var.f, z, at60Var.h, at60Var.i, at60Var.j, at60Var.k, at60Var.l, at60Var.m, at60Var.n, at60Var.o, at60Var.p, at60Var.q, at60Var.r, at60Var.s);
        }
    }

    public final void F(e570 e570Var, zez zezVar) {
        ls60 ls60Var = (ls60) this.r.o;
        ls60Var.getClass();
        long jS = S(ls60Var.b());
        long j = N(this.y.a, ls60Var.g.a) ? this.V.h : -9223372036854775807L;
        ci40 ci40Var = this.y.a;
        float f = this.o.i().a;
        boolean z = this.y.l;
        this.g.f(new kr60(this.t, jS, f, this.D, j), (b670[]) zezVar.f);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00db  */
    public final void G() {
        ra40 ra40VarI;
        boolean z;
        long j;
        long j2;
        float f;
        long jMax;
        ls60 ls60Var = (ls60) this.r.l;
        if (ls60Var == null) {
            return;
        }
        long jK = ls60Var.e ? ls60Var.a.k() : -9223372036854775807L;
        if (jK != -9223372036854775807L) {
            if (!ls60Var.g()) {
                this.r.I(ls60Var);
                i(false);
                m();
            }
            v(jK);
            if (jK != this.y.r) {
                at60 at60Var = this.y;
                this.y = b(at60Var.b, jK, at60Var.c, jK, true, 5);
            }
        } else {
            jx2 jx2Var = this.o;
            boolean z2 = ls60Var != ((ls60) this.r.m);
            a2x a2xVar = (a2x) jx2Var.e;
            gm60 gm60Var = (gm60) jx2Var.f;
            if (gm60Var == null || gm60Var.p() || ((z2 && ((gm60) jx2Var.f).i != 2) || (!((gm60) jx2Var.f).q() && (z2 || ((gm60) jx2Var.f).m())))) {
                jx2Var.c = true;
                if (jx2Var.d && !a2xVar.b) {
                    a2xVar.d = SystemClock.elapsedRealtime();
                    a2xVar.b = true;
                }
            } else {
                js60 js60Var = (js60) jx2Var.g;
                js60Var.getClass();
                long jB = js60Var.b();
                if (!jx2Var.c) {
                    a2xVar.g(jB);
                    ra40VarI = js60Var.i();
                    if (!ra40VarI.equals((ra40) a2xVar.e)) {
                        a2xVar.k(ra40VarI);
                        ((gr60) jx2Var.b).i.a(16, ra40VarI).a();
                    }
                } else if (jB >= a2xVar.b()) {
                    jx2Var.c = false;
                    if (jx2Var.d && !a2xVar.b) {
                        a2xVar.d = SystemClock.elapsedRealtime();
                        a2xVar.b = true;
                    }
                    a2xVar.g(jB);
                    ra40VarI = js60Var.i();
                    if (!ra40VarI.equals((ra40) a2xVar.e)) {
                        a2xVar.k(ra40VarI);
                        ((gr60) jx2Var.b).i.a(16, ra40VarI).a();
                    }
                } else if (a2xVar.b) {
                    a2xVar.g(a2xVar.b());
                    a2xVar.b = false;
                }
            }
            long jB2 = jx2Var.b();
            this.L = jB2;
            long j3 = jB2 - ls60Var.p;
            long j4 = this.y.r;
            if (!this.p.isEmpty() && !this.y.b.b()) {
                if (this.O) {
                    this.O = false;
                }
                at60 at60Var2 = this.y;
                at60Var2.a.a(at60Var2.b.a);
                int iMin = Math.min(this.N, this.p.size());
                if (iMin > 0 && this.p.get(iMin - 1) != null) {
                    rbc.f();
                    return;
                } else {
                    if (iMin < this.p.size() && this.p.get(iMin) != null) {
                        rbc.f();
                        return;
                    }
                    this.N = iMin;
                }
            }
            if (this.o.j()) {
                boolean z3 = !this.z.c;
                at60 at60Var3 = this.y;
                this.y = b(at60Var3.b, j3, at60Var3.c, j3, z3, 6);
            } else {
                at60 at60Var4 = this.y;
                at60Var4.r = j3;
                at60Var4.s = SystemClock.elapsedRealtime();
            }
        }
        this.y.p = ((ls60) this.r.o).b();
        at60 at60Var5 = this.y;
        at60Var5.q = S(at60Var5.p);
        at60 at60Var6 = this.y;
        if (at60Var6.l && at60Var6.e == 3 && N(at60Var6.a, at60Var6.b)) {
            at60 at60Var7 = this.y;
            float fMax = 1.0f;
            if (at60Var7.o.a == 1.0f) {
                pm60 pm60Var = this.V;
                long jQ = Q(at60Var7.a, at60Var7.b.a, at60Var7.r);
                long j5 = this.y.q;
                if (pm60Var.c != -9223372036854775807L) {
                    long j6 = jQ - j5;
                    long j7 = pm60Var.k;
                    if (j7 == -9223372036854775807L) {
                        pm60Var.k = j6;
                        pm60Var.l = 0L;
                    } else {
                        long jMax2 = Math.max(j6, (long) ((j6 * 9.999871E-4f) + (j7 * 0.999f)));
                        pm60Var.k = jMax2;
                        pm60Var.l = (long) ((Math.abs(j6 - jMax2) * 9.999871E-4f) + (pm60Var.l * 0.999f));
                    }
                    if (pm60Var.j != -9223372036854775807L) {
                        j = 1000;
                        if (SystemClock.elapsedRealtime() - pm60Var.j < 1000) {
                            fMax = pm60Var.i;
                        }
                        if (this.o.i().a != fMax) {
                            ra40 ra40Var = new ra40(fMax, this.y.o.b);
                            this.i.a.removeMessages(16);
                            this.o.k(ra40Var);
                            boolean z4 = z;
                            l(this.y.o, this.o.i().a, z4, z4);
                        }
                    }
                    j = 1000;
                    pm60Var.j = SystemClock.elapsedRealtime();
                    long j8 = (pm60Var.l * 3) + pm60Var.k;
                    if (pm60Var.h > j8) {
                        long jT = vi50.t(j);
                        f = 1.0E-7f;
                        z = false;
                        float f2 = jT;
                        j2 = jQ;
                        long[] jArr = {j8, pm60Var.e, pm60Var.h - (((long) ((pm60Var.i - 1.0f) * f2)) + ((long) (0.029999971f * f2)))};
                        jMax = jArr[0];
                        for (int i = 1; i < 3; i++) {
                            long j9 = jArr[i];
                            if (j9 > jMax) {
                                jMax = j9;
                            }
                        }
                        pm60Var.h = jMax;
                    } else {
                        j2 = jQ;
                        z = false;
                        f = 1.0E-7f;
                        long jMax3 = j2 - ((long) (Math.max(0.0f, pm60Var.i - 1.0f) / 1.0E-7f));
                        long j10 = pm60Var.h;
                        int i2 = vi50.a;
                        jMax = Math.max(j10, Math.min(jMax3, j8));
                        pm60Var.h = jMax;
                        long j11 = pm60Var.g;
                        if (j11 != -9223372036854775807L && jMax > j11) {
                            pm60Var.h = j11;
                            jMax = j11;
                        }
                    }
                    long j12 = j2 - jMax;
                    if (Math.abs(j12) < pm60Var.a) {
                        pm60Var.i = 1.0f;
                        fMax = 1.0f;
                    } else {
                        fMax = Math.max(0.97f, Math.min((j12 * f) + 1.0f, 1.03f));
                        pm60Var.i = fMax;
                    }
                    if (this.o.i().a != fMax) {
                        ra40 ra40Var2 = new ra40(fMax, this.y.o.b);
                        this.i.a.removeMessages(16);
                        this.o.k(ra40Var2);
                        boolean z5 = z;
                        l(this.y.o, this.o.i().a, z5, z5);
                    }
                }
                z = false;
                if (this.o.i().a != fMax) {
                    ra40 ra40Var3 = new ra40(fMax, this.y.o.b);
                    this.i.a.removeMessages(16);
                    this.o.k(ra40Var3);
                    boolean z6 = z;
                    l(this.y.o, this.o.i().a, z6, z6);
                }
            }
        }
    }

    public final void H(ci40 ci40Var, z270 z270Var, ci40 ci40Var2, z270 z270Var2, long j, boolean z) {
        boolean zN = N(ci40Var, z270Var);
        Object obj = z270Var.a;
        if (!zN) {
            ra40 ra40Var = z270Var.b() ? ra40.d : this.y.o;
            jx2 jx2Var = this.o;
            if (jx2Var.i().equals(ra40Var)) {
                return;
            }
            this.i.a.removeMessages(16);
            jx2Var.k(ra40Var);
            l(this.y.o, ra40Var.a, false, false);
            return;
        }
        tg40 tg40Var = this.m;
        int i = ci40Var.n(obj, tg40Var).c;
        nh40 nh40Var = this.l;
        ci40Var.e(i, nh40Var, 0L);
        ex30 ex30Var = nh40Var.h;
        int i2 = vi50.a;
        ex30Var.getClass();
        long jT = vi50.t(-9223372036854775807L);
        pm60 pm60Var = this.V;
        pm60Var.c = jT;
        pm60Var.f = jT;
        pm60Var.g = jT;
        pm60Var.a();
        if (j != -9223372036854775807L) {
            pm60Var.d = Q(ci40Var, obj, j);
            pm60Var.a();
            return;
        }
        if (!Objects.equals(!ci40Var2.o() ? ci40Var2.e(ci40Var2.n(z270Var2.a, tg40Var).c, nh40Var, 0L).a : null, nh40Var.a) || z) {
            pm60Var.d = -9223372036854775807L;
            pm60Var.a();
        }
    }

    public final void I(boolean z, boolean z2) {
        this.D = z;
        long jElapsedRealtime = -9223372036854775807L;
        if (z && !z2) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.E = jElapsedRealtime;
    }

    public final synchronized void J(c060 c060Var, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        boolean z = false;
        while (!((Boolean) c060Var.mo550b()).booleanValue() && j > 0) {
            try {
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            j = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public final boolean K() {
        if (!this.w) {
            return false;
        }
        for (int i = 0; i < 2; i++) {
            if (this.b[i].q()) {
                return true;
            }
        }
        return false;
    }

    public final boolean L() {
        ls60 ls60Var = (ls60) this.r.l;
        long j = ls60Var.g.e;
        if (ls60Var.e) {
            return j == -9223372036854775807L || this.y.r < j || !M();
        }
        return false;
    }

    public final boolean M() {
        at60 at60Var = this.y;
        return at60Var.l && at60Var.n == 0;
    }

    public final boolean N(ci40 ci40Var, z270 z270Var) {
        if (z270Var.b() || ci40Var.o()) {
            return false;
        }
        int i = ci40Var.n(z270Var.a, this.m).c;
        nh40 nh40Var = this.l;
        ci40Var.e(i, nh40Var, 0L);
        return nh40Var.b() && nh40Var.g && nh40Var.d != -9223372036854775807L;
    }

    public final long Q(ci40 ci40Var, Object obj, long j) {
        int i = ci40Var.n(obj, this.m).c;
        nh40 nh40Var = this.l;
        ci40Var.e(i, nh40Var, 0L);
        if (nh40Var.d == -9223372036854775807L || !nh40Var.b() || !nh40Var.g) {
            return -9223372036854775807L;
        }
        long j2 = nh40Var.e;
        int i2 = vi50.a;
        return vi50.t((j2 == -9223372036854775807L ? System.currentTimeMillis() : j2 + SystemClock.elapsedRealtime()) - nh40Var.d) - j;
    }

    public final long R(ls60 ls60Var) {
        if (ls60Var == null) {
            return 0L;
        }
        long jMax = ls60Var.p;
        if (ls60Var.e) {
            for (int i = 0; i < 2; i++) {
                y1t[] y1tVarArr = this.b;
                if (y1tVarArr[i].u(ls60Var) != null) {
                    gm60 gm60VarU = y1tVarArr[i].u(ls60Var);
                    Objects.requireNonNull(gm60VarU);
                    long j = gm60VarU.n;
                    if (j == Long.MIN_VALUE) {
                        return Long.MIN_VALUE;
                    }
                    jMax = Math.max(j, jMax);
                }
            }
        }
        return jMax;
    }

    public final long S(long j) {
        ls60 ls60Var = (ls60) this.r.o;
        if (ls60Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.L - ls60Var.p));
    }

    public final long T(z270 z270Var, long j, boolean z, boolean z2) {
        D();
        I(false, true);
        if (z2 || this.y.e == 3) {
            A(2);
        }
        xqk xqkVar = this.r;
        ls60 ls60Var = (ls60) xqkVar.l;
        ls60 ls60Var2 = ls60Var;
        while (ls60Var2 != null && !z270Var.equals(ls60Var2.g.a)) {
            ls60Var2 = ls60Var2.m;
        }
        if (z || ls60Var != ls60Var2 || (ls60Var2 != null && ls60Var2.p + j < 0)) {
            d();
            if (ls60Var2 != null) {
                while (((ls60) xqkVar.l) != ls60Var2) {
                    xqkVar.M();
                }
                xqkVar.I(ls60Var2);
                ls60Var2.p = 1000000000000L;
                g(new boolean[2], ((ls60) xqkVar.m).c());
                ls60Var2.h = true;
            }
        }
        if (ls60Var2 != null) {
            y270 y270Var = ls60Var2.a;
            xqkVar.I(ls60Var2);
            if (!ls60Var2.e) {
                ls60Var2.g = ls60Var2.g.b(j);
            } else if (ls60Var2.f) {
                j = y270Var.c(j);
                y270Var.e(j - this.n);
            }
            v(j);
            m();
        } else {
            xqkVar.Q();
            v(j);
        }
        i(false);
        this.i.c(2);
        return j;
    }

    public final Pair U(ci40 ci40Var) {
        int i;
        long j = 0;
        if (ci40Var.o()) {
            return Pair.create(at60.t, 0L);
        }
        Pair pairL = ci40Var.l(this.l, this.m, ci40Var.g(this.H), -9223372036854775807L);
        z270 z270VarP = this.r.P(ci40Var, pairL.first);
        long jLongValue = ((Long) pairL.second).longValue();
        if (z270VarP.b()) {
            Object obj = z270VarP.a;
            tg40 tg40Var = this.m;
            ci40Var.n(obj, tg40Var);
            tg40Var.getClass();
            eq30 eq30VarA = k740.b.a(-1);
            int i2 = 0;
            while (true) {
                int[] iArr = eq30VarA.d;
                if (i2 >= iArr.length || (i = iArr[i2]) == 0 || i == 1) {
                    break;
                }
                i2++;
            }
            if (-1 == i2) {
                k740 k740Var = k740.b;
            }
        } else {
            j = jLongValue;
        }
        return Pair.create(z270VarP, Long.valueOf(j));
    }

    public final at60 b(z270 z270Var, long j, long j2, long j3, boolean z, int i) {
        g260 g260VarF;
        this.O = (!this.O && j == this.y.r && z270Var.equals(this.y.b)) ? false : true;
        u();
        at60 at60Var = this.y;
        e570 e570Var = at60Var.h;
        zez zezVar = at60Var.i;
        List list = at60Var.j;
        if (this.s.b) {
            ls60 ls60Var = (ls60) this.r.l;
            e570Var = ls60Var == null ? e570.d : ls60Var.n;
            zezVar = ls60Var == null ? this.f : ls60Var.o;
            b670[] b670VarArr = (b670[]) zezVar.f;
            l160 l160Var = new l160(4);
            boolean z2 = false;
            for (b670 b670Var : b670VarArr) {
                if (b670Var != null) {
                    f440 f440Var = b670Var.v(0).k;
                    if (f440Var == null) {
                        l160Var.a(new f440(new s340[0]));
                    } else {
                        l160Var.a(f440Var);
                        z2 = true;
                    }
                }
            }
            if (z2) {
                g260VarF = l160Var.f();
            } else {
                m160 m160Var = o160.c;
                g260VarF = g260.f;
            }
            list = g260VarF;
            if (ls60Var != null) {
                ns60 ns60Var = ls60Var.g;
                if (ns60Var.c != j2) {
                    ls60Var.g = ns60Var.a(j2);
                }
            }
            ls60 ls60Var2 = (ls60) this.r.l;
            if (ls60Var2 != null) {
                zez zezVar2 = ls60Var2.o;
                for (int i2 = 0; i2 < 2; i2++) {
                    if (zezVar2.J(i2)) {
                        if (((gm60) this.b[i2].e).c != 1) {
                            break;
                        }
                        ((xt60[]) zezVar2.e)[i2].getClass();
                    }
                }
            }
        } else if (!z270Var.equals(at60Var.b)) {
            zezVar = this.f;
            e570Var = e570.d;
            m160 m160Var2 = o160.c;
            list = g260.f;
        }
        zez zezVar3 = zezVar;
        List list2 = list;
        e570 e570Var2 = e570Var;
        if (z) {
            s2b s2bVar = this.z;
            if (!s2bVar.c || s2bVar.d == 5) {
                s2bVar.a = true;
                s2bVar.c = true;
                s2bVar.d = i;
            } else {
                i150.d(i == 5);
            }
        }
        at60 at60Var2 = this.y;
        return at60Var2.b(z270Var, j, j2, j3, S(at60Var2.p), e570Var2, zezVar3, list2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0030  */
    /* JADX WARN: Code duplicated, block: B:21:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    public final void c() {
        boolean z;
        gm60 gm60Var;
        if (!this.w || !K()) {
            return;
        }
        int i = 0;
        while (true) {
            int i2 = 2;
            if (i >= 2) {
                this.S = -9223372036854775807L;
                return;
            }
            y1t y1tVar = this.b[i];
            int iA = y1tVar.A();
            if (y1tVar.q()) {
                int i3 = y1tVar.d;
                if (i3 != 4) {
                    if (i3 != 2) {
                        i2 = i3;
                        z = false;
                    }
                    if (z) {
                        gm60Var = (gm60) y1tVar.e;
                    } else {
                        gm60Var = (gm60) y1tVar.f;
                        gm60Var.getClass();
                    }
                    y1tVar.v(gm60Var, this.o);
                    y1tVar.w(z);
                    y1tVar.d = i2 != 4 ? 0 : 1;
                } else {
                    i2 = i3;
                }
                z = true;
                if (z) {
                    gm60Var = (gm60) y1tVar.e;
                } else {
                    gm60Var = (gm60) y1tVar.f;
                    gm60Var.getClass();
                }
                y1tVar.v(gm60Var, this.o);
                y1tVar.w(z);
                y1tVar.d = i2 != 4 ? 0 : 1;
            }
            this.J -= iA - y1tVar.A();
            i++;
        }
    }

    public final void d() {
        for (int i = 0; i < 2; i++) {
            y1t[] y1tVarArr = this.b;
            int iA = y1tVarArr[i].A();
            y1t y1tVar = y1tVarArr[i];
            gm60 gm60Var = (gm60) y1tVar.e;
            gm60 gm60Var2 = (gm60) y1tVar.f;
            jx2 jx2Var = this.o;
            y1tVar.v(gm60Var, jx2Var);
            if (gm60Var2 != null) {
                boolean z = (gm60Var2.i == 0 || y1tVar.d == 3) ? false : true;
                y1tVar.v(gm60Var2, jx2Var);
                y1tVar.w(false);
                if (z) {
                    gm60 gm60Var3 = (gm60) y1tVar.e;
                    gm60Var2.getClass();
                    gm60Var2.a(17, gm60Var3);
                }
            }
            y1tVar.d = 0;
            r(i, false);
            this.J -= iA;
        }
        this.S = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x024f A[EDGE_INSN: B:121:0x024f->B:227:0x0413 BREAK  A[LOOP:10: B:130:0x0262->B:136:0x027c]] */
    /* JADX WARN: Code duplicated, block: B:141:0x0291  */
    /* JADX WARN: Code duplicated, block: B:147:0x02af  */
    /* JADX WARN: Code duplicated, block: B:193:0x038b  */
    /* JADX WARN: Code duplicated, block: B:196:0x0392  */
    /* JADX WARN: Code duplicated, block: B:198:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:203:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:205:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:277:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:358:0x0638  */
    /* JADX WARN: Code duplicated, block: B:393:0x06a6 A[PHI: r6
  0x06a6: PHI (r6v8 long) = (r6v9 long), (r6v9 long), (r6v9 long), (r6v9 long), (r6v9 long), (r6v10 long) binds: [B:431:0x076b, B:437:0x0778, B:435:0x0775, B:425:0x0747, B:429:0x0761, B:392:0x069f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:426:0x0749  */
    /* JADX WARN: Code duplicated, block: B:428:0x0759  */
    /* JADX WARN: Code duplicated, block: B:430:0x0766  */
    /* JADX WARN: Code duplicated, block: B:432:0x076d  */
    /* JADX WARN: Code duplicated, block: B:458:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:461:0x07cd  */
    /* JADX WARN: Code duplicated, block: B:463:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:481:0x081d  */
    /* JADX WARN: Code duplicated, block: B:487:0x082e  */
    /* JADX WARN: Code duplicated, block: B:531:0x07db A[EDGE_INSN: B:531:0x07db->B:465:0x07db BREAK  A[LOOP:7: B:459:0x07c9->B:464:0x07d8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:533:0x07d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:546:0x03da A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v101 */
    /* JADX WARN: Type inference failed for: r1v102 */
    /* JADX WARN: Type inference failed for: r1v128 */
    /* JADX WARN: Type inference failed for: r3v100, types: [ct60, gm60, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v78, types: [ct60, gm60, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38, types: [int] */
    /* JADX WARN: Type inference failed for: r6v39 */
    public final void e() {
        boolean z;
        boolean z2;
        boolean z3;
        long j;
        int i;
        boolean z4;
        int i2;
        int i3;
        y1t[] y1tVarArr;
        at60 at60Var;
        boolean zB;
        a2x a2xVar;
        long j2;
        ls60 ls60Var;
        ls60 ls60Var2;
        zez zezVar;
        xqk xqkVar;
        ls60 ls60Var3;
        ls60 ls60Var4;
        ls60 ls60Var5;
        zez zezVar2;
        y1t[] y1tVarArr2;
        int i4;
        gm60 gm60Var;
        boolean zJ;
        gm60 gm60Var2;
        int i5;
        int i6;
        ls60 ls60Var6;
        ls60 ls60Var7;
        boolean z5;
        ls60 ls60Var8;
        int i7;
        ls60 ls60Var9;
        int i8;
        ch50 ch50Var = this.i;
        long jUptimeMillis = SystemClock.uptimeMillis();
        ch50Var.a.removeMessages(2);
        long j3 = -9223372036854775807L;
        if (this.y.a.o() || !this.s.b) {
            z = true;
        } else {
            xqk xqkVar2 = this.r;
            long j4 = this.L;
            ls60 ls60Var10 = (ls60) xqkVar2.o;
            if (ls60Var10 != null) {
                i150.f(ls60Var10.m == null);
                if (ls60Var10.e) {
                    ls60Var10.a.l(j4 - ls60Var10.p);
                }
            }
            xqk xqkVar3 = this.r;
            ls60 ls60Var11 = (ls60) xqkVar3.o;
            if (ls60Var11 == null || (!ls60Var11.g.h && ls60Var11.g() && ((ls60) xqkVar3.o).g.e != -9223372036854775807L && xqkVar3.d < 100)) {
                xqk xqkVar4 = this.r;
                long j5 = this.L;
                at60 at60Var2 = this.y;
                ls60 ls60Var12 = (ls60) xqkVar4.o;
                ns60 ns60VarB = ls60Var12 == null ? xqkVar4.B(at60Var2.a, at60Var2.b, at60Var2.c, at60Var2.r) : xqkVar4.A(at60Var2.a, ls60Var12, j5);
                if (ns60VarB != null) {
                    xqk xqkVar5 = this.r;
                    ls60 ls60Var13 = (ls60) xqkVar5.o;
                    long j6 = ls60Var13 == null ? 1000000000000L : (ls60Var13.p + ls60Var13.g.e) - ns60VarB.b;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= xqkVar5.g.size()) {
                            j2 = j3;
                            ls60Var = null;
                            break;
                        }
                        ns60 ns60Var = ((ls60) xqkVar5.g.get(i9)).g;
                        long j7 = ns60Var.e;
                        j2 = j3;
                        long j8 = ns60VarB.e;
                        if ((j7 == j2 || j7 == j8) && ns60Var.b == ns60VarB.b && ns60Var.a.equals(ns60VarB.a)) {
                            ls60Var = (ls60) xqkVar5.g.remove(i9);
                            break;
                        } else {
                            i9++;
                            j3 = j2;
                        }
                    }
                    if (ls60Var == null) {
                        gr60 gr60Var = (gr60) ((ym60) xqkVar5.q).c;
                        m670 m670VarA = gr60Var.g.a();
                        gr60Var.R.getClass();
                        ls60Var = new ls60(gr60Var.c, j6, gr60Var.e, m670VarA, gr60Var.s, ns60VarB, gr60Var.f);
                    } else {
                        ls60Var.g = ns60VarB;
                        ls60Var.p = j6;
                    }
                    ls60 ls60Var14 = (ls60) xqkVar5.o;
                    if (ls60Var14 == null) {
                        xqkVar5.l = ls60Var;
                        xqkVar5.m = ls60Var;
                        xqkVar5.n = ls60Var;
                    } else if (ls60Var != ls60Var14.m) {
                        ls60Var14.i();
                        ls60Var14.m = ls60Var;
                    }
                    xqkVar5.e = null;
                    xqkVar5.o = ls60Var;
                    xqkVar5.d++;
                    xqkVar5.F();
                    if (!ls60Var.d) {
                        long j9 = ns60VarB.b;
                        ls60Var.d = true;
                        ls60Var.a.d(this, j9);
                    } else if (ls60Var.e) {
                        this.i.a(8, ls60Var.a).a();
                    }
                    if (((ls60) this.r.l) == ls60Var) {
                        v(ns60VarB.b);
                    }
                    i(false);
                } else {
                    j2 = -9223372036854775807L;
                }
            } else {
                j2 = -9223372036854775807L;
            }
            if (this.F) {
                this.F = O((ls60) this.r.o);
                E();
            } else {
                m();
            }
            if (!this.C && this.w && !this.T && !K()) {
                xqk xqkVar6 = this.r;
                ls60 ls60Var15 = (ls60) xqkVar6.n;
                if (ls60Var15 != null && ls60Var15 == ((ls60) xqkVar6.m) && (ls60Var9 = ls60Var15.m) != null && ls60Var9.e) {
                    xqkVar6.n = ls60Var9;
                    xqkVar6.F();
                    i150.c((ls60) xqkVar6.n);
                    ls60 ls60Var16 = (ls60) this.r.n;
                    if (ls60Var16 != null) {
                        zez zezVar3 = ls60Var16.o;
                        for (int i10 = 0; i10 < 2; i10++) {
                            if (zezVar3.J(i10)) {
                                y1t y1tVar = this.b[i10];
                                if (((gm60) y1tVar.f) != null && !y1tVar.q()) {
                                    y1t y1tVar2 = this.b[i10];
                                    i150.f(!y1tVar2.q());
                                    if (y1t.y((gm60) y1tVar2.e)) {
                                        i8 = 3;
                                    } else {
                                        gm60 gm60Var3 = (gm60) y1tVar2.f;
                                        i8 = (gm60Var3 == null || gm60Var3.i == 0) ? 2 : 4;
                                    }
                                    y1tVar2.d = i8;
                                    f(ls60Var16, i10, false, ls60Var16.c());
                                }
                            }
                        }
                        if (K()) {
                            this.S = ls60Var16.a.k();
                            if (!ls60Var16.g()) {
                                this.r.I(ls60Var16);
                                i(false);
                                m();
                            }
                        }
                    }
                }
            }
            ls60 ls60Var17 = (ls60) this.r.m;
            if (ls60Var17 == null) {
                z = true;
                break;
            }
            if (ls60Var17.m != null && !this.C) {
                if (!ls60Var17.e) {
                    z = true;
                    break;
                }
                int i11 = 0;
                while (true) {
                    y1t[] y1tVarArr3 = this.b;
                    if (i11 >= 2) {
                        if (!K()) {
                            ls60Var2 = ls60Var17.m;
                            if (!ls60Var2.e) {
                            }
                            zezVar = ls60Var17.o;
                            xqkVar = this.r;
                            ls60Var3 = (ls60) xqkVar.n;
                            ls60Var4 = (ls60) xqkVar.m;
                            if (ls60Var3 == ls60Var4) {
                                i150.c(ls60Var4);
                                xqkVar.n = ls60Var4.m;
                            }
                            ls60 ls60Var18 = (ls60) xqkVar.m;
                            i150.c(ls60Var18);
                            xqkVar.m = ls60Var18.m;
                            xqkVar.F();
                            ls60Var5 = (ls60) xqkVar.m;
                            i150.c(ls60Var5);
                            zezVar2 = ls60Var5.o;
                            ci40 ci40Var = this.y.a;
                            z = true;
                            H(ci40Var, ls60Var5.g.a, ci40Var, ls60Var17.g.a, -9223372036854775807L, false);
                            if (ls60Var5.e) {
                                y1tVarArr2 = this.b;
                                for (i4 = 0; i4 < 2; i4++) {
                                    y1t y1tVar3 = y1tVarArr2[i4];
                                    gm60Var = (gm60) y1tVar3.e;
                                    int i12 = y1tVar3.c;
                                    zJ = zezVar.J(i12);
                                    boolean zJ2 = zezVar2.J(i12);
                                    gm60Var2 = (gm60) y1tVar3.f;
                                    if (gm60Var2 != null) {
                                        gm60Var2 = gm60Var;
                                    } else {
                                        gm60Var2 = gm60Var;
                                    }
                                    if (!zJ) {
                                    }
                                }
                                break;
                                break;
                            }
                            y1tVarArr2 = this.b;
                            while (i4 < 2) {
                                y1t y1tVar4 = y1tVarArr2[i4];
                                gm60Var = (gm60) y1tVar4.e;
                                int i13 = y1tVar4.c;
                                zJ = zezVar.J(i13);
                                boolean zJ3 = zezVar2.J(i13);
                                gm60Var2 = (gm60) y1tVar4.f;
                                if (gm60Var2 != null) {
                                    gm60Var2 = gm60Var;
                                } else {
                                    gm60Var2 = gm60Var;
                                }
                                if (!zJ) {
                                }
                            }
                            break;
                            break;
                        }
                        xqk xqkVar7 = this.r;
                        if (((ls60) xqkVar7.n) != ((ls60) xqkVar7.m)) {
                            ls60Var2 = ls60Var17.m;
                            if (!ls60Var2.e || this.L >= ls60Var2.c()) {
                                zezVar = ls60Var17.o;
                                xqkVar = this.r;
                                ls60Var3 = (ls60) xqkVar.n;
                                ls60Var4 = (ls60) xqkVar.m;
                                if (ls60Var3 == ls60Var4) {
                                    i150.c(ls60Var4);
                                    xqkVar.n = ls60Var4.m;
                                }
                                ls60 ls60Var19 = (ls60) xqkVar.m;
                                i150.c(ls60Var19);
                                xqkVar.m = ls60Var19.m;
                                xqkVar.F();
                                ls60Var5 = (ls60) xqkVar.m;
                                i150.c(ls60Var5);
                                zezVar2 = ls60Var5.o;
                                ci40 ci40Var2 = this.y.a;
                                z = true;
                                H(ci40Var2, ls60Var5.g.a, ci40Var2, ls60Var17.g.a, -9223372036854775807L, false);
                                if (ls60Var5.e && ((this.w && this.S != j2) || ls60Var5.a.k() != j2)) {
                                    this.S = j2;
                                    if (this.w && !this.T) {
                                        int i14 = 0;
                                        while (true) {
                                            if (i14 < 2) {
                                                if (!zezVar2.J(i14) || x540.f(((b670[]) zezVar2.f)[i14].d().m, ((b670[]) zezVar2.f)[i14].d().j) || this.b[i14].q()) {
                                                    i14++;
                                                }
                                            }
                                        }
                                    }
                                    y1t[] y1tVarArr4 = this.b;
                                    for (int i15 = 0; i15 < 2; i15++) {
                                        y1t y1tVar5 = y1tVarArr4[i15];
                                        gm60 gm60Var4 = (gm60) y1tVar5.e;
                                        if (y1t.y(gm60Var4) && (i6 = y1tVar5.d) != 4 && i6 != 2) {
                                            gm60Var4.o = true;
                                        }
                                        gm60 gm60Var5 = (gm60) y1tVar5.f;
                                        if (gm60Var5 != null && gm60Var5.i != 0 && y1tVar5.d != 3) {
                                            gm60Var5.o = true;
                                        }
                                    }
                                    if (!ls60Var5.g()) {
                                        this.r.I(ls60Var5);
                                        i(false);
                                        m();
                                        break;
                                    }
                                    break;
                                }
                                y1tVarArr2 = this.b;
                                while (i4 < 2) {
                                    y1t y1tVar6 = y1tVarArr2[i4];
                                    gm60Var = (gm60) y1tVar6.e;
                                    int i16 = y1tVar6.c;
                                    zJ = zezVar.J(i16);
                                    boolean zJ4 = zezVar2.J(i16);
                                    gm60Var2 = (gm60) y1tVar6.f;
                                    if (gm60Var2 != null || (i5 = y1tVar6.d) == 3 || (i5 == 0 && y1t.y(gm60Var))) {
                                        gm60Var2 = gm60Var;
                                    }
                                    if (!zJ && !gm60Var2.o) {
                                        byte b = gm60Var.c;
                                        xt60 xt60Var = ((xt60[]) zezVar.e)[i16];
                                        xt60 xt60Var2 = ((xt60[]) zezVar2.e)[i16];
                                        if (!zJ4 || !Objects.equals(xt60Var2, xt60Var) || y1tVar6.q()) {
                                            gm60Var2.o = true;
                                        }
                                    }
                                }
                                break;
                            }
                        }
                    } else {
                        y1t y1tVar7 = y1tVarArr3[i11];
                        if (y1tVar7.x(ls60Var17, (gm60) y1tVar7.e) && y1tVar7.x(ls60Var17, (gm60) y1tVar7.f)) {
                            i11++;
                        }
                    }
                    z = true;
                    break;
                }
            } else {
                z = true;
                if (ls60Var17.g.h || this.C) {
                    y1t[] y1tVarArr5 = this.b;
                    for (int i17 = 0; i17 < 2; i17++) {
                        y1t y1tVar8 = y1tVarArr5[i17];
                        if (y1tVar8.u(ls60Var17) != null) {
                            gm60 gm60VarU = y1tVar8.u(ls60Var17);
                            gm60VarU.getClass();
                            if (gm60VarU.m()) {
                                gm60 gm60VarU2 = y1tVar8.u(ls60Var17);
                                gm60VarU2.getClass();
                                gm60VarU2.o = true;
                            }
                        }
                    }
                }
            }
            xqk xqkVar8 = this.r;
            ls60 ls60Var20 = (ls60) xqkVar8.m;
            if (ls60Var20 != null && ((ls60) xqkVar8.l) != ls60Var20 && !ls60Var20.h) {
                zez zezVar4 = ls60Var20.o;
                ?? r1 = z;
                int i18 = 0;
                while (true) {
                    y1t[] y1tVarArr6 = this.b;
                    if (i18 >= 2) {
                        break;
                    }
                    int iA = y1tVarArr6[i18].A();
                    y1t[] y1tVarArr7 = this.b;
                    jx2 jx2Var = this.o;
                    y1t y1tVar9 = y1tVarArr7[i18];
                    int iT = y1tVar9.t((gm60) y1tVar9.e, ls60Var20, zezVar4, jx2Var);
                    int iT2 = y1tVar9.t((gm60) y1tVar9.f, ls60Var20, zezVar4, jx2Var);
                    if (iT == z) {
                        iT = iT2;
                    }
                    this.J -= iA - this.b[i18].A();
                    i18++;
                    r1 &= iT & 1;
                }
                if (r1 != 0) {
                    int i19 = 0;
                    while (i19 < 2) {
                        if (zezVar4.J(i19) && this.b[i19].u(ls60Var20) == null) {
                            long jC = ls60Var20.c();
                            ls60Var8 = ls60Var20;
                            i7 = i19;
                            f(ls60Var8, i7, false, jC);
                        } else {
                            ls60Var8 = ls60Var20;
                            i7 = i19;
                        }
                        i19 = i7 + 1;
                        ls60Var20 = ls60Var8;
                    }
                    ((ls60) this.r.m).h = z;
                }
            }
            boolean z6 = false;
            while (M() && !this.C && (ls60Var6 = (ls60) this.r.l) != null && (ls60Var7 = ls60Var6.m) != null && this.L >= ls60Var7.c() && ls60Var7.h) {
                if (z6) {
                    p();
                }
                this.T = false;
                ls60 ls60VarM = this.r.M();
                ls60VarM.getClass();
                if (this.y.b.a.equals(ls60VarM.g.a.a)) {
                    z270 z270Var = this.y.b;
                    if (z270Var.b == -1) {
                        z270 z270Var2 = ls60VarM.g.a;
                        if (z270Var2.b != -1 || z270Var.e == z270Var2.e) {
                            z5 = false;
                        } else {
                            z5 = z;
                        }
                    } else {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                ns60 ns60Var2 = ls60VarM.g;
                z270 z270Var3 = ns60Var2.a;
                long j10 = ns60Var2.b;
                this.y = b(z270Var3, j10, ns60Var2.c, j10, !z5, 0);
                u();
                G();
                if (K() && ls60VarM == ((ls60) this.r.n)) {
                    y1t[] y1tVarArr8 = this.b;
                    for (int i20 = 0; i20 < 2; i20++) {
                        y1t y1tVar10 = y1tVarArr8[i20];
                        int i21 = y1tVar10.d;
                        if (i21 == 3 || i21 == 4) {
                            boolean z7 = i21 == 4 ? z : false;
                            ?? r3 = (gm60) y1tVar10.e;
                            ?? r4 = (gm60) y1tVar10.f;
                            if (z7) {
                                r4.getClass();
                                r4.a(17, r3);
                            } else {
                                r4.getClass();
                                r3.a(17, r4);
                            }
                            y1tVar10.d = y1tVar10.d == 4 ? 0 : z;
                        } else if (i21 == 2) {
                            y1tVar10.d = 0;
                        }
                    }
                }
                if (this.y.e == 3) {
                    B();
                }
                zez zezVar5 = ((ls60) this.r.l).o;
                for (int i22 = 0; i22 < 2; i22++) {
                    if (zezVar5.J(i22)) {
                        y1t y1tVar11 = this.b[i22];
                        gm60 gm60Var6 = (gm60) y1tVar11.e;
                        if (y1t.y(gm60Var6)) {
                            gm60Var6.y();
                        } else {
                            gm60 gm60Var7 = (gm60) y1tVar11.f;
                            if (gm60Var7 != null && gm60Var7.i != 0) {
                                gm60Var7.y();
                            }
                        }
                    }
                }
                z6 = z;
            }
            this.R.getClass();
        }
        int i23 = this.y.e;
        if (i23 == z || i23 == 4) {
            return;
        }
        ls60 ls60Var21 = (ls60) this.r.l;
        if (ls60Var21 == null) {
            x(jUptimeMillis);
            return;
        }
        Trace.beginSection("doSomeWork");
        G();
        if (ls60Var21.e) {
            this.M = vi50.t(SystemClock.elapsedRealtime());
            ls60Var21.a.e(this.y.r - this.n);
            z2 = z;
            z3 = z2;
            int i24 = 0;
            while (true) {
                y1t[] y1tVarArr9 = this.b;
                if (i24 >= 2) {
                    break;
                }
                y1t y1tVar12 = y1tVarArr9[i24];
                if (y1tVar12.A() == 0) {
                    r(i24, false);
                } else {
                    long j11 = this.L;
                    long j12 = this.M;
                    gm60 gm60Var8 = (gm60) y1tVar12.e;
                    if (y1t.y(gm60Var8)) {
                        gm60Var8.o(j11, j12);
                    }
                    gm60 gm60Var9 = (gm60) y1tVar12.f;
                    if (gm60Var9 != null && gm60Var9.i != 0) {
                        gm60Var9.o(j11, j12);
                    }
                    if (z3) {
                        gm60 gm60Var10 = (gm60) y1tVar12.e;
                        boolean zP = y1t.y(gm60Var10) ? gm60Var10.p() : z;
                        gm60 gm60Var11 = (gm60) y1tVar12.f;
                        if (gm60Var11 != null && gm60Var11.i != 0) {
                            zP &= gm60Var11.p();
                        }
                        if (zP) {
                            z3 = z;
                        } else {
                            z3 = false;
                        }
                    } else {
                        z3 = false;
                    }
                    gm60 gm60VarU3 = y1tVar12.u(ls60Var21);
                    boolean z8 = (gm60VarU3 == null || gm60VarU3.m() || gm60VarU3.q() || gm60VarU3.p()) ? z : false;
                    r(i24, z8);
                    z2 = (z2 && z8) ? z : false;
                    if (!z8) {
                        q(i24);
                    }
                }
                i24++;
            }
        } else {
            ls60Var21.a.a();
            z2 = z;
            z3 = z2;
        }
        long j13 = ls60Var21.g.e;
        if (z3 && ls60Var21.e) {
            j = -9223372036854775807L;
            if (j13 == -9223372036854775807L || j13 <= this.y.r) {
                if (this.C) {
                    this.C = false;
                    z(this.y.n, 5, false, false);
                }
                if (ls60Var21.g.h) {
                    A(4);
                    D();
                }
                i = 0;
            }
            if (this.y.e == 2) {
                i3 = i;
                while (true) {
                    y1tVarArr = this.b;
                    if (i3 < 2) {
                        break;
                    }
                    if (y1tVarArr[i3].u(ls60Var21) != null) {
                        q(i3);
                    }
                    i3++;
                }
                at60Var = this.y;
                if (!at60Var.g || at60Var.q >= 500000 || !O((ls60) this.r.o) || !M()) {
                    this.Q = j;
                } else if (this.Q == j) {
                    this.Q = SystemClock.elapsedRealtime();
                } else if (SystemClock.elapsedRealtime() - this.Q >= 4000) {
                    k530.f("Playback stuck buffering and not loading");
                    return;
                }
            } else {
                this.Q = j;
            }
            if (M() || this.y.e != 3) {
                z4 = i;
            } else {
                z4 = z;
            }
            this.y.getClass();
            i2 = this.y.e;
            if (i2 != 4 && (z4 || i2 == 2 || (i2 == 3 && this.J != 0))) {
                x(jUptimeMillis);
            }
            Trace.endSection();
        }
        j = -9223372036854775807L;
        at60 at60Var3 = this.y;
        if (at60Var3.e == 2) {
            if (this.J == 0) {
                zB = L();
            } else if (z2) {
                if (at60Var3.g) {
                    long j14 = N(at60Var3.a, ((ls60) this.r.l).g.a) ? this.V.h : j;
                    ls60 ls60Var22 = (ls60) this.r.o;
                    boolean z9 = (ls60Var22.g() && ls60Var22.g.h) ? z : false;
                    boolean z10 = (!ls60Var22.g.a.b() || ls60Var22.e) ? false : z;
                    if (!z9 && !z10) {
                        long jS = S(ls60Var22.b());
                        mr60 mr60Var = this.g;
                        ix60 ix60Var = this.t;
                        ci40 ci40Var3 = this.y.a;
                        float f = this.o.i().a;
                        boolean z11 = this.y.l;
                        zB = mr60Var.b(new kr60(ix60Var, jS, f, this.D, j14));
                    }
                    i = 0;
                }
                A(3);
                this.P = null;
                if (M()) {
                    I(false, false);
                    jx2 jx2Var2 = this.o;
                    jx2Var2.d = z;
                    a2xVar = (a2x) jx2Var2.e;
                    if (!a2xVar.b) {
                        a2xVar.d = SystemClock.elapsedRealtime();
                        a2xVar.b = z;
                    }
                    B();
                }
                i = 0;
            } else if (this.y.e == 3) {
                i = 0;
            } else {
                i = 0;
            }
            if (zB) {
                A(3);
                this.P = null;
                if (M()) {
                    I(false, false);
                    jx2 jx2Var3 = this.o;
                    jx2Var3.d = z;
                    a2xVar = (a2x) jx2Var3.e;
                    if (!a2xVar.b) {
                        a2xVar.d = SystemClock.elapsedRealtime();
                        a2xVar.b = z;
                    }
                    B();
                }
            } else if (this.y.e == 3) {
            }
            i = 0;
        } else if (this.y.e == 3 || (this.J != 0 ? z2 : L())) {
            i = 0;
        } else {
            i = 0;
            I(M(), false);
            A(2);
            if (this.D) {
                for (ls60 ls60Var23 = (ls60) this.r.l; ls60Var23 != null; ls60Var23 = ls60Var23.m) {
                    for (b670 b670Var : (b670[]) ls60Var23.o.f) {
                    }
                }
                pm60 pm60Var = this.V;
                long j15 = pm60Var.h;
                if (j15 != j) {
                    long j16 = j15 + pm60Var.b;
                    pm60Var.h = j16;
                    long j17 = pm60Var.g;
                    if (j17 != j && j16 > j17) {
                        pm60Var.h = j17;
                    }
                    pm60Var.j = j;
                }
            }
            D();
        }
        if (this.y.e == 2) {
            i3 = i;
            while (true) {
                y1tVarArr = this.b;
                if (i3 < 2) {
                    break;
                    break;
                } else {
                    if (y1tVarArr[i3].u(ls60Var21) != null) {
                        q(i3);
                    }
                    i3++;
                }
            }
            at60Var = this.y;
            if (!at60Var.g) {
                this.Q = j;
            } else {
                this.Q = j;
            }
        } else {
            this.Q = j;
        }
        if (M()) {
            z4 = i;
        } else {
            z4 = i;
        }
        this.y.getClass();
        i2 = this.y.e;
        if (i2 != 4) {
            x(jUptimeMillis);
        }
        Trace.endSection();
    }

    public final void f(ls60 ls60Var, int i, boolean z, long j) {
        y1t y1tVar = this.b[i];
        boolean zR = y1tVar.r();
        gm60 gm60Var = (gm60) y1tVar.e;
        if (zR) {
            return;
        }
        boolean z2 = ls60Var == ((ls60) this.r.l);
        zez zezVar = ls60Var.o;
        xt60 xt60Var = ((xt60[]) zezVar.e)[i];
        b670 b670Var = ((b670[]) zezVar.f)[i];
        boolean z3 = M() && this.y.e == 3;
        boolean z4 = !z && z3;
        this.J++;
        o470 o470Var = ls60Var.c[i];
        long j2 = ls60Var.p;
        z270 z270Var = ls60Var.g.a;
        gm60 gm60Var2 = (gm60) y1tVar.f;
        int iK = b670Var != null ? b670Var.k() : 0;
        r670[] r670VarArr = new r670[iK];
        for (int i2 = 0; i2 < iK; i2++) {
            b670Var.getClass();
            r670VarArr[i2] = b670Var.v(i2);
        }
        int i3 = y1tVar.d;
        jx2 jx2Var = this.o;
        if (i3 == 0 || i3 == 2 || i3 == 4) {
            y1tVar.a = true;
            i150.f(gm60Var.i == 0);
            gm60Var.e = xt60Var;
            gm60Var.i = (byte) 1;
            gm60Var.A(z4, z2);
            gm60Var.h(r670VarArr, o470Var, j, j2, z270Var);
            gm60Var.o = false;
            gm60Var.m = j;
            gm60Var.n = j;
            gm60Var.B(j, z4);
            jx2Var.p(gm60Var);
        } else {
            y1tVar.b = true;
            gm60Var2.getClass();
            i150.f(gm60Var2.i == 0);
            gm60Var2.e = xt60Var;
            gm60Var2.i = (byte) 1;
            gm60Var2.A(z4, z2);
            gm60Var2.h(r670VarArr, o470Var, j, j2, z270Var);
            gm60Var2.o = false;
            gm60Var2.m = j;
            gm60Var2.n = j;
            gm60Var2.B(j, z4);
            jx2Var.p(gm60Var2);
        }
        nq60 nq60Var = new nq60();
        gm60 gm60VarU = y1tVar.u(ls60Var);
        gm60VarU.getClass();
        gm60VarU.a(11, nq60Var);
        if (z3 && z2) {
            y1tVar.E();
        }
    }

    public final void g(boolean[] zArr, long j) {
        y1t[] y1tVarArr;
        gr60 gr60Var;
        long j2;
        ls60 ls60Var = (ls60) this.r.m;
        zez zezVar = ls60Var.o;
        int i = 0;
        while (true) {
            y1tVarArr = this.b;
            if (i >= 2) {
                break;
            }
            if (!zezVar.J(i)) {
                y1tVarArr[i].C();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < 2) {
            if (zezVar.J(i2) && y1tVarArr[i2].u(ls60Var) == null) {
                gr60Var = this;
                j2 = j;
                gr60Var.f(ls60Var, i2, zArr[i2], j2);
            } else {
                gr60Var = this;
                j2 = j;
            }
            i2++;
            this = gr60Var;
            j = j2;
        }
    }

    public final void h(IOException iOException, int i) {
        zzhs zzhsVar = new zzhs(0, iOException, i);
        ls60 ls60Var = (ls60) this.r.l;
        if (ls60Var != null) {
            zzhsVar = zzhsVar.a(ls60Var.g.a);
        }
        uwm.R("ExoPlayerImplInternal", "Playback error", zzhsVar);
        C(false, false);
        this.y = this.y.d(zzhsVar);
    }

    /* JADX WARN: Code duplicated, block: B:405:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:407:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:410:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:412:0x06e1 A[LOOP:3: B:412:0x06e1->B:414:0x06ed, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:414:0x06ed A[LOOP:3: B:412:0x06e1->B:414:0x06ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:456:0x06f1 A[SYNTHETIC] */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        boolean z;
        zzhs zzhsVar;
        xqk xqkVar;
        xqk xqkVar2;
        ls60 ls60Var;
        int i;
        ls60 ls60Var2;
        ls60 ls60Var3;
        long j;
        boolean z2;
        long j2;
        long j3;
        z270 z270Var;
        int i2;
        int i3;
        long j4;
        long j5;
        long j6;
        at60 at60Var;
        int i4;
        at60 at60VarB;
        z270 z270Var2;
        long j7;
        long j8;
        gr60 gr60Var = this;
        try {
            try {
                try {
                    switch (message.what) {
                        case 1:
                            z = true;
                            boolean z3 = message.arg1 != 0;
                            int i5 = message.arg2;
                            gr60Var.z(i5 >> 4, i5 & 15, z3, true);
                            gr60Var.p();
                            return z;
                        case 2:
                            z = true;
                            gr60Var.e();
                            gr60Var.p();
                            return z;
                        case 3:
                            z = true;
                            zq60 zq60Var = (zq60) message.obj;
                            gr60Var.z.b(1);
                            Pair pairA = a(gr60Var.y.a, zq60Var, gr60Var.G, gr60Var.H, gr60Var.l, gr60Var.m);
                            if (pairA == null) {
                                Pair pairU = gr60Var.U(gr60Var.y.a);
                                z270 z270Var3 = (z270) pairU.first;
                                long jLongValue = ((Long) pairU.second).longValue();
                                z270Var = z270Var3;
                                j = 0;
                                z2 = !gr60Var.y.a.o();
                                j2 = jLongValue;
                                j3 = -9223372036854775807L;
                            } else {
                                Object obj = pairA.first;
                                long jLongValue2 = ((Long) pairA.second).longValue();
                                j = 0;
                                long j9 = zq60Var.c == -9223372036854775807L ? -9223372036854775807L : jLongValue2;
                                z270 z270VarP = gr60Var.r.P(gr60Var.y.a, obj);
                                if (z270VarP.b()) {
                                    gr60Var.y.a.n(z270VarP.a, gr60Var.m);
                                    gr60Var.m.getClass();
                                    eq30 eq30VarA = k740.b.a(-1);
                                    while (true) {
                                        int[] iArr = eq30VarA.d;
                                        i2 = (i2 >= iArr.length || (i3 = iArr[i2]) == 0 || i3 == 1) ? 0 : i2 + 1;
                                    }
                                    if (i2 == -1) {
                                        gr60Var.m.getClass();
                                        k740 k740Var = k740.b;
                                    }
                                    j3 = j9;
                                    z270Var = z270VarP;
                                    z2 = true;
                                    j2 = 0;
                                } else {
                                    z2 = zq60Var.c == -9223372036854775807L;
                                    j2 = jLongValue2;
                                    j3 = j9;
                                    z270Var = z270VarP;
                                }
                            }
                            try {
                                if (!gr60Var.y.a.o()) {
                                    at60 at60Var2 = gr60Var.y;
                                    if (pairA == null) {
                                        if (at60Var2.e != 1) {
                                            gr60Var.A(4);
                                        }
                                        gr60Var.t(false, true, false, true);
                                    } else {
                                        if (z270Var.equals(at60Var2.b)) {
                                            try {
                                                try {
                                                    ls60 ls60Var4 = (ls60) gr60Var.r.l;
                                                    long jM = (ls60Var4 == null || !ls60Var4.e || j2 == j) ? j2 : ls60Var4.a.m(j2, gr60Var.x);
                                                    boolean z4 = z2;
                                                    try {
                                                        if (vi50.w(jM) == vi50.w(gr60Var.y.r) && ((i4 = (at60Var = gr60Var.y).e) == 2 || i4 == 3)) {
                                                            long j10 = at60Var.r;
                                                            at60VarB = gr60Var.b(z270Var, j10, j3, j10, z4, 2);
                                                        } else {
                                                            z2 = z4;
                                                            j6 = jM;
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        z2 = z4;
                                                        z270Var = z270Var;
                                                        j3 = j3;
                                                        j2 = j2;
                                                        j4 = j3;
                                                        j5 = j2;
                                                        gr60Var.y = gr60Var.b(z270Var, j5, j4, j5, z2, 2);
                                                        throw th;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                            }
                                        } else {
                                            j6 = j2;
                                        }
                                        try {
                                            boolean z5 = gr60Var.y.e == 4;
                                            try {
                                                xqk xqkVar3 = gr60Var.r;
                                                long jT = gr60Var.T(z270Var, j6, ((ls60) xqkVar3.l) != ((ls60) xqkVar3.m), z5);
                                                z2 |= j2 != jT;
                                                try {
                                                    at60 at60Var3 = gr60Var.y;
                                                    z270 z270Var4 = z270Var;
                                                    try {
                                                        ci40 ci40Var = at60Var3.a;
                                                        long j11 = j3;
                                                        try {
                                                            gr60Var.H(ci40Var, z270Var4, ci40Var, at60Var3.b, j11, true);
                                                            z270Var2 = z270Var4;
                                                            j7 = j11;
                                                            j8 = jT;
                                                            gr60Var = this;
                                                            at60VarB = gr60Var.b(z270Var2, j8, j7, j8, z2, 2);
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            z270Var = z270Var4;
                                                            j4 = j11;
                                                            j5 = jT;
                                                            gr60Var.y = gr60Var.b(z270Var, j5, j4, j5, z2, 2);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        z270Var = z270Var4;
                                                        j4 = j3;
                                                        j5 = jT;
                                                        gr60Var.y = gr60Var.b(z270Var, j5, j4, j5, z2, 2);
                                                        throw th;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                j4 = j3;
                                                j5 = j2;
                                                gr60Var.y = gr60Var.b(z270Var, j5, j4, j5, z2, 2);
                                                throw th;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            j2 = j2;
                                            j4 = j3;
                                            j5 = j2;
                                            gr60Var.y = gr60Var.b(z270Var, j5, j4, j5, z2, 2);
                                            throw th;
                                        }
                                    }
                                    gr60Var.y = at60VarB;
                                    gr60Var.p();
                                    return z;
                                }
                                gr60Var.K = zq60Var;
                                z270Var2 = z270Var;
                                j8 = j2;
                                j7 = j3;
                                gr60Var = this;
                                at60VarB = gr60Var.b(z270Var2, j8, j7, j8, z2, 2);
                                gr60Var.y = at60VarB;
                                gr60Var.p();
                                return z;
                            } catch (Throwable th9) {
                                th = th9;
                                long j12 = j3;
                                j2 = j2;
                                j4 = j12;
                                z270Var = z270Var;
                            }
                            break;
                        case 4:
                            z = true;
                            ra40 ra40Var = (ra40) message.obj;
                            gr60Var.i.a.removeMessages(16);
                            gr60Var.o.k(ra40Var);
                            ra40 ra40VarI = gr60Var.o.i();
                            gr60Var.l(ra40VarI, ra40VarI.a, true, true);
                            gr60Var.p();
                            return z;
                        case 5:
                            z = true;
                            gr60Var.x = (zt60) message.obj;
                            gr60Var.p();
                            return z;
                        case 6:
                            z = true;
                            gr60Var.C(false, true);
                            gr60Var.p();
                            return z;
                        case 7:
                            try {
                                gr60Var.t(true, false, true, false);
                                for (int i6 = 0; i6 < 2; i6++) {
                                    gr60Var.c[i6].x();
                                    gr60Var.b[i6].B();
                                }
                                gr60Var.g.h(gr60Var.t);
                                gr60Var.A(1);
                                gr60Var.j.b();
                                synchronized (this) {
                                    gr60Var.A = true;
                                    gr60Var.notifyAll();
                                    break;
                                }
                                return true;
                            } catch (Throwable th10) {
                                gr60Var.j.b();
                                synchronized (this) {
                                    gr60Var.A = true;
                                    gr60Var.notifyAll();
                                    throw th10;
                                }
                            }
                        case 8:
                            y270 y270Var = (y270) message.obj;
                            xqk xqkVar4 = gr60Var.r;
                            ls60 ls60Var5 = (ls60) xqkVar4.o;
                            if (!(ls60Var5 != null && ls60Var5.a == y270Var)) {
                                z = true;
                                ls60 ls60VarN = xqkVar4.N(y270Var);
                                if (ls60VarN != null) {
                                    i150.f(!ls60VarN.e);
                                    float f = gr60Var.o.i().a;
                                    ls60VarN.e(gr60Var.y.a);
                                    ls60 ls60Var6 = (ls60) gr60Var.r.p;
                                    if (ls60Var6 != null && ls60Var6.a == y270Var) {
                                        gr60Var.o();
                                    }
                                }
                            } else {
                                if (ls60Var5 == null) {
                                    throw null;
                                }
                                if (!ls60Var5.e) {
                                    float f2 = gr60Var.o.i().a;
                                    ls60Var5.e(gr60Var.y.a);
                                }
                                gr60Var.F(ls60Var5.n, ls60Var5.o);
                                if (ls60Var5 == ((ls60) gr60Var.r.l)) {
                                    gr60Var.v(ls60Var5.g.b);
                                    gr60Var.g(new boolean[2], ((ls60) gr60Var.r.m).c());
                                    ls60Var5.h = true;
                                    at60 at60Var4 = gr60Var.y;
                                    try {
                                        z270 z270Var5 = at60Var4.b;
                                        long j13 = ls60Var5.g.b;
                                        z = true;
                                        gr60Var.y = gr60Var.b(z270Var5, j13, at60Var4.c, j13, false, 5);
                                    } catch (zzaz e) {
                                        e = e;
                                        z = true;
                                        gr60Var.h(e, e.c == z ? z != e.b ? 3003 : 3001 : 1000);
                                    } catch (zzfs e2) {
                                        e = e2;
                                        z = true;
                                        gr60Var.h(e, e.b);
                                    } catch (zzhs e3) {
                                        e = e3;
                                        z = true;
                                        if (e.d == z && (ls60Var2 = (ls60) gr60Var.r.m) != null) {
                                            y1t[] y1tVarArr = gr60Var.b;
                                            int i7 = e.f;
                                            e = e.a((!y1tVarArr[i7 % 2].s(i7) || (ls60Var3 = ls60Var2.m) == null) ? ls60Var2.g.a : ls60Var3.g.a);
                                        }
                                        if (e.j && (gr60Var.P == null || (i = e.b) == 5004 || i == 5003)) {
                                            uwm.U("ExoPlayerImplInternal", "Recoverable renderer error", e);
                                            zzhs zzhsVar2 = gr60Var.P;
                                            if (zzhsVar2 != null) {
                                                zzhsVar2.addSuppressed(e);
                                                e = gr60Var.P;
                                            } else {
                                                gr60Var.P = e;
                                            }
                                            ch50 ch50Var = gr60Var.i;
                                            vf50 vf50VarA = ch50Var.a(25, e);
                                            Handler handler = ch50Var.a;
                                            Message message2 = vf50VarA.a;
                                            message2.getClass();
                                            handler.sendMessageAtFrontOfQueue(message2);
                                            vf50VarA.a = null;
                                            ch50.d(vf50VarA);
                                        } else if (e.d == z) {
                                            y1t[] y1tVarArr2 = gr60Var.b;
                                            int i8 = e.f;
                                            if (y1tVarArr2[i8 % 2].s(i8)) {
                                                gr60Var.T = z;
                                                gr60Var.c();
                                                xqk xqkVar5 = gr60Var.r;
                                                ls60 ls60Var7 = (ls60) xqkVar5.n;
                                                ls60 ls60Var8 = (ls60) xqkVar5.l;
                                                if (ls60Var8 != ls60Var7) {
                                                    while (ls60Var8 != null) {
                                                        ls60 ls60Var9 = ls60Var8.m;
                                                        if (ls60Var9 != ls60Var7) {
                                                            ls60Var8 = ls60Var9;
                                                        }
                                                    }
                                                }
                                                gr60Var.r.I(ls60Var8);
                                                if (gr60Var.y.e != 4) {
                                                    gr60Var.m();
                                                    gr60Var.i.c(2);
                                                }
                                            } else {
                                                zzhsVar = gr60Var.P;
                                                if (zzhsVar != null) {
                                                    zzhsVar.addSuppressed(e);
                                                    e = gr60Var.P;
                                                }
                                                uwm.R("ExoPlayerImplInternal", "Playback error", e);
                                                if (e.d == z) {
                                                    xqkVar = gr60Var.r;
                                                    if (((ls60) xqkVar.l) != ((ls60) xqkVar.m)) {
                                                        while (true) {
                                                            xqkVar2 = gr60Var.r;
                                                            ls60Var = (ls60) xqkVar2.l;
                                                            if (ls60Var != ((ls60) xqkVar2.m)) {
                                                                xqkVar2.M();
                                                            } else {
                                                                ls60Var.getClass();
                                                                gr60Var.p();
                                                                ns60 ns60Var = ls60Var.g;
                                                                z270 z270Var6 = ns60Var.a;
                                                                long j14 = ns60Var.b;
                                                                gr60Var.y = gr60Var.b(z270Var6, j14, ns60Var.c, j14, true, 0);
                                                            }
                                                        }
                                                    }
                                                }
                                                gr60Var.C(z, false);
                                                gr60Var.y = gr60Var.y.d(e);
                                            }
                                        } else {
                                            zzhsVar = gr60Var.P;
                                            if (zzhsVar != null) {
                                                zzhsVar.addSuppressed(e);
                                                e = gr60Var.P;
                                            }
                                            uwm.R("ExoPlayerImplInternal", "Playback error", e);
                                            if (e.d == z) {
                                                xqkVar = gr60Var.r;
                                                if (((ls60) xqkVar.l) != ((ls60) xqkVar.m)) {
                                                    while (true) {
                                                        xqkVar2 = gr60Var.r;
                                                        ls60Var = (ls60) xqkVar2.l;
                                                        if (ls60Var != ((ls60) xqkVar2.m)) {
                                                            xqkVar2.M();
                                                        } else {
                                                            ls60Var.getClass();
                                                            gr60Var.p();
                                                            ns60 ns60Var2 = ls60Var.g;
                                                            z270 z270Var7 = ns60Var2.a;
                                                            long j15 = ns60Var2.b;
                                                            gr60Var.y = gr60Var.b(z270Var7, j15, ns60Var2.c, j15, true, 0);
                                                        }
                                                    }
                                                }
                                            }
                                            gr60Var.C(z, false);
                                            gr60Var.y = gr60Var.y.d(e);
                                        }
                                    } catch (zzqr e4) {
                                        e = e4;
                                        z = true;
                                        gr60Var.h(e, 6001);
                                    } catch (IOException e5) {
                                        e = e5;
                                        z = true;
                                        gr60Var.h(e, 2000);
                                    } catch (RuntimeException e6) {
                                        e = e6;
                                        z = true;
                                        int i9 = 1004;
                                        if (!(e instanceof IllegalStateException) && !(e instanceof IllegalArgumentException)) {
                                            i9 = 1000;
                                        }
                                        zzhs zzhsVar3 = new zzhs(2, e, i9);
                                        uwm.R("ExoPlayerImplInternal", "Playback error", zzhsVar3);
                                        gr60Var.C(z, false);
                                        gr60Var.y = gr60Var.y.d(zzhsVar3);
                                    }
                                } else {
                                    z = true;
                                }
                                gr60Var.m();
                            }
                            gr60Var.p();
                            return z;
                        case 9:
                            y270 y270Var2 = (y270) message.obj;
                            xqk xqkVar6 = gr60Var.r;
                            ls60 ls60Var10 = (ls60) xqkVar6.o;
                            if (ls60Var10 != null && ls60Var10.a == y270Var2) {
                                long j16 = gr60Var.L;
                                if (ls60Var10 != null) {
                                    i150.f(ls60Var10.m == null);
                                    if (ls60Var10.e) {
                                        ls60Var10.a.l(j16 - ls60Var10.p);
                                    }
                                }
                                gr60Var.m();
                            } else {
                                ls60 ls60Var11 = (ls60) xqkVar6.p;
                                if (ls60Var11 != null && ls60Var11.a == y270Var2) {
                                    gr60Var.o();
                                }
                            }
                            z = true;
                            gr60Var.p();
                            return z;
                        case 10:
                            gr60Var.s();
                            z = true;
                            gr60Var.p();
                            return z;
                        case 11:
                            int i10 = message.arg1;
                            gr60Var.G = i10;
                            int iK = gr60Var.r.K(gr60Var.y.a, i10);
                            if ((iK & 1) != 0) {
                                gr60Var.y(true);
                            } else if ((iK & 2) != 0) {
                                gr60Var.c();
                            }
                            gr60Var.i(false);
                            z = true;
                            gr60Var.p();
                            return z;
                        case 12:
                            boolean z6 = message.arg1 != 0;
                            gr60Var.H = z6;
                            int iL = gr60Var.r.L(gr60Var.y.a, z6);
                            if ((iL & 1) != 0) {
                                gr60Var.y(true);
                            } else if ((iL & 2) != 0) {
                                gr60Var.c();
                            }
                            gr60Var.i(false);
                            z = true;
                            gr60Var.p();
                            return z;
                        case 13:
                            boolean z7 = message.arg1 != 0;
                            AtomicBoolean atomicBoolean = (AtomicBoolean) message.obj;
                            if (gr60Var.I != z7) {
                                gr60Var.I = z7;
                                if (!z7) {
                                    y1t[] y1tVarArr3 = gr60Var.b;
                                    for (int i11 = 0; i11 < 2; i11++) {
                                        y1tVarArr3[i11].C();
                                    }
                                }
                            }
                            if (atomicBoolean != null) {
                                synchronized (this) {
                                    atomicBoolean.set(true);
                                    gr60Var.notifyAll();
                                    break;
                                }
                            }
                            z = true;
                            gr60Var.p();
                            return z;
                        case 14:
                            et60 et60Var = (et60) message.obj;
                            if (et60Var.d == gr60Var.k) {
                                synchronized (et60Var) {
                                }
                                try {
                                    et60Var.a.a(et60Var.b, et60Var.c);
                                    et60Var.a(true);
                                    int i12 = gr60Var.y.e;
                                    if (i12 == 3 || i12 == 2) {
                                        gr60Var.i.c(2);
                                    }
                                } catch (Throwable th11) {
                                    et60Var.a(true);
                                    throw th11;
                                }
                            } else {
                                gr60Var.i.a(15, et60Var).a();
                            }
                            z = true;
                            gr60Var.p();
                            return z;
                        case 15:
                            et60 et60Var2 = (et60) message.obj;
                            Looper looper = et60Var2.d;
                            if (looper.getThread().isAlive()) {
                                gr60Var.q.a(looper, null).b(new kd50(gr60Var, et60Var2));
                            } else {
                                uwm.T("TAG", "Trying to send message on a dead thread.");
                                et60Var2.a(false);
                            }
                            z = true;
                            gr60Var.p();
                            return z;
                        case 16:
                            ra40 ra40Var2 = (ra40) message.obj;
                            gr60Var.l(ra40Var2, ra40Var2.a, true, false);
                            z = true;
                            gr60Var.p();
                            return z;
                        case 17:
                            pq60 pq60Var = (pq60) message.obj;
                            gr60Var.z.b(1);
                            if (pq60Var.b != -1) {
                                gr60Var.K = new zq60(new ht60(pq60Var.a, pq60Var.d), pq60Var.b, pq60Var.c);
                            }
                            gr60Var.k(gr60Var.s.m(pq60Var.a, pq60Var.d), false);
                            z = true;
                            gr60Var.p();
                            return z;
                        case 18:
                            pq60 pq60Var2 = (pq60) message.obj;
                            int size = message.arg1;
                            gr60Var.z.b(1);
                            ork orkVar = gr60Var.s;
                            if (size == -1) {
                                size = ((ArrayList) orkVar.e).size();
                            }
                            gr60Var.k(orkVar.k(size, pq60Var2.a, pq60Var2.d), false);
                            z = true;
                            gr60Var.p();
                            return z;
                        case 19:
                            fbu.u(message.obj);
                            gr60Var.z.b(1);
                            throw null;
                        case 20:
                            int i13 = message.arg1;
                            int i14 = message.arg2;
                            q470 q470Var = (q470) message.obj;
                            gr60Var.z.b(1);
                            gr60Var.k(gr60Var.s.l(i13, i14, q470Var), false);
                            z = true;
                            gr60Var.p();
                            return z;
                        case 21:
                            q470 q470Var2 = (q470) message.obj;
                            gr60Var.z.b(1);
                            gr60Var.k(gr60Var.s.n(q470Var2), false);
                            z = true;
                            gr60Var.p();
                            return z;
                        case 22:
                            gr60Var.k(gr60Var.s.g(), true);
                            z = true;
                            gr60Var.p();
                            return z;
                        case 23:
                            gr60Var.B = message.arg1 != 0;
                            gr60Var.u();
                            if (gr60Var.C) {
                                xqk xqkVar7 = gr60Var.r;
                                if (((ls60) xqkVar7.m) != ((ls60) xqkVar7.l)) {
                                    gr60Var.y(true);
                                    gr60Var.i(false);
                                }
                            }
                            z = true;
                            gr60Var.p();
                            return z;
                        case 24:
                        default:
                            return false;
                        case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                            gr60Var.s();
                            gr60Var.y(true);
                            z = true;
                            gr60Var.p();
                            return z;
                        case ct10.CITYID_FIELD_NUMBER /* 26 */:
                            gr60Var.s();
                            gr60Var.y(true);
                            z = true;
                            gr60Var.p();
                            return z;
                        case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                            int i15 = message.arg1;
                            int i16 = message.arg2;
                            List list = (List) message.obj;
                            gr60Var.z.b(1);
                            gr60Var.k(gr60Var.s.h(i15, i16, list), false);
                            z = true;
                            gr60Var.p();
                            return z;
                        case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                            ao60 ao60Var = (ao60) message.obj;
                            gr60Var.R = ao60Var;
                            xqk xqkVar8 = gr60Var.r;
                            ci40 ci40Var2 = gr60Var.y.a;
                            xqkVar8.T(ao60Var);
                            z = true;
                            gr60Var.p();
                            return z;
                        case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                            gr60Var.z.b(1);
                            gr60Var.t(false, false, false, true);
                            gr60Var.g.c(gr60Var.t);
                            gr60Var.A(true != gr60Var.y.a.o() ? 2 : 4);
                            ork orkVar2 = gr60Var.s;
                            o670 o670Var = gr60Var.h;
                            o670Var.getClass();
                            orkVar2.i(o670Var);
                            gr60Var.i.c(2);
                            z = true;
                            gr60Var.p();
                            return z;
                        case 30:
                            Pair pair = (Pair) message.obj;
                            Object obj2 = pair.first;
                            AtomicBoolean atomicBoolean2 = (AtomicBoolean) pair.second;
                            y1t[] y1tVarArr4 = gr60Var.b;
                            for (int i17 = 0; i17 < 2; i17++) {
                                y1tVarArr4[i17].D(obj2);
                            }
                            int i18 = gr60Var.y.e;
                            if (i18 == 3 || i18 == 2) {
                                gr60Var.i.c(2);
                            }
                            if (atomicBoolean2 != null) {
                                synchronized (this) {
                                    atomicBoolean2.set(true);
                                    gr60Var.notifyAll();
                                    break;
                                }
                            }
                            z = true;
                            gr60Var.p();
                            return z;
                    }
                } catch (zzaz e7) {
                    e = e7;
                } catch (zzfs e8) {
                    e = e8;
                } catch (zzhs e9) {
                    e = e9;
                } catch (zzqr e10) {
                    e = e10;
                } catch (IOException e11) {
                    e = e11;
                } catch (RuntimeException e12) {
                    e = e12;
                }
            } catch (RuntimeException e13) {
                e = e13;
                z = true;
            }
        } catch (zzaz e14) {
            e = e14;
            z = true;
        } catch (zzfs e15) {
            e = e15;
            z = true;
        } catch (zzhs e16) {
            e = e16;
            z = true;
        } catch (zzqr e17) {
            e = e17;
            z = true;
        } catch (IOException e18) {
            e = e18;
            z = true;
        }
    }

    public final void i(boolean z) {
        ls60 ls60Var = (ls60) this.r.o;
        z270 z270Var = ls60Var == null ? this.y.b : ls60Var.g.a;
        boolean zEquals = this.y.k.equals(z270Var);
        if (!zEquals) {
            this.y = this.y.a(z270Var);
        }
        at60 at60Var = this.y;
        at60Var.p = ls60Var == null ? at60Var.r : ls60Var.b();
        at60 at60Var2 = this.y;
        at60Var2.q = S(at60Var2.p);
        if ((!zEquals || z) && ls60Var != null && ls60Var.e) {
            F(ls60Var.n, ls60Var.o);
        }
    }

    @Override // defpackage.x270
    public final /* bridge */ /* synthetic */ void j(p470 p470Var) {
        this.i.a(9, (y270) p470Var).a();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    /* JADX WARN: Code duplicated, block: B:206:0x0376  */
    /* JADX WARN: Code duplicated, block: B:207:0x0379  */
    /* JADX WARN: Code duplicated, block: B:214:0x0390  */
    /* JADX WARN: Code duplicated, block: B:216:0x039a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:222:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:225:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:227:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:231:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:236:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:237:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:240:0x0407  */
    /* JADX WARN: Code duplicated, block: B:244:0x0412  */
    /* JADX WARN: Code duplicated, block: B:246:0x041c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:24:0x006d  */
    /* JADX WARN: Code duplicated, block: B:252:0x042f  */
    /* JADX WARN: Code duplicated, block: B:255:0x043b  */
    /* JADX WARN: Code duplicated, block: B:257:0x0442  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:261:0x0465  */
    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0089  */
    /* JADX WARN: Code duplicated, block: B:292:0x0204 A[ADDED_TO_REGION, EDGE_INSN: B:292:0x0204->B:98:0x0204 BREAK  A[LOOP:2: B:90:0x01f4->B:97:0x0201], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    /* JADX WARN: Code duplicated, block: B:32:0x009b  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:49:0x0101  */
    /* JADX WARN: Code duplicated, block: B:50:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0112  */
    /* JADX WARN: Code duplicated, block: B:53:0x012f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0149  */
    /* JADX WARN: Code duplicated, block: B:56:0x0155  */
    /* JADX WARN: Code duplicated, block: B:58:0x0163  */
    /* JADX WARN: Code duplicated, block: B:59:0x017f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0193  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01be  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:88:0x01de  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:99:0x0206  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v14, types: [ci40] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v12 */
    /* JADX WARN: Type inference failed for: r25v13 */
    /* JADX WARN: Type inference failed for: r25v14 */
    /* JADX WARN: Type inference failed for: r25v15 */
    /* JADX WARN: Type inference failed for: r25v16 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r29v0, types: [gr60] */
    /* JADX WARN: Type inference failed for: r2v23, types: [ci40] */
    /* JADX WARN: Type inference failed for: r2v28, types: [at60] */
    /* JADX WARN: Type inference failed for: r2v49, types: [xqk] */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v62 */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v76 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30, types: [int] */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v28, types: [ci40] */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22, types: [int] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void k(ci40 ci40Var, boolean z) throws Throwable {
        long j;
        boolean z2;
        long jLongValue;
        Object obj;
        nh40 nh40Var;
        z270 z270Var;
        tg40 tg40Var;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int iG;
        Object obj2;
        int i;
        int iP;
        int iG2;
        boolean z7;
        ci40 ci40Var2;
        long jLongValue2;
        tg40 tg40Var2;
        Object obj3;
        long j2;
        z270 z270VarP;
        boolean z8;
        tg40 tg40VarN;
        long jT;
        long j3;
        z270 z270Var2;
        boolean z9;
        ?? r8;
        int i2;
        eq30 eq30VarA;
        ?? r4;
        int[] iArr;
        int i3;
        Pair pairA;
        long j4;
        Object obj4;
        long jLongValue3;
        int iG3;
        boolean z10;
        boolean z11;
        boolean z12;
        ci40 ci40Var3;
        boolean z13;
        int i4;
        boolean z14;
        int i5;
        int i6;
        ?? r11;
        zq60 zq60Var;
        ?? r3;
        z270 z270Var3;
        long j5;
        z270 z270Var4;
        Object obj5;
        int i7;
        int i8;
        ?? r25;
        ?? r9;
        ?? r5;
        ?? r26;
        ?? r10;
        ls60 ls60Var;
        ?? r27;
        long j6;
        z270 z270Var5;
        Object obj6;
        int i9;
        ?? r28;
        at60 at60Var = this.y;
        zq60 zq60Var2 = this.K;
        int i10 = this.G;
        boolean z15 = this.H;
        if (ci40Var.o()) {
            ci40Var3 = ci40Var;
            z270Var2 = at60.t;
            z9 = false;
            r8 = 0;
            j3 = -9223372036854775807L;
            jT = 0;
            z3 = false;
            j = -9223372036854775807L;
            z5 = true;
        } else {
            tg40 tg40Var3 = this.m;
            z270 z270Var6 = at60Var.b;
            Object obj7 = z270Var6.a;
            ci40 ci40Var4 = at60Var.a;
            if (ci40Var4.o()) {
                j = -9223372036854775807L;
            } else {
                j = -9223372036854775807L;
                if (!ci40Var4.n(z270Var6.a, tg40Var3).e) {
                    z2 = false;
                }
                if (!at60Var.b.b() || z2) {
                    jLongValue = at60Var.c;
                } else {
                    jLongValue = at60Var.r;
                }
                obj = obj7;
                nh40Var = this.l;
                if (zq60Var2 != null) {
                    z270Var = z270Var6;
                    pairA = a(ci40Var, zq60Var2, i10, z15, nh40Var, tg40Var3);
                    if (pairA == null) {
                        iG3 = ci40Var.g(z15);
                        jLongValue3 = jLongValue;
                        z10 = false;
                        z11 = false;
                        z12 = true;
                    } else {
                        j4 = zq60Var2.c;
                        obj4 = pairA.first;
                        if (j4 == j) {
                            iG3 = ci40Var.n(obj4, tg40Var3).c;
                            jLongValue3 = jLongValue;
                            z10 = false;
                        } else {
                            jLongValue3 = ((Long) pairA.second).longValue();
                            obj = obj4;
                            iG3 = -1;
                            z10 = true;
                        }
                        if (at60Var.e == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = false;
                    }
                    iG = iG3;
                    z6 = z10;
                    z4 = z11;
                    z5 = z12;
                    z3 = false;
                    jLongValue = jLongValue3;
                    tg40Var = tg40Var3;
                } else {
                    z270Var = z270Var6;
                    if (at60Var.a.o()) {
                        iG = ci40Var.g(z15);
                        tg40Var = tg40Var3;
                        jLongValue = jLongValue;
                        i = -1;
                        z3 = false;
                        z4 = false;
                        z5 = false;
                        z6 = false;
                    } else {
                        if (ci40Var.a(obj) == -1) {
                            tg40Var = tg40Var3;
                            z3 = false;
                            iP = P(nh40Var, tg40Var, i10, z15, obj, at60Var.a, ci40Var);
                            nh40Var = nh40Var;
                            obj = obj;
                            if (iP == -1) {
                                iG2 = ci40Var.g(z15);
                                z7 = true;
                            } else {
                                iG2 = iP;
                                z7 = false;
                            }
                            z5 = z7;
                            iG = iG2;
                            z4 = false;
                            z6 = false;
                        } else {
                            tg40Var = tg40Var3;
                            z3 = false;
                            if (jLongValue == j) {
                                iG = ci40Var.n(obj, tg40Var).c;
                                z4 = false;
                                z5 = false;
                                z6 = false;
                            } else if (z2) {
                                at60Var.a.n(z270Var.a, tg40Var);
                                if (at60Var.a.e(tg40Var.c, nh40Var, 0L).k == at60Var.a.a(z270Var.a)) {
                                    Pair pairL = ci40Var.l(nh40Var, tg40Var, ci40Var.n(obj, tg40Var).c, jLongValue);
                                    nh40Var = nh40Var;
                                    tg40Var = tg40Var;
                                    obj2 = pairL.first;
                                    jLongValue = ((Long) pairL.second).longValue();
                                } else {
                                    obj2 = obj;
                                    jLongValue = jLongValue;
                                }
                                obj = obj2;
                                z4 = false;
                                z5 = false;
                                iG = -1;
                                i = -1;
                                z6 = true;
                            } else {
                                jLongValue = jLongValue;
                                z4 = false;
                                z5 = false;
                                z6 = false;
                                iG = -1;
                            }
                        }
                        i = -1;
                    }
                    if (iG != i) {
                        tg40Var2 = tg40Var;
                        int i11 = iG;
                        ci40 ci40Var5 = ci40Var;
                        Pair pairL2 = ci40Var5.l(nh40Var, tg40Var2, i11, -9223372036854775807L);
                        Object obj8 = pairL2.first;
                        jLongValue2 = ((Long) pairL2.second).longValue();
                        obj3 = obj8;
                        j2 = j;
                        ci40Var2 = ci40Var5;
                    } else {
                        ci40Var2 = ci40Var;
                        jLongValue2 = jLongValue;
                        tg40Var2 = tg40Var;
                        obj3 = obj;
                        j2 = jLongValue2;
                    }
                    z270VarP = this.r.P(ci40Var2, obj3);
                    if (z270Var.a.equals(obj3) || z270Var.b() || z270VarP.b()) {
                        z8 = z3;
                    } else {
                        z8 = true;
                    }
                    tg40VarN = ci40Var2.n(obj3, tg40Var2);
                    if (!z2 && jLongValue == j2 && z270Var.a.equals(z270VarP.a)) {
                        if (z270Var.b()) {
                            tg40VarN.c(z270Var.b);
                        }
                        if (z270VarP.b()) {
                            tg40VarN.c(-1);
                        }
                    }
                    if (true == z8) {
                        z270VarP = z270Var;
                    }
                    if (z270VarP.b()) {
                        if (z270VarP.equals(z270Var)) {
                            jLongValue2 = at60Var.r;
                        } else {
                            ci40Var2.n(z270VarP.a, tg40Var2);
                            i2 = z270VarP.c;
                            int i12 = z270VarP.b;
                            tg40Var2.getClass();
                            eq30VarA = k740.b.a(i12);
                            r4 = z3;
                            while (true) {
                                iArr = eq30VarA.d;
                                if (r4 < iArr.length || (i3 = iArr[r4]) == 0 || i3 == 1) {
                                    break;
                                } else {
                                    r4++;
                                }
                            }
                            if (i2 == r4) {
                                k740 k740Var = k740.b;
                            }
                            jLongValue2 = 0;
                        }
                    }
                    jT = jLongValue2;
                    j3 = j2;
                    z270Var2 = z270VarP;
                    z9 = z4;
                    r8 = z6;
                    ci40Var3 = ci40Var2;
                }
                i = -1;
                if (iG != i) {
                    tg40Var2 = tg40Var;
                    int i13 = iG;
                    ci40 ci40Var6 = ci40Var;
                    Pair pairL3 = ci40Var6.l(nh40Var, tg40Var2, i13, -9223372036854775807L);
                    Object obj9 = pairL3.first;
                    jLongValue2 = ((Long) pairL3.second).longValue();
                    obj3 = obj9;
                    j2 = j;
                    ci40Var2 = ci40Var6;
                } else {
                    ci40Var2 = ci40Var;
                    jLongValue2 = jLongValue;
                    tg40Var2 = tg40Var;
                    obj3 = obj;
                    j2 = jLongValue2;
                }
                z270VarP = this.r.P(ci40Var2, obj3);
                if (z270Var.a.equals(obj3)) {
                    z8 = z3;
                } else {
                    z8 = z3;
                }
                tg40VarN = ci40Var2.n(obj3, tg40Var2);
                if (!z2) {
                    if (z270Var.b()) {
                        tg40VarN.c(z270Var.b);
                    }
                    if (z270VarP.b()) {
                        tg40VarN.c(-1);
                    }
                }
                if (true == z8) {
                    z270VarP = z270Var;
                }
                if (z270VarP.b()) {
                    if (z270VarP.equals(z270Var)) {
                        jLongValue2 = at60Var.r;
                    } else {
                        ci40Var2.n(z270VarP.a, tg40Var2);
                        i2 = z270VarP.c;
                        int i14 = z270VarP.b;
                        tg40Var2.getClass();
                        eq30VarA = k740.b.a(i14);
                        r4 = z3;
                        while (true) {
                            iArr = eq30VarA.d;
                            if (r4 < iArr.length) {
                                break;
                            } else {
                                break;
                            }
                            r4++;
                        }
                        if (i2 == r4) {
                            k740 k740Var2 = k740.b;
                        }
                        jLongValue2 = 0;
                    }
                }
                jT = jLongValue2;
                j3 = j2;
                z270Var2 = z270VarP;
                z9 = z4;
                r8 = z6;
                ci40Var3 = ci40Var2;
            }
            z2 = true;
            if (at60Var.b.b()) {
                jLongValue = at60Var.c;
            } else {
                jLongValue = at60Var.c;
            }
            obj = obj7;
            nh40Var = this.l;
            if (zq60Var2 != null) {
                z270Var = z270Var6;
                pairA = a(ci40Var, zq60Var2, i10, z15, nh40Var, tg40Var3);
                if (pairA == null) {
                    iG3 = ci40Var.g(z15);
                    jLongValue3 = jLongValue;
                    z10 = false;
                    z11 = false;
                    z12 = true;
                } else {
                    j4 = zq60Var2.c;
                    obj4 = pairA.first;
                    if (j4 == j) {
                        iG3 = ci40Var.n(obj4, tg40Var3).c;
                        jLongValue3 = jLongValue;
                        z10 = false;
                    } else {
                        jLongValue3 = ((Long) pairA.second).longValue();
                        obj = obj4;
                        iG3 = -1;
                        z10 = true;
                    }
                    if (at60Var.e == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = false;
                }
                iG = iG3;
                z6 = z10;
                z4 = z11;
                z5 = z12;
                z3 = false;
                jLongValue = jLongValue3;
                tg40Var = tg40Var3;
            } else {
                z270Var = z270Var6;
                if (at60Var.a.o()) {
                    iG = ci40Var.g(z15);
                    tg40Var = tg40Var3;
                    jLongValue = jLongValue;
                    i = -1;
                    z3 = false;
                    z4 = false;
                    z5 = false;
                    z6 = false;
                } else {
                    if (ci40Var.a(obj) == -1) {
                        tg40Var = tg40Var3;
                        z3 = false;
                        iP = P(nh40Var, tg40Var, i10, z15, obj, at60Var.a, ci40Var);
                        nh40Var = nh40Var;
                        obj = obj;
                        if (iP == -1) {
                            iG2 = ci40Var.g(z15);
                            z7 = true;
                        } else {
                            iG2 = iP;
                            z7 = false;
                        }
                        z5 = z7;
                        iG = iG2;
                        z4 = false;
                        z6 = false;
                    } else {
                        tg40Var = tg40Var3;
                        z3 = false;
                        if (jLongValue == j) {
                            iG = ci40Var.n(obj, tg40Var).c;
                            z4 = false;
                            z5 = false;
                            z6 = false;
                        } else if (z2) {
                            at60Var.a.n(z270Var.a, tg40Var);
                            if (at60Var.a.e(tg40Var.c, nh40Var, 0L).k == at60Var.a.a(z270Var.a)) {
                                Pair pairL4 = ci40Var.l(nh40Var, tg40Var, ci40Var.n(obj, tg40Var).c, jLongValue);
                                nh40Var = nh40Var;
                                tg40Var = tg40Var;
                                obj2 = pairL4.first;
                                jLongValue = ((Long) pairL4.second).longValue();
                            } else {
                                obj2 = obj;
                                jLongValue = jLongValue;
                            }
                            obj = obj2;
                            z4 = false;
                            z5 = false;
                            iG = -1;
                            i = -1;
                            z6 = true;
                        } else {
                            jLongValue = jLongValue;
                            z4 = false;
                            z5 = false;
                            z6 = false;
                            iG = -1;
                        }
                    }
                    i = -1;
                }
                if (iG != i) {
                    tg40Var2 = tg40Var;
                    int i15 = iG;
                    ci40 ci40Var7 = ci40Var;
                    Pair pairL5 = ci40Var7.l(nh40Var, tg40Var2, i15, -9223372036854775807L);
                    Object obj10 = pairL5.first;
                    jLongValue2 = ((Long) pairL5.second).longValue();
                    obj3 = obj10;
                    j2 = j;
                    ci40Var2 = ci40Var7;
                } else {
                    ci40Var2 = ci40Var;
                    jLongValue2 = jLongValue;
                    tg40Var2 = tg40Var;
                    obj3 = obj;
                    j2 = jLongValue2;
                }
                z270VarP = this.r.P(ci40Var2, obj3);
                if (z270Var.a.equals(obj3)) {
                    z8 = z3;
                } else {
                    z8 = z3;
                }
                tg40VarN = ci40Var2.n(obj3, tg40Var2);
                if (!z2) {
                    if (z270Var.b()) {
                        tg40VarN.c(z270Var.b);
                    }
                    if (z270VarP.b()) {
                        tg40VarN.c(-1);
                    }
                }
                if (true == z8) {
                    z270VarP = z270Var;
                }
                if (z270VarP.b()) {
                    if (z270VarP.equals(z270Var)) {
                        jLongValue2 = at60Var.r;
                    } else {
                        ci40Var2.n(z270VarP.a, tg40Var2);
                        i2 = z270VarP.c;
                        int i16 = z270VarP.b;
                        tg40Var2.getClass();
                        eq30VarA = k740.b.a(i16);
                        r4 = z3;
                        while (true) {
                            iArr = eq30VarA.d;
                            if (r4 < iArr.length) {
                                break;
                                break;
                            } else {
                                break;
                                break;
                            }
                            r4++;
                        }
                        if (i2 == r4) {
                            k740 k740Var3 = k740.b;
                        }
                        jLongValue2 = 0;
                    }
                }
                jT = jLongValue2;
                j3 = j2;
                z270Var2 = z270VarP;
                z9 = z4;
                r8 = z6;
                ci40Var3 = ci40Var2;
            }
            i = -1;
            if (iG != i) {
                tg40Var2 = tg40Var;
                int i17 = iG;
                ci40 ci40Var8 = ci40Var;
                Pair pairL6 = ci40Var8.l(nh40Var, tg40Var2, i17, -9223372036854775807L);
                Object obj11 = pairL6.first;
                jLongValue2 = ((Long) pairL6.second).longValue();
                obj3 = obj11;
                j2 = j;
                ci40Var2 = ci40Var8;
            } else {
                ci40Var2 = ci40Var;
                jLongValue2 = jLongValue;
                tg40Var2 = tg40Var;
                obj3 = obj;
                j2 = jLongValue2;
            }
            z270VarP = this.r.P(ci40Var2, obj3);
            if (z270Var.a.equals(obj3)) {
                z8 = z3;
            } else {
                z8 = z3;
            }
            tg40VarN = ci40Var2.n(obj3, tg40Var2);
            if (!z2) {
                if (z270Var.b()) {
                    tg40VarN.c(z270Var.b);
                }
                if (z270VarP.b()) {
                    tg40VarN.c(-1);
                }
            }
            if (true == z8) {
                z270VarP = z270Var;
            }
            if (z270VarP.b()) {
                if (z270VarP.equals(z270Var)) {
                    jLongValue2 = at60Var.r;
                } else {
                    ci40Var2.n(z270VarP.a, tg40Var2);
                    i2 = z270VarP.c;
                    int i18 = z270VarP.b;
                    tg40Var2.getClass();
                    eq30VarA = k740.b.a(i18);
                    r4 = z3;
                    while (true) {
                        iArr = eq30VarA.d;
                        if (r4 < iArr.length) {
                            break;
                            break;
                        } else {
                            break;
                            break;
                        }
                        r4++;
                    }
                    if (i2 == r4) {
                        k740 k740Var4 = k740.b;
                    }
                    jLongValue2 = 0;
                }
            }
            jT = jLongValue2;
            j3 = j2;
            z270Var2 = z270VarP;
            z9 = z4;
            r8 = z6;
            ci40Var3 = ci40Var2;
        }
        boolean z16 = (this.y.b.equals(z270Var2) && jT == this.y.r) ? z3 : true;
        char c = 2;
        if (z5) {
            try {
                z13 = true;
                if (this.y.e != 1) {
                    i4 = 4;
                    try {
                        A(4);
                    } catch (Throwable th) {
                        th = th;
                        z14 = z13;
                        i5 = i4;
                        i6 = 2;
                        z270Var3 = z270Var2;
                        zq60Var = null;
                        r3 = r8;
                        r11 = ci40Var3;
                        at60 at60Var2 = this.y;
                        ci40 ci40Var9 = at60Var2.a;
                        z270 z270Var7 = at60Var2.b;
                        if (z14 != r3) {
                            j5 = j;
                        } else {
                            j5 = jT;
                        }
                        z270Var4 = z270Var3;
                        H(r11, z270Var4, ci40Var9, z270Var7, j5, false);
                        if (z16) {
                            at60 at60Var3 = this.y;
                            obj5 = at60Var3.b.a;
                            ci40 ci40Var10 = at60Var3.a;
                            if (z16) {
                                z14 = z3;
                            } else {
                                z14 = z3;
                            }
                            long j7 = this.y.d;
                            if (r11.a(obj5) == -1) {
                                i7 = i5;
                            } else {
                                i7 = 3;
                            }
                            this.y = b(z270Var4, jT, j3, j7, z14, i7);
                        } else {
                            at60 at60Var4 = this.y;
                            obj5 = at60Var4.b.a;
                            ci40 ci40Var11 = at60Var4.a;
                            if (z16) {
                                z14 = z3;
                            } else {
                                z14 = z3;
                            }
                            long j8 = this.y.d;
                            if (r11.a(obj5) == -1) {
                                i7 = i5;
                            } else {
                                i7 = 3;
                            }
                            this.y = b(z270Var4, jT, j3, j8, z14, i7);
                        }
                        u();
                        w(r11, this.y.a);
                        this.y = this.y.f(r11);
                        if (!r11.o()) {
                            this.K = zq60Var;
                        }
                        i(z3);
                        this.i.c(i6);
                        throw th;
                    }
                } else {
                    i4 = 4;
                }
                t(z3, z3, z3, true);
            } catch (Throwable th2) {
                th = th2;
                z13 = true;
                i4 = 4;
                z14 = z13;
                i5 = i4;
                i6 = 2;
                z270Var3 = z270Var2;
                zq60Var = null;
                r3 = r8;
                r11 = ci40Var3;
                at60 at60Var5 = this.y;
                ci40 ci40Var12 = at60Var5.a;
                z270 z270Var8 = at60Var5.b;
                if (z14 != r3) {
                    j5 = j;
                } else {
                    j5 = jT;
                }
                z270Var4 = z270Var3;
                H(r11, z270Var4, ci40Var12, z270Var8, j5, false);
                if (z16) {
                    at60 at60Var6 = this.y;
                    obj5 = at60Var6.b.a;
                    ci40 ci40Var13 = at60Var6.a;
                    if (z16) {
                        z14 = z3;
                    } else {
                        z14 = z3;
                    }
                    long j9 = this.y.d;
                    if (r11.a(obj5) == -1) {
                        i7 = i5;
                    } else {
                        i7 = 3;
                    }
                    this.y = b(z270Var4, jT, j3, j9, z14, i7);
                } else {
                    at60 at60Var7 = this.y;
                    obj5 = at60Var7.b.a;
                    ci40 ci40Var14 = at60Var7.a;
                    if (z16) {
                        z14 = z3;
                    } else {
                        z14 = z3;
                    }
                    long j10 = this.y.d;
                    if (r11.a(obj5) == -1) {
                        i7 = i5;
                    } else {
                        i7 = 3;
                    }
                    this.y = b(z270Var4, jT, j3, j10, z14, i7);
                }
                u();
                w(r11, this.y.a);
                this.y = this.y.f(r11);
                if (!r11.o()) {
                    this.K = zq60Var;
                }
                i(z3);
                this.i.c(i6);
                throw th;
            }
        } else {
            z13 = true;
            i4 = 4;
        }
        y1t[] y1tVarArr = this.b;
        for (?? r12 = z3; r12 < c; r12++) {
            try {
                y1t y1tVar = y1tVarArr[r12];
                gm60 gm60Var = (gm60) y1tVar.e;
                ci40 ci40Var15 = gm60Var.q;
                int i19 = vi50.a;
                if (!ci40Var15.equals(ci40Var3)) {
                    gm60Var.q = ci40Var3;
                }
                gm60 gm60Var2 = (gm60) y1tVar.f;
                if (gm60Var2 != null && !gm60Var2.q.equals(ci40Var3)) {
                    gm60Var2.q = ci40Var3;
                }
                c = 2;
            } catch (Throwable th3) {
                th = th3;
                i5 = i4;
                z14 = true;
                i6 = 2;
                z270Var3 = z270Var2;
                zq60Var = null;
                r3 = r8;
                r11 = ci40Var3;
                at60 at60Var8 = this.y;
                ci40 ci40Var16 = at60Var8.a;
                z270 z270Var9 = at60Var8.b;
                if (z14 != r3) {
                    j5 = j;
                } else {
                    j5 = jT;
                }
                z270Var4 = z270Var3;
                H(r11, z270Var4, ci40Var16, z270Var9, j5, false);
                if (z16) {
                    at60 at60Var9 = this.y;
                    obj5 = at60Var9.b.a;
                    ci40 ci40Var17 = at60Var9.a;
                    if (z16) {
                        z14 = z3;
                    } else {
                        z14 = z3;
                    }
                    long j11 = this.y.d;
                    if (r11.a(obj5) == -1) {
                        i7 = i5;
                    } else {
                        i7 = 3;
                    }
                    this.y = b(z270Var4, jT, j3, j11, z14, i7);
                } else {
                    at60 at60Var10 = this.y;
                    obj5 = at60Var10.b.a;
                    ci40 ci40Var18 = at60Var10.a;
                    if (z16) {
                        z14 = z3;
                    } else {
                        z14 = z3;
                    }
                    long j12 = this.y.d;
                    if (r11.a(obj5) == -1) {
                        i7 = i5;
                    } else {
                        i7 = 3;
                    }
                    this.y = b(z270Var4, jT, j3, j12, z14, i7);
                }
                u();
                w(r11, this.y.a);
                this.y = this.y.f(r11);
                if (!r11.o()) {
                    this.K = zq60Var;
                }
                i(z3);
                this.i.c(i6);
                throw th;
            }
        }
        try {
            if (z16) {
                i5 = i4;
                r25 = r8;
                i8 = 2;
                r8 = ci40Var3;
                r28 = r25;
                if (r8.o()) {
                    z270Var3 = z270Var2;
                    r27 = r28;
                } else {
                    try {
                        for (ls60 ls60Var2 = (ls60) this.r.l; ls60Var2 != null; ls60Var2 = ls60Var2.m) {
                            if (ls60Var2.g.a.equals(z270Var2)) {
                                ns60 ns60VarO = this.r.O(r8, ls60Var2.g);
                                ls60Var2.g = ns60VarO;
                                y270 y270Var = ls60Var2.a;
                                if (y270Var instanceof i270) {
                                    long j13 = ns60VarO.d;
                                    if (j13 == j) {
                                        j13 = Long.MIN_VALUE;
                                    }
                                    ((i270) y270Var).f = j13;
                                }
                            }
                        }
                        xqk xqkVar = this.r;
                        z270Var3 = z270Var2;
                        long j14 = jT;
                        try {
                            jT = T(z270Var3, j14, ((ls60) xqkVar.l) != ((ls60) xqkVar.m) ? true : z3, z9);
                            r27 = r25;
                        } catch (Throwable th4) {
                            th = th4;
                            jT = j14;
                            r10 = r8;
                            r26 = r25;
                            r5 = r26;
                            i6 = i8;
                            z14 = true;
                            zq60Var = null;
                            r9 = r10;
                            r11 = r9;
                            r3 = r5;
                            at60 at60Var11 = this.y;
                            ci40 ci40Var19 = at60Var11.a;
                            z270 z270Var10 = at60Var11.b;
                            if (z14 != r3) {
                                j5 = j;
                            } else {
                                j5 = jT;
                            }
                            z270Var4 = z270Var3;
                            H(r11, z270Var4, ci40Var19, z270Var10, j5, false);
                            if (z16) {
                                at60 at60Var12 = this.y;
                                obj5 = at60Var12.b.a;
                                ci40 ci40Var110 = at60Var12.a;
                                if (z16) {
                                    z14 = z3;
                                } else {
                                    z14 = z3;
                                }
                                long j15 = this.y.d;
                                if (r11.a(obj5) == -1) {
                                    i7 = i5;
                                } else {
                                    i7 = 3;
                                }
                                this.y = b(z270Var4, jT, j3, j15, z14, i7);
                            } else {
                                at60 at60Var13 = this.y;
                                obj5 = at60Var13.b.a;
                                ci40 ci40Var111 = at60Var13.a;
                                if (z16) {
                                    z14 = z3;
                                } else {
                                    z14 = z3;
                                }
                                long j16 = this.y.d;
                                if (r11.a(obj5) == -1) {
                                    i7 = i5;
                                } else {
                                    i7 = 3;
                                }
                                this.y = b(z270Var4, jT, j3, j16, z14, i7);
                            }
                            u();
                            w(r11, this.y.a);
                            this.y = this.y.f(r11);
                            if (!r11.o()) {
                                this.K = zq60Var;
                            }
                            i(z3);
                            this.i.c(i6);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        z270Var3 = z270Var2;
                        r10 = r8;
                        r26 = r25;
                        r5 = r26;
                        i6 = i8;
                        z14 = true;
                        zq60Var = null;
                        r9 = r10;
                        r11 = r9;
                        r3 = r5;
                        at60 at60Var14 = this.y;
                        ci40 ci40Var112 = at60Var14.a;
                        z270 z270Var11 = at60Var14.b;
                        if (z14 != r3) {
                            j5 = j;
                        } else {
                            j5 = jT;
                        }
                        z270Var4 = z270Var3;
                        H(r11, z270Var4, ci40Var112, z270Var11, j5, false);
                        if (z16) {
                            at60 at60Var15 = this.y;
                            obj5 = at60Var15.b.a;
                            ci40 ci40Var113 = at60Var15.a;
                            if (z16) {
                                z14 = z3;
                            } else {
                                z14 = z3;
                            }
                            long j17 = this.y.d;
                            if (r11.a(obj5) == -1) {
                                i7 = i5;
                            } else {
                                i7 = 3;
                            }
                            this.y = b(z270Var4, jT, j3, j17, z14, i7);
                        } else {
                            at60 at60Var16 = this.y;
                            obj5 = at60Var16.b.a;
                            ci40 ci40Var114 = at60Var16.a;
                            if (z16) {
                                z14 = z3;
                            } else {
                                z14 = z3;
                            }
                            long j18 = this.y.d;
                            if (r11.a(obj5) == -1) {
                                i7 = i5;
                            } else {
                                i7 = 3;
                            }
                            this.y = b(z270Var4, jT, j3, j18, z14, i7);
                        }
                        u();
                        w(r11, this.y.a);
                        this.y = this.y.f(r11);
                        if (!r11.o()) {
                            this.K = zq60Var;
                        }
                        i(z3);
                        this.i.c(i6);
                        throw th;
                    }
                }
                at60 at60Var17 = this.y;
                ci40 ci40Var20 = at60Var17.a;
                z270 z270Var12 = at60Var17.b;
                if (1 != r27) {
                    j6 = j;
                } else {
                    j6 = jT;
                }
                z270Var5 = z270Var3;
                H(ci40Var, z270Var5, ci40Var20, z270Var12, j6, false);
                if (z16) {
                    at60 at60Var18 = this.y;
                    obj6 = at60Var18.b.a;
                    ci40 ci40Var21 = at60Var18.a;
                    if (z16) {
                    }
                    long j19 = this.y.d;
                    if (ci40Var.a(obj6) == -1) {
                        i9 = i5;
                    } else {
                        i9 = 3;
                    }
                    this.y = b(z270Var5, jT, j3, j19, z, i9);
                } else {
                    at60 at60Var19 = this.y;
                    obj6 = at60Var19.b.a;
                    ci40 ci40Var22 = at60Var19.a;
                    if (z16) {
                    }
                    long j110 = this.y.d;
                    if (ci40Var.a(obj6) == -1) {
                        i9 = i5;
                    } else {
                        i9 = 3;
                    }
                    this.y = b(z270Var5, jT, j3, j110, z, i9);
                }
                u();
                w(r2, this.y.a);
                this.y = this.y.f(r2);
                if (!ci40Var.o()) {
                    this.K = null;
                }
                i(z3);
                this.i.c(i8);
                return;
            }
            try {
                ls60 ls60Var3 = (ls60) this.r.m;
                try {
                    int i20 = i4;
                    try {
                        i5 = i20;
                        r25 = r8;
                        try {
                            int iJ = this.r.J(ci40Var, this.L, ls60Var3 == null ? 0L : R(ls60Var3), (!K() || (ls60Var = (ls60) this.r.n) == null) ? 0L : R(ls60Var));
                            r9 = ci40Var;
                            if ((iJ & 1) != 0) {
                                try {
                                    y(z3);
                                    z270Var3 = z270Var2;
                                    i8 = 2;
                                    r27 = r25;
                                } catch (Throwable th6) {
                                    th = th6;
                                    z270Var3 = z270Var2;
                                    r5 = r25 == true ? 1 : 0;
                                    z14 = true;
                                    zq60Var = null;
                                    i6 = 2;
                                }
                            } else {
                                i8 = 2;
                                r28 = r25;
                                if ((iJ & 2) != 0) {
                                    c();
                                    r28 = r25;
                                }
                                z270Var3 = z270Var2;
                                r27 = r28;
                            }
                            at60 at60Var110 = this.y;
                            ci40 ci40Var23 = at60Var110.a;
                            z270 z270Var13 = at60Var110.b;
                            if (1 != r27) {
                                j6 = j;
                            } else {
                                j6 = jT;
                            }
                            z270Var5 = z270Var3;
                            H(ci40Var, z270Var5, ci40Var23, z270Var13, j6, false);
                            if (z16 || j3 != this.y.c) {
                                at60 at60Var111 = this.y;
                                obj6 = at60Var111.b.a;
                                ci40 ci40Var24 = at60Var111.a;
                                boolean z17 = (z16 || !z || ci40Var24.o() || ci40Var24.n(obj6, this.m).e) ? z3 : true;
                                long j111 = this.y.d;
                                if (ci40Var.a(obj6) == -1) {
                                    i9 = i5;
                                } else {
                                    i9 = 3;
                                }
                                this.y = b(z270Var5, jT, j3, j111, z17, i9);
                            }
                            u();
                            w(r2, this.y.a);
                            this.y = this.y.f(r2);
                            if (!ci40Var.o()) {
                                this.K = null;
                            }
                            i(z3);
                            this.i.c(i8);
                            return;
                        } catch (Throwable th7) {
                            th = th7;
                            r8 = ci40Var;
                            i8 = 2;
                            z270Var3 = z270Var2;
                            r10 = r8;
                            r26 = r25;
                            r5 = r26;
                            i6 = i8;
                            z14 = true;
                            zq60Var = null;
                            r9 = r10;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        i5 = i20;
                        r25 = r8;
                        i8 = 2;
                        r8 = ci40Var;
                        z270Var3 = z270Var2;
                        r10 = r8;
                        r26 = r25;
                        r5 = r26;
                        i6 = i8;
                        z14 = true;
                        zq60Var = null;
                        r9 = r10;
                        r11 = r9;
                        r3 = r5;
                        at60 at60Var112 = this.y;
                        ci40 ci40Var115 = at60Var112.a;
                        z270 z270Var14 = at60Var112.b;
                        if (z14 != r3) {
                            j5 = j;
                        } else {
                            j5 = jT;
                        }
                        z270Var4 = z270Var3;
                        H(r11, z270Var4, ci40Var115, z270Var14, j5, false);
                        if (z16) {
                            at60 at60Var113 = this.y;
                            obj5 = at60Var113.b.a;
                            ci40 ci40Var116 = at60Var113.a;
                            if (z16) {
                                z14 = z3;
                            } else {
                                z14 = z3;
                            }
                            long j112 = this.y.d;
                            if (r11.a(obj5) == -1) {
                                i7 = i5;
                            } else {
                                i7 = 3;
                            }
                            this.y = b(z270Var4, jT, j3, j112, z14, i7);
                        } else {
                            at60 at60Var114 = this.y;
                            obj5 = at60Var114.b.a;
                            ci40 ci40Var117 = at60Var114.a;
                            if (z16) {
                                z14 = z3;
                            } else {
                                z14 = z3;
                            }
                            long j113 = this.y.d;
                            if (r11.a(obj5) == -1) {
                                i7 = i5;
                            } else {
                                i7 = 3;
                            }
                            this.y = b(z270Var4, jT, j3, j113, z14, i7);
                        }
                        u();
                        w(r11, this.y.a);
                        this.y = this.y.f(r11);
                        if (!r11.o()) {
                            this.K = zq60Var;
                        }
                        i(z3);
                        this.i.c(i6);
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    i5 = i4;
                }
            } catch (Throwable th10) {
                th = th10;
                i5 = i4;
                r25 = r8;
                i8 = 2;
                r8 = ci40Var3;
            }
        } catch (Throwable th11) {
            th = th11;
        }
        r11 = r9;
        r3 = r5;
        at60 at60Var115 = this.y;
        ci40 ci40Var118 = at60Var115.a;
        z270 z270Var15 = at60Var115.b;
        if (z14 != r3) {
            j5 = j;
        } else {
            j5 = jT;
        }
        z270Var4 = z270Var3;
        H(r11, z270Var4, ci40Var118, z270Var15, j5, false);
        if (z16 || j3 != this.y.c) {
            at60 at60Var116 = this.y;
            obj5 = at60Var116.b.a;
            ci40 ci40Var119 = at60Var116.a;
            if (z16 || !z || ci40Var119.o() || ci40Var119.n(obj5, this.m).e) {
                z14 = z3;
            }
            long j114 = this.y.d;
            if (r11.a(obj5) == -1) {
                i7 = i5;
            } else {
                i7 = 3;
            }
            this.y = b(z270Var4, jT, j3, j114, z14, i7);
        } else {
            zq60Var = zq60Var;
        }
        u();
        w(r11, this.y.a);
        this.y = this.y.f(r11);
        if (!r11.o()) {
            this.K = zq60Var;
        }
        i(z3);
        this.i.c(i6);
        throw th;
    }

    public final void l(ra40 ra40Var, float f, boolean z, boolean z2) {
        ra40 ra40Var2;
        int i;
        if (z) {
            if (z2) {
                this.z.b(1);
            }
            at60 at60Var = this.y;
            at60 at60Var2 = new at60(at60Var.a, at60Var.b, at60Var.c, at60Var.d, at60Var.e, at60Var.f, at60Var.g, at60Var.h, at60Var.i, at60Var.j, at60Var.k, at60Var.l, at60Var.m, at60Var.n, ra40Var, at60Var.p, at60Var.q, at60Var.r, at60Var.s);
            ra40Var2 = ra40Var;
            this.y = at60Var2;
        } else {
            ra40Var2 = ra40Var;
        }
        float f2 = ra40Var2.a;
        ls60 ls60Var = (ls60) this.r.l;
        while (true) {
            i = 0;
            if (ls60Var == null) {
                break;
            }
            b670[] b670VarArr = (b670[]) ls60Var.o.f;
            int length = b670VarArr.length;
            while (i < length) {
                b670 b670Var = b670VarArr[i];
                i++;
            }
            ls60Var = ls60Var.m;
        }
        y1t[] y1tVarArr = this.b;
        while (i < 2) {
            y1t y1tVar = y1tVarArr[i];
            float f3 = ra40Var2.a;
            ((gm60) y1tVar.e).l(f, f3);
            gm60 gm60Var = (gm60) y1tVar.f;
            if (gm60Var != null) {
                gm60Var.l(f, f3);
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00e4  */
    public final void m() {
        boolean zD;
        boolean z;
        long j = -9223372036854775807L;
        if (O((ls60) this.r.o)) {
            ls60 ls60Var = (ls60) this.r.o;
            long jS = S(!ls60Var.e ? 0L : ls60Var.a.i());
            Object obj = this.r.l;
            long j2 = N(this.y.a, ls60Var.g.a) ? this.V.h : -9223372036854775807L;
            ix60 ix60Var = this.t;
            ci40 ci40Var = this.y.a;
            float f = this.o.i().a;
            boolean z2 = this.y.l;
            kr60 kr60Var = new kr60(ix60Var, jS, f, this.D, j2);
            zD = this.g.d(kr60Var);
            ls60 ls60Var2 = (ls60) this.r.l;
            if (!zD && ls60Var2.e && jS < 500000 && this.n > 0) {
                ls60Var2.a.e(this.y.r);
                zD = this.g.d(kr60Var);
            }
        } else {
            zD = false;
        }
        this.F = zD;
        if (zD) {
            ls60 ls60Var3 = (ls60) this.r.o;
            ls60Var3.getClass();
            l2j l2jVar = new l2j();
            l2jVar.a = this.L - ls60Var3.p;
            float f2 = this.o.i().a;
            i150.d(f2 > 0.0f || f2 == -3.4028235E38f);
            l2jVar.b = f2;
            long j3 = this.E;
            if (j3 < 0) {
                if (j3 != -9223372036854775807L) {
                    z = false;
                    j = j3;
                }
                i150.d(z);
                l2jVar.c = j;
                hs60 hs60Var = new hs60(l2jVar);
                i150.f(ls60Var3.m == null);
                ls60Var3.a.h(hs60Var);
            } else {
                j = j3;
            }
            z = true;
            i150.d(z);
            l2jVar.c = j;
            hs60 hs60Var2 = new hs60(l2jVar);
            i150.f(ls60Var3.m == null);
            ls60Var3.a.h(hs60Var2);
        }
        E();
    }

    @Override // defpackage.x270
    public final void n(y270 y270Var) {
        this.i.a(8, y270Var).a();
    }

    public final void o() {
        boolean z;
        xqk xqkVar = this.r;
        xqkVar.R();
        ls60 ls60Var = (ls60) xqkVar.p;
        if (ls60Var != null) {
            y270 y270Var = ls60Var.a;
            if ((!ls60Var.d || ls60Var.e) && !y270Var.s()) {
                ci40 ci40Var = this.y.a;
                if (ls60Var.e) {
                    y270Var.g();
                }
                if (this.g.e()) {
                    if (!ls60Var.d) {
                        long j = ls60Var.g.b;
                        ls60Var.d = true;
                        y270Var.d(this, j);
                        return;
                    }
                    l2j l2jVar = new l2j();
                    l2jVar.a = this.L - ls60Var.p;
                    float f = this.o.i().a;
                    i150.d(f > 0.0f || f == -3.4028235E38f);
                    l2jVar.b = f;
                    long j2 = this.E;
                    if (j2 >= 0) {
                        z = true;
                    } else if (j2 == -9223372036854775807L) {
                        z = true;
                        j2 = -9223372036854775807L;
                    } else {
                        z = false;
                    }
                    i150.d(z);
                    l2jVar.c = j2;
                    hs60 hs60Var = new hs60(l2jVar);
                    i150.f(ls60Var.m == null);
                    y270Var.h(hs60Var);
                }
            }
        }
    }

    public final void p() {
        s2b s2bVar = this.z;
        at60 at60Var = this.y;
        boolean z = s2bVar.a | (((at60) s2bVar.e) != at60Var);
        s2bVar.a = z;
        s2bVar.e = at60Var;
        if (z) {
            fq60 fq60Var = (fq60) this.U.b;
            fq60Var.l.b(new z250(fq60Var, s2bVar, HttpConstants.CR));
            this.z = new s2b(this.y);
        }
    }

    public final void q(int i) {
        y1t y1tVar = this.b[i];
        try {
            ls60 ls60Var = (ls60) this.r.l;
            if (ls60Var == null) {
                throw null;
            }
            gm60 gm60VarU = y1tVar.u(ls60Var);
            gm60VarU.getClass();
            o470 o470Var = gm60VarU.j;
            o470Var.getClass();
            o470Var.k();
        } catch (IOException | RuntimeException e) {
            byte b = ((gm60) y1tVar.e).c;
            throw e;
        }
    }

    public final void r(int i, boolean z) {
        boolean[] zArr = this.d;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.v.b(new xw3(this, i, z));
        }
    }

    public final void s() {
        int i;
        float f = this.o.i().a;
        xqk xqkVar = this.r;
        ls60 ls60Var = (ls60) xqkVar.l;
        ls60 ls60Var2 = (ls60) xqkVar.m;
        zez zezVar = null;
        ls60 ls60Var3 = ls60Var;
        boolean z = true;
        while (ls60Var3 != null && ls60Var3.e) {
            zez zezVarD = ls60Var3.d(this.y.a);
            zez zezVar2 = ls60Var3 == ((ls60) this.r.l) ? zezVarD : zezVar;
            zez zezVar3 = ls60Var3.o;
            boolean z2 = false;
            if (zezVar3 != null) {
                if (((b670[]) zezVar3.f).length == ((b670[]) zezVarD.f).length) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= ((b670[]) zezVarD.f).length) {
                            if (ls60Var3 != ls60Var2) {
                                z2 = true;
                            }
                            z &= z2;
                            ls60Var3 = ls60Var3.m;
                            zezVar = zezVar2;
                        } else if (zezVarD.I(zezVar3, i2)) {
                            i2++;
                        }
                    }
                }
            }
            xqk xqkVar2 = this.r;
            if (z) {
                ls60 ls60Var4 = (ls60) xqkVar2.l;
                int I = xqkVar2.I(ls60Var4) & 1;
                boolean[] zArr = new boolean[2];
                zezVar2.getClass();
                long jA = ls60Var4.a(zezVar2, this.y.r, 1 == I, zArr);
                at60 at60Var = this.y;
                boolean z3 = (at60Var.e == 4 || jA == at60Var.r) ? false : true;
                at60 at60Var2 = this.y;
                i = 2;
                this.y = b(at60Var2.b, jA, at60Var2.c, at60Var2.d, z3, 5);
                if (z3) {
                    v(jA);
                }
                c();
                boolean[] zArr2 = new boolean[2];
                int i3 = 0;
                while (true) {
                    y1t[] y1tVarArr = this.b;
                    if (i3 >= 2) {
                        break;
                    }
                    int iA = y1tVarArr[i3].A();
                    zArr2[i3] = this.b[i3].r();
                    y1t y1tVar = this.b[i3];
                    o470 o470Var = ls60Var4.c[i3];
                    jx2 jx2Var = this.o;
                    long j = this.L;
                    boolean z4 = zArr[i3];
                    gm60 gm60Var = (gm60) y1tVar.e;
                    if (y1t.y(gm60Var)) {
                        if (o470Var != gm60Var.j) {
                            y1tVar.v(gm60Var, jx2Var);
                        } else if (z4) {
                            gm60Var.o = false;
                            gm60Var.m = j;
                            gm60Var.n = j;
                            gm60Var.B(j, false);
                        }
                    }
                    gm60 gm60Var2 = (gm60) y1tVar.f;
                    if (gm60Var2 != null && y1t.y(gm60Var2)) {
                        if (o470Var != gm60Var2.j) {
                            y1tVar.v(gm60Var2, jx2Var);
                        } else if (z4) {
                            gm60Var2.o = false;
                            gm60Var2.m = j;
                            gm60Var2.n = j;
                            gm60Var2.B(j, false);
                        }
                    }
                    if (iA - this.b[i3].A() > 0) {
                        r(i3, false);
                    }
                    this.J -= iA - this.b[i3].A();
                    i3++;
                }
                g(zArr2, this.L);
                ls60Var4.h = true;
            } else {
                i = 2;
                xqkVar2.I(ls60Var3);
                if (ls60Var3.e) {
                    long jMax = Math.max(ls60Var3.g.b, this.L - ls60Var3.p);
                    if (this.w && K() && ((ls60) this.r.n) == ls60Var3) {
                        c();
                    }
                    ls60Var3.a(zezVarD, jMax, false, new boolean[2]);
                }
            }
            i(true);
            if (this.y.e != 4) {
                m();
                G();
                this.i.c(i);
                return;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b0 A[PHI: r2 r7 r9
  0x00b0: PHI (r2v2 z270) = (r2v1 z270), (r2v18 z270) binds: [B:30:0x0086, B:32:0x00ab] A[DONT_GENERATE, DONT_INLINE]
  0x00b0: PHI (r7v4 long) = (r7v3 long), (r7v10 long) binds: [B:30:0x0086, B:32:0x00ab] A[DONT_GENERATE, DONT_INLINE]
  0x00b0: PHI (r9v2 long) = (r9v1 long), (r9v12 long) binds: [B:30:0x0086, B:32:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x0110  */
    public final void t(boolean z, boolean z2, boolean z3, boolean z4) {
        long j;
        boolean z5;
        ci40 ci40Var;
        z270 z270Var;
        List list;
        this.i.a.removeMessages(2);
        this.P = null;
        I(false, true);
        jx2 jx2Var = this.o;
        jx2Var.d = false;
        a2x a2xVar = (a2x) jx2Var.e;
        if (a2xVar.b) {
            a2xVar.g(a2xVar.b());
            a2xVar.b = false;
        }
        this.L = 1000000000000L;
        try {
            d();
        } catch (zzhs | RuntimeException e) {
            uwm.R("ExoPlayerImplInternal", "Disable failed.", e);
        }
        if (z) {
            y1t[] y1tVarArr = this.b;
            for (int i = 0; i < 2; i++) {
                try {
                    y1tVarArr[i].C();
                } catch (RuntimeException e2) {
                    uwm.R("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.J = 0;
        at60 at60Var = this.y;
        z270 z270Var2 = at60Var.b;
        long jLongValue = at60Var.r;
        if (this.y.b.b()) {
            j = this.y.c;
        } else {
            at60 at60Var2 = this.y;
            tg40 tg40Var = this.m;
            z270 z270Var3 = at60Var2.b;
            ci40 ci40Var2 = at60Var2.a;
            if (ci40Var2.o() || ci40Var2.n(z270Var3.a, tg40Var).e) {
                j = this.y.c;
            } else {
                j = this.y.r;
            }
        }
        if (z2) {
            this.K = null;
            Pair pairU = U(this.y.a);
            z270Var2 = (z270) pairU.first;
            jLongValue = ((Long) pairU.second).longValue();
            j = -9223372036854775807L;
            z5 = z270Var2.equals(this.y.b) ? false : true;
        }
        long j2 = jLongValue;
        long j3 = j;
        this.r.Q();
        this.F = false;
        ci40 ci40Var3 = this.y.a;
        if (z3 && (ci40Var3 instanceof ht60)) {
            ht60 ht60Var = (ht60) ci40Var3;
            q470 q470Var = (q470) this.s.m;
            ci40[] ci40VarArr = ht60Var.h;
            ci40[] ci40VarArr2 = new ci40[ci40VarArr.length];
            for (int i2 = 0; i2 < ci40VarArr.length; i2++) {
                ci40VarArr2[i2] = new gt60(ci40VarArr[i2]);
            }
            ht60 ht60Var2 = new ht60(ci40VarArr2, ht60Var.i, q470Var);
            if (z270Var2.b != -1) {
                ht60Var2.n(z270Var2.a, this.m);
                tg40 tg40Var2 = this.m;
                nh40 nh40Var = this.l;
                ht60Var2.e(tg40Var2.c, nh40Var, 0L);
                if (nh40Var.b()) {
                    z270Var = new z270(z270Var2.a, z270Var2.d);
                } else {
                    z270Var = z270Var2;
                }
            } else {
                z270Var = z270Var2;
            }
            ci40Var = ht60Var2;
        } else {
            ci40Var = ci40Var3;
            z270Var = z270Var2;
        }
        at60 at60Var3 = this.y;
        int i3 = at60Var3.e;
        zzhs zzhsVar = z4 ? null : at60Var3.f;
        e570 e570Var = z5 ? e570.d : at60Var3.h;
        zez zezVar = z5 ? this.f : at60Var3.i;
        if (z5) {
            m160 m160Var = o160.c;
            list = g260.f;
        } else {
            list = at60Var3.j;
        }
        this.y = new at60(ci40Var, z270Var, j3, j2, i3, zzhsVar, false, e570Var, zezVar, list, z270Var, at60Var3.l, at60Var3.m, at60Var3.n, at60Var3.o, j2, 0L, j2, 0L);
        if (z3) {
            this.r.S();
            ork orkVar = this.s;
            HashMap map = (HashMap) orkVar.h;
            for (xs60 xs60Var : map.values()) {
                try {
                    xs60Var.a.l(xs60Var.b);
                } catch (RuntimeException e3) {
                    uwm.R("MediaSourceList", "Failed to release child source.", e3);
                }
                v170 v170Var = xs60Var.a;
                ws60 ws60Var = xs60Var.c;
                v170Var.o(ws60Var);
                xs60Var.a.n(ws60Var);
            }
            map.clear();
            ((HashSet) orkVar.j).clear();
            orkVar.b = false;
        }
    }

    public final void u() {
        ls60 ls60Var = (ls60) this.r.l;
        boolean z = false;
        if (ls60Var != null && ls60Var.g.g && this.B) {
            z = true;
        }
        this.C = z;
    }

    public final void v(long j) {
        xqk xqkVar = this.r;
        ls60 ls60Var = (ls60) xqkVar.l;
        long j2 = j + (ls60Var == null ? 1000000000000L : ls60Var.p);
        this.L = j2;
        ((a2x) this.o.e).g(j2);
        for (int i = 0; i < 2; i++) {
            y1t y1tVar = this.b[i];
            long j3 = this.L;
            gm60 gm60VarU = y1tVar.u(ls60Var);
            if (gm60VarU != null) {
                gm60VarU.o = false;
                gm60VarU.m = j3;
                gm60VarU.n = j3;
                gm60VarU.B(j3, false);
            }
        }
        for (ls60 ls60Var2 = (ls60) xqkVar.l; ls60Var2 != null; ls60Var2 = ls60Var2.m) {
            for (b670 b670Var : (b670[]) ls60Var2.o.f) {
            }
        }
    }

    public final void w(ci40 ci40Var, ci40 ci40Var2) {
        if (ci40Var.o() && ci40Var2.o()) {
            return;
        }
        ArrayList arrayList = this.p;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            arrayList.get(size).getClass();
            rbc.f();
        }
    }

    public final void x(long j) {
        this.i.a.sendEmptyMessageAtTime(2, j + ((this.y.e != 3 || M()) ? W : 1000L));
    }

    public final void y(boolean z) {
        z270 z270Var = ((ls60) this.r.l).g.a;
        long jT = T(z270Var, this.y.r, true, false);
        if (jT != this.y.r) {
            at60 at60Var = this.y;
            this.y = b(z270Var, jT, at60Var.c, at60Var.d, z, 5);
        }
    }

    public final void z(int i, int i2, boolean z, boolean z2) {
        this.z.b(z2 ? 1 : 0);
        this.y = this.y.c(i2, i, z);
        I(false, false);
        for (ls60 ls60Var = (ls60) this.r.l; ls60Var != null; ls60Var = ls60Var.m) {
            for (b670 b670Var : (b670[]) ls60Var.o.f) {
            }
        }
        if (!M()) {
            D();
            G();
            return;
        }
        int i3 = this.y.e;
        ch50 ch50Var = this.i;
        if (i3 != 3) {
            if (i3 == 2) {
                ch50Var.c(2);
                return;
            }
            return;
        }
        jx2 jx2Var = this.o;
        jx2Var.d = true;
        a2x a2xVar = (a2x) jx2Var.e;
        if (!a2xVar.b) {
            a2xVar.d = SystemClock.elapsedRealtime();
            a2xVar.b = true;
        }
        B();
        ch50Var.c(2);
    }
}
