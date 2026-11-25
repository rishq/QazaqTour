package defpackage;

import androidx.work.OverwritingInputMerger;
import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t930 {
    public static final String x = tgj.f("WorkSpec");
    public final String a;
    public t830 b;
    public final String c;
    public final String d;
    public z58 e;
    public final z58 f;
    public long g;
    public final long h;
    public final long i;
    public a96 j;
    public final int k;
    public yy2 l;
    public long m;
    public long n;
    public final long o;
    public final long p;
    public boolean q;
    public final vco r;
    public final int s;
    public final int t;
    public final long u;
    public final int v;
    public final int w;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ t930(String str, t830 t830Var, String str2, String str3, z58 z58Var, z58 z58Var2, long j, long j2, long j3, a96 a96Var, int i, yy2 yy2Var, long j4, long j5, long j6, long j7, boolean z, vco vcoVar, int i2, long j8, int i3, int i4, int i5) {
        z58 z58Var3;
        z58 z58Var4;
        t830 t830Var2 = (i5 & 2) != 0 ? t830.ENQUEUED : t830Var;
        String name = (i5 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3;
        if ((i5 & 16) != 0) {
            z58 z58Var5 = z58.c;
            z58Var5.getClass();
            z58Var3 = z58Var5;
        } else {
            z58Var3 = z58Var;
        }
        if ((i5 & 32) != 0) {
            z58 z58Var6 = z58.c;
            z58Var6.getClass();
            z58Var4 = z58Var6;
        } else {
            z58Var4 = z58Var2;
        }
        this(str, t830Var2, str2, name, z58Var3, z58Var4, (i5 & 64) != 0 ? 0L : j, (i5 & 128) != 0 ? 0L : j2, (i5 & 256) != 0 ? 0L : j3, (i5 & 512) != 0 ? a96.i : a96Var, (i5 & 1024) != 0 ? 0 : i, (i5 & 2048) != 0 ? yy2.EXPONENTIAL : yy2Var, (i5 & 4096) != 0 ? 30000L : j4, (i5 & 8192) != 0 ? -1L : j5, (i5 & 16384) == 0 ? j6 : 0L, (32768 & i5) != 0 ? -1L : j7, (65536 & i5) != 0 ? false : z, (131072 & i5) != 0 ? vco.RUN_AS_NON_EXPEDITED_WORK_REQUEST : vcoVar, (262144 & i5) != 0 ? 0 : i2, 0, (1048576 & i5) != 0 ? Long.MAX_VALUE : j8, (2097152 & i5) != 0 ? 0 : i3, (i5 & 4194304) != 0 ? -256 : i4);
    }

    public final long a() {
        return fhz.a(this.b == t830.ENQUEUED && this.k > 0, this.k, this.l, this.m, this.n, this.s, c(), this.g, this.i, this.h, this.u);
    }

    public final boolean b() {
        return !Intrinsics.f(a96.i, this.j);
    }

    public final boolean c() {
        return this.h != 0;
    }

    public final void d(long j) {
        String str = x;
        if (j > 18000000) {
            tgj.d().g(str, "Backoff delay duration exceeds maximum value");
        }
        if (j < 10000) {
            tgj.d().g(str, "Backoff delay duration less than minimum value");
        }
        this.m = ixr.f(j, 10000L, 18000000L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t930)) {
            return false;
        }
        t930 t930Var = (t930) obj;
        return Intrinsics.f(this.a, t930Var.a) && this.b == t930Var.b && Intrinsics.f(this.c, t930Var.c) && Intrinsics.f(this.d, t930Var.d) && Intrinsics.f(this.e, t930Var.e) && Intrinsics.f(this.f, t930Var.f) && this.g == t930Var.g && this.h == t930Var.h && this.i == t930Var.i && Intrinsics.f(this.j, t930Var.j) && this.k == t930Var.k && this.l == t930Var.l && this.m == t930Var.m && this.n == t930Var.n && this.o == t930Var.o && this.p == t930Var.p && this.q == t930Var.q && this.r == t930Var.r && this.s == t930Var.s && this.t == t930Var.t && this.u == t930Var.u && this.v == t930Var.v && this.w == t930Var.w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [int] */
    /* JADX WARN: Type inference failed for: r2v24, types: [int] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    public final int hashCode() {
        int iB = u.b(u.b(u.b(u.b((this.l.hashCode() + d6e.a(this.k, (this.j.hashCode() + u.b(u.b(u.b((this.f.hashCode() + ((this.e.hashCode() + fbu.a(fbu.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d)) * 31)) * 31, 31, this.g), 31, this.h), 31, this.i)) * 31, 31)) * 31, 31, this.m), 31, this.n), 31, this.o), 31, this.p);
        boolean z = this.q;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return Integer.hashCode(this.w) + d6e.a(this.v, u.b(d6e.a(this.t, d6e.a(this.s, (this.r.hashCode() + ((iB + r2) * 31)) * 31, 31), 31), 31, this.u), 31);
    }

    public final String toString() {
        return u.o(new StringBuilder("{WorkSpec: "), this.a, CoreConstants.CURLY_RIGHT);
    }

    public t930(String str, t830 t830Var, String str2, String str3, z58 z58Var, z58 z58Var2, long j, long j2, long j3, a96 a96Var, int i, yy2 yy2Var, long j4, long j5, long j6, long j7, boolean z, vco vcoVar, int i2, int i3, long j8, int i4, int i5) {
        str.getClass();
        t830Var.getClass();
        str2.getClass();
        str3.getClass();
        z58Var.getClass();
        z58Var2.getClass();
        a96Var.getClass();
        yy2Var.getClass();
        vcoVar.getClass();
        this.a = str;
        this.b = t830Var;
        this.c = str2;
        this.d = str3;
        this.e = z58Var;
        this.f = z58Var2;
        this.g = j;
        this.h = j2;
        this.i = j3;
        this.j = a96Var;
        this.k = i;
        this.l = yy2Var;
        this.m = j4;
        this.n = j5;
        this.o = j6;
        this.p = j7;
        this.q = z;
        this.r = vcoVar;
        this.s = i2;
        this.t = i3;
        this.u = j8;
        this.v = i4;
        this.w = i5;
    }
}
