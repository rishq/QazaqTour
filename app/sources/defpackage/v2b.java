package defpackage;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import androidx.media3.common.util.StuckPlayerException;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.channel.SelectStrategy;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v2b implements Handler.Callback, tqk, mh20 {
    public static final long B1 = va20.c0(10000);
    public r0v A;
    public float A1;
    public boolean B;
    public boolean C;
    public u2b D;
    public int E;
    public ihq F;
    public s2b G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public long L;
    public boolean M;
    public int N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public int S;
    public u2b T;
    public long U;
    public long V;
    public int W;
    public boolean X;
    public ExoPlaybackException Y;
    public long Z;
    public final y1t[] b;
    public final f63[] c;
    public final boolean[] d;
    public final ds8 e;
    public final zez f;
    public final qo8 g;
    public final n3y h;
    public final jhq i;
    public y1b i1;
    public final Looper j;
    public final tuy k;
    public final suy l;
    public final long m;
    public final jx2 n;
    public final ArrayList o;
    public final d2b p;
    public final xqk q;
    public final ork r;
    public final oo8 s;
    public final tiq t;
    public final cl8 u;
    public final n3y v;
    public final boolean w;
    public final zc2 x;
    public boolean y;
    public long y1;
    public wav z;
    public boolean z1;

    public v2b(Context context, f63[] f63VarArr, f63[] f63VarArr2, ds8 ds8Var, zez zezVar, qo8 qo8Var, nl8 nl8Var, int i, boolean z, cl8 cl8Var, wav wavVar, oo8 oo8Var, Looper looper, d2b d2bVar, tiq tiqVar, final mh20 mh20Var) {
        Looper looper2;
        y1b y1bVar = y1b.a;
        this.y1 = -9223372036854775807L;
        this.p = d2bVar;
        this.e = ds8Var;
        this.f = zezVar;
        this.g = qo8Var;
        this.N = i;
        this.O = z;
        this.z = wavVar;
        this.s = oo8Var;
        boolean z2 = false;
        this.I = false;
        this.t = tiqVar;
        this.i1 = y1bVar;
        this.u = cl8Var;
        this.A1 = 1.0f;
        this.A = r0v.b;
        this.y = true;
        this.Z = -9223372036854775807L;
        this.L = -9223372036854775807L;
        this.m = qo8Var.m;
        ruy ruyVar = avy.a;
        ihq ihqVarK = ihq.k(zezVar);
        this.F = ihqVarK;
        this.G = new s2b(ihqVarK);
        this.c = new f63[f63VarArr.length];
        this.d = new boolean[f63VarArr.length];
        ds8Var.getClass();
        this.b = new y1t[f63VarArr.length];
        boolean z3 = false;
        for (int i2 = 0; i2 < f63VarArr.length; i2++) {
            f63 f63Var = f63VarArr[i2];
            h3y h3yVar = h3y.a;
            f63Var.f = i2;
            f63Var.g = tiqVar;
            f63Var.h = h3yVar;
            this.c[i2] = f63Var;
            f63 f63Var2 = this.c[i2];
            synchronized (f63Var2.b) {
                f63Var2.t = ds8Var;
            }
            f63 f63Var3 = f63VarArr2[i2];
            if (f63Var3 != null) {
                f63Var3.f = i2;
                f63Var3.g = tiqVar;
                f63Var3.h = h3yVar;
                z3 = true;
            }
            this.b[i2] = new y1t(i2, f63VarArr[i2], f63Var3);
        }
        this.w = z3;
        jx2 jx2Var = new jx2();
        jx2Var.b = this;
        a2x a2xVar = new a2x();
        a2xVar.e = khq.d;
        jx2Var.e = a2xVar;
        jx2Var.c = true;
        this.n = jx2Var;
        this.o = new ArrayList();
        this.k = new tuy();
        this.l = new suy();
        ln1.F(ds8Var.a == null);
        ds8Var.a = this;
        ds8Var.b = nl8Var;
        ds8Var.f = ds8Var.e;
        this.X = true;
        n3y n3yVar = new n3y(new Handler(looper, null));
        this.v = n3yVar;
        this.q = new xqk(cl8Var, n3yVar, new au6(this, (byte) 27), f63VarArr.length);
        this.r = new ork(this, cl8Var, n3yVar, tiqVar, nl8Var);
        jhq jhqVar = new jhq((byte) 0);
        this.i = jhqVar;
        synchronized (jhqVar.a) {
            try {
                looper2 = jhqVar.b;
                if (looper2 == null) {
                    if (jhqVar.d == 0 && jhqVar.c == null) {
                        z2 = true;
                    }
                    ln1.F(z2);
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
        this.j = looper2;
        n3y n3yVar2 = new n3y(new Handler(looper2, this));
        this.h = n3yVar2;
        this.x = new zc2(context, looper2, this);
        n3yVar2.c(35, new mh20() { // from class: o2b
            @Override // defpackage.mh20
            public final void d(long j, long j2, a aVar, MediaFormat mediaFormat) {
                mh20Var.d(j, j2, aVar, mediaFormat);
                this.b.d(j, j2, aVar, mediaFormat);
            }
        }).b();
        n3yVar2.c(39, new p2b(this)).b();
    }

    public static Pair S(avy avyVar, u2b u2bVar, boolean z, int i, boolean z2, tuy tuyVar, suy suyVar) {
        int iT;
        avy avyVar2 = u2bVar.a;
        if (avyVar.p()) {
            return null;
        }
        avy avyVar3 = avyVar2.p() ? avyVar : avyVar2;
        try {
            Pair pairI = avyVar3.i(tuyVar, suyVar, u2bVar.b, u2bVar.c);
            if (!avyVar.equals(avyVar3)) {
                if (avyVar.b(pairI.first) == -1) {
                    if (!z || (iT = T(tuyVar, suyVar, i, z2, pairI.first, avyVar3, avyVar)) == -1) {
                        return null;
                    }
                    return avyVar.i(tuyVar, suyVar, iT, -9223372036854775807L);
                }
                if (avyVar3.g(pairI.first, suyVar).f && avyVar3.m(suyVar.c, tuyVar, 0L).m == avyVar3.b(pairI.first)) {
                    return avyVar.i(tuyVar, suyVar, avyVar.g(pairI.first, suyVar).c, u2bVar.c);
                }
            }
            return pairI;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(tuy tuyVar, suy suyVar, int i, boolean z, Object obj, avy avyVar, avy avyVar2) {
        avy avyVar3 = avyVar;
        Object obj2 = avyVar3.m(avyVar3.g(obj, suyVar).c, tuyVar, 0L).a;
        for (int i2 = 0; i2 < avyVar2.o(); i2++) {
            if (avyVar2.m(i2, tuyVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int iB = avyVar3.b(obj);
        int iH = avyVar3.h();
        int iB2 = -1;
        int i3 = 0;
        while (i3 < iH && iB2 == -1) {
            avy avyVar4 = avyVar3;
            int iD = avyVar4.d(iB, suyVar, tuyVar, i, z);
            if (iD == -1) {
                break;
            }
            iB2 = avyVar2.b(avyVar4.l(iD));
            i3++;
            avyVar3 = avyVar4;
            iB = iD;
        }
        if (iB2 == -1) {
            return -1;
        }
        return avyVar2.f(iB2, suyVar, false).c;
    }

    public static boolean y(vqk vqkVar) {
        if (vqkVar != null) {
            try {
                skk skkVar = vqkVar.a;
                if (vqkVar.e) {
                    for (rgu rguVar : vqkVar.c) {
                        if (rguVar != null) {
                            rguVar.b();
                        }
                    }
                } else {
                    skkVar.k();
                }
                if ((!vqkVar.e ? 0L : skkVar.c()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, ark arkVar) {
        xqk xqkVar = this.q;
        vqk vqkVar = ((vqk[]) xqkVar.q)[i];
        if (vqkVar == null || !vqkVar.g.a.equals(arkVar)) {
            return false;
        }
        return this.b[i].h(((vqk[]) xqkVar.q)[i]);
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2 = z && i != -1;
        if (i == -1) {
            i3 = 2;
        } else if (i3 == 2) {
            i3 = 1;
        }
        boolean z3 = this.B;
        if (i == 0) {
            i2 = 1;
        } else if (i2 == 1) {
            i2 = z3 ? 4 : 0;
        }
        ihq ihqVar = this.F;
        if (ihqVar.l == z2 && ihqVar.n == i2 && ihqVar.m == i3) {
            return;
        }
        this.F = ihqVar.e(i3, i2, z2);
        D0(false, false);
        xqk xqkVar = this.q;
        for (vqk vqkVar = (vqk) xqkVar.m; vqkVar != null; vqkVar = vqkVar.m) {
            for (x2b x2bVar : (x2b[]) vqkVar.o.f) {
                if (x2bVar != null) {
                    x2bVar.o(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            ihq ihqVar2 = this.F;
            if (ihqVar2.p) {
                this.F = ihqVar2.i(false);
            }
            xqkVar.r(this.U);
            return;
        }
        int i4 = this.F.e;
        n3y n3yVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                n3yVar.h(2);
            }
        } else {
            jx2 jx2Var = this.n;
            jx2Var.d = true;
            ((a2x) jx2Var.e).e();
            u0();
            n3yVar.h(2);
        }
    }

    public final boolean B() {
        vqk vqkVar = (vqk) this.q.m;
        long j = vqkVar.g.e;
        if (vqkVar.e) {
            return j == -9223372036854775807L || this.F.s < j || !s0();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ce  */
    public final void B0() {
        khq khqVarD;
        long j;
        float f;
        long jK;
        vqk vqkVar = (vqk) this.q.m;
        if (vqkVar == null) {
            return;
        }
        long jH = vqkVar.e ? vqkVar.a.h() : -9223372036854775807L;
        if (jH != -9223372036854775807L) {
            if (!vqkVar.g()) {
                this.q.s(vqkVar);
                f();
                t(false);
                C();
            }
            Q(jH, true);
            if (jH != this.F.s) {
                ihq ihqVar = this.F;
                this.F = x(ihqVar.b, jH, ihqVar.c, jH, true, 5);
            }
        } else {
            jx2 jx2Var = this.n;
            boolean z = z();
            a2x a2xVar = (a2x) jx2Var.e;
            f63 f63Var = (f63) jx2Var.f;
            if (f63Var == null || f63Var.m() || ((z && ((f63) jx2Var.f).i != 2) || (!((f63) jx2Var.f).o() && (z || ((f63) jx2Var.f).l())))) {
                jx2Var.c = true;
                if (jx2Var.d) {
                    a2xVar.e();
                }
            } else {
                epk epkVar = (epk) jx2Var.g;
                epkVar.getClass();
                long jH2 = epkVar.h();
                if (!jx2Var.c) {
                    a2xVar.a(jH2);
                    khqVarD = epkVar.d();
                    if (!khqVarD.equals((khq) a2xVar.e)) {
                        a2xVar.f(khqVarD);
                        ((v2b) jx2Var.b).h.c(16, khqVarD).b();
                    }
                } else if (jH2 >= a2xVar.h()) {
                    jx2Var.c = false;
                    if (jx2Var.d) {
                        a2xVar.e();
                    }
                    a2xVar.a(jH2);
                    khqVarD = epkVar.d();
                    if (!khqVarD.equals((khq) a2xVar.e)) {
                        a2xVar.f(khqVarD);
                        ((v2b) jx2Var.b).h.c(16, khqVarD).b();
                    }
                } else if (a2xVar.b) {
                    a2xVar.a(a2xVar.h());
                    a2xVar.b = false;
                }
            }
            long jH3 = jx2Var.h();
            this.U = jH3;
            long j2 = jH3 - vqkVar.p;
            long j3 = this.F.s;
            if (!this.o.isEmpty() && !this.F.b.c()) {
                if (this.X) {
                    this.X = false;
                }
                ihq ihqVar2 = this.F;
                ihqVar2.a.b(ihqVar2.b.a);
                int iMin = Math.min(this.W, this.o.size());
                if (iMin > 0 && this.o.get(iMin - 1) != null) {
                    rbc.f();
                    return;
                } else {
                    if (iMin < this.o.size() && this.o.get(iMin) != null) {
                        rbc.f();
                        return;
                    }
                    this.W = iMin;
                }
            }
            if (this.n.c()) {
                boolean z2 = !this.G.c;
                ihq ihqVar3 = this.F;
                this.F = x(ihqVar3.b, j2, ihqVar3.c, j2, z2, 6);
            } else {
                ihq ihqVar4 = this.F;
                ihqVar4.s = j2;
                ihqVar4.t = SystemClock.elapsedRealtime();
            }
        }
        this.F.q = ((vqk) this.q.n).d();
        ihq ihqVar5 = this.F;
        ihqVar5.r = o(ihqVar5.q);
        ihq ihqVar6 = this.F;
        if (ihqVar6.l && ihqVar6.e == 3 && t0(ihqVar6.a, ihqVar6.b)) {
            ihq ihqVar7 = this.F;
            float fI = 1.0f;
            if (ihqVar7.o.a == 1.0f) {
                oo8 oo8Var = this.s;
                long jL = l(ihqVar7.a, ihqVar7.b.a, ihqVar7.s);
                long j4 = this.F.r;
                if (oo8Var.c != -9223372036854775807L) {
                    long j5 = jL - j4;
                    long j6 = oo8Var.m;
                    if (j6 == -9223372036854775807L) {
                        oo8Var.m = j5;
                        oo8Var.n = 0L;
                    } else {
                        long jMax = Math.max(j5, (long) ((j5 * 9.999871E-4f) + (j6 * 0.999f)));
                        oo8Var.m = jMax;
                        oo8Var.n = (long) ((9.999871E-4f * Math.abs(j5 - jMax)) + (oo8Var.n * 0.999f));
                    }
                    if (oo8Var.l != -9223372036854775807L) {
                        j = 1000;
                        if (SystemClock.elapsedRealtime() - oo8Var.l < 1000) {
                            fI = oo8Var.k;
                        }
                    } else {
                        j = 1000;
                    }
                    oo8Var.l = SystemClock.elapsedRealtime();
                    long j7 = (oo8Var.n * 3) + oo8Var.m;
                    if (oo8Var.h > j7) {
                        float fQ = va20.Q(j);
                        f = 1.0E-7f;
                        long[] jArr = {j7, oo8Var.e, oo8Var.h - (((long) ((oo8Var.k - 1.0f) * fQ)) + ((long) ((oo8Var.i - 1.0f) * fQ)))};
                        jK = jArr[0];
                        for (int i = 1; i < 3; i++) {
                            long j8 = jArr[i];
                            if (j8 > jK) {
                                jK = j8;
                            }
                        }
                        oo8Var.h = jK;
                    } else {
                        f = 1.0E-7f;
                        jK = va20.k(jL - ((long) (Math.max(0.0f, oo8Var.k - 1.0f) / 1.0E-7f)), oo8Var.h, j7);
                        oo8Var.h = jK;
                        long j9 = oo8Var.g;
                        if (j9 != -9223372036854775807L && jK > j9) {
                            oo8Var.h = j9;
                            jK = j9;
                        }
                    }
                    long j10 = jL - jK;
                    if (Math.abs(j10) < oo8Var.a) {
                        oo8Var.k = 1.0f;
                    } else {
                        fI = va20.i((f * j10) + 1.0f, oo8Var.j, oo8Var.i);
                        oo8Var.k = fI;
                    }
                }
                if (this.n.d().a != fI) {
                    khq khqVar = new khq(fI, this.F.o.b);
                    this.h.g(16);
                    this.n.f(khqVar);
                    w(this.F.o, this.n.d().a, false, false);
                }
            }
        }
    }

    public final void C() {
        boolean zB;
        if (y((vqk) this.q.n)) {
            vqk vqkVar = (vqk) this.q.n;
            long jO = o(!vqkVar.e ? 0L : vqkVar.a.c());
            Object obj = this.q.m;
            long j = t0(this.F.a, vqkVar.g.a) ? this.s.h : -9223372036854775807L;
            tiq tiqVar = this.t;
            avy avyVar = this.F.a;
            ark arkVar = vqkVar.g.a;
            float f = this.n.d().a;
            boolean z = this.F.l;
            tzi tziVar = new tzi(tiqVar, avyVar, arkVar, jO, f, this.K, j);
            zB = this.g.b(tziVar);
            vqk vqkVar2 = (vqk) this.q.m;
            if (!zB && vqkVar2.e && jO < 500000 && this.m > 0) {
                vqkVar2.a.l(this.F.s);
                zB = this.g.b(tziVar);
            }
        } else {
            zB = false;
        }
        this.M = zB;
        if (zB) {
            vqk vqkVar3 = (vqk) this.q.n;
            vqkVar3.getClass();
            l2j l2jVar = new l2j();
            l2jVar.a = this.U - vqkVar3.p;
            float f2 = this.n.d().a;
            ln1.w(f2 > 0.0f || f2 == -3.4028235E38f);
            l2jVar.b = f2;
            long j2 = this.L;
            ln1.w(j2 >= 0 || j2 == -9223372036854775807L);
            l2jVar.c = j2;
            m2j m2jVar = new m2j(l2jVar);
            ln1.F(vqkVar3.m == null);
            vqkVar3.a.q(m2jVar);
        }
        x0();
    }

    public final void C0(avy avyVar, ark arkVar, avy avyVar2, ark arkVar2, long j, boolean z) {
        boolean zT0 = t0(avyVar, arkVar);
        Object obj = arkVar.a;
        if (!zT0) {
            khq khqVar = arkVar.c() ? khq.d : this.F.o;
            jx2 jx2Var = this.n;
            if (jx2Var.d().equals(khqVar)) {
                return;
            }
            this.h.g(16);
            jx2Var.f(khqVar);
            w(this.F.o, khqVar.a, false, false);
            return;
        }
        suy suyVar = this.l;
        int i = avyVar.g(obj, suyVar).c;
        tuy tuyVar = this.k;
        avyVar.n(i, tuyVar);
        dqk dqkVar = tuyVar.i;
        String str = va20.a;
        long jQ = va20.Q(dqkVar.a);
        oo8 oo8Var = this.s;
        oo8Var.c = jQ;
        oo8Var.f = va20.Q(dqkVar.b);
        oo8Var.g = va20.Q(dqkVar.c);
        float f = dqkVar.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        oo8Var.j = f;
        float f2 = dqkVar.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        oo8Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            oo8Var.c = -9223372036854775807L;
        }
        oo8Var.a();
        if (j != -9223372036854775807L) {
            oo8Var.d = l(avyVar, obj, j);
            oo8Var.a();
            return;
        }
        if (!Objects.equals(!avyVar2.p() ? avyVar2.m(avyVar2.g(arkVar2.a, suyVar).c, tuyVar, 0L).a : null, tuyVar.a) || z) {
            oo8Var.d = -9223372036854775807L;
            oo8Var.a();
        }
    }

    public final void D() {
        xqk xqkVar = this.q;
        xqkVar.p();
        vqk vqkVar = (vqk) xqkVar.o;
        if (vqkVar != null) {
            skk skkVar = vqkVar.a;
            if ((!vqkVar.d || vqkVar.e) && !skkVar.f()) {
                avy avyVar = this.F.a;
                if (vqkVar.e) {
                    skkVar.r();
                }
                Iterator it = this.g.o.values().iterator();
                while (it.hasNext()) {
                    if (((po8) it.next()).b) {
                        return;
                    }
                }
                if (!vqkVar.d) {
                    long j = vqkVar.g.b;
                    vqkVar.d = true;
                    skkVar.n(this, j);
                    return;
                }
                l2j l2jVar = new l2j();
                l2jVar.a = this.U - vqkVar.p;
                float f = this.n.d().a;
                ln1.w(f > 0.0f || f == -3.4028235E38f);
                l2jVar.b = f;
                long j2 = this.L;
                ln1.w(j2 >= 0 || j2 == -9223372036854775807L);
                l2jVar.c = j2;
                m2j m2jVar = new m2j(l2jVar);
                ln1.F(vqkVar.m == null);
                skkVar.q(m2jVar);
            }
        }
    }

    public final void D0(boolean z, boolean z2) {
        this.K = z;
        this.L = (!z || z2) ? -9223372036854775807L : SystemClock.elapsedRealtime();
    }

    public final void E(int i) {
        s2b s2bVar = this.G;
        ihq ihqVar = this.F;
        boolean z = s2bVar.a | (((ihq) s2bVar.e) != ihqVar);
        s2bVar.a = z;
        s2bVar.e = ihqVar;
        if (z) {
            if (!ihqVar.a.p()) {
                ihq ihqVar2 = this.F;
                boolean z2 = ihqVar2.a.b(ihqVar2.b.a) != -1;
                Locale locale = Locale.US;
                ihq ihqVar3 = this.F;
                ln1.E(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", ihqVar3.b.a, ihqVar3.a.getClass().getName(), Integer.valueOf(this.F.a.o()), Integer.valueOf(i)), z2);
            }
            s2b s2bVar2 = this.G;
            m2b m2bVar = this.p.b;
            m2bVar.j.e(new om8(m2bVar, s2bVar2, (byte) 17));
            this.G = new s2b(this.F);
        }
    }

    public final void F(int i) {
        y1t y1tVar = this.b[i];
        try {
            vqk vqkVar = (vqk) this.q.m;
            vqkVar.getClass();
            f63 f63VarD = y1tVar.d(vqkVar);
            f63VarD.getClass();
            rgu rguVar = f63VarD.j;
            rguVar.getClass();
            rguVar.b();
        } catch (IOException | RuntimeException e) {
            byte b = ((f63) y1tVar.e).c;
            if (b != 3 && b != 5) {
                throw e;
            }
            zez zezVar = ((vqk) this.q.m).o;
            sm30.u("ExoPlayerImplInternal", "Disabling track due to error: ".concat(a.c(((x2b[]) zezVar.f)[i].r())), e);
            zez zezVar2 = new zez((x1t[]) ((x1t[]) zezVar.e).clone(), (x2b[]) ((x2b[]) zezVar.f).clone(), (lfz) zezVar.g, zezVar.d);
            ((x1t[]) zezVar2.e)[i] = null;
            ((x2b[]) zezVar2.f)[i] = null;
            g(i);
            vqk vqkVar2 = (vqk) this.q.m;
            vqkVar2.a(zezVar2, this.F.s, false, new boolean[vqkVar2.j.length]);
        }
    }

    public final void G(final int i, final boolean z) {
        boolean[] zArr = this.d;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.v.e(new Runnable() { // from class: n2b
                @Override // java.lang.Runnable
                public final void run() {
                    v2b v2bVar = this.b;
                    cl8 cl8Var = v2bVar.u;
                    y1t[] y1tVarArr = v2bVar.b;
                    final int i2 = i;
                    final byte b = ((f63) y1tVarArr[i2].e).c;
                    final fz0 fz0VarN = cl8Var.N();
                    final boolean z2 = z;
                    cl8Var.O(fz0VarN, 1033, new vpi() { // from class: tk8
                        @Override // defpackage.vpi
                        public final void invoke(Object obj) {
                            ((gz0) obj).F(fz0VarN, i2, b, z2);
                        }
                    });
                }
            });
        }
    }

    public final void H() throws Throwable {
        u(this.r.b(), true);
    }

    public final void I() {
        this.G.a(1);
        throw null;
    }

    public final void J() {
        this.G.a(1);
        O(false, false, false, true);
        qo8 qo8Var = this.g;
        ConcurrentHashMap concurrentHashMap = qo8Var.o;
        long id = Thread.currentThread().getId();
        long j = qo8Var.p;
        ln1.E("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        qo8Var.p = id;
        tiq tiqVar = this.t;
        po8 po8Var = (po8) concurrentHashMap.get(tiqVar);
        if (po8Var == null) {
            po8 po8Var2 = new po8();
            po8Var2.a = 1;
            concurrentHashMap.put(tiqVar, po8Var2);
        } else {
            po8Var.a++;
        }
        po8 po8Var3 = (po8) concurrentHashMap.get(tiqVar);
        po8Var3.getClass();
        Integer num = (Integer) qo8Var.n.get(tiqVar.a);
        int iIntValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (iIntValue == -1) {
            iIntValue = 13107200;
        }
        po8Var3.c = iIntValue;
        po8Var3.b = false;
        o0(this.F.a.p() ? 4 : 2);
        ihq ihqVar = this.F;
        boolean z = ihqVar.l;
        A0(this.x.c(ihqVar.e, z), ihqVar.n, ihqVar.m, z);
        ork orkVar = this.r;
        ArrayList arrayList = (ArrayList) orkVar.e;
        ln1.F(!orkVar.b);
        for (int i = 0; i < arrayList.size(); i++) {
            nrk nrkVar = (nrk) arrayList.get(i);
            orkVar.e(nrkVar);
            ((HashSet) orkVar.j).add(nrkVar);
        }
        orkVar.b = true;
        this.h.h(2);
    }

    public final void K(wo5 wo5Var) {
        fww fwwVar;
        try {
            O(true, false, true, false);
            L();
            qo8 qo8Var = this.g;
            tiq tiqVar = this.t;
            ConcurrentHashMap concurrentHashMap = qo8Var.o;
            po8 po8Var = (po8) concurrentHashMap.get(tiqVar);
            if (po8Var != null) {
                int i = po8Var.a - 1;
                po8Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(tiqVar);
                    qo8Var.c();
                }
            }
            if (qo8Var.o.isEmpty()) {
                qo8Var.p = -1L;
            }
            zc2 zc2Var = this.x;
            zc2Var.c = null;
            zc2Var.a();
            zc2Var.b(0);
            ds8 ds8Var = this.e;
            if (ds8Var.g != null) {
                ln1.E("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(ds8Var.g));
            }
            if (Build.VERSION.SDK_INT >= 32 && (fwwVar = ds8Var.h) != null) {
                fwwVar.e();
                ds8Var.h = null;
            }
            ds8Var.a = null;
            ds8Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.i.a();
            wo5Var.c();
        }
    }

    public final void L() {
        for (int i = 0; i < this.b.length; i++) {
            f63 f63Var = this.c[i];
            synchronized (f63Var.b) {
                f63Var.t = null;
            }
            y1t y1tVar = this.b[i];
            f63 f63Var2 = (f63) y1tVar.e;
            ln1.F(f63Var2.i == 0);
            f63Var2.s();
            y1tVar.a = false;
            f63 f63Var3 = (f63) y1tVar.f;
            if (f63Var3 != null) {
                ln1.F(f63Var3.i == 0);
                f63Var3.s();
                y1tVar.b = false;
            }
        }
    }

    public final void M(int i, int i2, daw dawVar) throws Throwable {
        this.G.a(1);
        ork orkVar = this.r;
        orkVar.getClass();
        ln1.w(i >= 0 && i <= i2 && i2 <= ((ArrayList) orkVar.e).size());
        orkVar.m = dawVar;
        orkVar.f(i, i2);
        u(orkVar.b(), false);
    }

    /* JADX WARN: Code duplicated, block: B:76:0x017b  */
    /* JADX WARN: Code duplicated, block: B:83:0x019b A[ORIG_RETURN, RETURN] */
    public final void N() {
        int i;
        int i2;
        float f = this.n.d().a;
        xqk xqkVar = this.q;
        vqk vqkVar = (vqk) xqkVar.m;
        vqk vqkVarF = xqkVar.f();
        zez zezVar = null;
        vqk vqkVar2 = vqkVar;
        boolean z = true;
        while (vqkVar2 != null && vqkVar2.e) {
            ihq ihqVar = this.F;
            zez zezVarJ = vqkVar2.j(f, ihqVar.a, ihqVar.l);
            zez zezVar2 = vqkVar2 == ((vqk) this.q.m) ? zezVarJ : zezVar;
            zez zezVar3 = vqkVar2.o;
            x2b[] x2bVarArr = (x2b[]) zezVarJ.f;
            boolean z2 = false;
            if (((x2b[]) zezVar3.f).length == x2bVarArr.length) {
                int i3 = 0;
                while (true) {
                    if (i3 >= x2bVarArr.length) {
                        zez zezVar4 = zezVar2;
                        if (vqkVar2 == vqkVarF) {
                            z = false;
                        }
                        vqkVar2 = vqkVar2.m;
                        zezVar = zezVar4;
                    } else if (zezVarJ.w(zezVar3, i3)) {
                        i3++;
                        zezVar2 = zezVar2;
                        zezVarJ = zezVarJ;
                    }
                }
            }
            xqk xqkVar2 = this.q;
            if (!z) {
                i = 4;
                xqkVar2.s(vqkVar2);
                if (vqkVar2.e) {
                    long jMax = Math.max(vqkVar2.g.b, this.U - vqkVar2.p);
                    if (this.w) {
                        int i4 = 0;
                        while (true) {
                            y1t[] y1tVarArr = this.b;
                            if (i4 >= y1tVarArr.length) {
                                break;
                            }
                            if (((vqk[]) this.q.q)[i4] == vqkVar2 && y1tVarArr[i4].h(vqkVar2)) {
                                f();
                                break;
                            }
                            i4++;
                        }
                    }
                    i2 = 4;
                    vqkVar2.a(zezVarJ, jMax, false, new boolean[vqkVar2.j.length]);
                }
                t(true);
                if (this.F.e != i2) {
                    C();
                    B0();
                    this.h.h(2);
                    return;
                }
                return;
            }
            vqk vqkVar3 = (vqk) xqkVar2.m;
            boolean z3 = (xqkVar2.s(vqkVar3) & 1) != 0;
            boolean[] zArr = new boolean[this.b.length];
            zezVar2.getClass();
            long jA = vqkVar3.a(zezVar2, this.F.s, z3, zArr);
            ihq ihqVar2 = this.F;
            if (ihqVar2.e != 4 && jA != ihqVar2.s) {
                z2 = true;
            }
            ihq ihqVar3 = this.F;
            i = 4;
            this.F = x(ihqVar3.b, jA, ihqVar3.c, ihqVar3.d, z2, 5);
            if (z2) {
                Q(jA, true);
            }
            f();
            boolean[] zArr2 = new boolean[this.b.length];
            int i5 = 0;
            while (true) {
                y1t[] y1tVarArr2 = this.b;
                if (i5 >= y1tVarArr2.length) {
                    break;
                }
                int iC = y1tVarArr2[i5].c();
                zArr2[i5] = this.b[i5].j();
                y1t y1tVar = this.b[i5];
                rgu rguVar = vqkVar3.c[i5];
                jx2 jx2Var = this.n;
                long j = this.U;
                boolean z4 = zArr[i5];
                f63 f63Var = (f63) y1tVar.e;
                if (y1t.k(f63Var)) {
                    if (rguVar != f63Var.j) {
                        y1tVar.a(f63Var, jx2Var);
                    } else if (z4) {
                        f63Var.B(j, false, true);
                    }
                }
                f63 f63Var2 = (f63) y1tVar.f;
                if (f63Var2 != null && y1t.k(f63Var2)) {
                    if (rguVar != f63Var2.j) {
                        y1tVar.a(f63Var2, jx2Var);
                    } else if (z4) {
                        f63Var2.B(j, false, true);
                    }
                }
                if (iC - this.b[i5].c() > 0) {
                    G(i5, false);
                }
                this.S -= iC - this.b[i5].c();
                i5++;
            }
            k(zArr2, this.U);
            a0(vqkVar3);
            i2 = i;
            t(true);
            if (this.F.e != i2) {
                C();
                B0();
                this.h.h(2);
                return;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0139  */
    /* JADX WARN: Code duplicated, block: B:62:0x013b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0140  */
    /* JADX WARN: Code duplicated, block: B:66:0x0145  */
    /* JADX WARN: Code duplicated, block: B:68:0x014a  */
    /* JADX WARN: Code duplicated, block: B:70:0x014f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0154  */
    /* JADX WARN: Code duplicated, block: B:74:0x015b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0182  */
    /* JADX WARN: Code duplicated, block: B:79:0x018c  */
    /* JADX WARN: Code duplicated, block: B:82:0x019a A[LOOP:3: B:80:0x0192->B:82:0x019a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x01c4  */
    public final void O(boolean z, boolean z2, boolean z3, boolean z4) {
        long j;
        long j2;
        long j3;
        boolean z5;
        avy kjqVar;
        ark arkVar;
        ihq ihqVar;
        ExoPlaybackException exoPlaybackException;
        hbz hbzVar;
        zez zezVar;
        List list;
        xqk xqkVar;
        int i;
        this.h.g(2);
        this.C = false;
        if (this.D != null) {
            this.G.a(1);
            this.D = null;
        }
        this.Y = null;
        D0(false, true);
        jx2 jx2Var = this.n;
        jx2Var.d = false;
        a2x a2xVar = (a2x) jx2Var.e;
        if (a2xVar.b) {
            a2xVar.a(a2xVar.h());
            a2xVar.b = false;
        }
        this.U = 1000000000000L;
        for (int i2 = 0; i2 < this.b.length; i2++) {
            try {
                g(i2);
            } catch (ExoPlaybackException e) {
                e = e;
                sm30.u("ExoPlayerImplInternal", "Disable failed.", e);
            } catch (RuntimeException e2) {
                e = e2;
                sm30.u("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.y1 = -9223372036854775807L;
        if (z) {
            for (y1t y1tVar : this.b) {
                try {
                    y1tVar.n();
                } catch (RuntimeException e3) {
                    sm30.u("ExoPlayerImplInternal", "Reset failed.", e3);
                }
            }
        }
        this.S = 0;
        ihq ihqVar2 = this.F;
        ark arkVar2 = ihqVar2.b;
        long j4 = ihqVar2.s;
        if (this.F.b.c()) {
            j = this.F.c;
        } else {
            ihq ihqVar3 = this.F;
            suy suyVar = this.l;
            ark arkVar3 = ihqVar3.b;
            avy avyVar = ihqVar3.a;
            if (avyVar.p() || avyVar.g(arkVar3.a, suyVar).f) {
                j = this.F.c;
            } else {
                j = this.F.s;
            }
        }
        if (z2) {
            this.T = null;
            Pair pairM = m(this.F.a);
            arkVar2 = (ark) pairM.first;
            long jLongValue = ((Long) pairM.second).longValue();
            z5 = arkVar2.equals(this.F.b) ? false : true;
            j2 = jLongValue;
            j3 = -9223372036854775807L;
        } else {
            j2 = j4;
            j3 = j;
            z5 = false;
        }
        this.q.b();
        this.M = false;
        avy avyVar2 = this.F.a;
        if (z3 && (avyVar2 instanceof kjq)) {
            kjq kjqVar2 = (kjq) avyVar2;
            daw dawVar = (daw) this.r.m;
            avy[] avyVarArr = kjqVar2.h;
            avy[] avyVarArr2 = new avy[avyVarArr.length];
            for (int i3 = 0; i3 < avyVarArr.length; i3++) {
                avyVarArr2[i3] = new jjq(avyVarArr[i3]);
            }
            kjqVar = new kjq(avyVarArr2, kjqVar2.i, dawVar);
            if (arkVar2.b != -1) {
                kjqVar.g(arkVar2.a, this.l);
                int i4 = this.l.c;
                tuy tuyVar = this.k;
                kjqVar.m(i4, tuyVar, 0L);
                if (tuyVar.a()) {
                    arkVar = new ark(arkVar2.a, arkVar2.d);
                }
            }
            ihqVar = this.F;
            int i5 = ihqVar.e;
            if (z4) {
                exoPlaybackException = null;
            } else {
                exoPlaybackException = ihqVar.f;
            }
            if (z5) {
                hbzVar = hbz.d;
            } else {
                hbzVar = ihqVar.h;
            }
            hbz hbzVar2 = hbzVar;
            if (z5) {
                zezVar = this.f;
            } else {
                zezVar = ihqVar.i;
            }
            zez zezVar2 = zezVar;
            if (z5) {
                ofg ofgVar = sfg.c;
                list = cqs.f;
            } else {
                list = ihqVar.j;
            }
            this.F = new ihq(kjqVar, arkVar, j3, j2, i5, exoPlaybackException, false, hbzVar2, zezVar2, list, arkVar, ihqVar.l, ihqVar.m, ihqVar.n, ihqVar.o, j2, 0L, j2, 0L, false);
            if (z3) {
                xqkVar = this.q;
                if (!xqkVar.g.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (i = 0; i < xqkVar.g.size(); i++) {
                        ((vqk) xqkVar.g.get(i)).i();
                    }
                    xqkVar.g = arrayList;
                    xqkVar.o = null;
                    xqkVar.p();
                }
                ork orkVar = this.r;
                HashMap map = (HashMap) orkVar.h;
                for (mrk mrkVar : map.values()) {
                    try {
                        mrkVar.a.n(mrkVar.b);
                    } catch (RuntimeException e4) {
                        sm30.u("MediaSourceList", "Failed to release child source.", e4);
                    }
                    d53 d53Var = mrkVar.a;
                    lrk lrkVar = mrkVar.c;
                    d53Var.q(lrkVar);
                    mrkVar.a.p(lrkVar);
                }
                map.clear();
                ((HashSet) orkVar.j).clear();
                orkVar.b = false;
            }
        }
        kjqVar = avyVar2;
        arkVar = arkVar2;
        ihqVar = this.F;
        int i6 = ihqVar.e;
        if (z4) {
            exoPlaybackException = null;
        } else {
            exoPlaybackException = ihqVar.f;
        }
        if (z5) {
            hbzVar = hbz.d;
        } else {
            hbzVar = ihqVar.h;
        }
        hbz hbzVar3 = hbzVar;
        if (z5) {
            zezVar = this.f;
        } else {
            zezVar = ihqVar.i;
        }
        zez zezVar3 = zezVar;
        if (z5) {
            ofg ofgVar2 = sfg.c;
            list = cqs.f;
        } else {
            list = ihqVar.j;
        }
        this.F = new ihq(kjqVar, arkVar, j3, j2, i6, exoPlaybackException, false, hbzVar3, zezVar3, list, arkVar, ihqVar.l, ihqVar.m, ihqVar.n, ihqVar.o, j2, 0L, j2, 0L, false);
        if (z3) {
            xqkVar = this.q;
            if (!xqkVar.g.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                while (i < xqkVar.g.size()) {
                    ((vqk) xqkVar.g.get(i)).i();
                }
                xqkVar.g = arrayList2;
                xqkVar.o = null;
                xqkVar.p();
            }
            ork orkVar2 = this.r;
            HashMap map2 = (HashMap) orkVar2.h;
            while (r4.hasNext()) {
                mrkVar.a.n(mrkVar.b);
                d53 d53Var2 = mrkVar.a;
                lrk lrkVar2 = mrkVar.c;
                d53Var2.q(lrkVar2);
                mrkVar.a.p(lrkVar2);
            }
            map2.clear();
            ((HashSet) orkVar2.j).clear();
            orkVar2.b = false;
        }
    }

    public final void P() {
        vqk vqkVar = (vqk) this.q.m;
        this.J = vqkVar != null && vqkVar.g.h && this.I;
    }

    public final void Q(long j, boolean z) {
        xqk xqkVar = this.q;
        vqk vqkVar = (vqk) xqkVar.m;
        long j2 = j + (vqkVar == null ? 1000000000000L : vqkVar.p);
        this.U = j2;
        ((a2x) this.n.e).a(j2);
        for (y1t y1tVar : this.b) {
            long j3 = this.U;
            f63 f63VarD = y1tVar.d(vqkVar);
            if (f63VarD != null) {
                f63VarD.B(j3, false, z);
            }
        }
        for (vqk vqkVar2 = (vqk) xqkVar.m; vqkVar2 != null; vqkVar2 = vqkVar2.m) {
            for (x2b x2bVar : (x2b[]) vqkVar2.o.f) {
                if (x2bVar != null) {
                    x2bVar.k();
                }
            }
        }
    }

    public final void R(avy avyVar, avy avyVar2) {
        if (avyVar.p() && avyVar2.p()) {
            return;
        }
        ArrayList arrayList = this.o;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            fbu.u(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        int i = this.F.e;
        long j2 = B1;
        long jMin = i == 3 ? 1000L : j2;
        for (y1t y1tVar : this.b) {
            long j3 = this.U;
            long j4 = this.V;
            f63 f63Var = (f63) y1tVar.f;
            f63 f63Var2 = (f63) y1tVar.e;
            long jI = y1t.k(f63Var2) ? f63Var2.i(j3, j4) : Long.MAX_VALUE;
            if (f63Var != null && f63Var.i != 0) {
                jI = Math.min(jI, f63Var.i(j3, j4));
            }
            jMin = Math.min(jMin, va20.c0(jI));
        }
        if (this.F.m()) {
            vqk vqkVar = (vqk) this.q.m;
            vqk vqkVar2 = vqkVar != null ? vqkVar.m : null;
            if (vqkVar2 != null) {
                if ((va20.Q(jMin) * this.F.o.a) + this.U >= vqkVar2.e()) {
                    jMin = Math.min(jMin, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + jMin);
    }

    public final void V(boolean z) {
        ark arkVar = ((vqk) this.q.m).g.a;
        long jX = X(arkVar, this.F.s, true, false);
        if (jX != this.F.s) {
            ihq ihqVar = this.F;
            this.F = x(arkVar, jX, ihqVar.c, ihqVar.d, z, 5);
        }
    }

    public final void W(u2b u2bVar) throws Throwable {
        ark arkVarU;
        boolean z;
        long jMax;
        long jLongValue;
        long j;
        long j2;
        long jD;
        ihq ihqVar;
        int i;
        long j3;
        int i2;
        long j4;
        ark arkVar;
        long j5;
        v2b v2bVar = this;
        if (v2bVar.C) {
            if (v2bVar.D != null) {
                v2bVar.E++;
                v2bVar.G.a(1);
            }
            v2bVar.D = u2bVar;
            return;
        }
        v2bVar.G.a(1);
        Pair pairS = S(v2bVar.F.a, u2bVar, true, v2bVar.N, v2bVar.O, v2bVar.k, v2bVar.l);
        if (pairS == null) {
            Pair pairM = v2bVar.m(v2bVar.F.a);
            arkVarU = (ark) pairM.first;
            jLongValue = ((Long) pairM.second).longValue();
            z = !v2bVar.F.a.p();
            jMax = -9223372036854775807L;
        } else {
            Object obj = pairS.first;
            long jLongValue2 = ((Long) pairS.second).longValue();
            long j6 = u2bVar.c == -9223372036854775807L ? -9223372036854775807L : jLongValue2;
            xqk xqkVar = v2bVar.q;
            ihq ihqVar2 = v2bVar.F;
            arkVarU = xqkVar.u(ihqVar2, ihqVar2.a, obj, jLongValue2, true, false);
            if (arkVarU.c()) {
                v2bVar.F.a.g(arkVarU.a, v2bVar.l);
                if (v2bVar.l.e(arkVarU.b) == arkVarU.c) {
                    v2bVar.l.getClass();
                    so soVar = so.c;
                }
                v2bVar.l.getClass();
                so.c.a(arkVarU.b).getClass();
                z = true;
                jMax = Math.max(j6, 0L);
                jLongValue = 0;
            } else {
                z = u2bVar.c == -9223372036854775807L;
                jMax = j6;
                jLongValue = jLongValue2;
            }
        }
        try {
            try {
                if (!v2bVar.F.a.p()) {
                    ihq ihqVar3 = v2bVar.F;
                    if (pairS == null) {
                        if (ihqVar3.e != 1) {
                            v2bVar.o0(4);
                        }
                        v2bVar.O(false, true, false, true);
                    } else {
                        if (arkVarU.equals(ihqVar3.b)) {
                            try {
                                vqk vqkVar = (vqk) v2bVar.q.m;
                                if (vqkVar == null || !vqkVar.e || jLongValue == 0) {
                                    jD = jLongValue;
                                } else {
                                    skk skkVar = vqkVar.a;
                                    long j7 = v2bVar.k.l;
                                    if (v2bVar.B && j7 != -9223372036854775807L) {
                                        v2bVar.A.getClass();
                                    }
                                    jD = skkVar.d(jLongValue, v2bVar.z);
                                }
                                if (va20.c0(jD) == va20.c0(v2bVar.F.s) && ((i = (ihqVar = v2bVar.F).e) == 2 || i == 3)) {
                                    j3 = ihqVar.s;
                                    i2 = 2;
                                    j4 = j3;
                                    z = z;
                                    arkVar = arkVarU;
                                    j5 = jMax;
                                }
                            } catch (Throwable th) {
                                th = th;
                                z = z;
                                arkVarU = arkVarU;
                                jMax = jMax;
                                j = jMax;
                                j2 = jLongValue;
                                v2bVar.F = v2bVar.x(arkVarU, j2, j, j2, z, 2);
                                throw th;
                            }
                        } else {
                            jD = jLongValue;
                        }
                        try {
                            try {
                                long jX = v2bVar.X(arkVarU, jD, v2bVar.z(), v2bVar.F.e == 4);
                                z |= jLongValue != jX;
                                try {
                                    ihq ihqVar4 = v2bVar.F;
                                    ark arkVar2 = arkVarU;
                                    try {
                                        avy avyVar = ihqVar4.a;
                                        long j8 = jMax;
                                        try {
                                            v2bVar.C0(avyVar, arkVar2, avyVar, ihqVar4.b, j8, true);
                                            arkVar = arkVar2;
                                            j5 = j8;
                                            j3 = jX;
                                            i2 = 2;
                                            j4 = j3;
                                            v2bVar = this;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            arkVarU = arkVar2;
                                            j = j8;
                                            j2 = jX;
                                            v2bVar.F = v2bVar.x(arkVarU, j2, j, j2, z, 2);
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        arkVarU = arkVar2;
                                        j = jMax;
                                        j2 = jX;
                                        v2bVar.F = v2bVar.x(arkVarU, j2, j, j2, z, 2);
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                j = jMax;
                                j2 = jLongValue;
                                v2bVar.F = v2bVar.x(arkVarU, j2, j, j2, z, 2);
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    }
                    v2bVar.F = v2bVar.x(arkVar, j3, j5, j4, z, i2);
                }
                v2bVar.T = u2bVar;
                z = z;
                arkVar = arkVarU;
                j3 = jLongValue;
                j5 = jMax;
                i2 = 2;
                j4 = j3;
                v2bVar = this;
                v2bVar.F = v2bVar.x(arkVar, j3, j5, j4, z, i2);
            } catch (Throwable th7) {
                th = th7;
                z = z;
                arkVarU = arkVarU;
                j2 = jLongValue;
                j = jMax;
            }
        } catch (Throwable th8) {
            th = th8;
            z = z;
            arkVarU = arkVarU;
            j = jMax;
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0124  */
    public final long X(ark arkVar, long j, boolean z, boolean z2) {
        xqk xqkVar;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.F.e == 3) {
            o0(2);
        }
        vqk vqkVar = (vqk) this.q.m;
        vqk vqkVar2 = vqkVar;
        while (vqkVar2 != null && !arkVar.equals(vqkVar2.g.a)) {
            vqkVar2 = vqkVar2.m;
        }
        if (z || vqkVar != vqkVar2 || (vqkVar2 != null && vqkVar2.p + j < 0)) {
            for (int i = 0; i < this.b.length; i++) {
                g(i);
            }
            this.y1 = -9223372036854775807L;
            if (vqkVar2 != null) {
                while (true) {
                    xqkVar = this.q;
                    if (((vqk) xqkVar.m) == vqkVar2) {
                        break;
                    }
                    xqkVar.a();
                }
                xqkVar.s(vqkVar2);
                vqkVar2.p = 1000000000000L;
                ln1.F(!z());
                k(new boolean[this.b.length], this.q.d().e());
                a0(vqkVar2);
            }
        }
        f();
        if (this.B) {
            for (y1t y1tVar : this.b) {
                if (y1tVar.j() && ((b = ((f63) y1tVar.e).c) == 2 || b == 4)) {
                    this.C = true;
                    break;
                }
            }
        }
        xqk xqkVar2 = this.q;
        if (vqkVar2 != null) {
            xqkVar2.s(vqkVar2);
            if (!vqkVar2.e) {
                vqkVar2.g = vqkVar2.g.b(j, -9223372036854775807L);
            } else if (vqkVar2.f) {
                if (this.B) {
                    this.A.getClass();
                    if (this.F.a.p() || !vqkVar2.g.a.equals(this.F.b)) {
                        j = vqkVar2.a.e(j);
                        vqkVar2.a.l(j - this.m);
                    } else {
                        long j2 = vqkVar2.p + j;
                        boolean z4 = true;
                        for (y1t y1tVar2 : this.b) {
                            if (y1tVar2.j()) {
                                f63 f63VarD = y1tVar2.d(vqkVar2);
                                z4 &= f63VarD != null && f63VarD.F(j2);
                            }
                        }
                        if (z4) {
                            skk skkVar = vqkVar2.a;
                            long j3 = this.F.s;
                            wav wavVar = wav.c;
                            if (skkVar.d(j3, wavVar) == vqkVar2.a.d(j, wavVar)) {
                                z3 = false;
                            } else {
                                j = vqkVar2.a.e(j);
                                vqkVar2.a.l(j - this.m);
                            }
                        } else {
                            j = vqkVar2.a.e(j);
                            vqkVar2.a.l(j - this.m);
                        }
                    }
                } else {
                    j = vqkVar2.a.e(j);
                    vqkVar2.a.l(j - this.m);
                }
            }
            Q(j, z3);
            C();
        } else {
            xqkVar2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(wiq wiqVar) {
        wiqVar.getClass();
        n3y n3yVar = this.h;
        if (wiqVar.e != this.j) {
            n3yVar.c(15, wiqVar).b();
            return;
        }
        synchronized (wiqVar) {
        }
        try {
            wiqVar.a.a(wiqVar.c, wiqVar.d);
            wiqVar.a(true);
            int i = this.F.e;
            if (i == 3 || i == 2) {
                n3yVar.h(2);
            }
        } catch (Throwable th) {
            wiqVar.a(true);
            throw th;
        }
    }

    public final void Z(wiq wiqVar) {
        Looper looper = wiqVar.e;
        if (looper.getThread().isAlive()) {
            new n3y(new Handler(looper, null)).e(new ig5(this, wiqVar));
        } else {
            sm30.I("TAG", "Trying to send message on a dead thread.");
            wiqVar.a(false);
        }
    }

    public final void a(r2b r2bVar, int i) throws Throwable {
        this.G.a(1);
        ork orkVar = this.r;
        if (i == -1) {
            i = ((ArrayList) orkVar.e).size();
        }
        u(orkVar.a(i, r2bVar.a, r2bVar.b), false);
    }

    public final void a0(vqk vqkVar) {
        for (int i = 0; i < this.b.length; i++) {
            vqkVar.h[i] = true;
        }
    }

    @Override // defpackage.qlv
    public final void b(rlv rlvVar) {
        this.h.c(9, (uqk) rlvVar).b();
    }

    public final void b0(pc2 pc2Var, boolean z) {
        fww fwwVar;
        v2b v2bVar;
        ds8 ds8Var = this.e;
        if (!ds8Var.i.equals(pc2Var)) {
            ds8Var.i = pc2Var;
            if (ds8Var.f.B && Build.VERSION.SDK_INT >= 32 && (fwwVar = ds8Var.h) != null && fwwVar.b && (v2bVar = ds8Var.a) != null) {
                v2bVar.h.c(10, null).b();
            }
        }
        if (!z) {
            pc2Var = null;
        }
        zc2 zc2Var = this.x;
        if (!Objects.equals(zc2Var.d, pc2Var)) {
            zc2Var.d = pc2Var;
            int i = pc2Var == null ? 0 : 1;
            zc2Var.f = i;
            ln1.v("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", i == 1 || i == 0);
        }
        ihq ihqVar = this.F;
        boolean z2 = ihqVar.l;
        A0(zc2Var.c(ihqVar.e, z2), ihqVar.n, ihqVar.m, z2);
    }

    public final void c() {
        for (y1t y1tVar : this.b) {
            r0v r0vVar = this.B ? this.A : null;
            ((f63) y1tVar.e).a(18, r0vVar);
            f63 f63Var = (f63) y1tVar.f;
            if (f63Var != null) {
                f63Var.a(18, r0vVar);
            }
        }
    }

    public final void c0(int i) {
        for (y1t y1tVar : this.b) {
            f63 f63Var = (f63) y1tVar.e;
            byte b = f63Var.c;
            if (b == 1 || b == 2) {
                f63Var.a(10, Integer.valueOf(i));
                f63 f63Var2 = (f63) y1tVar.f;
                if (f63Var2 != null) {
                    f63Var2.a(10, Integer.valueOf(i));
                }
            }
        }
    }

    @Override // defpackage.mh20
    public final void d(long j, long j2, a aVar, MediaFormat mediaFormat) {
        if (this.C) {
            this.h.a(37).b();
        }
    }

    public final void d0(boolean z, wo5 wo5Var) {
        if (this.P != z) {
            this.P = z;
            if (!z) {
                for (y1t y1tVar : this.b) {
                    y1tVar.n();
                }
            }
        }
        if (wo5Var != null) {
            wo5Var.c();
        }
    }

    public final boolean e() {
        if (!this.w) {
            return false;
        }
        for (y1t y1tVar : this.b) {
            if (y1tVar.g()) {
                return true;
            }
        }
        return false;
    }

    public final void e0(p2b p2bVar) {
        for (y1t y1tVar : this.b) {
            f63 f63Var = (f63) y1tVar.e;
            if (f63Var.c == 4) {
                f63Var.a(23, p2bVar);
                f63 f63Var2 = (f63) y1tVar.f;
                if (f63Var2 != null) {
                    f63Var2.a(23, p2bVar);
                }
            }
        }
    }

    public final void f() {
        f63 f63Var;
        if (this.w && e()) {
            for (y1t y1tVar : this.b) {
                int iC = y1tVar.c();
                jx2 jx2Var = this.n;
                if (y1tVar.g()) {
                    int i = y1tVar.d;
                    int i2 = 1;
                    boolean z = i == 5 || i == 2;
                    if (i != 5 && i != 3) {
                        i2 = 0;
                    }
                    if (z) {
                        try {
                            f63Var = (f63) y1tVar.e;
                        } catch (RuntimeException e) {
                            sm30.u("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        f63Var = (f63) y1tVar.f;
                        f63Var.getClass();
                    }
                    y1tVar.a(f63Var, jx2Var);
                    try {
                        y1tVar.l(z);
                    } catch (RuntimeException e2) {
                        sm30.u("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    y1tVar.d = i2;
                }
                this.S -= iC - y1tVar.c();
            }
            this.y1 = -9223372036854775807L;
        }
    }

    public final void f0(r2b r2bVar) throws Throwable {
        this.G.a(1);
        int i = r2bVar.c;
        daw dawVar = r2bVar.b;
        ArrayList arrayList = r2bVar.a;
        if (i != -1) {
            this.T = new u2b(new kjq(arrayList, dawVar), r2bVar.c, r2bVar.d);
        }
        ork orkVar = this.r;
        ArrayList arrayList2 = (ArrayList) orkVar.e;
        orkVar.f(0, arrayList2.size());
        u(orkVar.a(arrayList2.size(), arrayList, dawVar), false);
    }

    public final void g(int i) {
        y1t[] y1tVarArr = this.b;
        int iC = y1tVarArr[i].c();
        y1t y1tVar = y1tVarArr[i];
        f63 f63Var = (f63) y1tVar.e;
        jx2 jx2Var = this.n;
        y1tVar.a(f63Var, jx2Var);
        f63 f63Var2 = (f63) y1tVar.f;
        if (f63Var2 != null) {
            int i2 = y1tVar.d;
            boolean z = true;
            if (i2 != 5 && i2 != 1 && i2 != 3) {
                z = false;
            }
            y1tVar.a(f63Var2, jx2Var);
            y1tVar.l(false);
            if (z) {
                f63 f63Var3 = (f63) y1tVar.e;
                f63Var2.getClass();
                f63Var2.a(17, f63Var3);
            }
        }
        y1tVar.d = 0;
        G(i, false);
        this.S -= iC;
    }

    public final void g0(boolean z) {
        this.I = z;
        P();
        if (this.J && z()) {
            V(true);
            t(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:164:0x0330  */
    /* JADX WARN: Code duplicated, block: B:167:0x033a  */
    /* JADX WARN: Code duplicated, block: B:170:0x0345  */
    /* JADX WARN: Code duplicated, block: B:223:0x0443  */
    /* JADX WARN: Code duplicated, block: B:225:0x0448  */
    /* JADX WARN: Code duplicated, block: B:227:0x0464  */
    /* JADX WARN: Code duplicated, block: B:235:0x0475  */
    /* JADX WARN: Code duplicated, block: B:238:0x0479  */
    /* JADX WARN: Code duplicated, block: B:252:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:350:0x060c  */
    /* JADX WARN: Code duplicated, block: B:485:0x080a  */
    /* JADX WARN: Code duplicated, block: B:486:0x080d  */
    /* JADX WARN: Code duplicated, block: B:488:0x0814  */
    /* JADX WARN: Code duplicated, block: B:490:0x081a  */
    /* JADX WARN: Code duplicated, block: B:491:0x0822 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:492:0x0824  */
    /* JADX WARN: Code duplicated, block: B:494:0x0829  */
    /* JADX WARN: Code duplicated, block: B:496:0x082d  */
    /* JADX WARN: Code duplicated, block: B:498:0x0832  */
    /* JADX WARN: Code duplicated, block: B:500:0x0842  */
    /* JADX WARN: Code duplicated, block: B:501:0x0847  */
    /* JADX WARN: Code duplicated, block: B:504:0x0852  */
    /* JADX WARN: Code duplicated, block: B:507:0x085a  */
    /* JADX WARN: Code duplicated, block: B:510:0x0865  */
    /* JADX WARN: Code duplicated, block: B:513:0x086b  */
    /* JADX WARN: Code duplicated, block: B:515:0x086e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:519:0x08b2  */
    /* JADX WARN: Code duplicated, block: B:555:0x0927  */
    /* JADX WARN: Code duplicated, block: B:557:0x0934  */
    /* JADX WARN: Code duplicated, block: B:559:0x094b  */
    /* JADX WARN: Code duplicated, block: B:562:0x0955  */
    /* JADX WARN: Code duplicated, block: B:570:0x0972  */
    /* JADX WARN: Code duplicated, block: B:572:0x097a  */
    /* JADX WARN: Code duplicated, block: B:574:0x0984  */
    /* JADX WARN: Code duplicated, block: B:576:0x0988  */
    /* JADX WARN: Code duplicated, block: B:582:0x099a  */
    /* JADX WARN: Code duplicated, block: B:584:0x09a5  */
    /* JADX WARN: Code duplicated, block: B:591:0x09b9  */
    /* JADX WARN: Code duplicated, block: B:594:0x09bf  */
    /* JADX WARN: Code duplicated, block: B:596:0x09c7  */
    /* JADX WARN: Code duplicated, block: B:600:0x09d3  */
    /* JADX WARN: Code duplicated, block: B:614:0x0a17  */
    /* JADX WARN: Code duplicated, block: B:617:0x0a24  */
    /* JADX WARN: Code duplicated, block: B:620:0x0a2d  */
    /* JADX WARN: Code duplicated, block: B:623:0x0a32  */
    /* JADX WARN: Code duplicated, block: B:627:0x0a3a  */
    /* JADX WARN: Code duplicated, block: B:630:0x0a41  */
    /* JADX WARN: Code duplicated, block: B:633:0x0a4c  */
    /* JADX WARN: Code duplicated, block: B:651:0x0360 A[EDGE_INSN: B:651:0x0360->B:172:0x0360 BREAK  A[LOOP:1: B:165:0x0333->B:171:0x034c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:653:0x034c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:689:0x09cd A[EDGE_INSN: B:689:0x09cd->B:598:0x09cd BREAK  A[LOOP:12: B:592:0x09ba->B:597:0x09ca], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:691:0x09ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:695:0x098b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x01cf A[PHI: r2
  0x01cf: PHI (r2v4 int) = (r2v1 int), (r2v1 int), (r2v1 int), (r2v1 int), (r2v1 int), (r2v1 int), (r2v1 int), (r2v1 int), (r2v57 int) binds: [B:73:0x01b2, B:75:0x01b6, B:77:0x01ba, B:79:0x01c0, B:82:0x01c7, B:84:0x01cd, B:87:0x01d6, B:89:0x01da, B:99:0x021c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Instruction removed from duplicated block: B:572:0x097a, please report this as an issue */
    public final void h() {
        int i;
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        ihq ihqVar;
        long j2;
        boolean z4;
        vqk vqkVar;
        oo8 oo8Var;
        long j3;
        long j4;
        int i2;
        xqk xqkVar;
        vqk vqkVar2;
        long j5;
        vqk vqkVar3;
        boolean z5;
        boolean z6;
        boolean z7;
        int i3;
        boolean zB;
        boolean z8;
        boolean z9;
        ihq ihqVarI;
        int i4;
        int i5;
        y1t[] y1tVarArr;
        ihq ihqVar2;
        byte b;
        long j6;
        vqk vqkVar4;
        long j7;
        int i6;
        int i7;
        vqk vqkVar5;
        vqk vqkVar6;
        boolean z10;
        boolean z11;
        zez zezVar;
        int i8;
        vqk[] vqkVarArr;
        vqk vqkVar7;
        zez zezVar2;
        long j8;
        int length;
        int i9;
        f63 f63Var;
        boolean zX;
        f63 f63Var2;
        byte b2;
        int i10;
        int i11;
        int i12;
        vqk[] vqkVarArr2;
        vqk vqkVar8;
        vqk vqkVar9;
        vqk vqkVarC;
        vqk vqkVar10;
        boolean z12;
        zez zezVar3;
        boolean z13;
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.h.g(2);
        ihq ihqVar3 = this.F;
        int i13 = ihqVar3.e;
        if (i13 == 1 || i13 == 4) {
            return;
        }
        int i14 = 0;
        if (ihqVar3.a.p() || !this.r.b) {
            jUptimeMillis = jUptimeMillis;
            i = 5;
        } else {
            this.q.r(this.U);
            xqk xqkVar2 = this.q;
            vqk vqkVar11 = (vqk) xqkVar2.n;
            if (vqkVar11 == null || (!vqkVar11.g.i && vqkVar11.g() && ((vqk) xqkVar2.n).g.e != -9223372036854775807L && xqkVar2.d < 100)) {
                xqk xqkVar3 = this.q;
                long j9 = this.U;
                ihq ihqVar4 = this.F;
                j6 = -9223372036854775807L;
                vqk vqkVar12 = (vqk) xqkVar3.n;
                wqk wqkVarH = vqkVar12 == null ? xqkVar3.h(ihqVar4.a, ihqVar4.b, ihqVar4.c, ihqVar4.s, -9223372036854775807L) : xqkVar3.e(ihqVar4.a, vqkVar12, j9);
                if (wqkVarH != null) {
                    xqk xqkVar4 = this.q;
                    vqk vqkVar13 = (vqk) xqkVar4.n;
                    long j10 = vqkVar13 == null ? 1000000000000L : (vqkVar13.p + vqkVar13.g.e) - wqkVarH.b;
                    int i15 = 0;
                    while (true) {
                        if (i15 >= xqkVar4.g.size()) {
                            vqkVar4 = null;
                            break;
                        }
                        wqk wqkVar = ((vqk) xqkVar4.g.get(i15)).g;
                        long j11 = wqkVar.e;
                        long j12 = wqkVarH.e;
                        if ((j11 == -9223372036854775807L || j11 == j12) && wqkVar.b == wqkVarH.b && wqkVar.a.equals(wqkVarH.a)) {
                            vqkVar4 = (vqk) xqkVar4.g.remove(i15);
                            break;
                        }
                        i15++;
                    }
                    if (vqkVar4 == null) {
                        v2b v2bVar = (v2b) ((au6) xqkVar4.l).c;
                        f63[] f63VarArr = v2bVar.c;
                        ds8 ds8Var = v2bVar.e;
                        qo8 qo8Var = v2bVar.g;
                        tiq tiqVar = v2bVar.t;
                        qo8Var.getClass();
                        mq50 mq50Var = new mq50(qo8Var, tiqVar);
                        ork orkVar = v2bVar.r;
                        zez zezVar4 = v2bVar.f;
                        v2bVar.i1.getClass();
                        vqkVar4 = new vqk(f63VarArr, j10, ds8Var, mq50Var, orkVar, wqkVarH, zezVar4);
                    } else {
                        vqkVar4.g = wqkVarH;
                        vqkVar4.p = j10;
                    }
                    vqk vqkVar14 = (vqk) xqkVar4.n;
                    if (vqkVar14 == null) {
                        xqkVar4.m = vqkVar4;
                        Arrays.fill((vqk[]) xqkVar4.p, vqkVar4);
                        Arrays.fill((vqk[]) xqkVar4.q, vqkVar4);
                    } else if (vqkVar4 != vqkVar14.m) {
                        vqkVar14.b();
                        vqkVar14.m = vqkVar4;
                        vqkVar14.c();
                    }
                    xqkVar4.e = null;
                    xqkVar4.n = vqkVar4;
                    xqkVar4.d++;
                    xqkVar4.q();
                    if (!vqkVar4.d) {
                        long j13 = wqkVarH.b;
                        vqkVar4.d = true;
                        vqkVar4.a.n(this, j13);
                    } else if (vqkVar4.e) {
                        this.h.c(8, vqkVar4.a).b();
                    }
                    if (((vqk) this.q.m) == vqkVar4) {
                        Q(wqkVarH.b, true);
                    }
                    t(false);
                }
            } else {
                j6 = -9223372036854775807L;
                jUptimeMillis = jUptimeMillis;
            }
            if (this.M) {
                this.M = y((vqk) this.q.n);
                x0();
            } else {
                C();
            }
            xqk xqkVar5 = this.q;
            long j14 = 10000000;
            if (this.J || !this.w || this.z1 || e() || (vqkVarC = xqkVar5.c()) == null || vqkVarC != xqkVar5.d() || (vqkVar10 = vqkVarC.m) == null || !(z12 = vqkVar10.e)) {
                j7 = 10000000;
                i6 = i14;
            } else {
                ln1.F(z12);
                if (((long) ((vqkVar10.e() - this.U) / this.n.d().a)) > 10000000) {
                    j7 = 10000000;
                    i6 = 0;
                } else {
                    int i16 = 0;
                    while (true) {
                        vqk[] vqkVarArr3 = (vqk[]) xqkVar5.q;
                        if (i16 >= vqkVarArr3.length) {
                            break;
                        }
                        vqk vqkVar15 = vqkVarArr3[i16];
                        vqkVar15.getClass();
                        vqkVarArr3[i16] = vqkVar15.m;
                        xqkVar5.q();
                        i16++;
                    }
                    y1t[] y1tVarArr2 = this.b;
                    i14 = 0;
                    vqk vqkVarC2 = xqkVar5.c();
                    if (vqkVarC2 == null) {
                        j7 = 10000000;
                        i6 = i14;
                    } else {
                        zez zezVar5 = vqkVarC2.o;
                        boolean z14 = false;
                        while (i14 < y1tVarArr2.length) {
                            if (zezVar5.x(i14)) {
                                y1t y1tVar = y1tVarArr2[i14];
                                if (((f63) y1tVar.f) == null || y1tVar.g()) {
                                    zezVar3 = zezVar5;
                                    z13 = false;
                                } else {
                                    y1t y1tVar2 = y1tVarArr2[i14];
                                    ln1.F(!y1tVar2.g());
                                    if (y1t.k((f63) y1tVar2.e)) {
                                        y1tVar2.d = 4;
                                    } else {
                                        f63 f63Var3 = (f63) y1tVar2.f;
                                        if (f63Var3 != null && f63Var3.i != 0) {
                                            y1tVar2.d = 5;
                                        } else if (y1tVar2.d == 0) {
                                            y1tVar2.d = 2;
                                        } else {
                                            y1tVar2.d = 3;
                                        }
                                    }
                                    zezVar3 = zezVar5;
                                    z13 = false;
                                    j(vqkVarC2, i14, false, vqkVarC2.e());
                                }
                            } else {
                                zezVar3 = zezVar5;
                                z13 = z14;
                            }
                            i14++;
                            z14 = z13;
                            zezVar5 = zezVar3;
                            j14 = j14;
                        }
                        j7 = j14;
                        boolean z15 = z14;
                        i6 = z15;
                        if (e()) {
                            this.y1 = vqkVarC2.a.h();
                            i6 = z15;
                            if (!vqkVarC2.g()) {
                                xqkVar5.s(vqkVarC2);
                                t(z15);
                                C();
                                i6 = z15;
                            }
                        }
                    }
                }
            }
            boolean z16 = this.w;
            y1t[] y1tVarArr3 = this.b;
            xqk xqkVar6 = this.q;
            vqk vqkVarD = xqkVar6.d();
            if (vqkVarD != null) {
                if (vqkVarD.m != null && !this.J) {
                    vqk vqkVarD2 = xqkVar6.d();
                    if (vqkVarD2.e) {
                        y1t[] y1tVarArr4 = this.b;
                        int length2 = y1tVarArr4.length;
                        int i17 = i6;
                        while (true) {
                            if (i17 >= length2) {
                                if (!e() || xqkVar6.c() != xqkVar6.d()) {
                                    vqk vqkVar16 = vqkVarD.m;
                                    if (!vqkVar16.e && this.U < vqkVar16.e()) {
                                        break;
                                    }
                                    vqk vqkVar17 = vqkVarD.m;
                                    boolean z17 = vqkVar17.e;
                                    if (!z17) {
                                        zezVar = vqkVarD.o;
                                        i8 = i6;
                                        while (true) {
                                            vqkVarArr = (vqk[]) xqkVar6.p;
                                            if (i8 < vqkVarArr.length) {
                                                break;
                                                break;
                                            }
                                            vqkVarArr2 = (vqk[]) xqkVar6.q;
                                            vqkVar8 = vqkVarArr2[i8];
                                            vqkVar9 = vqkVarArr[i8];
                                            if (vqkVar8 != vqkVar9) {
                                                vqkVar9.getClass();
                                                vqkVarArr2[i8] = vqkVar9.m;
                                            }
                                            vqk vqkVar18 = vqkVarArr[i8];
                                            vqkVar18.getClass();
                                            vqkVarArr[i8] = vqkVar18.m;
                                            xqkVar6.q();
                                            vqkVarArr[i8].getClass();
                                            i8++;
                                        }
                                        vqkVar7 = vqkVarArr[i6];
                                        vqkVar7.getClass();
                                        zezVar2 = vqkVar7.o;
                                        avy avyVar = this.F.a;
                                        j8 = j6;
                                        C0(avyVar, vqkVar7.g.a, avyVar, vqkVarD.g.a, -9223372036854775807L, false);
                                        if (vqkVar7.e) {
                                            length = y1tVarArr3.length;
                                            i9 = 0;
                                            while (i9 < length) {
                                                y1t y1tVar3 = y1tVarArr3[i9];
                                                long jE = vqkVar7.e();
                                                f63Var = (f63) y1tVar3.e;
                                                long j15 = j8;
                                                int i18 = y1tVar3.c;
                                                zX = zezVar.x(i18);
                                                boolean zX2 = zezVar2.x(i18);
                                                f63Var2 = (f63) y1tVar3.f;
                                                if (f63Var2 == null) {
                                                }
                                                if (zX) {
                                                    b2 = -2;
                                                } else {
                                                    b2 = -2;
                                                }
                                                i9++;
                                                j8 = j15;
                                            }
                                        } else {
                                            length = y1tVarArr3.length;
                                            i9 = 0;
                                            while (i9 < length) {
                                                y1t y1tVar4 = y1tVarArr3[i9];
                                                long jE2 = vqkVar7.e();
                                                f63Var = (f63) y1tVar4.e;
                                                long j16 = j8;
                                                int i19 = y1tVar4.c;
                                                zX = zezVar.x(i19);
                                                boolean zX3 = zezVar2.x(i19);
                                                f63Var2 = (f63) y1tVar4.f;
                                                if (f63Var2 == null) {
                                                }
                                                if (zX) {
                                                    b2 = -2;
                                                } else {
                                                    b2 = -2;
                                                }
                                                i9++;
                                                j8 = j16;
                                            }
                                        }
                                        break;
                                        break;
                                    }
                                    ln1.F(z17);
                                    if (((long) ((vqkVar17.e() - this.U) / this.n.d().a)) > j7) {
                                        break;
                                    }
                                    zezVar = vqkVarD.o;
                                    i8 = i6;
                                    while (true) {
                                        vqkVarArr = (vqk[]) xqkVar6.p;
                                        if (i8 < vqkVarArr.length) {
                                            break;
                                        }
                                        vqkVarArr2 = (vqk[]) xqkVar6.q;
                                        vqkVar8 = vqkVarArr2[i8];
                                        vqkVar9 = vqkVarArr[i8];
                                        if (vqkVar8 != vqkVar9) {
                                            vqkVar9.getClass();
                                            vqkVarArr2[i8] = vqkVar9.m;
                                        }
                                        vqk vqkVar19 = vqkVarArr[i8];
                                        vqkVar19.getClass();
                                        vqkVarArr[i8] = vqkVar19.m;
                                        xqkVar6.q();
                                        vqkVarArr[i8].getClass();
                                        i8++;
                                    }
                                    vqkVar7 = vqkVarArr[i6];
                                    vqkVar7.getClass();
                                    zezVar2 = vqkVar7.o;
                                    avy avyVar2 = this.F.a;
                                    j8 = j6;
                                    C0(avyVar2, vqkVar7.g.a, avyVar2, vqkVarD.g.a, -9223372036854775807L, false);
                                    if (vqkVar7.e || ((!z16 || this.y1 == j8) && vqkVar7.a.h() == j8)) {
                                        length = y1tVarArr3.length;
                                        i9 = 0;
                                        while (i9 < length) {
                                            y1t y1tVar5 = y1tVarArr3[i9];
                                            long jE3 = vqkVar7.e();
                                            f63Var = (f63) y1tVar5.e;
                                            long j17 = j8;
                                            int i110 = y1tVar5.c;
                                            zX = zezVar.x(i110);
                                            boolean zX4 = zezVar2.x(i110);
                                            f63Var2 = (f63) y1tVar5.f;
                                            if (f63Var2 == null && (i10 = y1tVar5.d) != 4) {
                                                if (i10 == 3 || (i10 == 0 && y1t.k(f63Var))) {
                                                }
                                                if (zX || f63Var2.o) {
                                                    b2 = -2;
                                                } else {
                                                    b2 = -2;
                                                    boolean z18 = f63Var.c == -2;
                                                    x1t x1tVar = ((x1t[]) zezVar.e)[i110];
                                                    x1t x1tVar2 = ((x1t[]) zezVar2.e)[i110];
                                                    if (!zX4 || !Objects.equals(x1tVar2, x1tVar) || z18 || y1tVar5.g()) {
                                                        y1t.o(f63Var2, jE3);
                                                    }
                                                }
                                                i9++;
                                                j8 = j17;
                                            }
                                            if (zX) {
                                                b2 = -2;
                                            } else {
                                                b2 = -2;
                                            }
                                            i9++;
                                            j8 = j17;
                                        }
                                    } else {
                                        this.y1 = j8;
                                        boolean z19 = z16 && !this.z1;
                                        if (z19) {
                                            for (int i20 = 0; i20 < y1tVarArr3.length; i20++) {
                                                boolean zX5 = zezVar2.x(i20);
                                                x2b[] x2bVarArr = (x2b[]) zezVar2.f;
                                                if (zX5 && ((f63) y1tVarArr3[i20].e).c != -2 && !b4l.a(x2bVarArr[i20].r().p, x2bVarArr[i20].r().l) && !y1tVarArr3[i20].g()) {
                                                    z19 = false;
                                                    break;
                                                }
                                            }
                                        }
                                        if (z19) {
                                            length = y1tVarArr3.length;
                                            i9 = 0;
                                            while (i9 < length) {
                                                y1t y1tVar6 = y1tVarArr3[i9];
                                                long jE4 = vqkVar7.e();
                                                f63Var = (f63) y1tVar6.e;
                                                long j18 = j8;
                                                int i111 = y1tVar6.c;
                                                zX = zezVar.x(i111);
                                                boolean zX6 = zezVar2.x(i111);
                                                f63Var2 = (f63) y1tVar6.f;
                                                f63Var2 = f63Var2 == null ? f63Var : f63Var;
                                                if (zX) {
                                                    b2 = -2;
                                                } else {
                                                    b2 = -2;
                                                }
                                                i9++;
                                                j8 = j18;
                                            }
                                        } else {
                                            long jE5 = vqkVar7.e();
                                            int length3 = y1tVarArr3.length;
                                            int i21 = 0;
                                            while (i21 < length3) {
                                                y1t y1tVar7 = y1tVarArr3[i21];
                                                f63 f63Var4 = (f63) y1tVar7.f;
                                                f63 f63Var5 = (f63) y1tVar7.e;
                                                if (y1t.k(f63Var5) && (i12 = y1tVar7.d) != 5 && i12 != 2) {
                                                    y1t.o(f63Var5, jE5);
                                                }
                                                if (f63Var4 != null && f63Var4.i != 0 && (i11 = y1tVar7.d) != 4 && i11 != 3) {
                                                    y1t.o(f63Var4, jE5);
                                                }
                                                i21++;
                                                vqkVar7 = vqkVar7;
                                            }
                                            vqk vqkVar20 = vqkVar7;
                                            if (!vqkVar20.g()) {
                                                xqkVar6.s(vqkVar20);
                                                t(false);
                                                C();
                                            }
                                        }
                                    }
                                    break;
                                }
                                break;
                            }
                            y1t y1tVar8 = y1tVarArr4[i17];
                            if (!y1tVar8.e(vqkVarD2, (f63) y1tVar8.e) || !y1tVar8.e(vqkVarD2, (f63) y1tVar8.f)) {
                                break;
                            } else {
                                i17++;
                            }
                        }
                    }
                } else if (vqkVarD.g.i || this.J) {
                    for (y1t y1tVar9 : y1tVarArr3) {
                        if (y1tVar9.i(vqkVarD)) {
                            f63 f63VarD = y1tVar9.d(vqkVarD);
                            f63VarD.getClass();
                            if (f63VarD.l()) {
                                long j19 = vqkVarD.g.e;
                                long j20 = (j19 == j6 || j19 == Long.MIN_VALUE) ? j6 : vqkVarD.p + j19;
                                f63 f63VarD2 = y1tVar9.d(vqkVarD);
                                f63VarD2.getClass();
                                y1t.o(f63VarD2, j20);
                            }
                        }
                    }
                }
            }
            xqk xqkVar7 = this.q;
            vqk vqkVarD3 = xqkVar7.d();
            if (vqkVarD3 == null || ((vqk) xqkVar7.m) == vqkVarD3) {
                i7 = 3;
                break;
            }
            int i22 = 0;
            while (true) {
                if (i22 >= this.b.length) {
                    i7 = 3;
                    break;
                }
                if (!vqkVarD3.h[i22]) {
                    vqk vqkVarD4 = xqkVar7.d();
                    zez zezVar6 = vqkVarD4.o;
                    y1t[] y1tVarArr5 = this.b;
                    boolean z20 = true;
                    for (y1t y1tVar10 : y1tVarArr5) {
                        int iC = y1tVar10.c();
                        jx2 jx2Var = this.n;
                        int iM = y1tVar10.m((f63) y1tVar10.e, vqkVarD4, zezVar6, jx2Var);
                        int iM2 = y1tVar10.m((f63) y1tVar10.f, vqkVarD4, zezVar6, jx2Var);
                        if (iM == 1) {
                            iM = iM2;
                        }
                        if ((iM & 2) != 0 && (z11 = this.R) && z11) {
                            this.R = false;
                            if (this.F.p) {
                                this.h.h(2);
                            }
                        }
                        this.S -= iC - y1tVar10.c();
                        z20 &= (iM & 1) != 0;
                    }
                    if (z20) {
                        for (int i23 = 0; i23 < y1tVarArr5.length; i23++) {
                            if (zezVar6.x(i23) && !y1tVarArr5[i23].i(vqkVarD4)) {
                                j(vqkVarD4, i23, false, vqkVarD4.e());
                            }
                        }
                    }
                    i7 = 3;
                    if (!z20) {
                        break;
                    }
                    a0(xqkVar7.d());
                    break;
                }
                i22++;
            }
            y1t[] y1tVarArr6 = this.b;
            xqk xqkVar8 = this.q;
            boolean z21 = false;
            loop9: while (s0() && !this.J && (vqkVar5 = (vqk) xqkVar8.m) != null && (vqkVar6 = vqkVar5.m) != null && this.U >= vqkVar6.e()) {
                for (int i24 = 0; i24 < this.b.length; i24++) {
                    if (!vqkVar6.h[i24]) {
                        break loop9;
                    }
                }
                if (z21) {
                    E(-1);
                }
                this.z1 = false;
                vqk vqkVarA = xqkVar8.a();
                vqkVarA.getClass();
                if (this.F.b.a.equals(vqkVarA.g.a.a)) {
                    ark arkVar = this.F.b;
                    if (arkVar.b == -1) {
                        ark arkVar2 = vqkVarA.g.a;
                        if (arkVar2.b != -1 || arkVar.e == arkVar2.e) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                wqk wqkVar2 = vqkVarA.g;
                ark arkVar3 = wqkVar2.a;
                boolean z22 = z10;
                long j21 = wqkVar2.b;
                int i25 = i7;
                this.F = x(arkVar3, j21, wqkVar2.d, j21, !z22, 0);
                P();
                B0();
                for (int i26 = 0; i26 < y1tVarArr6.length; i26++) {
                    if ((!this.w ? false : this.b[i26].g()) && vqkVarA == ((vqk[]) xqkVar8.q)[i26]) {
                        y1t y1tVar11 = y1tVarArr6[i26];
                        int i27 = y1tVar11.d;
                        if (i27 == 4 || i27 == 5) {
                            boolean z23 = i27 == 5;
                            f63 f63Var6 = (f63) y1tVar11.e;
                            f63 f63Var7 = (f63) y1tVar11.f;
                            if (z23) {
                                f63Var7.getClass();
                                f63Var7.a(17, f63Var6);
                            } else {
                                f63Var7.getClass();
                                f63Var6.a(17, f63Var7);
                            }
                            y1tVar11.d = y1tVar11.d == 5 ? 0 : 1;
                        } else if (i27 == 2) {
                            y1tVar11.d = 0;
                        } else if (i27 == i25) {
                            y1tVar11.d = 1;
                        }
                    }
                }
                if (this.F.e == i25) {
                    u0();
                }
                zez zezVar7 = ((vqk) xqkVar8.m).o;
                for (int i28 = 0; i28 < y1tVarArr6.length; i28++) {
                    if (zezVar7.x(i28)) {
                        y1t y1tVar12 = y1tVarArr6[i28];
                        f63 f63Var8 = (f63) y1tVar12.f;
                        f63 f63Var9 = (f63) y1tVar12.e;
                        if (y1t.k(f63Var9)) {
                            f63Var9.g();
                        } else if (f63Var8 != null && f63Var8.i != 0) {
                            f63Var8.g();
                        }
                    }
                }
                i7 = i25;
                z21 = true;
            }
            i = 5;
            this.i1.getClass();
        }
        vqk vqkVar21 = (vqk) this.q.m;
        if (vqkVar21 == null) {
            U(jUptimeMillis);
            return;
        }
        long j22 = jUptimeMillis;
        Trace.beginSection("doSomeWork");
        B0();
        if (vqkVar21.e) {
            this.V = va20.Q(SystemClock.elapsedRealtime());
            vqkVar21.a.l(this.F.s - this.m);
            int i29 = 0;
            boolean z24 = false;
            z = true;
            z2 = true;
            while (true) {
                y1t[] y1tVarArr7 = this.b;
                if (i29 >= y1tVarArr7.length) {
                    break;
                }
                y1t y1tVar13 = y1tVarArr7[i29];
                if (y1tVar13.c() == 0) {
                    G(i29, false);
                } else {
                    long j23 = this.U;
                    long j24 = this.V;
                    f63 f63Var10 = (f63) y1tVar13.f;
                    f63 f63Var11 = (f63) y1tVar13.e;
                    if (y1t.k(f63Var11)) {
                        f63Var11.z(j23, j24);
                    }
                    if (f63Var10 != null && f63Var10.i != 0) {
                        f63Var10.z(j23, j24);
                    }
                    boolean z25 = z2 && y1tVar13.f();
                    boolean z26 = (this.C && y1tVar13.j() && ((b = ((f63) y1tVar13.e).c) == 2 || b == 4) && !y1tVar13.f()) ? true : z24;
                    f63 f63VarD3 = y1tVar13.d(vqkVar21);
                    boolean z27 = f63VarD3 == null || f63VarD3.l() || f63VarD3.o() || f63VarD3.m();
                    G(i29, z27);
                    z = z && z27;
                    if (!z27) {
                        F(i29);
                    }
                    z24 = z26;
                    z2 = z25;
                }
                i29++;
            }
            if (this.C && !z24 && !this.h.a.hasMessages(37)) {
                this.h.a(37).b();
            }
        } else {
            vqkVar21.a.k();
            z = true;
            z2 = true;
        }
        long j25 = vqkVar21.g.e;
        if (z2 && vqkVar21.e) {
            j = -9223372036854775807L;
            z3 = j25 == -9223372036854775807L || j25 <= this.F.s;
            if (z3 && this.J) {
                this.J = false;
                int i30 = this.F.n;
                this.G.a(0);
                A0(this.x.c(this.F.e, false), i30, i, false);
            }
            if (z3 || !vqkVar21.g.i) {
                ihqVar = this.F;
                if (ihqVar.e == 2) {
                    xqkVar = this.q;
                    if (this.S == 0) {
                        zB = B();
                        j2 = j;
                    } else {
                        if (z) {
                            if (ihqVar.g) {
                                vqkVar2 = (vqk) xqkVar.m;
                                if (t0(ihqVar.a, vqkVar2.g.a)) {
                                    j5 = this.s.h;
                                } else {
                                    j5 = j;
                                }
                                vqkVar3 = (vqk) xqkVar.n;
                                if (vqkVar3.g() || !vqkVar3.g.i) {
                                    z5 = false;
                                } else {
                                    z5 = true;
                                }
                                if (vqkVar3.g.a.c() || vqkVar3.e) {
                                    z6 = false;
                                } else {
                                    z6 = true;
                                }
                                if (!z5 || z6) {
                                    j2 = j;
                                } else {
                                    long jO = o(vqkVar3.d());
                                    qo8 qo8Var2 = this.g;
                                    tiq tiqVar2 = this.t;
                                    avy avyVar3 = this.F.a;
                                    ark arkVar4 = vqkVar2.g.a;
                                    float f = this.n.d().a;
                                    j2 = j;
                                    boolean z28 = this.F.l;
                                    boolean z29 = this.K;
                                    qo8Var2.getClass();
                                    long j26 = j5;
                                    eqk eqkVar = avyVar3.m(avyVar3.g(arkVar4.a, qo8Var2.b).c, qo8Var2.a, 0L).b.b;
                                    if (eqkVar == null) {
                                        z7 = false;
                                    } else {
                                        String scheme = eqkVar.a.getScheme();
                                        if (TextUtils.isEmpty(scheme) || qo8.q.contains(scheme)) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                    }
                                    long jE6 = va20.E(jO, f);
                                    long jMin = z29 ? z7 ? qo8Var2.k : qo8Var2.j : z7 ? qo8Var2.i : qo8Var2.h;
                                    if (j26 != j2) {
                                        jMin = Math.min(j26 / 2, jMin);
                                    }
                                    if (jMin > 0 && jE6 < jMin) {
                                        if (!(z7 ? qo8Var2.l : false)) {
                                            po8 po8Var = (po8) qo8Var2.o.get(tiqVar2);
                                            po8Var.getClass();
                                            synchronized (po8Var) {
                                                i3 = po8Var.d;
                                            }
                                            qo8Var2.c.getClass();
                                            int i31 = i3 * AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                                            po8 po8Var2 = (po8) qo8Var2.o.get(tiqVar2);
                                            po8Var2.getClass();
                                            if (i31 >= po8Var2.c) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                j2 = j;
                            }
                            zB = true;
                        } else {
                            j2 = j;
                        }
                        zB = false;
                    }
                    if (zB) {
                        o0(3);
                        this.Y = null;
                        if (s0()) {
                            D0(false, false);
                            jx2 jx2Var2 = this.n;
                            z4 = true;
                            jx2Var2.d = true;
                            ((a2x) jx2Var2.e).e();
                            u0();
                        }
                    }
                    if (this.F.e == 2) {
                        i5 = 0;
                        while (true) {
                            y1tVarArr = this.b;
                            if (i5 < y1tVarArr.length) {
                                break;
                            }
                            if (y1tVarArr[i5].i(vqkVar21)) {
                                F(i5);
                            }
                            i5++;
                        }
                        ihqVar2 = this.F;
                        if (!ihqVar2.g || ihqVar2.r >= 500000 || !y((vqk) this.q.n) || !s0()) {
                            this.Z = -9223372036854775807L;
                        } else if (this.Z == -9223372036854775807L) {
                            this.Z = SystemClock.elapsedRealtime();
                        } else if (SystemClock.elapsedRealtime() - this.Z >= 4000) {
                            throw new StuckPlayerException(0, 4000);
                        }
                    } else {
                        this.Z = -9223372036854775807L;
                    }
                    if (s0() || this.F.e != 3) {
                        z8 = false;
                    } else {
                        z8 = z4;
                    }
                    if (!this.R && this.Q && z8) {
                        z9 = z4;
                    } else {
                        z9 = false;
                    }
                    ihqVarI = this.F;
                    if (ihqVarI.p != z9) {
                        ihqVarI = ihqVarI.i(z9);
                        this.F = ihqVarI;
                    }
                    this.Q = false;
                    if (!z9 && (i4 = ihqVarI.e) != 4 && (z8 || i4 == 2 || (i4 == 3 && this.S != 0))) {
                        U(j22);
                    }
                    Trace.endSection();
                }
                j2 = j;
                z4 = true;
                if (this.F.e == 3 && (this.S != 0 ? !z : !B())) {
                    D0(s0(), false);
                    o0(2);
                    if (this.K) {
                        for (vqkVar = (vqk) this.q.m; vqkVar != null; vqkVar = vqkVar.m) {
                            for (x2b x2bVar : (x2b[]) vqkVar.o.f) {
                                if (x2bVar != null) {
                                    x2bVar.t();
                                }
                            }
                        }
                        oo8Var = this.s;
                        j3 = oo8Var.h;
                        if (j3 != j2) {
                            long j27 = j3 + oo8Var.b;
                            oo8Var.h = j27;
                            j4 = oo8Var.g;
                            if (j4 != j2 && j27 > j4) {
                                oo8Var.h = j4;
                            }
                            oo8Var.l = j2;
                        }
                    }
                    w0();
                }
                if (this.F.e == 2) {
                    i5 = 0;
                    while (true) {
                        y1tVarArr = this.b;
                        if (i5 < y1tVarArr.length) {
                            break;
                            break;
                        } else {
                            if (y1tVarArr[i5].i(vqkVar21)) {
                                F(i5);
                            }
                            i5++;
                        }
                    }
                    ihqVar2 = this.F;
                    if (!ihqVar2.g) {
                        this.Z = -9223372036854775807L;
                    } else {
                        this.Z = -9223372036854775807L;
                    }
                } else {
                    this.Z = -9223372036854775807L;
                }
                if (s0()) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (!this.R) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                ihqVarI = this.F;
                if (ihqVarI.p != z9) {
                    ihqVarI = ihqVarI.i(z9);
                    this.F = ihqVarI;
                }
                this.Q = false;
                if (!z9) {
                    U(j22);
                }
                Trace.endSection();
            }
            o0(4);
            w0();
            z4 = true;
            if (this.F.e == 2) {
                i5 = 0;
                while (true) {
                    y1tVarArr = this.b;
                    if (i5 < y1tVarArr.length) {
                        break;
                        break;
                    } else {
                        if (y1tVarArr[i5].i(vqkVar21)) {
                            F(i5);
                        }
                        i5++;
                    }
                }
                ihqVar2 = this.F;
                if (!ihqVar2.g) {
                    this.Z = -9223372036854775807L;
                } else {
                    this.Z = -9223372036854775807L;
                }
            } else {
                this.Z = -9223372036854775807L;
            }
            if (s0()) {
                z8 = false;
            } else {
                z8 = false;
            }
            if (!this.R) {
                z9 = false;
            } else {
                z9 = false;
            }
            ihqVarI = this.F;
            if (ihqVarI.p != z9) {
                ihqVarI = ihqVarI.i(z9);
                this.F = ihqVarI;
            }
            this.Q = false;
            if (!z9) {
                U(j22);
            }
            Trace.endSection();
        }
        j = -9223372036854775807L;
        if (z3) {
            this.J = false;
            int i32 = this.F.n;
            this.G.a(0);
            A0(this.x.c(this.F.e, false), i32, i, false);
        }
        if (z3) {
            ihqVar = this.F;
            if (ihqVar.e == 2) {
                xqkVar = this.q;
                if (this.S == 0) {
                    zB = B();
                    j2 = j;
                } else {
                    if (z) {
                        j2 = j;
                    } else {
                        if (ihqVar.g) {
                            j2 = j;
                        } else {
                            vqkVar2 = (vqk) xqkVar.m;
                            if (t0(ihqVar.a, vqkVar2.g.a)) {
                                j5 = this.s.h;
                            } else {
                                j5 = j;
                            }
                            vqkVar3 = (vqk) xqkVar.n;
                            if (vqkVar3.g()) {
                                z5 = false;
                            } else {
                                z5 = false;
                            }
                            if (vqkVar3.g.a.c()) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (z5) {
                                j2 = j;
                            } else {
                                j2 = j;
                            }
                        }
                        zB = true;
                    }
                    zB = false;
                }
                if (zB) {
                    o0(3);
                    this.Y = null;
                    if (s0()) {
                        D0(false, false);
                        jx2 jx2Var3 = this.n;
                        z4 = true;
                        jx2Var3.d = true;
                        ((a2x) jx2Var3.e).e();
                        u0();
                    } else {
                        z4 = true;
                    }
                }
            } else {
                j2 = j;
            }
            z4 = true;
            if (this.F.e == 3) {
                D0(s0(), false);
                o0(2);
                if (this.K) {
                    while (vqkVar != null) {
                        while (i2 < r6) {
                            if (x2bVar != null) {
                                x2bVar.t();
                            }
                        }
                    }
                    oo8Var = this.s;
                    j3 = oo8Var.h;
                    if (j3 != j2) {
                        long j28 = j3 + oo8Var.b;
                        oo8Var.h = j28;
                        j4 = oo8Var.g;
                        if (j4 != j2) {
                            oo8Var.h = j4;
                        }
                        oo8Var.l = j2;
                    }
                }
                w0();
            }
        } else {
            ihqVar = this.F;
            if (ihqVar.e == 2) {
                xqkVar = this.q;
                if (this.S == 0) {
                    zB = B();
                    j2 = j;
                } else {
                    if (z) {
                        j2 = j;
                    } else {
                        if (ihqVar.g) {
                            j2 = j;
                        } else {
                            vqkVar2 = (vqk) xqkVar.m;
                            if (t0(ihqVar.a, vqkVar2.g.a)) {
                                j5 = this.s.h;
                            } else {
                                j5 = j;
                            }
                            vqkVar3 = (vqk) xqkVar.n;
                            if (vqkVar3.g()) {
                                z5 = false;
                            } else {
                                z5 = false;
                            }
                            if (vqkVar3.g.a.c()) {
                                z6 = false;
                            } else {
                                z6 = false;
                            }
                            if (z5) {
                                j2 = j;
                            } else {
                                j2 = j;
                            }
                        }
                        zB = true;
                    }
                    zB = false;
                }
                if (zB) {
                    o0(3);
                    this.Y = null;
                    if (s0()) {
                        D0(false, false);
                        jx2 jx2Var4 = this.n;
                        z4 = true;
                        jx2Var4.d = true;
                        ((a2x) jx2Var4.e).e();
                        u0();
                    } else {
                        z4 = true;
                    }
                }
            } else {
                j2 = j;
            }
            z4 = true;
            if (this.F.e == 3) {
                D0(s0(), false);
                o0(2);
                if (this.K) {
                    while (vqkVar != null) {
                        while (i2 < r6) {
                            if (x2bVar != null) {
                                x2bVar.t();
                            }
                        }
                    }
                    oo8Var = this.s;
                    j3 = oo8Var.h;
                    if (j3 != j2) {
                        long j29 = j3 + oo8Var.b;
                        oo8Var.h = j29;
                        j4 = oo8Var.g;
                        if (j4 != j2) {
                            oo8Var.h = j4;
                        }
                        oo8Var.l = j2;
                    }
                }
                w0();
            }
        }
        if (this.F.e == 2) {
            i5 = 0;
            while (true) {
                y1tVarArr = this.b;
                if (i5 < y1tVarArr.length) {
                    break;
                    break;
                } else {
                    if (y1tVarArr[i5].i(vqkVar21)) {
                        F(i5);
                    }
                    i5++;
                }
            }
            ihqVar2 = this.F;
            if (!ihqVar2.g) {
                this.Z = -9223372036854775807L;
            } else {
                this.Z = -9223372036854775807L;
            }
        } else {
            this.Z = -9223372036854775807L;
        }
        if (s0()) {
            z8 = false;
        } else {
            z8 = false;
        }
        if (!this.R) {
            z9 = false;
        } else {
            z9 = false;
        }
        ihqVarI = this.F;
        if (ihqVarI.p != z9) {
            ihqVarI = ihqVarI.i(z9);
            this.F = ihqVarI;
        }
        this.Q = false;
        if (!z9) {
            U(j22);
        }
        Trace.endSection();
    }

    public final void h0(khq khqVar) {
        this.h.g(16);
        jx2 jx2Var = this.n;
        jx2Var.f(khqVar);
        khq khqVarD = jx2Var.d();
        w(khqVarD, khqVarD.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        n3y n3yVar;
        int i;
        vqk vqkVar;
        ark arkVar;
        int i2;
        int i3 = 1000;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i4 = message.arg2;
                    this.G.a(1);
                    A0(this.x.c(this.F.e, z), i4 >> 4, i4 & 15, z);
                    break;
                case 2:
                    h();
                    break;
                case 3:
                    W((u2b) message.obj);
                    break;
                case 4:
                    h0((khq) message.obj);
                    break;
                case 5:
                    this.z = (wav) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((wo5) message.obj);
                    return true;
                case 8:
                    v((uqk) message.obj);
                    break;
                case 9:
                    r((uqk) message.obj);
                    break;
                case 10:
                    this.e.i((yez) message.obj);
                    N();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (wo5) message.obj);
                    break;
                case 14:
                    Y((wiq) message.obj);
                    break;
                case 15:
                    Z((wiq) message.obj);
                    break;
                case 16:
                    khq khqVar = (khq) message.obj;
                    w(khqVar, khqVar.a, true, false);
                    break;
                case 17:
                    f0((r2b) message.obj);
                    break;
                case 18:
                    a((r2b) message.obj, message.arg1);
                    break;
                case 19:
                    fbu.u(message.obj);
                    I();
                    throw null;
                case 20:
                    M(message.arg1, message.arg2, (daw) message.obj);
                    break;
                case 21:
                    n0((daw) message.obj);
                    break;
                case 22:
                    H();
                    break;
                case 23:
                    g0(message.arg1 != 0);
                    break;
                case 24:
                    this.y = message.arg1 != 0;
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    N();
                    V(true);
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    N();
                    V(true);
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    z0(message.arg1, message.arg2, (List) message.obj);
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    i0((y1b) message.obj);
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    J();
                    break;
                case 30:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (wo5) pair.second);
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    b0((pc2) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    r0(((Float) message.obj).floatValue());
                    break;
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    p(message.arg1);
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    q();
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    p0((mh20) message.obj);
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    this.C = false;
                    u2b u2bVar = this.D;
                    if (u2bVar != null) {
                        W(u2bVar);
                        this.D = null;
                    }
                    break;
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    l0((r0v) message.obj);
                    break;
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    e0((p2b) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (ParserException e) {
            boolean z2 = e.b;
            byte b = e.c;
            if (b == 1) {
                i2 = z2 ? 3001 : 3003;
            } else {
                if (b == 4) {
                    i2 = z2 ? 3002 : 3004;
                }
                s(e, i3);
            }
            i3 = i2;
            s(e, i3);
        } catch (DataSourceException e2) {
            s(e2, e2.b);
        } catch (ExoPlaybackException e3) {
            e = e3;
            byte b2 = e.d;
            xqk xqkVar = this.q;
            if (b2 == 1 && e.i == null) {
                y1t y1tVar = this.b[e.f];
                vqk vqkVarD = (vqk) xqkVar.m;
                while (vqkVarD != null && !y1tVar.i(vqkVarD)) {
                    vqkVarD = vqkVarD.m;
                }
                if (vqkVarD == null) {
                    vqkVarD = xqkVar.d();
                }
                if (vqkVarD != null) {
                    e = e.a(vqkVarD.g.a);
                }
            }
            int i5 = e.f;
            byte b3 = e.d;
            n3y n3yVar2 = this.h;
            if (b3 == 1 && (arkVar = e.i) != null && A(i5, arkVar)) {
                this.z1 = true;
                f();
                vqk vqkVarK = xqkVar.k(i5);
                vqk vqkVar2 = (vqk) xqkVar.m;
                if (vqkVar2 != vqkVarK) {
                    while (vqkVar2 != null) {
                        vqk vqkVar3 = vqkVar2.m;
                        if (vqkVar3 == vqkVarK) {
                            break;
                        }
                        vqkVar2 = vqkVar3;
                    }
                }
                xqkVar.s(vqkVar2);
                if (this.F.e != 4) {
                    C();
                    n3yVar2.h(2);
                }
            } else {
                ExoPlaybackException exoPlaybackException = this.Y;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.Y;
                }
                if (e.d != 1 || ((vqk) xqkVar.m) == xqkVar.f()) {
                    n3yVar = n3yVar2;
                } else {
                    vqk vqkVarD2 = (vqk) xqkVar.m;
                    while (vqkVarD2 != null && !vqkVarD2.g.a.equals(e.i)) {
                        vqkVarD2 = vqkVarD2.m;
                    }
                    if (vqkVarD2 == null) {
                        vqkVarD2 = xqkVar.d();
                    }
                    while (true) {
                        vqkVar = (vqk) xqkVar.m;
                        if (vqkVar == vqkVarD2) {
                            break;
                        }
                        xqkVar.a();
                    }
                    ln1.A(vqkVar);
                    E(message.what);
                    wqk wqkVar = vqkVar.g;
                    ark arkVar2 = wqkVar.a;
                    long j = wqkVar.b;
                    n3yVar = n3yVar2;
                    this.F = x(arkVar2, j, wqkVar.d, j, true, 0);
                }
                if (e.j && (this.Y == null || (i = e.b) == 5004 || i == 5003)) {
                    sm30.J("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.Y == null) {
                        this.Y = e;
                    }
                    m3y m3yVarC = n3yVar.c(25, e);
                    Handler handler = n3yVar.a;
                    Message message2 = m3yVarC.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    m3yVarC.a();
                } else {
                    sm30.u("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.F = this.F.f(e);
                }
            }
        } catch (DrmSession$DrmSessionException e4) {
            s(e4, e4.b);
        } catch (BehindLiveWindowException e5) {
            s(e5, 1002);
        } catch (IOException e6) {
            s(e6, 2000);
        } catch (RuntimeException e7) {
            ExoPlaybackException exoPlaybackException2 = new ExoPlaybackException(2, e7, ((e7 instanceof IllegalStateException) || (e7 instanceof IllegalArgumentException)) ? 1004 : 1000);
            sm30.u("ExoPlayerImplInternal", "Playback error", exoPlaybackException2);
            v0(true, false);
            this.F = this.F.f(exoPlaybackException2);
        }
        E(message.what);
        return true;
    }

    @Override // defpackage.tqk
    public final void i(uqk uqkVar) {
        this.h.c(8, uqkVar).b();
    }

    public final void i0(y1b y1bVar) {
        this.i1 = y1bVar;
        avy avyVar = this.F.a;
        xqk xqkVar = this.q;
        xqkVar.getClass();
        y1bVar.getClass();
        if (xqkVar.g.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < xqkVar.g.size(); i++) {
            ((vqk) xqkVar.g.get(i)).i();
        }
        xqkVar.g = arrayList;
        xqkVar.o = null;
        xqkVar.p();
    }

    public final void j(vqk vqkVar, int i, boolean z, long j) {
        y1t y1tVar = this.b[i];
        boolean zJ = y1tVar.j();
        f63 f63Var = (f63) y1tVar.e;
        if (zJ) {
            return;
        }
        boolean z2 = vqkVar == ((vqk) this.q.m);
        zez zezVar = vqkVar.o;
        x1t x1tVar = ((x1t[]) zezVar.e)[i];
        x2b x2bVar = ((x2b[]) zezVar.f)[i];
        boolean z3 = s0() && this.F.e == 3;
        boolean z4 = !z && z3;
        this.S++;
        rgu rguVar = vqkVar.c[i];
        long j2 = vqkVar.p;
        ark arkVar = vqkVar.g.a;
        f63 f63Var2 = (f63) y1tVar.f;
        int length = x2bVar != null ? x2bVar.length() : 0;
        a[] aVarArr = new a[length];
        for (int i2 = 0; i2 < length; i2++) {
            x2bVar.getClass();
            aVarArr[i2] = x2bVar.e(i2);
        }
        int i3 = y1tVar.d;
        jx2 jx2Var = this.n;
        if (i3 == 0 || i3 == 2 || i3 == 5) {
            y1tVar.a = true;
            ln1.F(f63Var.i == 0);
            f63Var.e = x1tVar;
            f63Var.r = arkVar;
            f63Var.i = (byte) 1;
            f63Var.q(z4, z2);
            f63Var.A(aVarArr, rguVar, j, j2, arkVar);
            f63Var.B(j, z4, true);
            jx2Var.o(f63Var);
        } else {
            y1tVar.b = true;
            f63Var2.getClass();
            ln1.F(f63Var2.i == 0);
            f63Var2.e = x1tVar;
            f63Var2.r = arkVar;
            f63Var2.i = (byte) 1;
            f63Var2.q(z4, z2);
            f63Var2.A(aVarArr, rguVar, j, j2, arkVar);
            f63Var2.B(j, z4, true);
            jx2Var.o(f63Var2);
        }
        q2b q2bVar = new q2b(this);
        f63 f63VarD = y1tVar.d(vqkVar);
        f63VarD.getClass();
        f63VarD.a(11, q2bVar);
        if (z3 && z2) {
            y1tVar.p();
        }
    }

    public final void j0(int i) {
        this.N = i;
        avy avyVar = this.F.a;
        xqk xqkVar = this.q;
        xqkVar.b = i;
        int iW = xqkVar.w(avyVar);
        if ((iW & 1) != 0) {
            V(true);
        } else if ((iW & 2) != 0) {
            f();
        }
        t(false);
    }

    public final void k(boolean[] zArr, long j) {
        y1t[] y1tVarArr;
        v2b v2bVar;
        long j2;
        ln1.F(!z());
        vqk vqkVarD = this.q.d();
        zez zezVar = vqkVarD.o;
        int i = 0;
        while (true) {
            y1tVarArr = this.b;
            if (i >= y1tVarArr.length) {
                break;
            }
            if (!zezVar.x(i)) {
                y1tVarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < y1tVarArr.length) {
            if (!zezVar.x(i2) || y1tVarArr[i2].i(vqkVarD)) {
                v2bVar = this;
                j2 = j;
            } else {
                v2bVar = this;
                j2 = j;
                v2bVar.j(vqkVarD, i2, zArr[i2], j2);
            }
            i2++;
            this = v2bVar;
            j = j2;
        }
    }

    public final void k0(boolean z) throws Throwable {
        if (!z) {
            u2b u2bVar = this.D;
            n3y n3yVar = this.h;
            if (u2bVar != null && this.C && !n3yVar.a.hasMessages(37)) {
                this.E++;
            }
            int i = this.E;
            if (i > 0) {
                this.v.e(new ci1(this, i, (byte) 5));
            }
            this.E = 0;
            this.C = false;
            n3yVar.g(37);
            u2b u2bVar2 = this.D;
            if (u2bVar2 != null) {
                W(u2bVar2);
                this.D = null;
                this.C = false;
            }
        }
        this.B = z;
        c();
    }

    public final long l(avy avyVar, Object obj, long j) {
        suy suyVar = this.l;
        int i = avyVar.g(obj, suyVar).c;
        tuy tuyVar = this.k;
        avyVar.n(i, tuyVar);
        if (tuyVar.e == -9223372036854775807L || !tuyVar.a() || !tuyVar.h) {
            return -9223372036854775807L;
        }
        long j2 = tuyVar.f;
        return va20.Q((j2 == -9223372036854775807L ? System.currentTimeMillis() : j2 + SystemClock.elapsedRealtime()) - tuyVar.e) - (j + suyVar.e);
    }

    public final void l0(r0v r0vVar) {
        this.A = r0vVar;
        c();
    }

    public final Pair m(avy avyVar) {
        long j = 0;
        if (avyVar.p()) {
            return Pair.create(ihq.u, 0L);
        }
        int iA = avyVar.a(this.O);
        Pair pairI = avyVar.i(this.k, this.l, iA, -9223372036854775807L);
        ark arkVarU = this.q.u(this.F, avyVar, pairI.first, 0L, true, false);
        long jLongValue = ((Long) pairI.second).longValue();
        if (arkVarU.c()) {
            Object obj = arkVarU.a;
            suy suyVar = this.l;
            avyVar.g(obj, suyVar);
            if (arkVarU.c == suyVar.e(arkVarU.b)) {
                so soVar = so.c;
            }
        } else {
            j = jLongValue;
        }
        return Pair.create(arkVarU, Long.valueOf(j));
    }

    public final void m0(boolean z) {
        this.O = z;
        avy avyVar = this.F.a;
        xqk xqkVar = this.q;
        xqkVar.c = z;
        int iW = xqkVar.w(avyVar);
        if ((iW & 1) != 0) {
            V(true);
        } else if ((iW & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long n(vqk vqkVar, int i) {
        if (vqkVar == null) {
            return 0L;
        }
        if (vqkVar.e) {
            y1t[] y1tVarArr = this.b;
            if (y1tVarArr[i].i(vqkVar)) {
                f63 f63VarD = y1tVarArr[i].d(vqkVar);
                Objects.requireNonNull(f63VarD);
                return f63VarD.n;
            }
        }
        return vqkVar.p;
    }

    public final void n0(daw dawVar) throws Throwable {
        this.G.a(1);
        ork orkVar = this.r;
        int size = ((ArrayList) orkVar.e).size();
        if (dawVar.b.length != size) {
            dawVar = new daw(new Random(dawVar.a.nextLong())).a(size);
        }
        orkVar.m = dawVar;
        u(orkVar.b(), false);
    }

    public final long o(long j) {
        vqk vqkVar = (vqk) this.q.n;
        if (vqkVar == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.U - vqkVar.p));
    }

    public final void o0(int i) {
        ihq ihqVarI = this.F;
        if (ihqVarI.e != i) {
            if (i != 2) {
                this.Z = -9223372036854775807L;
            }
            if (i != 3 && ihqVarI.p) {
                ihqVarI = ihqVarI.i(false);
                this.F = ihqVarI;
            }
            this.F = ihqVarI.h(i);
        }
    }

    public final void p(int i) {
        ihq ihqVar = this.F;
        A0(i, ihqVar.n, ihqVar.m, ihqVar.l);
    }

    public final void p0(mh20 mh20Var) {
        for (y1t y1tVar : this.b) {
            f63 f63Var = (f63) y1tVar.e;
            byte b = f63Var.c;
            if (b == 2 || b == 4) {
                f63Var.a(7, mh20Var);
                f63 f63Var2 = (f63) y1tVar.f;
                if (f63Var2 != null) {
                    f63Var2.a(7, mh20Var);
                }
            }
        }
    }

    public final void q() {
        r0(this.A1);
    }

    public final void q0(Object obj, wo5 wo5Var) {
        for (y1t y1tVar : this.b) {
            f63 f63Var = (f63) y1tVar.e;
            if (f63Var.c == 2) {
                int i = y1tVar.d;
                if (i == 5 || i == 3 || i == 1) {
                    f63 f63Var2 = (f63) y1tVar.f;
                    f63Var2.getClass();
                    f63Var2.a(1, obj);
                } else {
                    f63Var.a(1, obj);
                }
            }
        }
        int i2 = this.F.e;
        if (i2 == 3 || i2 == 2) {
            this.h.h(2);
        }
        if (wo5Var != null) {
            wo5Var.c();
        }
    }

    public final void r(uqk uqkVar) {
        xqk xqkVar = this.q;
        vqk vqkVar = (vqk) xqkVar.n;
        if (vqkVar != null && vqkVar.a == uqkVar) {
            xqkVar.r(this.U);
            C();
            return;
        }
        vqk vqkVar2 = (vqk) xqkVar.o;
        if (vqkVar2 == null || vqkVar2.a != uqkVar) {
            return;
        }
        D();
    }

    public final void r0(float f) {
        this.A1 = f;
        float f2 = f * this.x.g;
        for (y1t y1tVar : this.b) {
            f63 f63Var = (f63) y1tVar.e;
            if (f63Var.c == 1) {
                f63Var.a(2, Float.valueOf(f2));
                f63 f63Var2 = (f63) y1tVar.f;
                if (f63Var2 != null) {
                    f63Var2.a(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        ExoPlaybackException exoPlaybackException = new ExoPlaybackException(0, iOException, i);
        vqk vqkVar = (vqk) this.q.m;
        if (vqkVar != null) {
            exoPlaybackException = exoPlaybackException.a(vqkVar.g.a);
        }
        sm30.u("ExoPlayerImplInternal", "Playback error", exoPlaybackException);
        v0(false, false);
        this.F = this.F.f(exoPlaybackException);
    }

    public final boolean s0() {
        ihq ihqVar = this.F;
        return ihqVar.l && ihqVar.n == 0;
    }

    public final void t(boolean z) {
        vqk vqkVar = (vqk) this.q.n;
        ark arkVar = vqkVar == null ? this.F.b : vqkVar.g.a;
        boolean zEquals = this.F.k.equals(arkVar);
        if (!zEquals) {
            this.F = this.F.c(arkVar);
        }
        ihq ihqVar = this.F;
        ihqVar.q = vqkVar == null ? ihqVar.s : vqkVar.d();
        ihq ihqVar2 = this.F;
        ihqVar2.r = o(ihqVar2.q);
        if ((!zEquals || z) && vqkVar != null && vqkVar.e) {
            y0(vqkVar.g.a, vqkVar.o);
        }
    }

    public final boolean t0(avy avyVar, ark arkVar) {
        if (arkVar.c() || avyVar.p()) {
            return false;
        }
        int i = avyVar.g(arkVar.a, this.l).c;
        tuy tuyVar = this.k;
        avyVar.n(i, tuyVar);
        return tuyVar.a() && tuyVar.h && tuyVar.e != -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:158:0x0311 A[PHI: r7
  0x0311: PHI (r7v13 ??) = (r7v39 ??), (r7v40 ??), (r7v41 ??) binds: [B:150:0x02eb, B:152:0x02ef, B:156:0x030c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:237:0x0430  */
    /* JADX WARN: Code duplicated, block: B:238:0x0432  */
    /* JADX WARN: Code duplicated, block: B:243:0x044b  */
    /* JADX WARN: Code duplicated, block: B:245:0x0451  */
    /* JADX WARN: Code duplicated, block: B:246:0x0454  */
    /* JADX WARN: Code duplicated, block: B:250:0x047b  */
    /* JADX WARN: Code duplicated, block: B:255:0x0492  */
    /* JADX WARN: Code duplicated, block: B:256:0x0494  */
    /* JADX WARN: Code duplicated, block: B:259:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:261:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:263:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:264:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:268:0x04dd  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13, types: [avy] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r2v17, types: [avy] */
    /* JADX WARN: Type inference failed for: r2v22, types: [ihq] */
    /* JADX WARN: Type inference failed for: r44v0, types: [v2b] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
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
    public final void u(avy avyVar, boolean z) throws Throwable {
        ark arkVar;
        long j;
        avy avyVar2;
        tuy tuyVar;
        int iA;
        long jK;
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        int iA2;
        boolean z5;
        long j2;
        avy avyVar3;
        long jMin;
        long j3;
        int i2;
        ?? r7;
        t2b t2bVar;
        int i3;
        long jLongValue;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        ?? r13;
        ark arkVar2;
        ?? r14;
        long j4;
        ark arkVar3;
        boolean z10;
        long j5;
        y1t[] y1tVarArr;
        xqk xqkVar;
        long j6;
        ark arkVar4;
        boolean z11;
        long j7;
        long j8;
        ihq ihqVar = this.F;
        u2b u2bVar = this.T;
        xqk xqkVar2 = this.q;
        int i4 = this.N;
        boolean z12 = this.O;
        tuy tuyVar2 = this.k;
        suy suyVar = this.l;
        boolean z13 = this.y;
        if (avyVar.p()) {
            ark arkVar5 = ihq.u;
            boolean z14 = (arkVar5.equals(ihqVar.b) && ihqVar.s == 0) ? false : true;
            avyVar3 = avyVar;
            t2bVar = new t2b(arkVar5, 0L, -9223372036854775807L, false, true, false, z14, z14 && z && !ihqVar.a.p() && !ihqVar.a.g(ihqVar.b.a, suyVar).f, 4);
        } else {
            ark arkVar6 = ihqVar.b;
            Object obj = arkVar6.a;
            avy avyVar4 = ihqVar.a;
            boolean z15 = avyVar4.p() || avyVar4.g(arkVar6.a, suyVar).f;
            long jLongValue2 = (ihqVar.b.c() || z15) ? ihqVar.c : ihqVar.s;
            if (u2bVar != null) {
                arkVar = arkVar6;
                j = 1;
                avyVar2 = avyVar;
                Pair pairS = S(avyVar2, u2bVar, true, i4, z12, tuyVar2, suyVar);
                if (pairS == null) {
                    iA = avyVar2.a(z12);
                    jLongValue = jLongValue2;
                    z9 = true;
                    z8 = false;
                    z7 = false;
                } else {
                    long j9 = u2bVar.c;
                    Object obj2 = pairS.first;
                    if (j9 == -9223372036854775807L) {
                        iA = avyVar2.g(obj2, suyVar).c;
                        jLongValue = jLongValue2;
                        z6 = false;
                    } else {
                        jLongValue = ((Long) pairS.second).longValue();
                        obj = obj2;
                        iA = -1;
                        z6 = true;
                    }
                    z7 = ihqVar.e == 4;
                    z8 = z6;
                    z9 = false;
                }
                z3 = z9;
                z4 = z8;
                z2 = z7;
                i = -1;
                long j10 = jLongValue;
                tuyVar = tuyVar2;
                jLongValue2 = j10;
            } else {
                arkVar = arkVar6;
                j = 1;
                avyVar2 = avyVar;
                if (ihqVar.a.p()) {
                    iA = avyVar2.a(z12);
                    tuyVar = tuyVar2;
                } else if (avyVar2.b(obj) == -1) {
                    int iT = T(tuyVar2, suyVar, i4, z12, obj, ihqVar.a, avyVar2);
                    tuyVar = tuyVar2;
                    avyVar2 = avyVar2;
                    suyVar = suyVar;
                    if (iT == -1) {
                        iA2 = avyVar2.a(z12);
                        z5 = true;
                    } else {
                        iA2 = iT;
                        z5 = false;
                    }
                    z3 = z5;
                    obj = obj;
                    iA = iA2;
                    jLongValue2 = jLongValue2;
                    i = -1;
                    z2 = false;
                    z4 = false;
                } else {
                    tuyVar = tuyVar2;
                    if (jLongValue2 == -9223372036854775807L) {
                        int i5 = avyVar2.g(obj, suyVar).c;
                        obj = obj;
                        iA = i5;
                    } else if (z15) {
                        ihqVar.a.g(arkVar.a, suyVar);
                        if (ihqVar.a.m(suyVar.c, tuyVar, 0L).m == ihqVar.a.b(arkVar.a)) {
                            Pair pairI = avyVar2.i(tuyVar, suyVar, avyVar2.g(obj, suyVar).c, jLongValue2 + suyVar.e);
                            obj = pairI.first;
                            jK = ((Long) pairI.second).longValue();
                        } else if (avyVar2.g(obj, suyVar).d != -9223372036854775807L) {
                            jK = va20.k(jLongValue2, 0L, suyVar.d - 1);
                            obj = obj;
                        } else {
                            obj = obj;
                            jK = jLongValue2;
                        }
                        jLongValue2 = jK;
                        iA = -1;
                        i = -1;
                        z2 = false;
                        z3 = false;
                        z4 = true;
                    } else {
                        obj = obj;
                        iA = -1;
                        i = -1;
                        z2 = false;
                        z3 = false;
                        z4 = false;
                    }
                }
                i = -1;
                z2 = false;
                z3 = false;
                z4 = false;
            }
            if (iA != i) {
                Pair pairI2 = avyVar2.i(tuyVar, suyVar, iA, -9223372036854775807L);
                obj = pairI2.first;
                jLongValue2 = ((Long) pairI2.second).longValue();
                j2 = -9223372036854775807L;
            } else {
                j2 = jLongValue2;
            }
            Object obj3 = obj;
            ark arkVarU = xqkVar2.u(ihqVar, avyVar, obj3, jLongValue2, z13, z15);
            avyVar3 = avyVar;
            int i6 = arkVarU.e;
            boolean z16 = i6 == i || ((i3 = arkVar.e) != i && i6 >= i3);
            boolean zEquals = arkVar.a.equals(obj3);
            boolean z17 = zEquals && !arkVar.c() && !arkVarU.c() && z16;
            if (!z15 && jLongValue2 == j2) {
                Object obj4 = arkVar.a;
                int i7 = arkVar.b;
                if (obj4.equals(arkVarU.a)) {
                    avyVar3.g(arkVarU.a, suyVar);
                    if (arkVar.c()) {
                        suyVar.g(i7);
                    }
                    if (arkVarU.c()) {
                        suyVar.g(arkVarU.b);
                    }
                }
            }
            if (z17) {
                arkVarU = arkVar;
            }
            if (arkVarU.c()) {
                if (arkVarU.equals(arkVar)) {
                    j3 = j2;
                    jMin = ihqVar.s;
                } else {
                    avyVar3.g(arkVarU.a, suyVar);
                    if (arkVarU.c == suyVar.e(arkVarU.b)) {
                        so soVar = so.c;
                    }
                    j3 = j2;
                    jMin = 0;
                }
            } else if (zEquals && arkVar.c()) {
                avyVar3.g(obj3, suyVar).getClass();
                qo qoVarA = so.c.a(arkVar.b);
                qoVarA.getClass();
                long j11 = ihqVar.c;
                if (j11 == -9223372036854775807L || 0 > j11) {
                    int i8 = qoVarA.a;
                    int i9 = arkVar.c;
                    if (i8 <= i9 || qoVarA.d[i9] != 2) {
                        jMin = jLongValue2;
                        j3 = j2;
                    } else {
                        long j12 = avyVar3.g(obj3, suyVar).d;
                        jMin = j12 != -9223372036854775807L ? Math.min(j12 - j, jLongValue2) : jLongValue2;
                        j3 = jMin;
                    }
                } else {
                    jMin = jLongValue2;
                    j3 = j2;
                }
            } else {
                jMin = jLongValue2;
                j3 = j2;
            }
            boolean z18 = (arkVarU.equals(ihqVar.b) && jMin == ihqVar.s) ? false : true;
            int i10 = avyVar3.b(ihqVar.b.a) == -1 ? 4 : 3;
            Object obj5 = arkVarU.a;
            Object obj6 = ihqVar.b.a;
            boolean zEquals2 = obj5.equals(obj6);
            ?? r8 = obj6;
            if (zEquals2) {
                r8 = obj6;
                if (arkVarU.b != -1) {
                    avyVar3.g(arkVarU.a, suyVar).getClass();
                    qo qoVarA2 = so.c.a(arkVarU.b);
                    int i11 = arkVarU.c;
                    int[] iArr = qoVarA2.d;
                    if (i11 < iArr.length) {
                        int i12 = iArr[i11];
                        r8 = i11;
                        if (i12 == 2) {
                            i2 = i10;
                            r7 = r8;
                        }
                    }
                    i2 = 0;
                    r7 = i11;
                } else {
                    i2 = i10;
                    r7 = r8;
                }
            } else {
                i2 = i10;
                r7 = r8;
            }
            t2bVar = new t2b(arkVarU, jMin, j3, z2, z3, z4, z18, z18 && z && !ihqVar.a.p() && !ihqVar.a.g(ihqVar.b.a, suyVar).f, i2);
        }
        ark arkVar7 = t2bVar.a;
        long jX = t2bVar.b;
        try {
            if (t2bVar.e) {
                if (this.F.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            y1t[] y1tVarArr2 = this.b;
            int length = y1tVarArr2.length;
            int i13 = 0;
            ?? r9 = r7;
            while (i13 < length) {
                y1t y1tVar = y1tVarArr2[i13];
                f63 f63Var = (f63) y1tVar.e;
                boolean zEquals3 = f63Var.q.equals(avyVar3);
                if (!zEquals3) {
                    f63Var.q = avyVar3;
                    f63Var.G();
                    f63Var.x();
                }
                f63 f63Var2 = (f63) y1tVar.f;
                if (f63Var2 != null && !f63Var2.q.equals(avyVar3)) {
                    f63Var2.q = avyVar3;
                    f63Var2.G();
                    f63Var2.x();
                }
                i13++;
                r9 = zEquals3;
            }
            try {
                if (t2bVar.g) {
                    avy avyVar5 = avyVar3;
                    if (!avyVar5.p()) {
                        try {
                            for (vqk vqkVar = (vqk) this.q.m; vqkVar != null; vqkVar = vqkVar.m) {
                                if (vqkVar.g.a.equals(arkVar7)) {
                                    vqkVar.g = this.q.l(avyVar5, vqkVar.g);
                                }
                            }
                            arkVar2 = arkVar7;
                            try {
                                jX = X(arkVar2, jX, z(), t2bVar.d);
                            } catch (Throwable th) {
                                th = th;
                                jX = jX;
                                r14 = avyVar5;
                                ihq ihqVar2 = this.F;
                                avy avyVar6 = ihqVar2.a;
                                ark arkVar8 = ihqVar2.b;
                                if (t2bVar.f) {
                                    j4 = jX;
                                } else {
                                    j4 = -9223372036854775807L;
                                }
                                arkVar3 = arkVar2;
                                C0(r14, arkVar3, avyVar6, arkVar8, j4, false);
                                if (t2bVar.g) {
                                    long j13 = t2bVar.c;
                                    z10 = t2bVar.h;
                                    if (z10) {
                                        j5 = jX;
                                    } else {
                                        j5 = this.F.d;
                                    }
                                    this.F = x(arkVar3, jX, j13, j5, z10, t2bVar.i);
                                } else {
                                    long j14 = t2bVar.c;
                                    z10 = t2bVar.h;
                                    if (z10) {
                                        j5 = jX;
                                    } else {
                                        j5 = this.F.d;
                                    }
                                    this.F = x(arkVar3, jX, j14, j5, z10, t2bVar.i);
                                }
                                P();
                                R(r14, this.F.a);
                                this.F = this.F.j(r14);
                                if (!r14.p()) {
                                    this.T = null;
                                }
                                t(false);
                                this.h.h(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            arkVar2 = arkVar7;
                        }
                    }
                    ihq ihqVar3 = this.F;
                    avy avyVar7 = ihqVar3.a;
                    ark arkVar9 = ihqVar3.b;
                    if (t2bVar.f) {
                        j6 = jX;
                    } else {
                        j6 = -9223372036854775807L;
                    }
                    arkVar4 = arkVar2;
                    C0(avyVar, arkVar4, avyVar7, arkVar9, j6, false);
                    if (t2bVar.g || t2bVar.c != this.F.c) {
                        long j15 = t2bVar.c;
                        z11 = t2bVar.h;
                        if (z11) {
                            j8 = jX;
                            j7 = j8;
                        } else {
                            j7 = this.F.d;
                            j8 = jX;
                        }
                        this.F = x(arkVar4, j8, j15, j7, z11, t2bVar.i);
                    }
                    P();
                    R(avyVar, this.F.a);
                    this.F = this.F.j(avyVar);
                    if (!avyVar.p()) {
                        this.T = null;
                    }
                    t(false);
                    this.h.h(2);
                }
                try {
                    long[] jArr = new long[this.b.length];
                    int i14 = 0;
                    while (true) {
                        y1tVarArr = this.b;
                        if (i14 >= y1tVarArr.length) {
                            break;
                        }
                        jArr[i14] = n(((vqk[]) this.q.p)[i14], i14);
                        i14++;
                    }
                    long[] jArr2 = new long[y1tVarArr.length];
                    int i15 = 0;
                    while (true) {
                        int length2 = this.b.length;
                        xqkVar = this.q;
                        if (i15 >= length2) {
                            break;
                        }
                        jArr2[i15] = n(((vqk[]) xqkVar.q)[i15], i15);
                        i15++;
                        arkVar2 = arkVar7;
                        r14 = r13;
                        ihq ihqVar4 = this.F;
                        avy avyVar8 = ihqVar4.a;
                        ark arkVar10 = ihqVar4.b;
                        if (t2bVar.f) {
                            j4 = jX;
                        } else {
                            j4 = -9223372036854775807L;
                        }
                        arkVar3 = arkVar2;
                        C0(r14, arkVar3, avyVar8, arkVar10, j4, false);
                        if (t2bVar.g || t2bVar.c != this.F.c) {
                            long j16 = t2bVar.c;
                            z10 = t2bVar.h;
                            if (z10) {
                                j5 = jX;
                            } else {
                                j5 = this.F.d;
                            }
                            this.F = x(arkVar3, jX, j16, j5, z10, t2bVar.i);
                        }
                        P();
                        R(r14, this.F.a);
                        this.F = this.F.j(r14);
                        if (!r14.p()) {
                            this.T = null;
                        }
                        t(false);
                        this.h.h(2);
                        throw th;
                    }
                    int iX = xqkVar.x(avyVar3, this.U, jArr, jArr2);
                    if ((iX & 1) != 0) {
                        V(false);
                    } else if ((iX & 2) != 0) {
                        f();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r9 = avyVar3;
                    r13 = r9;
                    arkVar2 = arkVar7;
                    r14 = r13;
                    ihq ihqVar5 = this.F;
                    avy avyVar9 = ihqVar5.a;
                    ark arkVar11 = ihqVar5.b;
                    if (t2bVar.f) {
                        j4 = jX;
                    } else {
                        j4 = -9223372036854775807L;
                    }
                    arkVar3 = arkVar2;
                    C0(r14, arkVar3, avyVar9, arkVar11, j4, false);
                    if (t2bVar.g) {
                        long j17 = t2bVar.c;
                        z10 = t2bVar.h;
                        if (z10) {
                            j5 = jX;
                        } else {
                            j5 = this.F.d;
                        }
                        this.F = x(arkVar3, jX, j17, j5, z10, t2bVar.i);
                    } else {
                        long j18 = t2bVar.c;
                        z10 = t2bVar.h;
                        if (z10) {
                            j5 = jX;
                        } else {
                            j5 = this.F.d;
                        }
                        this.F = x(arkVar3, jX, j18, j5, z10, t2bVar.i);
                    }
                    P();
                    R(r14, this.F.a);
                    this.F = this.F.j(r14);
                    if (!r14.p()) {
                        this.T = null;
                    }
                    t(false);
                    this.h.h(2);
                    throw th;
                }
                arkVar2 = arkVar7;
                ihq ihqVar6 = this.F;
                avy avyVar10 = ihqVar6.a;
                ark arkVar12 = ihqVar6.b;
                if (t2bVar.f) {
                    j6 = jX;
                } else {
                    j6 = -9223372036854775807L;
                }
                arkVar4 = arkVar2;
                C0(avyVar, arkVar4, avyVar10, arkVar12, j6, false);
                if (t2bVar.g) {
                    long j19 = t2bVar.c;
                    z11 = t2bVar.h;
                    if (z11) {
                        j8 = jX;
                        j7 = j8;
                    } else {
                        j7 = this.F.d;
                        j8 = jX;
                    }
                    this.F = x(arkVar4, j8, j19, j7, z11, t2bVar.i);
                } else {
                    long j110 = t2bVar.c;
                    z11 = t2bVar.h;
                    if (z11) {
                        j8 = jX;
                        j7 = j8;
                    } else {
                        j7 = this.F.d;
                        j8 = jX;
                    }
                    this.F = x(arkVar4, j8, j110, j7, z11, t2bVar.i);
                }
                P();
                R(avyVar, this.F.a);
                this.F = this.F.j(avyVar);
                if (!avyVar.p()) {
                    this.T = null;
                }
                t(false);
                this.h.h(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            r13 = avyVar3;
        }
    }

    public final void u0() {
        vqk vqkVar = (vqk) this.q.m;
        if (vqkVar == null) {
            return;
        }
        zez zezVar = vqkVar.o;
        int i = 0;
        while (true) {
            y1t[] y1tVarArr = this.b;
            if (i >= y1tVarArr.length) {
                return;
            }
            if (zezVar.x(i)) {
                y1tVarArr[i].p();
            }
            i++;
        }
    }

    public final void v(uqk uqkVar) {
        vqk vqkVar;
        v2b v2bVar;
        xqk xqkVar = this.q;
        vqk vqkVar2 = (vqk) xqkVar.n;
        jx2 jx2Var = this.n;
        if (vqkVar2 != null && vqkVar2.a == uqkVar) {
            vqkVar2.getClass();
            if (!vqkVar2.e) {
                float f = jx2Var.d().a;
                ihq ihqVar = this.F;
                vqkVar2.f(f, ihqVar.a, ihqVar.l);
            }
            y0(vqkVar2.g.a, vqkVar2.o);
            if (vqkVar2 == ((vqk) xqkVar.m)) {
                Q(vqkVar2.g.b, true);
                ln1.F(!z());
                k(new boolean[this.b.length], xqkVar.d().e());
                a0(vqkVar2);
                ihq ihqVar2 = this.F;
                ark arkVar = ihqVar2.b;
                long j = vqkVar2.g.b;
                v2bVar = this;
                v2bVar.F = x(arkVar, j, ihqVar2.c, j, false, 5);
            } else {
                v2bVar = this;
            }
            v2bVar.C();
            return;
        }
        int i = 0;
        while (true) {
            if (i >= xqkVar.g.size()) {
                vqkVar = null;
                break;
            }
            vqkVar = (vqk) xqkVar.g.get(i);
            if (vqkVar.a == uqkVar) {
                break;
            } else {
                i++;
            }
        }
        if (vqkVar != null) {
            ln1.F(!vqkVar.e);
            float f2 = jx2Var.d().a;
            ihq ihqVar3 = this.F;
            vqkVar.f(f2, ihqVar3.a, ihqVar3.l);
            vqk vqkVar3 = (vqk) xqkVar.o;
            if (vqkVar3 == null || vqkVar3.a != uqkVar) {
                return;
            }
            D();
        }
    }

    public final void v0(boolean z, boolean z2) {
        O(z || !this.P, false, true, false);
        this.G.a(z2 ? 1 : 0);
        qo8 qo8Var = this.g;
        ConcurrentHashMap concurrentHashMap = qo8Var.o;
        tiq tiqVar = this.t;
        po8 po8Var = (po8) concurrentHashMap.get(tiqVar);
        if (po8Var != null) {
            int i = po8Var.a - 1;
            po8Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(tiqVar);
                qo8Var.c();
            }
        }
        this.x.c(1, this.F.l);
        o0(1);
    }

    public final void w(khq khqVar, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.G.a(1);
            }
            this.F = this.F.g(khqVar);
        }
        float f2 = khqVar.a;
        vqk vqkVar = (vqk) this.q.m;
        while (true) {
            i = 0;
            if (vqkVar == null) {
                break;
            }
            x2b[] x2bVarArr = (x2b[]) vqkVar.o.f;
            int length = x2bVarArr.length;
            while (i < length) {
                x2b x2bVar = x2bVarArr[i];
                if (x2bVar != null) {
                    x2bVar.i(f2);
                }
                i++;
            }
            vqkVar = vqkVar.m;
        }
        y1t[] y1tVarArr = this.b;
        int length2 = y1tVarArr.length;
        while (i < length2) {
            y1t y1tVar = y1tVarArr[i];
            float f3 = khqVar.a;
            ((f63) y1tVar.e).C(f, f3);
            f63 f63Var = (f63) y1tVar.f;
            if (f63Var != null) {
                f63Var.C(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        jx2 jx2Var = this.n;
        jx2Var.d = false;
        a2x a2xVar = (a2x) jx2Var.e;
        if (a2xVar.b) {
            a2xVar.a(a2xVar.h());
            a2xVar.b = false;
        }
        for (y1t y1tVar : this.b) {
            f63 f63Var = (f63) y1tVar.f;
            f63 f63Var2 = (f63) y1tVar.e;
            if (y1t.k(f63Var2)) {
                y1t.b(f63Var2);
            }
            if (f63Var != null && f63Var.i != 0) {
                y1t.b(f63Var);
            }
        }
    }

    public final ihq x(ark arkVar, long j, long j2, long j3, boolean z, int i) {
        cqs cqsVarG;
        vqk vqkVar;
        boolean z2;
        this.X = (!this.X && j == this.F.s && arkVar.equals(this.F.b)) ? false : true;
        P();
        ihq ihqVar = this.F;
        hbz hbzVar = ihqVar.h;
        zez zezVar = ihqVar.i;
        List list = ihqVar.j;
        if (this.r.b) {
            vqk vqkVar2 = (vqk) this.q.m;
            hbzVar = vqkVar2 == null ? hbz.d : vqkVar2.n;
            zezVar = vqkVar2 == null ? this.f : vqkVar2.o;
            x2b[] x2bVarArr = (x2b[]) zezVar.f;
            nfg nfgVar = new nfg(4);
            boolean z3 = false;
            for (x2b x2bVar : x2bVarArr) {
                if (x2bVar != null) {
                    f2l f2lVar = x2bVar.e(0).m;
                    if (f2lVar == null) {
                        nfgVar.b(new f2l(new e2l[0]));
                    } else {
                        nfgVar.b(f2lVar);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                cqsVarG = nfgVar.g();
            } else {
                ofg ofgVar = sfg.c;
                cqsVarG = cqs.f;
            }
            list = cqsVarG;
            if (vqkVar2 != null) {
                wqk wqkVar = vqkVar2.g;
                if (wqkVar.d != j2) {
                    vqkVar2.g = wqkVar.a(j2);
                }
            }
            y1t[] y1tVarArr = this.b;
            if (!z() && (vqkVar = (vqk) this.q.m) != null) {
                zez zezVar2 = vqkVar.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= y1tVarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (zezVar2.x(i2)) {
                        if (((f63) y1tVarArr[i2].e).c != 1) {
                            z2 = false;
                            break;
                        }
                        if (((x1t[]) zezVar2.e)[i2].a != 0) {
                            z4 = true;
                        }
                    }
                    i2++;
                }
                boolean z5 = z4 && z2;
                if (z5 != this.R) {
                    this.R = z5;
                    if (!z5 && this.F.p) {
                        this.h.h(2);
                    }
                }
            }
        } else if (!arkVar.equals(ihqVar.b)) {
            hbzVar = hbz.d;
            zezVar = this.f;
            ofg ofgVar2 = sfg.c;
            list = cqs.f;
        }
        zez zezVar3 = zezVar;
        List list2 = list;
        hbz hbzVar2 = hbzVar;
        if (z) {
            s2b s2bVar = this.G;
            if (!s2bVar.c || s2bVar.d == 5) {
                s2bVar.a = true;
                s2bVar.c = true;
                s2bVar.d = i;
            } else {
                ln1.w(i == 5);
            }
        }
        ihq ihqVar2 = this.F;
        return ihqVar2.d(arkVar, j, j2, j3, o(ihqVar2.q), hbzVar2, zezVar3, list2);
    }

    public final void x0() {
        vqk vqkVar = (vqk) this.q.n;
        boolean z = this.M || (vqkVar != null && vqkVar.a.f());
        ihq ihqVar = this.F;
        if (z != ihqVar.g) {
            this.F = ihqVar.b(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x0075  */
    public final void y0(ark arkVar, zez zezVar) {
        boolean z;
        vqk vqkVar = (vqk) this.q.n;
        vqkVar.getClass();
        o(vqkVar.d());
        t0(this.F.a, vqkVar.g.a);
        avy avyVar = this.F.a;
        float f = this.n.d().a;
        boolean z2 = this.F.l;
        x2b[] x2bVarArr = (x2b[]) zezVar.f;
        qo8 qo8Var = this.g;
        qo8Var.getClass();
        xfg xfgVar = qo8Var.n;
        tiq tiqVar = this.t;
        Integer num = (Integer) xfgVar.get(tiqVar.a);
        int iIntValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        po8 po8Var = (po8) qo8Var.o.get(tiqVar);
        po8Var.getClass();
        if (iIntValue == -1) {
            eqk eqkVar = avyVar.m(avyVar.g(arkVar.a, qo8Var.b).c, qo8Var.a, 0L).b.b;
            if (eqkVar == null) {
                z = false;
            } else {
                String scheme = eqkVar.a.getScheme();
                if (TextUtils.isEmpty(scheme) || qo8.q.contains(scheme)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            int length = x2bVarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                int i3 = 13107200;
                if (i < length) {
                    x2b x2bVar = x2bVarArr[i];
                    if (x2bVar != null) {
                        switch (x2bVar.n().c) {
                            case SelectStrategy.CONTINUE /* -2 */:
                                i3 = 0;
                                i2 += i3;
                                break;
                            case -1:
                            case 1:
                                i2 += i3;
                                break;
                            case 0:
                                i3 = 144310272;
                                i2 += i3;
                                break;
                            case 2:
                                i3 = z ? 19660800 : 131072000;
                                i2 += i3;
                                break;
                            case 3:
                            case 5:
                            case 6:
                                i3 = 131072;
                                i2 += i3;
                                break;
                            case 4:
                                i3 = 26214400;
                                i2 += i3;
                                break;
                            default:
                                qfu.e();
                                break;
                        }
                        return;
                    }
                    i++;
                } else {
                    iIntValue = va20.j(i2, 13107200, 210239488);
                }
            }
        }
        po8Var.c = iIntValue;
        qo8Var.c();
    }

    public final boolean z() {
        for (int i = 0; i < this.b.length; i++) {
            xqk xqkVar = this.q;
            if (((vqk) xqkVar.m) != ((vqk[]) xqkVar.p)[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(int i, int i2, List list) throws Throwable {
        this.G.a(1);
        ork orkVar = this.r;
        orkVar.getClass();
        ArrayList arrayList = (ArrayList) orkVar.e;
        ln1.w(i >= 0 && i <= i2 && i2 <= arrayList.size());
        ln1.w(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((nrk) arrayList.get(i3)).a.r((hqk) list.get(i3 - i));
        }
        u(orkVar.b(), false);
    }
}
