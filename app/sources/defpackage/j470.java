package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.gms.internal.ads.zzaz;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j470 implements y270, es30 {
    public static final Map N;
    public static final r670 O;
    public int A;
    public boolean B;
    public boolean C;
    public boolean D;
    public int E;
    public boolean F;
    public long G;
    public long H;
    public boolean I;
    public int J;
    public boolean K;
    public boolean L;
    public final m670 M;
    public final Uri b;
    public final uy50 c;
    public final m370 d;
    public final m330 e;
    public final l470 f;
    public final long g;
    public final long h;
    public final xd50 j;
    public final Handler n;
    public x270 o;
    public iu30 p;
    public n470[] q;
    public i470[] r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public gi40 w;
    public rs30 x;
    public long y;
    public boolean z;
    public final mq50 i = new mq50();
    public final eig k = new eig((byte) 15, false);
    public final s370 l = new s370(this, 1);
    public final s370 m = new s370(this, 2);

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        N = Collections.unmodifiableMap(map);
        r570 r570Var = new r570();
        r570Var.a = "icy";
        r570Var.c("application/x-icy");
        O = new r670(r570Var);
    }

    public j470(Uri uri, uy50 uy50Var, xd50 xd50Var, m330 m330Var, m370 m370Var, l470 l470Var, m670 m670Var, int i, long j) {
        this.b = uri;
        this.c = uy50Var;
        this.e = m330Var;
        this.d = m370Var;
        this.f = l470Var;
        this.M = m670Var;
        this.g = i;
        this.j = xd50Var;
        this.h = j;
        Looper looperMyLooper = Looper.myLooper();
        i150.c(looperMyLooper);
        this.n = new Handler(looperMyLooper, null);
        this.r = new i470[0];
        this.q = new n470[0];
        this.H = -9223372036854775807L;
        this.A = 1;
    }

    public final boolean A() {
        return this.H != -9223372036854775807L;
    }

    public final boolean B() {
        return this.C || A();
    }

    @Override // defpackage.y270
    public final void a() throws IOException {
        IOException iOException;
        int i = this.A == 7 ? 6 : 3;
        mq50 mq50Var = this.i;
        IOException iOException2 = (IOException) mq50Var.e;
        if (iOException2 != null) {
            throw iOException2;
        }
        p670 p670Var = (p670) mq50Var.d;
        if (p670Var != null && (iOException = p670Var.d) != null && p670Var.e > i) {
            throw iOException;
        }
        if (this.K && !this.t) {
            throw zzaz.a(null, "Loading finished before preparation is complete.");
        }
    }

    @Override // defpackage.y270
    public final long b(b670[] b670VarArr, boolean[] zArr, o470[] o470VarArr, boolean[] zArr2, long j) {
        b670 b670Var;
        r();
        gi40 gi40Var = this.w;
        e570 e570Var = (e570) gi40Var.c;
        boolean[] zArr3 = (boolean[]) gi40Var.e;
        int i = this.E;
        for (int i2 = 0; i2 < b670VarArr.length; i2++) {
            o470 o470Var = o470VarArr[i2];
            if (o470Var != null && (b670VarArr[i2] == null || !zArr[i2])) {
                int i3 = ((h470) o470Var).a;
                i150.f(zArr3[i3]);
                this.E--;
                zArr3[i3] = false;
                o470VarArr[i2] = null;
            }
        }
        boolean z = !this.B ? j == 0 || this.v : i != 0;
        for (int i4 = 0; i4 < b670VarArr.length; i4++) {
            if (o470VarArr[i4] == null && (b670Var = b670VarArr[i4]) != null) {
                i150.f(b670Var.k() == 1);
                i150.f(b670Var.a(0) == 0);
                int iIndexOf = e570Var.b.indexOf(b670Var.f());
                if (iIndexOf < 0) {
                    iIndexOf = -1;
                }
                i150.f(!zArr3[iIndexOf]);
                this.E++;
                zArr3[iIndexOf] = true;
                this.D = b670Var.d().s | this.D;
                o470VarArr[i4] = new h470(this, iIndexOf);
                zArr2[i4] = true;
                if (!z) {
                    n470 n470Var = this.q[iIndexOf];
                    z = (n470Var.n + n470Var.p == 0 || n470Var.g(j, true)) ? false : true;
                }
            }
        }
        if (this.E == 0) {
            this.I = false;
            this.C = false;
            this.D = false;
            mq50 mq50Var = this.i;
            if (((p670) mq50Var.d) != null) {
                for (n470 n470Var2 : this.q) {
                    n470Var2.l();
                }
                p670 p670Var = (p670) mq50Var.d;
                i150.c(p670Var);
                p670Var.a(false);
            } else {
                this.K = false;
                for (n470 n470Var3 : this.q) {
                    n470Var3.m(false);
                }
            }
        } else if (z) {
            j = c(j);
            for (int i5 = 0; i5 < o470VarArr.length; i5++) {
                if (o470VarArr[i5] != null) {
                    zArr2[i5] = true;
                }
            }
        }
        this.B = true;
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[LOOP:1: B:56:0x00a0->B:57:0x00a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c0 A[LOOP:2: B:61:0x00be->B:62:0x00c0, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x009c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x00b7, please report this as an issue */
    @Override // defpackage.y270
    public final long c(long j) {
        mq50 mq50Var;
        int i;
        int i2;
        boolean zG;
        r();
        boolean[] zArr = (boolean[]) this.w.d;
        if (true != this.x.h()) {
            j = 0;
        }
        this.C = false;
        long j2 = this.G;
        this.G = j;
        if (A()) {
            this.H = j;
            return j;
        }
        if (this.A == 7 || (!this.K && ((p670) this.i.d) == null)) {
            this.I = false;
            this.H = j;
            this.K = false;
            this.D = false;
            mq50Var = this.i;
            if (((p670) mq50Var.d) != null) {
                mq50Var.e = null;
                for (n470 n470Var : this.q) {
                    n470Var.m(false);
                }
                break;
            }
            for (n470 n470Var2 : this.q) {
                n470Var2.l();
            }
            p670 p670Var = (p670) this.i.d;
            i150.c(p670Var);
            p670Var.a(false);
            return j;
        }
        int length = this.q.length;
        for (int i3 = 0; i3 < length; i3++) {
            n470 n470Var3 = this.q[i3];
            int i4 = n470Var3.n;
            if (n470Var3.p + i4 != 0 || j2 != j) {
                if (this.v) {
                    synchronized (n470Var3) {
                        synchronized (n470Var3) {
                            n470Var3.p = 0;
                            yyd yydVar = n470Var3.a;
                            yydVar.d = (kl8) yydVar.c;
                        }
                    }
                    int i5 = n470Var3.n;
                    if (i4 < i5 || i4 > n470Var3.m + i5) {
                        zG = false;
                    } else {
                        n470Var3.q = Long.MIN_VALUE;
                        n470Var3.p = i4 - i5;
                        zG = true;
                    }
                } else {
                    zG = n470Var3.g(j, false);
                }
                if (!zG && (zArr[i3] || !this.u)) {
                    this.I = false;
                    this.H = j;
                    this.K = false;
                    this.D = false;
                    mq50Var = this.i;
                    if (((p670) mq50Var.d) != null) {
                        mq50Var.e = null;
                        while (i < r0) {
                            n470Var.m(false);
                        }
                        break;
                        break;
                    }
                    while (i2 < r2) {
                        n470Var2.l();
                    }
                    p670 p670Var2 = (p670) this.i.d;
                    i150.c(p670Var2);
                    p670Var2.a(false);
                    return j;
                }
            }
        }
        return j;
    }

    @Override // defpackage.y270
    public final void d(x270 x270Var, long j) {
        this.o = x270Var;
        this.k.i();
        z();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    @Override // defpackage.y270
    public final void e(long j) {
        long j2;
        long j3;
        int i;
        if (this.v) {
            return;
        }
        r();
        if (A()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.w.e;
        int length = this.q.length;
        int i2 = 0;
        while (i2 < length) {
            n470 n470Var = this.q[i2];
            boolean z = zArr[i2];
            yyd yydVar = n470Var.a;
            synchronized (n470Var) {
                try {
                    int i3 = n470Var.m;
                    if (i3 != 0) {
                        long[] jArr = n470Var.k;
                        int i4 = n470Var.o;
                        if (j < jArr[i4]) {
                            j2 = j;
                        } else {
                            if (z && (i = n470Var.p) != i3) {
                                i3 = i + 1;
                            }
                            int i5 = i3;
                            j2 = j;
                            int iH = n470Var.h(j2, i4, i5, false);
                            j3 = iH != -1 ? n470Var.j(iH) : -1L;
                        }
                    } else {
                        j2 = j;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            yydVar.c(j3);
            i2++;
            j = j2;
        }
    }

    @Override // defpackage.y270
    public final e570 f() {
        r();
        return (e570) this.w.c;
    }

    @Override // defpackage.p470
    public final long g() {
        long jP;
        boolean z;
        long j;
        r();
        if (this.K || this.E == 0) {
            return Long.MIN_VALUE;
        }
        if (A()) {
            return this.H;
        }
        if (this.u) {
            int length = this.q.length;
            jP = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                gi40 gi40Var = this.w;
                if (((boolean[]) gi40Var.d)[i] && ((boolean[]) gi40Var.e)[i]) {
                    n470 n470Var = this.q[i];
                    synchronized (n470Var) {
                        z = n470Var.t;
                    }
                    if (z) {
                        continue;
                    } else {
                        n470 n470Var2 = this.q[i];
                        synchronized (n470Var2) {
                            j = n470Var2.s;
                        }
                        jP = Math.min(jP, j);
                    }
                }
            }
        } else {
            jP = Long.MAX_VALUE;
        }
        if (jP == Long.MAX_VALUE) {
            jP = p(false);
        }
        return jP == Long.MIN_VALUE ? this.G : jP;
    }

    @Override // defpackage.p470
    public final boolean h(hs60 hs60Var) {
        if (this.K) {
            return false;
        }
        mq50 mq50Var = this.i;
        if (((IOException) mq50Var.e) != null || this.I) {
            return false;
        }
        if (this.t && this.E == 0) {
            return false;
        }
        boolean zI = this.k.i();
        if (((p670) mq50Var.d) != null) {
            return zI;
        }
        z();
        return true;
    }

    @Override // defpackage.p470
    public final long i() {
        return g();
    }

    public final void j(u370 u370Var, boolean z) {
        Uri uri = u370Var.b.c;
        r270 r270Var = new r270();
        w270 w270Var = new w270(-1, null, vi50.w(u370Var.i), vi50.w(this.y));
        m370 m370Var = this.d;
        m370Var.a(new xq50(m370Var, r270Var, w270Var));
        if (z) {
            return;
        }
        for (n470 n470Var : this.q) {
            n470Var.m(false);
        }
        if (this.E > 0) {
            x270 x270Var = this.o;
            x270Var.getClass();
            x270Var.j(this);
        }
    }

    @Override // defpackage.y270
    public final long k() {
        if (this.D) {
            this.D = false;
        } else {
            if (!this.C) {
                return -9223372036854775807L;
            }
            if (!this.K && o() <= this.J) {
                return -9223372036854775807L;
            }
            this.C = false;
        }
        return this.G;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007f A[RETURN] */
    @Override // defpackage.y270
    public final long m(long j, zt60 zt60Var) {
        r();
        if (!this.x.h()) {
            return 0L;
        }
        qs30 qs30VarJ = this.x.j(j);
        ss30 ss30Var = qs30VarJ.a;
        ss30 ss30Var2 = qs30VarJ.b;
        long j2 = zt60Var.a;
        long j3 = zt60Var.b;
        if (j2 == 0) {
            if (j3 == 0) {
                return j;
            }
            j2 = 0;
        }
        long j4 = ss30Var.a;
        int i = vi50.a;
        long j5 = j - j2;
        long j6 = j + j3;
        long j7 = j ^ j6;
        long j8 = j3 ^ j6;
        if (((j2 ^ j) & (j ^ j5)) < 0) {
            j5 = Long.MIN_VALUE;
        }
        if ((j7 & j8) < 0) {
            j6 = Long.MAX_VALUE;
        }
        boolean z = j5 <= j4 && j4 <= j6;
        long j9 = ss30Var2.a;
        boolean z2 = j5 <= j9 && j9 <= j6;
        if (z && z2) {
            if (Math.abs(j4 - j) <= Math.abs(j9 - j)) {
                return j4;
            }
            return j9;
        }
        if (!z) {
            if (z2) {
                return j9;
            }
            return j5;
        }
        return j4;
    }

    public final void n(u370 u370Var) {
        rs30 rs30Var;
        if (this.y == -9223372036854775807L && (rs30Var = this.x) != null) {
            boolean zH = rs30Var.h();
            long jP = p(true);
            long j = jP == Long.MIN_VALUE ? 0L : jP + 10000;
            this.y = j;
            this.f.s(j, zH, this.z);
        }
        Uri uri = u370Var.b.c;
        r270 r270Var = new r270();
        w270 w270Var = new w270(-1, null, vi50.w(u370Var.i), vi50.w(this.y));
        m370 m370Var = this.d;
        m370Var.a(new gv50(m370Var, r270Var, w270Var));
        this.K = true;
        x270 x270Var = this.o;
        x270Var.getClass();
        x270Var.j(this);
    }

    public final int o() {
        int i = 0;
        for (n470 n470Var : this.q) {
            i += n470Var.n + n470Var.m;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x001a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final long p(boolean z) {
        n470 n470Var;
        int i = 0;
        long jMax = Long.MIN_VALUE;
        while (true) {
            n470[] n470VarArr = this.q;
            if (i >= n470VarArr.length) {
                return jMax;
            }
            if (z) {
                n470Var = n470VarArr[i];
                synchronized (n470Var) {
                    jMax = Math.max(jMax, n470Var.s);
                }
            } else {
                gi40 gi40Var = this.w;
                gi40Var.getClass();
                if (((boolean[]) gi40Var.e)[i]) {
                    n470Var = n470VarArr[i];
                    synchronized (n470Var) {
                    }
                    jMax = Math.max(jMax, n470Var.s);
                } else {
                    continue;
                }
            }
            i++;
        }
    }

    public final xs30 q(i470 i470Var) {
        int length = this.q.length;
        for (int i = 0; i < length; i++) {
            if (i470Var.equals(this.r[i])) {
                return this.q[i];
            }
        }
        if (this.s) {
            uwm.T("ProgressiveMediaPeriod", "Extractor added new track (id=" + i470Var.a + ") after finishing tracks.");
            return new bs30();
        }
        n470 n470Var = new n470(this.M, this.e);
        n470Var.d = this;
        int i2 = length + 1;
        i470[] i470VarArr = (i470[]) Arrays.copyOf(this.r, i2);
        i470VarArr[length] = i470Var;
        int i3 = vi50.a;
        this.r = i470VarArr;
        n470[] n470VarArr = (n470[]) Arrays.copyOf(this.q, i2);
        n470VarArr[length] = n470Var;
        this.q = n470VarArr;
        return n470Var;
    }

    public final void r() {
        i150.f(this.t);
        this.w.getClass();
        this.x.getClass();
    }

    @Override // defpackage.p470
    public final boolean s() {
        boolean z;
        if (((p670) this.i.d) == null) {
            return false;
        }
        eig eigVar = this.k;
        synchronized (eigVar) {
            z = eigVar.c;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t() {
        r670 r670Var;
        f440 f440VarA;
        int i;
        r670 r670Var2;
        long j = this.h;
        if (this.L || this.t || !this.s || this.x == null) {
            return;
        }
        n470[] n470VarArr = this.q;
        int length = n470VarArr.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                eig eigVar = this.k;
                synchronized (eigVar) {
                    eigVar.c = false;
                }
                int length2 = this.q.length;
                ri40[] ri40VarArr = new ri40[length2];
                boolean[] zArr = new boolean[length2];
                int i4 = 0;
                while (true) {
                    int i5 = 1;
                    if (i4 >= length2) {
                        break;
                    }
                    n470 n470Var = this.q[i4];
                    synchronized (n470Var) {
                        r670Var = n470Var.v ? null : n470Var.w;
                    }
                    r670Var.getClass();
                    String str = r670Var.m;
                    boolean zH = x540.h(str);
                    boolean z = (zH || x540.j(str)) ? true : i2;
                    zArr[i4] = z;
                    int i6 = i2;
                    this.u = (this.u ? 1 : 0) | (z ? 1 : 0);
                    this.v = (j != -9223372036854775807L && length2 == 1 && x540.i(str)) ? 1 : i6;
                    iu30 iu30Var = this.p;
                    if (iu30Var != null) {
                        if (zH || this.r[i4].b) {
                            f440 f440Var = r670Var.k;
                            if (f440Var == null) {
                                s340[] s340VarArr = new s340[1];
                                s340VarArr[i6] = iu30Var;
                                f440VarA = new f440(s340VarArr);
                            } else {
                                s340[] s340VarArr2 = new s340[1];
                                s340VarArr2[i6] = iu30Var;
                                f440VarA = f440Var.a(s340VarArr2);
                            }
                            r570 r570Var = new r570(r670Var);
                            r570Var.j = f440VarA;
                            r670Var = new r670(r570Var);
                        }
                        if (zH && r670Var.g == -1 && r670Var.h == -1 && (i = iu30Var.a) != -1) {
                            r570 r570Var2 = new r570(r670Var);
                            r570Var2.g = i;
                            r670Var = new r670(r570Var2);
                        }
                    }
                    if (r670Var.q == null) {
                        i5 = i6;
                    }
                    r570 r570Var3 = new r570(r670Var);
                    r570Var3.I = i5;
                    r670 r670Var3 = new r670(r570Var3);
                    ri40VarArr[i4] = new ri40(Integer.toString(i4), r670Var3);
                    this.D |= r670Var3.s;
                    i4++;
                    i2 = i6;
                }
                this.w = new gi40(new e570(ri40VarArr), zArr);
                if (this.v && this.y == -9223372036854775807L) {
                    this.y = j;
                    this.x = new t370(this, this.x);
                }
                this.f.s(this.y, this.x.h(), this.z);
                this.t = true;
                x270 x270Var = this.o;
                x270Var.getClass();
                x270Var.n(this);
                return;
            }
            n470 n470Var2 = n470VarArr[i3];
            synchronized (n470Var2) {
                r670Var2 = n470Var2.v ? null : n470Var2.w;
            }
            if (r670Var2 == null) {
                return;
            } else {
                i3++;
            }
        }
    }

    @Override // defpackage.es30
    public final void u() {
        this.s = true;
        this.n.post(this.l);
    }

    @Override // defpackage.es30
    public final xs30 v(int i, int i2) {
        return q(new i470(i, false));
    }

    @Override // defpackage.es30
    public final void w(rs30 rs30Var) {
        this.n.post(new l650(this, rs30Var, (byte) 21));
    }

    public final void x(int i) {
        r();
        gi40 gi40Var = this.w;
        boolean[] zArr = (boolean[]) gi40Var.f;
        if (zArr[i]) {
            return;
        }
        r670 r670Var = ((e570) gi40Var.c).a(i).d[0];
        w270 w270Var = new w270(x540.b(r670Var.m), r670Var, vi50.w(this.G), -9223372036854775807L);
        m370 m370Var = this.d;
        m370Var.a(new dw60(m370Var, w270Var));
        zArr[i] = true;
    }

    public final void y(int i) {
        r();
        if (this.I) {
            if ((!this.u || ((boolean[]) this.w.d)[i]) && !this.q[i].n(false)) {
                this.H = 0L;
                this.I = false;
                this.C = true;
                this.G = 0L;
                this.J = 0;
                for (n470 n470Var : this.q) {
                    n470Var.m(false);
                }
                x270 x270Var = this.o;
                x270Var.getClass();
                x270Var.j(this);
            }
        }
    }

    public final void z() {
        u370 u370Var = new u370(this, this.b, this.c, this.j, this, this.k);
        if (this.t) {
            i150.f(A());
            long j = this.y;
            if (j != -9223372036854775807L && this.H > j) {
                this.K = true;
                this.H = -9223372036854775807L;
                return;
            }
            rs30 rs30Var = this.x;
            rs30Var.getClass();
            ss30 ss30Var = rs30Var.j(this.H).a;
            long j2 = this.H;
            u370Var.f.b = ss30Var.b;
            u370Var.i = j2;
            u370Var.h = true;
            u370Var.l = false;
            for (n470 n470Var : this.q) {
                n470Var.q = this.H;
            }
            this.H = -9223372036854775807L;
        }
        this.J = o();
        mq50 mq50Var = this.i;
        mq50Var.getClass();
        Looper looperMyLooper = Looper.myLooper();
        i150.c(looperMyLooper);
        mq50Var.e = null;
        p670 p670Var = new p670(mq50Var, looperMyLooper, u370Var, this, SystemClock.elapsedRealtime());
        i150.f(((p670) mq50Var.d) == null);
        mq50Var.d = p670Var;
        p670Var.b();
    }

    @Override // defpackage.p470
    public final void l(long j) {
    }
}
