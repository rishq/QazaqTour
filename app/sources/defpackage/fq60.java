package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import androidx.core.app.NotificationManagerCompat;
import com.google.android.gms.internal.ads.zzhs;
import com.google.android.gms.internal.ads.zzju;
import io.ktor.http.ContentType;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fq60 extends x0 {
    public static final /* synthetic */ int Z = 0;
    public final eig A;
    public final short B;
    public int C;
    public int D;
    public boolean E;
    public final zt60 F;
    public final ao60 G;
    public rb40 H;
    public b340 I;
    public Object J;
    public Surface K;
    public final boolean L;
    public ie50 M;
    public final if50 N;
    public float O;
    public boolean P;
    public final boolean Q;
    public boolean R;
    public final int S;
    public b340 T;
    public at60 U;
    public int V;
    public long W;
    public final sk40 X;
    public q470 Y;
    public final zez d;
    public final rb40 e;
    public final eig f;
    public final Context g;
    public final bu60 h;
    public final gm60[] i;
    public final gm60[] j;
    public final z570 k;
    public final ch50 l;
    public final gr60 m;
    public final q7c n;
    public final CopyOnWriteArraySet o;
    public final tg40 p;
    public final ArrayList q;
    public final boolean r;
    public final ow60 s;
    public final Looper t;
    public final o670 u;
    public final we50 v;
    public final tp60 w;
    public final wp60 x;
    public final e060 y;
    public final eig z;

    static {
        a140.a("media3.exoplayer");
    }

    public fq60(vl40 vl40Var, bu60 bu60Var) {
        ix60 ix60Var;
        boolean zEquals;
        super((byte) 21);
        this.f = new eig((byte) 15, false);
        try {
            uwm.S("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.6.0-alpha01] [" + vi50.e + "]");
            this.g = ((Context) vl40Var.d).getApplicationContext();
            this.s = new ow60(we50.a);
            this.S = NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
            this.N = if50.b;
            this.L = true;
            this.P = false;
            this.B = (short) 2000;
            tp60 tp60Var = new tp60(this);
            this.w = tp60Var;
            this.x = new wp60();
            Handler handler = new Handler((Looper) vl40Var.i);
            this.i = ts40.s((ts40) ((vo30) ((vo30) vl40Var.c).c).c, handler, tp60Var, tp60Var);
            this.j = new gm60[2];
            int i = 0;
            while (true) {
                gm60[] gm60VarArr = this.j;
                int length = gm60VarArr.length;
                if (i >= 2) {
                    break;
                }
                gm60 gm60Var = this.i[i];
                gm60VarArr[i] = null;
                i++;
            }
            this.k = (z570) ((c060) vl40Var.f).mo550b();
            Context context = ((sr1) vl40Var.e).b;
            new as30();
            new g620(context);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            map.clear();
            map2.clear();
            this.u = o670.c(((fn3) vl40Var.h).b);
            this.r = true;
            this.F = (zt60) vl40Var.j;
            Looper looper = (Looper) vl40Var.i;
            this.t = looper;
            we50 we50Var = we50.a;
            this.v = we50Var;
            this.h = bu60Var;
            this.n = new q7c(looper, we50Var, new s760((byte) 7));
            this.o = new CopyOnWriteArraySet();
            this.q = new ArrayList();
            this.Y = new q470();
            this.G = ao60.a;
            int length2 = this.i.length;
            this.d = new zez(new xt60[2], new b670[2], zm40.b, (c670) null);
            this.p = new tg40();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32};
            for (int i2 = 0; i2 < 20; i2++) {
                int i3 = iArr[i2];
                i150.f(!false);
                sparseBooleanArray.append(i3, true);
            }
            this.k.getClass();
            i150.f(!false);
            sparseBooleanArray.append(29, true);
            i150.f(!false);
            d470 d470Var = new d470(sparseBooleanArray);
            this.e = new rb40(d470Var);
            SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
            for (int i4 = 0; i4 < d470Var.a.size(); i4++) {
                int iA = d470Var.a(i4);
                i150.f(!false);
                sparseBooleanArray2.append(iA, true);
            }
            i150.f(!false);
            sparseBooleanArray2.append(4, true);
            i150.f(!false);
            sparseBooleanArray2.append(10, true);
            i150.f(!false);
            this.H = new rb40(new d470(sparseBooleanArray2));
            this.l = this.v.a(this.t, null);
            sk40 sk40Var = new sk40(this);
            this.X = sk40Var;
            this.U = at60.g(this.d);
            this.s.f(this.h, this.t);
            if (vi50.a < 31) {
                ix60Var = new ix60();
            } else {
                Context context2 = this.g;
                MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context2.getSystemService("media_metrics");
                bx60 bx60Var = mediaMetricsManager == null ? null : new bx60(context2, mediaMetricsManager.createPlaybackSession());
                if (bx60Var == null) {
                    uwm.T("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    ix60Var = new ix60(LogSessionId.LOG_SESSION_ID_NONE);
                } else {
                    n2(bx60Var);
                    ix60Var = new ix60(bx60Var.d.getSessionId());
                }
            }
            gr60 gr60Var = new gr60(this.i, this.j, this.k, this.d, (mr60) ((c060) vl40Var.g).mo550b(), this.u, this.s, this.F, (pm60) vl40Var.k, this.t, this.v, sk40Var, ix60Var, this.G);
            this.m = gr60Var;
            Looper looper2 = gr60Var.k;
            this.O = 1.0f;
            b340 b340Var = b340.B;
            this.I = b340Var;
            this.T = b340Var;
            this.V = -1;
            AudioManager audioManager = (AudioManager) this.g.getSystemService(ContentType.Audio.TYPE);
            int iGenerateAudioSessionId = audioManager == null ? -1 : audioManager.generateAudioSessionId();
            int i5 = jy40.a;
            this.Q = true;
            ow60 ow60Var = this.s;
            q7c q7cVar = this.n;
            if (ow60Var == null) {
                throw null;
            }
            q7cVar.g(ow60Var);
            o670 o670Var = this.u;
            Handler handler2 = new Handler(this.t);
            ow60 ow60Var2 = this.s;
            o670Var.getClass();
            ow60Var2.getClass();
            l670 l670Var = o670Var.c;
            CopyOnWriteArrayList<k670> copyOnWriteArrayList = (CopyOnWriteArrayList) l670Var.b;
            for (k670 k670Var : copyOnWriteArrayList) {
                if (k670Var.b == ow60Var2) {
                    k670Var.c = true;
                    copyOnWriteArrayList.remove(k670Var);
                }
            }
            ((CopyOnWriteArrayList) l670Var.b).add(new k670(handler2, ow60Var2));
            this.o.add(this.w);
            ((Context) vl40Var.d).getApplicationContext();
            new bl60(handler);
            Context context3 = (Context) vl40Var.d;
            byte b = 7;
            e060 e060Var = new e060(b);
            g060.a(new hn3(context3, b));
            this.y = e060Var;
            mz50.k(null, null);
            Context context4 = (Context) vl40Var.d;
            we50 we50Var2 = this.v;
            eig eigVar = new eig((byte) 19, false);
            context4.getApplicationContext();
            we50Var2.a(looper2, null);
            this.z = eigVar;
            Context context5 = (Context) vl40Var.d;
            we50 we50Var3 = this.v;
            eig eigVar2 = new eig((byte) 20, false);
            context5.getApplicationContext();
            we50Var3.a(looper2, null);
            this.A = eigVar2;
            int i6 = ux60.a;
            gs40 gs40Var = gs40.d;
            this.M = ie50.c;
            z570 z570Var = this.k;
            if50 if50Var = this.N;
            synchronized (z570Var.c) {
                zEquals = z570Var.h.equals(if50Var);
                z570Var.h = if50Var;
            }
            if (!zEquals) {
                z570Var.c();
            }
            e2(1, 10, Integer.valueOf(iGenerateAudioSessionId));
            e2(2, 10, Integer.valueOf(iGenerateAudioSessionId));
            e2(1, 3, this.N);
            e2(2, 4, Integer.valueOf(this.L ? 1 : 0));
            e2(2, 5, 0);
            e2(1, 9, Boolean.valueOf(this.P));
            e2(2, 7, this.x);
            e2(6, 8, this.x);
            e2(-1, 16, Integer.valueOf(this.S));
            this.f.i();
        } catch (Throwable th) {
            this.f.i();
            throw th;
        }
    }

    public static long a2(at60 at60Var) {
        nh40 nh40Var = new nh40();
        tg40 tg40Var = new tg40();
        at60Var.a.n(at60Var.b.a, tg40Var);
        long j = at60Var.c;
        if (j != -9223372036854775807L) {
            return j;
        }
        at60Var.a.e(tg40Var.c, nh40Var, 0L).getClass();
        return 0L;
    }

    public final void A(boolean z) {
        at60 at60Var = this.U;
        if (at60Var.l == z && at60Var.n == 0 && at60Var.m == 1) {
            return;
        }
        this.C++;
        at60 at60VarC = at60Var.c(1, 0, z);
        Handler handler = this.m.i.a;
        vf50 vf50VarE = ch50.e();
        vf50VarE.a = handler.obtainMessage(1, z ? 1 : 0, 1);
        vf50VarE.a();
        h2(at60VarC, 0, false, 5, -9223372036854775807L, -1);
    }

    @Override // defpackage.x0
    public final void C1(int i, long j) {
        i2();
        if (i == -1) {
            return;
        }
        i150.d(i >= 0);
        ci40 ci40Var = this.U.a;
        if (ci40Var.o() || i < ci40Var.c()) {
            ow60 ow60Var = this.s;
            if (!ow60Var.i) {
                gu60 gu60VarG = ow60Var.g();
                ow60Var.i = true;
                ow60Var.i(gu60VarG, -1, new bz50((byte) 11));
            }
            this.C++;
            if (U1()) {
                uwm.T("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                s2b s2bVar = new s2b(this.U);
                s2bVar.b(1);
                fq60 fq60Var = (fq60) this.X.b;
                fq60Var.l.b(new z250(fq60Var, s2bVar, HttpConstants.CR));
                return;
            }
            at60 at60VarE = this.U;
            int i2 = at60VarE.e;
            if (i2 == 3 || (i2 == 4 && !ci40Var.o())) {
                at60VarE = this.U.e(2);
            }
            int iG1 = G1();
            at60 at60VarC2 = c2(at60VarE, ci40Var, b2(ci40Var, i, j));
            long jT = vi50.t(j);
            gr60 gr60Var = this.m;
            gr60Var.getClass();
            gr60Var.i.a(3, new zq60(ci40Var, i, jT)).a();
            h2(at60VarC2, 0, true, 1, Z1(at60VarC2), iG1);
        }
    }

    @Override // defpackage.x0
    public final void D() {
        i2();
    }

    @Override // defpackage.x0
    public final int D1() {
        i2();
        if (U1()) {
            return this.U.b.b;
        }
        return -1;
    }

    @Override // defpackage.x0
    public final int F1() {
        i2();
        if (U1()) {
            return this.U.b.c;
        }
        return -1;
    }

    @Override // defpackage.x0
    public final int G1() {
        i2();
        int iX1 = X1(this.U);
        if (iX1 == -1) {
            return 0;
        }
        return iX1;
    }

    @Override // defpackage.x0
    public final void I1() {
        i2();
    }

    @Override // defpackage.x0
    public final long J1() {
        i2();
        return Y1(this.U);
    }

    @Override // defpackage.x0
    public final long L1() {
        i2();
        return vi50.w(Z1(this.U));
    }

    @Override // defpackage.x0
    public final long M1() {
        i2();
        return vi50.w(this.U.q);
    }

    @Override // defpackage.x0
    public final ci40 N1() {
        i2();
        return this.U.a;
    }

    @Override // defpackage.x0
    public final zm40 P1() {
        i2();
        return (zm40) this.U.i.g;
    }

    @Override // defpackage.x0
    public final boolean T1() {
        i2();
        return this.U.l;
    }

    @Override // defpackage.x0
    public final boolean U1() {
        i2();
        return this.U.b.b();
    }

    public final void V1() {
        String str;
        byte b;
        boolean z;
        u570 u570Var;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str2 = vi50.e;
        HashSet hashSet = a140.a;
        synchronized (a140.class) {
            str = a140.b;
        }
        StringBuilder sbW = rr4.w("Release ", hexString, " [AndroidXMedia3/1.6.0-alpha01] [", str2, "] [");
        sbW.append(str);
        sbW.append("]");
        uwm.S("ExoPlayerImpl", sbW.toString());
        i2();
        eig eigVar = this.z;
        if (eigVar.c) {
            eigVar.c = false;
        }
        eig eigVar2 = this.A;
        if (eigVar2.c) {
            eigVar2.c = false;
        }
        gr60 gr60Var = this.m;
        synchronized (gr60Var) {
            b = 7;
            if (gr60Var.A || !gr60Var.k.getThread().isAlive()) {
                z = true;
            } else {
                gr60Var.i.c(7);
                gr60Var.J(new iq60(gr60Var), 500L);
                z = gr60Var.A;
            }
        }
        if (!z) {
            q7c q7cVar = this.n;
            q7cVar.i(10, new r760(b));
            q7cVar.h();
        }
        this.n.j();
        this.l.a.removeCallbacksAndMessages(null);
        o670 o670Var = this.u;
        ow60 ow60Var = this.s;
        CopyOnWriteArrayList<k670> copyOnWriteArrayList = (CopyOnWriteArrayList) o670Var.c.b;
        for (k670 k670Var : copyOnWriteArrayList) {
            if (k670Var.b == ow60Var) {
                k670Var.c = true;
                copyOnWriteArrayList.remove(k670Var);
            }
        }
        this.U.getClass();
        at60 at60VarE = this.U.e(1);
        this.U = at60VarE;
        at60 at60VarA = at60VarE.a(at60VarE.b);
        this.U = at60VarA;
        at60VarA.p = at60VarA.r;
        this.U.q = 0L;
        ow60 ow60Var2 = this.s;
        ch50 ch50Var = ow60Var2.h;
        i150.c(ch50Var);
        ch50Var.b(new kd50((Object) ow60Var2, (byte) 24));
        z570 z570Var = this.k;
        synchronized (z570Var.c) {
            try {
                if (vi50.a >= 32 && (u570Var = z570Var.g) != null) {
                    u570Var.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        z570Var.a = null;
        z570Var.b = null;
        Surface surface = this.K;
        if (surface != null) {
            surface.release();
            this.K = null;
        }
        int i = jy40.a;
    }

    public final void W1(ts40 ts40Var) {
        i2();
        q7c q7cVar = this.s.f;
        q7cVar.k();
        CopyOnWriteArraySet<h850> copyOnWriteArraySet = (CopyOnWriteArraySet) q7cVar.f;
        for (h850 h850Var : copyOnWriteArraySet) {
            if (h850Var.a.equals(ts40Var)) {
                s750 s750Var = (s750) q7cVar.e;
                h850Var.d = true;
                if (h850Var.c) {
                    h850Var.c = false;
                    s750Var.h(h850Var.a, h850Var.b.d());
                }
                copyOnWriteArraySet.remove(h850Var);
            }
        }
    }

    public final int X1(at60 at60Var) {
        return at60Var.a.o() ? this.V : at60Var.a.n(at60Var.b.a, this.p).c;
    }

    public final long Y1(at60 at60Var) {
        long jW = vi50.w(0L);
        z270 z270Var = at60Var.b;
        ci40 ci40Var = at60Var.a;
        if (!z270Var.b()) {
            return vi50.w(Z1(at60Var));
        }
        ci40Var.n(at60Var.b.a, this.p);
        long j = at60Var.c;
        if (j != -9223372036854775807L) {
            return vi50.w(j) + jW;
        }
        ci40Var.e(X1(at60Var), (nh40) this.c, 0L).getClass();
        return jW;
    }

    public final long Z1(at60 at60Var) {
        if (at60Var.a.o()) {
            return vi50.t(this.W);
        }
        long j = at60Var.r;
        if (at60Var.b.b()) {
            return j;
        }
        at60Var.a.n(at60Var.b.a, this.p);
        return j;
    }

    public final Pair b2(ci40 ci40Var, int i, long j) {
        nh40 nh40Var = (nh40) this.c;
        if (ci40Var.o()) {
            this.V = i;
            if (j == -9223372036854775807L) {
                j = 0;
            }
            this.W = j;
            return null;
        }
        if (i == -1 || i >= ci40Var.c()) {
            i = ci40Var.g(false);
            ci40Var.e(i, nh40Var, 0L).getClass();
            j = vi50.w(0L);
        }
        return ci40Var.l(nh40Var, this.p, i, vi50.t(j));
    }

    public final at60 c2(at60 at60Var, ci40 ci40Var, Pair pair) {
        List list;
        i150.d(ci40Var.o() || pair != null);
        ci40 ci40Var2 = at60Var.a;
        long jY1 = Y1(at60Var);
        at60 at60VarF = at60Var.f(ci40Var);
        if (ci40Var.o()) {
            z270 z270Var = at60.t;
            long jT = vi50.t(this.W);
            zez zezVar = this.d;
            e570 e570Var = e570.d;
            m160 m160Var = o160.c;
            at60 at60VarA = at60VarF.b(z270Var, jT, jT, jT, 0L, e570Var, zezVar, g260.f).a(z270Var);
            at60VarA.p = at60VarA.r;
            return at60VarA;
        }
        Object obj = at60VarF.b.a;
        int i = vi50.a;
        boolean zEquals = obj.equals(pair.first);
        z270 z270Var2 = !zEquals ? new z270(pair.first, -1L) : at60VarF.b;
        long jLongValue = ((Long) pair.second).longValue();
        long jT2 = vi50.t(jY1);
        if (!ci40Var2.o()) {
            ci40Var2.n(obj, this.p);
        }
        if (!zEquals || jLongValue < jT2) {
            z270 z270Var3 = z270Var2;
            i150.f(!z270Var3.b());
            e570 e570Var2 = !zEquals ? e570.d : at60VarF.h;
            zez zezVar2 = !zEquals ? this.d : at60VarF.i;
            if (zEquals) {
                list = at60VarF.j;
            } else {
                m160 m160Var2 = o160.c;
                list = g260.f;
            }
            at60 at60VarA2 = at60VarF.b(z270Var3, jLongValue, jLongValue, jLongValue, 0L, e570Var2, zezVar2, list).a(z270Var3);
            at60VarA2.p = jLongValue;
            return at60VarA2;
        }
        if (jLongValue != jT2) {
            z270 z270Var4 = z270Var2;
            i150.f(!z270Var4.b());
            long jMax = Math.max(0L, at60VarF.q - (jLongValue - jT2));
            long j = at60VarF.p;
            if (at60VarF.k.equals(at60VarF.b)) {
                j = jLongValue + jMax;
            }
            at60 at60VarB = at60VarF.b(z270Var4, jLongValue, jLongValue, jLongValue, jMax, at60VarF.h, at60VarF.i, at60VarF.j);
            at60VarB.p = j;
            return at60VarB;
        }
        int iA = ci40Var.a(at60VarF.k.a);
        if (iA != -1 && ci40Var.d(iA, this.p, false).c == ci40Var.n(z270Var2.a, this.p).c) {
            return at60VarF;
        }
        ci40Var.n(z270Var2.a, this.p);
        boolean zB = z270Var2.b();
        tg40 tg40Var = this.p;
        long jA = zB ? tg40Var.a(z270Var2.b, z270Var2.c) : tg40Var.d;
        z270 z270Var5 = z270Var2;
        at60 at60VarA3 = at60VarF.b(z270Var5, at60VarF.r, at60VarF.r, at60VarF.d, jA - at60VarF.r, at60VarF.h, at60VarF.i, at60VarF.j).a(z270Var5);
        at60VarA3.p = jA;
        return at60VarA3;
    }

    @Override // defpackage.x0
    public final int d() {
        i2();
        if (this.U.a.o()) {
            return 0;
        }
        at60 at60Var = this.U;
        return at60Var.a.a(at60Var.b.a);
    }

    public final void d2(int i, int i2) {
        ie50 ie50Var = this.M;
        if (i == ie50Var.a && i2 == ie50Var.b) {
            return;
        }
        this.M = new ie50(i, i2);
        a960 a960Var = new a960((byte) 6);
        q7c q7cVar = this.n;
        q7cVar.i(24, a960Var);
        q7cVar.h();
        e2(2, 14, new ie50(i, i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e2(int i, int i2, Object obj) {
        gm60[] gm60VarArr = this.i;
        int length = gm60VarArr.length;
        for (int i3 = 0; i3 < 2; i3++) {
            gm60 gm60Var = gm60VarArr[i3];
            if (i == -1 || gm60Var.c == i) {
                X1(this.U);
                gr60 gr60Var = this.m;
                ci40 ci40Var = this.U.a;
                et60 et60Var = new et60(gr60Var, gm60Var, gr60Var.k);
                i150.f(!et60Var.e);
                et60Var.b = i2;
                i150.f(!et60Var.e);
                et60Var.c = obj;
                i150.f(!et60Var.e);
                et60Var.e = true;
                synchronized (gr60Var) {
                    if (gr60Var.A || !gr60Var.k.getThread().isAlive()) {
                        uwm.T("ExoPlayerImplInternal", "Ignoring messages sent after release.");
                        et60Var.a(false);
                    } else {
                        gr60Var.i.a(14, et60Var).a();
                    }
                }
            }
        }
    }

    @Override // defpackage.x0
    public final int f() {
        i2();
        return this.U.e;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0052 A[DONT_GENERATE] */
    public final void f2(Surface surface) {
        Object obj = this.J;
        boolean z = false;
        boolean z2 = true;
        if (obj != null && obj != surface) {
            z = true;
        }
        long j = z ? this.B : -9223372036854775807L;
        gr60 gr60Var = this.m;
        synchronized (gr60Var) {
            if (!gr60Var.A && gr60Var.k.getThread().isAlive()) {
                AtomicBoolean atomicBoolean = new AtomicBoolean();
                gr60Var.i.a(30, new Pair(surface, atomicBoolean)).a();
                if (j != -9223372036854775807L) {
                    gr60Var.J(new dt40(atomicBoolean), j);
                    z2 = atomicBoolean.get();
                }
            }
        }
        if (z) {
            Object obj2 = this.J;
            Surface surface2 = this.K;
            if (obj2 == surface2) {
                surface2.release();
                this.K = null;
            }
        }
        this.J = surface;
        if (z2) {
            return;
        }
        g2(new zzhs(2, new zzju("Detaching surface timed out."), 1003));
    }

    public final void g2(zzhs zzhsVar) {
        at60 at60Var = this.U;
        at60 at60VarA = at60Var.a(at60Var.b);
        at60VarA.p = at60VarA.r;
        at60VarA.q = 0L;
        at60 at60VarE = at60VarA.e(1);
        if (zzhsVar != null) {
            at60VarE = at60VarE.d(zzhsVar);
        }
        at60 at60Var2 = at60VarE;
        this.C++;
        Handler handler = this.m.i.a;
        vf50 vf50VarE = ch50.e();
        vf50VarE.a = handler.obtainMessage(6);
        vf50VarE.a();
        h2(at60Var2, 0, false, 5, -9223372036854775807L, -1);
    }

    @Override // defpackage.x0
    public final int h() {
        i2();
        return this.U.n;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:104:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:107:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:122:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:125:0x0200  */
    /* JADX WARN: Code duplicated, block: B:128:0x0206  */
    /* JADX WARN: Code duplicated, block: B:131:0x020c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0212  */
    /* JADX WARN: Code duplicated, block: B:137:0x021a  */
    /* JADX WARN: Code duplicated, block: B:141:0x0233  */
    /* JADX WARN: Code duplicated, block: B:142:0x0235  */
    /* JADX WARN: Code duplicated, block: B:145:0x023c  */
    /* JADX WARN: Code duplicated, block: B:146:0x023e  */
    /* JADX WARN: Code duplicated, block: B:149:0x0243  */
    /* JADX WARN: Code duplicated, block: B:151:0x024e  */
    /* JADX WARN: Code duplicated, block: B:161:0x0262  */
    /* JADX WARN: Code duplicated, block: B:164:0x0273  */
    /* JADX WARN: Code duplicated, block: B:168:0x027e  */
    /* JADX WARN: Code duplicated, block: B:171:0x0286  */
    /* JADX WARN: Code duplicated, block: B:172:0x0288  */
    /* JADX WARN: Code duplicated, block: B:174:0x028b  */
    /* JADX WARN: Code duplicated, block: B:176:0x029a  */
    /* JADX WARN: Code duplicated, block: B:178:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:179:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:182:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:184:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:185:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:187:0x0301  */
    /* JADX WARN: Code duplicated, block: B:188:0x0307 A[PHI: r14
  0x0307: PHI (r14v23 long) = (r14v22 long), (r14v29 long), (r14v30 long) binds: [B:191:0x0313, B:189:0x030a, B:187:0x0301] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:189:0x030a  */
    /* JADX WARN: Code duplicated, block: B:190:0x030d  */
    /* JADX WARN: Code duplicated, block: B:192:0x0315  */
    /* JADX WARN: Code duplicated, block: B:195:0x0344  */
    /* JADX WARN: Code duplicated, block: B:196:0x0376  */
    /* JADX WARN: Code duplicated, block: B:199:0x038e  */
    /* JADX WARN: Code duplicated, block: B:200:0x039b  */
    /* JADX WARN: Code duplicated, block: B:202:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:205:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:208:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:210:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:213:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:216:0x0411  */
    /* JADX WARN: Code duplicated, block: B:218:0x041d  */
    /* JADX WARN: Code duplicated, block: B:219:0x042a  */
    /* JADX WARN: Code duplicated, block: B:222:0x042f  */
    /* JADX WARN: Code duplicated, block: B:225:0x043d  */
    /* JADX WARN: Code duplicated, block: B:230:0x0450  */
    /* JADX WARN: Code duplicated, block: B:233:0x0461  */
    /* JADX WARN: Code duplicated, block: B:236:0x0477  */
    /* JADX WARN: Code duplicated, block: B:239:0x048e  */
    /* JADX WARN: Code duplicated, block: B:245:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:248:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:249:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:251:0x04df  */
    /* JADX WARN: Code duplicated, block: B:252:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:255:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:256:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:258:0x0501  */
    /* JADX WARN: Code duplicated, block: B:259:0x0504  */
    /* JADX WARN: Code duplicated, block: B:265:0x0524  */
    /* JADX WARN: Code duplicated, block: B:271:0x0541  */
    /* JADX WARN: Code duplicated, block: B:275:0x055b A[LOOP:0: B:273:0x0553->B:275:0x055b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:277:0x0567  */
    /* JADX WARN: Code duplicated, block: B:281:0x0570  */
    /* JADX WARN: Code duplicated, block: B:283:0x0573  */
    /* JADX WARN: Code duplicated, block: B:287:0x057c  */
    /* JADX WARN: Code duplicated, block: B:289:0x057f  */
    /* JADX WARN: Code duplicated, block: B:295:0x058b  */
    /* JADX WARN: Code duplicated, block: B:299:0x0592  */
    /* JADX WARN: Code duplicated, block: B:303:0x059c  */
    /* JADX WARN: Code duplicated, block: B:305:0x059f  */
    /* JADX WARN: Code duplicated, block: B:311:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:315:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:317:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:321:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:323:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:327:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:329:0x05d7  */
    /* JADX WARN: Code duplicated, block: B:332:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:45:0x011c  */
    /* JADX WARN: Code duplicated, block: B:48:0x012b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0136 A[LOOP:2: B:49:0x0131->B:51:0x0136, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x0154  */
    /* JADX WARN: Code duplicated, block: B:57:0x0158  */
    /* JADX WARN: Code duplicated, block: B:60:0x0172  */
    /* JADX WARN: Code duplicated, block: B:62:0x0178  */
    /* JADX WARN: Code duplicated, block: B:65:0x017e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0184  */
    /* JADX WARN: Code duplicated, block: B:71:0x018a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0190  */
    /* JADX WARN: Code duplicated, block: B:77:0x0196  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:92:0x01be  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ca  */
    public final void h2(final at60 at60Var, int i, boolean z, int i2, long j, int i3) {
        int i4;
        boolean z2;
        Pair pair;
        boolean z3;
        int i5;
        boolean zBooleanValue;
        p18 p18VarA;
        List list;
        int i6;
        f440 f440Var;
        s340[] s340VarArr;
        ci40 ci40VarN1;
        p18 p18VarA2;
        b340 b340Var;
        b340 b340Var2;
        o160 o160Var;
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        CharSequence charSequence4;
        CharSequence charSequence5;
        byte[] bArr;
        Integer num;
        Integer num2;
        Integer num3;
        Boolean bool;
        Integer num4;
        Integer num5;
        Integer num6;
        Integer num7;
        Integer num8;
        Integer num9;
        Integer num10;
        CharSequence charSequence6;
        CharSequence charSequence7;
        CharSequence charSequence8;
        Integer num11;
        Integer num12;
        CharSequence charSequence9;
        CharSequence charSequence10;
        Integer num13;
        boolean zEquals;
        boolean z4;
        boolean z5;
        eig eigVar;
        eig eigVar2;
        int iF;
        boolean zT1;
        boolean zT2;
        boolean z6;
        boolean z7;
        byte b;
        zez zezVar;
        zez zezVar2;
        byte b2;
        byte b3;
        final byte b4;
        rb40 rb40Var;
        bu60 bu60Var;
        boolean zU1;
        ci40 ci40VarN2;
        boolean z8;
        ci40 ci40VarN3;
        int iK;
        int i7;
        boolean z9;
        ci40 ci40VarN4;
        int iG1;
        boolean z10;
        boolean z11;
        ci40 ci40VarN5;
        boolean z12;
        ci40 ci40VarN6;
        boolean z13;
        boolean zO;
        h6d h6dVar;
        d470 d470Var;
        int i8;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        rb40 rb40Var2;
        tg40 tg40Var;
        int i9;
        Object obj;
        o040 o040Var;
        Object obj2;
        int i10;
        z270 z270Var;
        boolean zB;
        long jA2;
        long jA3;
        int iG2;
        Object obj3;
        o040 o040Var2;
        Object obj4;
        int iA;
        long jW;
        long jW2;
        boolean zB2;
        z270 z270Var2;
        int i11 = i2;
        at60 at60Var2 = this.U;
        this.U = at60Var;
        boolean zEquals2 = at60Var2.a.equals(at60Var.a);
        ci40 ci40Var = at60Var2.a;
        ci40 ci40Var2 = at60Var.a;
        int i12 = 0;
        if (!ci40Var2.o() || !ci40Var.o()) {
            if (ci40Var2.o() != ci40Var.o()) {
                pair = new Pair(Boolean.TRUE, 3);
            } else if (ci40Var.e(ci40Var.n(at60Var2.b.a, this.p).c, (nh40) this.c, 0L).a.equals(ci40Var2.e(ci40Var2.n(at60Var.b.a, this.p).c, (nh40) this.c, 0L).a)) {
                if (!z) {
                    i4 = i11;
                    z2 = false;
                } else if (i11 != 0) {
                    i4 = i11;
                    z2 = true;
                } else if (at60Var2.b.d < at60Var.b.d) {
                    pair = new Pair(Boolean.TRUE, 0);
                    z2 = true;
                    i4 = 0;
                } else {
                    z2 = true;
                    i4 = 0;
                }
                pair = new Pair(Boolean.FALSE, -1);
            } else {
                if (z) {
                    if (i11 == 0) {
                        z3 = true;
                        i5 = 1;
                        i11 = 0;
                    } else {
                        z3 = true;
                    }
                    pair = new Pair(Boolean.TRUE, Integer.valueOf(i5));
                    boolean z21 = z3;
                    i4 = i11;
                    z2 = z21;
                } else {
                    z3 = false;
                }
                boolean z22 = z3;
                if (z3 && i11 == 1) {
                    z3 = z22;
                    i5 = 2;
                } else {
                    if (zEquals2) {
                        ea20.q();
                        return;
                    }
                    i5 = 3;
                }
                pair = new Pair(Boolean.TRUE, Integer.valueOf(i5));
                boolean z23 = z3;
                i4 = i11;
                z2 = z23;
            }
            zBooleanValue = ((Boolean) pair.first).booleanValue();
            ((Integer) pair.second).getClass();
            if (zBooleanValue) {
                if (!at60Var.a.o()) {
                    o040 o040Var3 = at60Var.a.e(at60Var.a.n(at60Var.b.a, this.p).c, (nh40) this.c, 0L).b;
                }
                this.T = b340.B;
            }
            if (zBooleanValue || !at60Var2.j.equals(at60Var.j)) {
                p18VarA = this.T.a();
                list = at60Var.j;
                i6 = 0;
                while (i6 < list.size()) {
                    f440Var = (f440) list.get(i6);
                    while (true) {
                        s340VarArr = f440Var.a;
                        if (i12 < s340VarArr.length) {
                            s340VarArr[i12].a(p18VarA);
                            i12++;
                        }
                    }
                    i6++;
                    i12 = 0;
                }
                this.T = new b340(p18VarA);
            }
            ci40VarN1 = N1();
            if (ci40VarN1.o()) {
                b340Var2 = this.T;
            } else {
                o040 o040Var4 = ci40VarN1.e(G1(), (nh40) this.c, 0L).b;
                p18VarA2 = this.T.a();
                b340Var = o040Var4.d;
                if (b340Var != null) {
                    o160Var = b340Var.A;
                    charSequence = b340Var.a;
                    if (charSequence != null) {
                        p18VarA2.c = charSequence;
                    }
                    charSequence2 = b340Var.b;
                    if (charSequence2 != null) {
                        p18VarA2.r = charSequence2;
                    }
                    charSequence3 = b340Var.c;
                    if (charSequence3 != null) {
                        p18VarA2.d = charSequence3;
                    }
                    charSequence4 = b340Var.d;
                    if (charSequence4 != null) {
                        p18VarA2.e = charSequence4;
                    }
                    charSequence5 = b340Var.e;
                    if (charSequence5 != null) {
                        p18VarA2.f = charSequence5;
                    }
                    bArr = b340Var.f;
                    if (bArr != null) {
                        Integer num14 = b340Var.g;
                        p18VarA2.g = (byte[]) bArr.clone();
                        p18VarA2.h = num14;
                    }
                    num = b340Var.h;
                    if (num != null) {
                        p18VarA2.i = num;
                    }
                    num2 = b340Var.i;
                    if (num2 != null) {
                        p18VarA2.j = num2;
                    }
                    num3 = b340Var.j;
                    if (num3 != null) {
                        p18VarA2.k = num3;
                    }
                    bool = b340Var.k;
                    if (bool != null) {
                        p18VarA2.l = bool;
                    }
                    num4 = b340Var.l;
                    if (num4 != null) {
                        p18VarA2.m = num4;
                    }
                    num5 = b340Var.m;
                    if (num5 != null) {
                        p18VarA2.m = num5;
                    }
                    num6 = b340Var.n;
                    if (num6 != null) {
                        p18VarA2.n = num6;
                    }
                    num7 = b340Var.o;
                    if (num7 != null) {
                        p18VarA2.o = num7;
                    }
                    num8 = b340Var.p;
                    if (num8 != null) {
                        p18VarA2.p = num8;
                    }
                    num9 = b340Var.q;
                    if (num9 != null) {
                        p18VarA2.q = num9;
                    }
                    num10 = b340Var.r;
                    if (num10 != null) {
                        p18VarA2.s = num10;
                    }
                    charSequence6 = b340Var.s;
                    if (charSequence6 != null) {
                        p18VarA2.t = charSequence6;
                    }
                    charSequence7 = b340Var.t;
                    if (charSequence7 != null) {
                        p18VarA2.u = charSequence7;
                    }
                    charSequence8 = b340Var.u;
                    if (charSequence8 != null) {
                        p18VarA2.v = charSequence8;
                    }
                    num11 = b340Var.v;
                    if (num11 != null) {
                        p18VarA2.w = num11;
                    }
                    num12 = b340Var.w;
                    if (num12 != null) {
                        p18VarA2.x = num12;
                    }
                    charSequence9 = b340Var.x;
                    if (charSequence9 != null) {
                        p18VarA2.y = charSequence9;
                    }
                    charSequence10 = b340Var.y;
                    if (charSequence10 != null) {
                        p18VarA2.z = charSequence10;
                    }
                    num13 = b340Var.z;
                    if (num13 != null) {
                        p18VarA2.A = num13;
                    }
                    if (!o160Var.isEmpty()) {
                        p18VarA2.B = o160.t(o160Var);
                    }
                }
                b340Var2 = new b340(p18VarA2);
            }
            zEquals = b340Var2.equals(this.I);
            this.I = b340Var2;
            if (at60Var2.l != at60Var.l) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (at60Var2.e != at60Var.e) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5 || z4) {
                eigVar = this.A;
                eigVar2 = this.z;
                iF = f();
                if (iF != 2 || iF == 3) {
                    i2();
                    this.U.getClass();
                    zT1 = T1();
                    if (eigVar2.c != zT1) {
                        eigVar2.c = zT1;
                    }
                    zT2 = T1();
                    if (eigVar.c != zT2) {
                        eigVar.c = zT2;
                    }
                } else {
                    if (eigVar2.c) {
                        z6 = false;
                        eigVar2.c = false;
                    } else {
                        z6 = false;
                    }
                    if (eigVar.c) {
                        eigVar.c = z6;
                    }
                }
            }
            if (at60Var2.g != at60Var.g) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (!zEquals2) {
                this.n.i(0, new fo60(at60Var, i));
            }
            if (z2) {
                tg40Var = new tg40();
                if (at60Var2.a.o()) {
                    i9 = i3;
                    obj = null;
                    o040Var = null;
                    obj2 = null;
                    i10 = -1;
                } else {
                    Object obj5 = at60Var2.b.a;
                    at60Var2.a.n(obj5, tg40Var);
                    int i13 = tg40Var.c;
                    int iA2 = at60Var2.a.a(obj5);
                    obj = at60Var2.a.e(i13, (nh40) this.c, 0L).a;
                    o040Var = ((nh40) this.c).b;
                    obj2 = obj5;
                    i10 = iA2;
                    i9 = i13;
                }
                z270Var = at60Var2.b;
                if (i4 == 0) {
                    zB2 = z270Var.b();
                    z270Var2 = at60Var2.b;
                    if (zB2) {
                        jA2 = tg40Var.a(z270Var2.b, z270Var2.c);
                        jA3 = a2(at60Var2);
                    } else {
                        if (z270Var2.e != -1) {
                            jA2 = a2(this.U);
                        } else {
                            jA2 = tg40Var.d;
                        }
                        jA3 = jA2;
                    }
                } else {
                    zB = z270Var.b();
                    jA2 = at60Var2.r;
                    if (zB) {
                        jA3 = a2(at60Var2);
                    } else {
                        jA3 = jA2;
                    }
                }
                int i14 = vi50.a;
                z270 z270Var3 = at60Var2.b;
                ld40 ld40Var = new ld40(obj, i9, o040Var, obj2, i10, vi50.w(jA2), vi50.w(jA3), z270Var3.b, z270Var3.c);
                iG2 = G1();
                if (this.U.a.o()) {
                    obj3 = null;
                    o040Var2 = null;
                    obj4 = null;
                    iA = -1;
                } else {
                    at60 at60Var3 = this.U;
                    Object obj6 = at60Var3.b.a;
                    at60Var3.a.n(obj6, this.p);
                    iA = this.U.a.a(obj6);
                    obj3 = this.U.a.e(iG2, (nh40) this.c, 0L).a;
                    obj4 = obj6;
                    o040Var2 = ((nh40) this.c).b;
                }
                jW = vi50.w(j);
                if (this.U.b.b()) {
                    jW2 = vi50.w(a2(this.U));
                } else {
                    jW2 = jW;
                }
                z270 z270Var4 = this.U.b;
                this.n.i(11, new t040(i4, ld40Var, new ld40(obj3, iG2, o040Var2, obj4, iA, jW, jW2, z270Var4.b, z270Var4.c)));
            } else {
                zBooleanValue = zBooleanValue;
            }
            b = 8;
            if (zBooleanValue) {
                this.n.i(1, new sz50(b));
            }
            if (at60Var2.f != at60Var.f) {
                this.n.i(10, new vo30((Object) at60Var, (byte) 26));
                if (at60Var.f != null) {
                    final byte b5 = 1;
                    this.n.i(10, new g750() { // from class: io60
                        @Override // defpackage.g750
                        /* JADX INFO: renamed from: a */
                        public final void mo635a(Object obj7) {
                            z270 z270Var5;
                            byte b6 = b5;
                            at60 at60Var4 = at60Var;
                            ow60 ow60Var = (ow60) obj7;
                            switch (b6) {
                                case 0:
                                    int i15 = fq60.Z;
                                    boolean z24 = at60Var4.g;
                                    ow60Var.i(ow60Var.g(), 3, new r760((byte) 8));
                                    break;
                                default:
                                    int i16 = fq60.Z;
                                    zzhs zzhsVar = at60Var4.f;
                                    ow60Var.getClass();
                                    gu60 gu60VarG = (zzhsVar == null || (z270Var5 = zzhsVar.i) == null) ? ow60Var.g() : ow60Var.j(z270Var5);
                                    ow60Var.i(gu60VarG, 10, new ym60(gu60VarG, zzhsVar));
                                    break;
                            }
                        }
                    });
                }
            }
            zezVar = at60Var2.i;
            zezVar2 = at60Var.i;
            if (zezVar != zezVar2) {
                z570 z570Var = this.k;
                Object obj7 = zezVar2.d;
                z570Var.getClass();
                final byte b6 = 1;
                this.n.i(2, new g750() { // from class: lo60
                    @Override // defpackage.g750
                    /* JADX INFO: renamed from: a */
                    public final void mo635a(Object obj8) {
                        byte b7 = b6;
                        at60 at60Var4 = at60Var;
                        ow60 ow60Var = (ow60) obj8;
                        switch (b7) {
                            case 0:
                                int i15 = fq60.Z;
                                boolean z24 = at60Var4.l;
                                ow60Var.i(ow60Var.g(), -1, new t360((byte) 9));
                                break;
                            default:
                                int i16 = fq60.Z;
                                Object obj9 = at60Var4.i.g;
                                ow60Var.i(ow60Var.g(), 2, new a960((byte) 8));
                                break;
                        }
                    }
                });
            }
            b2 = 14;
            b3 = 7;
            if (!zEquals) {
                this.n.i(14, new i660(b3));
            }
            if (z7) {
                b4 = 0;
                this.n.i(3, new g750() { // from class: io60
                    @Override // defpackage.g750
                    /* JADX INFO: renamed from: a */
                    public final void mo635a(Object obj8) {
                        z270 z270Var5;
                        byte b7 = b4;
                        at60 at60Var4 = at60Var;
                        ow60 ow60Var = (ow60) obj8;
                        switch (b7) {
                            case 0:
                                int i15 = fq60.Z;
                                boolean z24 = at60Var4.g;
                                ow60Var.i(ow60Var.g(), 3, new r760((byte) 8));
                                break;
                            default:
                                int i16 = fq60.Z;
                                zzhs zzhsVar = at60Var4.f;
                                ow60Var.getClass();
                                gu60 gu60VarG = (zzhsVar == null || (z270Var5 = zzhsVar.i) == null) ? ow60Var.g() : ow60Var.j(z270Var5);
                                ow60Var.i(gu60VarG, 10, new ym60(gu60VarG, zzhsVar));
                                break;
                        }
                    }
                });
            } else {
                b4 = 0;
            }
            if (z5 || z4) {
                this.n.i(-1, new g750() { // from class: lo60
                    @Override // defpackage.g750
                    /* JADX INFO: renamed from: a */
                    public final void mo635a(Object obj8) {
                        byte b7 = b4;
                        at60 at60Var4 = at60Var;
                        ow60 ow60Var = (ow60) obj8;
                        switch (b7) {
                            case 0:
                                int i15 = fq60.Z;
                                boolean z24 = at60Var4.l;
                                ow60Var.i(ow60Var.g(), -1, new t360((byte) 9));
                                break;
                            default:
                                int i16 = fq60.Z;
                                Object obj9 = at60Var4.i.g;
                                ow60Var.i(ow60Var.g(), 2, new a960((byte) 8));
                                break;
                        }
                    }
                });
            }
            if (z5) {
                this.n.i(4, new qt50(at60Var));
            }
            if (z4 || at60Var2.m != at60Var.m) {
                this.n.i(5, new vp40(at60Var, b2));
            }
            if (at60Var2.n != at60Var.n) {
                this.n.i(6, new w030((Object) at60Var, (byte) 24));
            }
            if (at60Var2.h() != at60Var.h()) {
                this.n.i(7, new ym60((Object) at60Var, (byte) 2));
            }
            if (!at60Var2.o.equals(at60Var.o)) {
                this.n.i(12, new fo60(at60Var));
            }
            rb40Var = this.H;
            bu60Var = this.h;
            rb40 rb40Var3 = this.e;
            int i15 = vi50.a;
            zU1 = bu60Var.U1();
            ci40VarN2 = bu60Var.N1();
            if (ci40VarN2.o() && ci40VarN2.e(bu60Var.G1(), (nh40) bu60Var.c, 0L).f) {
                z8 = true;
            } else {
                z8 = false;
            }
            ci40VarN3 = bu60Var.N1();
            if (ci40VarN3.o()) {
                z9 = false;
                i7 = -1;
            } else {
                int iG3 = bu60Var.G1();
                bu60Var.I1();
                bu60Var.D();
                iK = ci40VarN3.k(iG3);
                i7 = -1;
                if (iK != -1) {
                    z9 = true;
                } else {
                    z9 = false;
                }
            }
            ci40VarN4 = bu60Var.N1();
            if (ci40VarN4.o()) {
                z10 = false;
                z11 = false;
            } else {
                iG1 = bu60Var.G1();
                bu60Var.I1();
                bu60Var.D();
                z10 = false;
                if (ci40VarN4.j(iG1, 0, false) != i7) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            ci40VarN5 = bu60Var.N1();
            if (ci40VarN5.o() && ci40VarN5.e(bu60Var.G1(), (nh40) bu60Var.c, 0L).b()) {
                z12 = true;
            } else {
                z12 = z10;
            }
            ci40VarN6 = bu60Var.N1();
            if (ci40VarN6.o() && ci40VarN6.e(bu60Var.G1(), (nh40) bu60Var.c, 0L).g) {
                z13 = true;
            } else {
                z13 = false;
            }
            zO = bu60Var.N1().o();
            h6dVar = new h6d((byte) 1);
            d470Var = rb40Var3.a;
            for (i8 = 0; i8 < d470Var.a.size(); i8++) {
                h6dVar.c(d470Var.a(i8));
            }
            if (!zU1) {
                h6dVar.c(4);
            }
            if (z8 || zU1) {
                z14 = false;
            } else {
                z14 = true;
            }
            if (z14) {
                h6dVar.c(5);
            }
            if (z9 || zU1) {
                z15 = false;
            } else {
                z15 = true;
            }
            if (z15) {
                h6dVar.c(6);
            }
            if (!zO || (!(z9 || !z12 || z8) || zU1)) {
                z16 = false;
            } else {
                z16 = true;
            }
            if (z16) {
                h6dVar.c(7);
            }
            if (z11 || zU1) {
                z17 = false;
            } else {
                z17 = true;
            }
            if (z17) {
                h6dVar.c(8);
            }
            if (!zO || (!(z11 || (z12 && z13)) || zU1)) {
                z18 = false;
            } else {
                z18 = true;
            }
            if (z18) {
                h6dVar.c(9);
            }
            if (!zU1) {
                h6dVar.c(10);
            }
            if (z8 || zU1) {
                z19 = false;
            } else {
                z19 = true;
            }
            if (z19) {
                h6dVar.c(11);
            }
            if (z8 || zU1) {
                z20 = false;
            } else {
                z20 = true;
            }
            if (z20) {
                h6dVar.c(12);
            }
            rb40Var2 = new rb40(h6dVar.d());
            this.H = rb40Var2;
            if (!rb40Var2.equals(rb40Var)) {
                this.n.i(13, new bz50(this));
            }
            this.n.h();
        }
        pair = new Pair(Boolean.FALSE, -1);
        i4 = i11;
        z2 = z;
        zBooleanValue = ((Boolean) pair.first).booleanValue();
        ((Integer) pair.second).getClass();
        if (zBooleanValue) {
            if (!at60Var.a.o()) {
                o040 o040Var5 = at60Var.a.e(at60Var.a.n(at60Var.b.a, this.p).c, (nh40) this.c, 0L).b;
            }
            this.T = b340.B;
        }
        if (zBooleanValue) {
            p18VarA = this.T.a();
            list = at60Var.j;
            i6 = 0;
            while (i6 < list.size()) {
                f440Var = (f440) list.get(i6);
                while (true) {
                    s340VarArr = f440Var.a;
                    if (i12 < s340VarArr.length) {
                        s340VarArr[i12].a(p18VarA);
                        i12++;
                    }
                }
                i6++;
                i12 = 0;
            }
            this.T = new b340(p18VarA);
        } else {
            p18VarA = this.T.a();
            list = at60Var.j;
            i6 = 0;
            while (i6 < list.size()) {
                f440Var = (f440) list.get(i6);
                while (true) {
                    s340VarArr = f440Var.a;
                    if (i12 < s340VarArr.length) {
                        s340VarArr[i12].a(p18VarA);
                        i12++;
                    }
                }
                i6++;
                i12 = 0;
            }
            this.T = new b340(p18VarA);
        }
        ci40VarN1 = N1();
        if (ci40VarN1.o()) {
            b340Var2 = this.T;
        } else {
            o040 o040Var6 = ci40VarN1.e(G1(), (nh40) this.c, 0L).b;
            p18VarA2 = this.T.a();
            b340Var = o040Var6.d;
            if (b340Var != null) {
                o160Var = b340Var.A;
                charSequence = b340Var.a;
                if (charSequence != null) {
                    p18VarA2.c = charSequence;
                }
                charSequence2 = b340Var.b;
                if (charSequence2 != null) {
                    p18VarA2.r = charSequence2;
                }
                charSequence3 = b340Var.c;
                if (charSequence3 != null) {
                    p18VarA2.d = charSequence3;
                }
                charSequence4 = b340Var.d;
                if (charSequence4 != null) {
                    p18VarA2.e = charSequence4;
                }
                charSequence5 = b340Var.e;
                if (charSequence5 != null) {
                    p18VarA2.f = charSequence5;
                }
                bArr = b340Var.f;
                if (bArr != null) {
                    Integer num15 = b340Var.g;
                    p18VarA2.g = (byte[]) bArr.clone();
                    p18VarA2.h = num15;
                }
                num = b340Var.h;
                if (num != null) {
                    p18VarA2.i = num;
                }
                num2 = b340Var.i;
                if (num2 != null) {
                    p18VarA2.j = num2;
                }
                num3 = b340Var.j;
                if (num3 != null) {
                    p18VarA2.k = num3;
                }
                bool = b340Var.k;
                if (bool != null) {
                    p18VarA2.l = bool;
                }
                num4 = b340Var.l;
                if (num4 != null) {
                    p18VarA2.m = num4;
                }
                num5 = b340Var.m;
                if (num5 != null) {
                    p18VarA2.m = num5;
                }
                num6 = b340Var.n;
                if (num6 != null) {
                    p18VarA2.n = num6;
                }
                num7 = b340Var.o;
                if (num7 != null) {
                    p18VarA2.o = num7;
                }
                num8 = b340Var.p;
                if (num8 != null) {
                    p18VarA2.p = num8;
                }
                num9 = b340Var.q;
                if (num9 != null) {
                    p18VarA2.q = num9;
                }
                num10 = b340Var.r;
                if (num10 != null) {
                    p18VarA2.s = num10;
                }
                charSequence6 = b340Var.s;
                if (charSequence6 != null) {
                    p18VarA2.t = charSequence6;
                }
                charSequence7 = b340Var.t;
                if (charSequence7 != null) {
                    p18VarA2.u = charSequence7;
                }
                charSequence8 = b340Var.u;
                if (charSequence8 != null) {
                    p18VarA2.v = charSequence8;
                }
                num11 = b340Var.v;
                if (num11 != null) {
                    p18VarA2.w = num11;
                }
                num12 = b340Var.w;
                if (num12 != null) {
                    p18VarA2.x = num12;
                }
                charSequence9 = b340Var.x;
                if (charSequence9 != null) {
                    p18VarA2.y = charSequence9;
                }
                charSequence10 = b340Var.y;
                if (charSequence10 != null) {
                    p18VarA2.z = charSequence10;
                }
                num13 = b340Var.z;
                if (num13 != null) {
                    p18VarA2.A = num13;
                }
                if (!o160Var.isEmpty()) {
                    p18VarA2.B = o160.t(o160Var);
                }
            }
            b340Var2 = new b340(p18VarA2);
        }
        zEquals = b340Var2.equals(this.I);
        this.I = b340Var2;
        if (at60Var2.l != at60Var.l) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (at60Var2.e != at60Var.e) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            eigVar = this.A;
            eigVar2 = this.z;
            iF = f();
            if (iF != 2) {
                i2();
                this.U.getClass();
                zT1 = T1();
                if (eigVar2.c != zT1) {
                    eigVar2.c = zT1;
                }
                zT2 = T1();
                if (eigVar.c != zT2) {
                    eigVar.c = zT2;
                }
            } else {
                i2();
                this.U.getClass();
                zT1 = T1();
                if (eigVar2.c != zT1) {
                    eigVar2.c = zT1;
                }
                zT2 = T1();
                if (eigVar.c != zT2) {
                    eigVar.c = zT2;
                }
            }
        } else {
            eigVar = this.A;
            eigVar2 = this.z;
            iF = f();
            if (iF != 2) {
                i2();
                this.U.getClass();
                zT1 = T1();
                if (eigVar2.c != zT1) {
                    eigVar2.c = zT1;
                }
                zT2 = T1();
                if (eigVar.c != zT2) {
                    eigVar.c = zT2;
                }
            } else {
                i2();
                this.U.getClass();
                zT1 = T1();
                if (eigVar2.c != zT1) {
                    eigVar2.c = zT1;
                }
                zT2 = T1();
                if (eigVar.c != zT2) {
                    eigVar.c = zT2;
                }
            }
        }
        if (at60Var2.g != at60Var.g) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (!zEquals2) {
            this.n.i(0, new fo60(at60Var, i));
        }
        if (z2) {
            tg40Var = new tg40();
            if (at60Var2.a.o()) {
                Object obj8 = at60Var2.b.a;
                at60Var2.a.n(obj8, tg40Var);
                int i16 = tg40Var.c;
                int iA3 = at60Var2.a.a(obj8);
                obj = at60Var2.a.e(i16, (nh40) this.c, 0L).a;
                o040Var = ((nh40) this.c).b;
                obj2 = obj8;
                i10 = iA3;
                i9 = i16;
            } else {
                i9 = i3;
                obj = null;
                o040Var = null;
                obj2 = null;
                i10 = -1;
            }
            z270Var = at60Var2.b;
            if (i4 == 0) {
                zB2 = z270Var.b();
                z270Var2 = at60Var2.b;
                if (zB2) {
                    jA2 = tg40Var.a(z270Var2.b, z270Var2.c);
                    jA3 = a2(at60Var2);
                } else {
                    if (z270Var2.e != -1) {
                        jA2 = a2(this.U);
                    } else {
                        jA2 = tg40Var.d;
                    }
                    jA3 = jA2;
                }
            } else {
                zB = z270Var.b();
                jA2 = at60Var2.r;
                if (zB) {
                    jA3 = a2(at60Var2);
                } else {
                    jA3 = jA2;
                }
            }
            int i17 = vi50.a;
            z270 z270Var5 = at60Var2.b;
            ld40 ld40Var2 = new ld40(obj, i9, o040Var, obj2, i10, vi50.w(jA2), vi50.w(jA3), z270Var5.b, z270Var5.c);
            iG2 = G1();
            if (this.U.a.o()) {
                at60 at60Var4 = this.U;
                Object obj9 = at60Var4.b.a;
                at60Var4.a.n(obj9, this.p);
                iA = this.U.a.a(obj9);
                obj3 = this.U.a.e(iG2, (nh40) this.c, 0L).a;
                obj4 = obj9;
                o040Var2 = ((nh40) this.c).b;
            } else {
                obj3 = null;
                o040Var2 = null;
                obj4 = null;
                iA = -1;
            }
            jW = vi50.w(j);
            if (this.U.b.b()) {
                jW2 = vi50.w(a2(this.U));
            } else {
                jW2 = jW;
            }
            z270 z270Var6 = this.U.b;
            this.n.i(11, new t040(i4, ld40Var2, new ld40(obj3, iG2, o040Var2, obj4, iA, jW, jW2, z270Var6.b, z270Var6.c)));
        } else {
            zBooleanValue = zBooleanValue;
        }
        b = 8;
        if (zBooleanValue) {
            this.n.i(1, new sz50(b));
        }
        if (at60Var2.f != at60Var.f) {
            this.n.i(10, new vo30((Object) at60Var, (byte) 26));
            if (at60Var.f != null) {
                final byte b7 = 1;
                this.n.i(10, new g750() { // from class: io60
                    @Override // defpackage.g750
                    /* JADX INFO: renamed from: a */
                    public final void mo635a(Object obj10) {
                        z270 z270Var7;
                        byte b8 = b7;
                        at60 at60Var5 = at60Var;
                        ow60 ow60Var = (ow60) obj10;
                        switch (b8) {
                            case 0:
                                int i18 = fq60.Z;
                                boolean z24 = at60Var5.g;
                                ow60Var.i(ow60Var.g(), 3, new r760((byte) 8));
                                break;
                            default:
                                int i19 = fq60.Z;
                                zzhs zzhsVar = at60Var5.f;
                                ow60Var.getClass();
                                gu60 gu60VarG = (zzhsVar == null || (z270Var7 = zzhsVar.i) == null) ? ow60Var.g() : ow60Var.j(z270Var7);
                                ow60Var.i(gu60VarG, 10, new ym60(gu60VarG, zzhsVar));
                                break;
                        }
                    }
                });
            }
        }
        zezVar = at60Var2.i;
        zezVar2 = at60Var.i;
        if (zezVar != zezVar2) {
            z570 z570Var2 = this.k;
            Object obj10 = zezVar2.d;
            z570Var2.getClass();
            final byte b8 = 1;
            this.n.i(2, new g750() { // from class: lo60
                @Override // defpackage.g750
                /* JADX INFO: renamed from: a */
                public final void mo635a(Object obj11) {
                    byte b9 = b8;
                    at60 at60Var5 = at60Var;
                    ow60 ow60Var = (ow60) obj11;
                    switch (b9) {
                        case 0:
                            int i18 = fq60.Z;
                            boolean z24 = at60Var5.l;
                            ow60Var.i(ow60Var.g(), -1, new t360((byte) 9));
                            break;
                        default:
                            int i19 = fq60.Z;
                            Object obj12 = at60Var5.i.g;
                            ow60Var.i(ow60Var.g(), 2, new a960((byte) 8));
                            break;
                    }
                }
            });
        }
        b2 = 14;
        b3 = 7;
        if (!zEquals) {
            this.n.i(14, new i660(b3));
        }
        if (z7) {
            b4 = 0;
            this.n.i(3, new g750() { // from class: io60
                @Override // defpackage.g750
                /* JADX INFO: renamed from: a */
                public final void mo635a(Object obj11) {
                    z270 z270Var7;
                    byte b9 = b4;
                    at60 at60Var5 = at60Var;
                    ow60 ow60Var = (ow60) obj11;
                    switch (b9) {
                        case 0:
                            int i18 = fq60.Z;
                            boolean z24 = at60Var5.g;
                            ow60Var.i(ow60Var.g(), 3, new r760((byte) 8));
                            break;
                        default:
                            int i19 = fq60.Z;
                            zzhs zzhsVar = at60Var5.f;
                            ow60Var.getClass();
                            gu60 gu60VarG = (zzhsVar == null || (z270Var7 = zzhsVar.i) == null) ? ow60Var.g() : ow60Var.j(z270Var7);
                            ow60Var.i(gu60VarG, 10, new ym60(gu60VarG, zzhsVar));
                            break;
                    }
                }
            });
        } else {
            b4 = 0;
        }
        if (z5) {
            this.n.i(-1, new g750() { // from class: lo60
                @Override // defpackage.g750
                /* JADX INFO: renamed from: a */
                public final void mo635a(Object obj11) {
                    byte b9 = b4;
                    at60 at60Var5 = at60Var;
                    ow60 ow60Var = (ow60) obj11;
                    switch (b9) {
                        case 0:
                            int i18 = fq60.Z;
                            boolean z24 = at60Var5.l;
                            ow60Var.i(ow60Var.g(), -1, new t360((byte) 9));
                            break;
                        default:
                            int i19 = fq60.Z;
                            Object obj12 = at60Var5.i.g;
                            ow60Var.i(ow60Var.g(), 2, new a960((byte) 8));
                            break;
                    }
                }
            });
        } else {
            this.n.i(-1, new g750() { // from class: lo60
                @Override // defpackage.g750
                /* JADX INFO: renamed from: a */
                public final void mo635a(Object obj11) {
                    byte b9 = b4;
                    at60 at60Var5 = at60Var;
                    ow60 ow60Var = (ow60) obj11;
                    switch (b9) {
                        case 0:
                            int i18 = fq60.Z;
                            boolean z24 = at60Var5.l;
                            ow60Var.i(ow60Var.g(), -1, new t360((byte) 9));
                            break;
                        default:
                            int i19 = fq60.Z;
                            Object obj12 = at60Var5.i.g;
                            ow60Var.i(ow60Var.g(), 2, new a960((byte) 8));
                            break;
                    }
                }
            });
        }
        if (z5) {
            this.n.i(4, new qt50(at60Var));
        }
        if (z4) {
            this.n.i(5, new vp40(at60Var, b2));
        } else {
            this.n.i(5, new vp40(at60Var, b2));
        }
        if (at60Var2.n != at60Var.n) {
            this.n.i(6, new w030((Object) at60Var, (byte) 24));
        }
        if (at60Var2.h() != at60Var.h()) {
            this.n.i(7, new ym60((Object) at60Var, (byte) 2));
        }
        if (!at60Var2.o.equals(at60Var.o)) {
            this.n.i(12, new fo60(at60Var));
        }
        rb40Var = this.H;
        bu60Var = this.h;
        rb40 rb40Var4 = this.e;
        int i18 = vi50.a;
        zU1 = bu60Var.U1();
        ci40VarN2 = bu60Var.N1();
        if (ci40VarN2.o()) {
            z8 = false;
        } else {
            z8 = false;
        }
        ci40VarN3 = bu60Var.N1();
        if (ci40VarN3.o()) {
            z9 = false;
            i7 = -1;
        } else {
            int iG4 = bu60Var.G1();
            bu60Var.I1();
            bu60Var.D();
            iK = ci40VarN3.k(iG4);
            i7 = -1;
            if (iK != -1) {
                z9 = true;
            } else {
                z9 = false;
            }
        }
        ci40VarN4 = bu60Var.N1();
        if (ci40VarN4.o()) {
            z10 = false;
            z11 = false;
        } else {
            iG1 = bu60Var.G1();
            bu60Var.I1();
            bu60Var.D();
            z10 = false;
            if (ci40VarN4.j(iG1, 0, false) != i7) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        ci40VarN5 = bu60Var.N1();
        if (ci40VarN5.o()) {
            z12 = z10;
        } else {
            z12 = z10;
        }
        ci40VarN6 = bu60Var.N1();
        if (ci40VarN6.o()) {
            z13 = false;
        } else {
            z13 = false;
        }
        zO = bu60Var.N1().o();
        h6dVar = new h6d((byte) 1);
        d470Var = rb40Var4.a;
        while (i8 < d470Var.a.size()) {
            h6dVar.c(d470Var.a(i8));
        }
        if (!zU1) {
            h6dVar.c(4);
        }
        if (z8) {
            z14 = false;
        } else {
            z14 = false;
        }
        if (z14) {
            h6dVar.c(5);
        }
        if (z9) {
            z15 = false;
        } else {
            z15 = false;
        }
        if (z15) {
            h6dVar.c(6);
        }
        if (zO) {
            z16 = false;
        } else {
            z16 = false;
        }
        if (z16) {
            h6dVar.c(7);
        }
        if (z11) {
            z17 = false;
        } else {
            z17 = false;
        }
        if (z17) {
            h6dVar.c(8);
        }
        if (zO) {
            z18 = false;
        } else {
            z18 = false;
        }
        if (z18) {
            h6dVar.c(9);
        }
        if (!zU1) {
            h6dVar.c(10);
        }
        if (z8) {
            z19 = false;
        } else {
            z19 = false;
        }
        if (z19) {
            h6dVar.c(11);
        }
        if (z8) {
            z20 = false;
        } else {
            z20 = false;
        }
        if (z20) {
            h6dVar.c(12);
        }
        rb40Var2 = new rb40(h6dVar.d());
        this.H = rb40Var2;
        if (!rb40Var2.equals(rb40Var)) {
            this.n.i(13, new bz50(this));
        }
        this.n.h();
    }

    public final void i2() {
        this.f.h();
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.t;
        if (threadCurrentThread != looper.getThread()) {
            String name = Thread.currentThread().getName();
            String name2 = looper.getThread().getName();
            int i = vi50.a;
            Locale locale = Locale.US;
            String strK = u.k("Player is accessed on the wrong thread.\nCurrent thread: '", name, "'\nExpected thread: '", name2, "'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread");
            if (this.Q) {
                k530.f(strK);
            } else {
                uwm.U("ExoPlayerImpl", strK, this.R ? null : new IllegalStateException());
                this.R = true;
            }
        }
    }

    public final long j2() {
        i2();
        if (!U1()) {
            ci40 ci40VarN1 = N1();
            if (ci40VarN1.o()) {
                return -9223372036854775807L;
            }
            return vi50.w(ci40VarN1.e(G1(), (nh40) this.c, 0L).j);
        }
        at60 at60Var = this.U;
        z270 z270Var = at60Var.b;
        ci40 ci40Var = at60Var.a;
        Object obj = z270Var.a;
        tg40 tg40Var = this.p;
        ci40Var.n(obj, tg40Var);
        return vi50.w(tg40Var.a(z270Var.b, z270Var.c));
    }

    public final void k2(boolean z) {
        i2();
        f();
        A(z);
    }

    public final void l2(float f) {
        i2();
        int i = vi50.a;
        float fMax = Math.max(0.0f, Math.min(f, 1.0f));
        if (this.O == fMax) {
            return;
        }
        this.O = fMax;
        this.y.getClass();
        e2(1, 2, Float.valueOf(fMax));
        q760 q760Var = new q760((byte) 7);
        q7c q7cVar = this.n;
        q7cVar.i(22, q760Var);
        q7cVar.h();
    }

    public final void m2() {
        i2();
        T1();
        g2(null);
        int i = jy40.a;
        m160 m160Var = o160.c;
        g260 g260Var = g260.f;
        long j = this.U.r;
        o160.t(g260Var);
    }

    public final void n2(ku60 ku60Var) {
        this.s.f.g(ku60Var);
    }
}
