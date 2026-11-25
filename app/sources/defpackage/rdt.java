package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rdt implements j39 {
    public int b;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 1.0f;
    public float f;
    public float g;
    public float h;
    public long i;
    public long j;
    public float k;
    public float l;
    public float m;
    public float n;
    public long o;
    public rwv p;
    public boolean q;
    public int r;
    public long s;
    public j39 t;
    public huh u;
    public df1 v;
    public byte w;
    public p45 x;

    public rdt() {
        long j = q4f.a;
        this.i = j;
        this.j = j;
        this.n = 8.0f;
        this.o = fo00.b;
        this.p = bb20.k;
        this.r = 0;
        this.s = 9205357640488583168L;
        this.t = eo1.e();
        this.u = huh.Ltr;
        this.w = (byte) 3;
    }

    public final void A(long j) {
        if (fo00.a(this.o, j)) {
            return;
        }
        this.b |= 4096;
        this.o = j;
    }

    public final void B(float f) {
        if (this.f == f) {
            return;
        }
        this.b |= 8;
        this.f = f;
    }

    public final void C(float f) {
        if (this.g == f) {
            return;
        }
        this.b |= 16;
        this.g = f;
    }

    public final void a() {
        s(1.0f);
        v(1.0f);
        c(1.0f);
        B(0.0f);
        C(0.0f);
        w(0.0f);
        long j = q4f.a;
        d(j);
        y(j);
        i(0.0f);
        n(0.0f);
        r(0.0f);
        if (this.n != 8.0f) {
            this.b |= 2048;
            this.n = 8.0f;
        }
        A(fo00.b);
        x(bb20.k);
        f(false);
        h(null);
        if (this.w != 3) {
            this.b |= 524288;
            this.w = (byte) 3;
        }
        g(0);
        this.s = 9205357640488583168L;
        this.x = null;
        this.b = 0;
    }

    @Override // defpackage.j39
    public final float b() {
        return this.t.b();
    }

    public final void c(float f) {
        if (this.e == f) {
            return;
        }
        this.b |= 4;
        this.e = f;
    }

    public final void d(long j) {
        long j2 = this.i;
        int i = vz4.k;
        if (l610.a(j2, j)) {
            return;
        }
        this.b |= 64;
        this.i = j;
    }

    public final void f(boolean z) {
        if (this.q != z) {
            this.b |= 16384;
            this.q = z;
        }
    }

    public final void g(int i) {
        if (this.r == i) {
            return;
        }
        this.b |= 32768;
        this.r = i;
    }

    public final void h(lf3 lf3Var) {
        if (Intrinsics.f(this.v, lf3Var)) {
            return;
        }
        this.b |= 131072;
        this.v = lf3Var;
    }

    public final void i(float f) {
        if (this.k == f) {
            return;
        }
        this.b |= 256;
        this.k = f;
    }

    public final void n(float f) {
        if (this.l == f) {
            return;
        }
        this.b |= 512;
        this.l = f;
    }

    public final void r(float f) {
        if (this.m == f) {
            return;
        }
        this.b |= 1024;
        this.m = f;
    }

    public final void s(float f) {
        if (this.c == f) {
            return;
        }
        this.b |= 1;
        this.c = f;
    }

    @Override // defpackage.j39
    public final float u0() {
        return this.t.u0();
    }

    public final void v(float f) {
        if (this.d == f) {
            return;
        }
        this.b |= 2;
        this.d = f;
    }

    public final void w(float f) {
        if (this.h == f) {
            return;
        }
        this.b |= 32;
        this.h = f;
    }

    public final void x(rwv rwvVar) {
        if (Intrinsics.f(this.p, rwvVar)) {
            return;
        }
        this.b |= 8192;
        this.p = rwvVar;
    }

    public final void y(long j) {
        long j2 = this.j;
        int i = vz4.k;
        if (l610.a(j2, j)) {
            return;
        }
        this.b |= 128;
        this.j = j;
    }
}
