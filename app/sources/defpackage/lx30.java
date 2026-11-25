package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lx30 implements xs30 {
    public final xs30 a;
    public final jx30 b;
    public kx30 g;
    public r670 h;
    public int d = 0;
    public int e = 0;
    public byte[] f = vi50.f;
    public final rd50 c = new rd50();

    public lx30(xs30 xs30Var, jx30 jx30Var) {
        this.a = xs30Var;
        this.b = jx30Var;
    }

    @Override // defpackage.xs30
    public final void a(rd50 rd50Var, int i, int i2) {
        if (this.g == null) {
            this.a.a(rd50Var, i, i2);
            return;
        }
        g(i);
        rd50Var.f(this.f, this.e, i);
        this.e += i;
    }

    @Override // defpackage.xs30
    public final void b(int i, rd50 rd50Var) {
        a(rd50Var, i, 0);
    }

    @Override // defpackage.xs30
    public final void c(long j, int i, int i2, int i3, ws30 ws30Var) {
        if (this.g == null) {
            this.a.c(j, i, i2, i3, ws30Var);
            return;
        }
        i150.e("DRM on subtitles is not supported", ws30Var == null);
        int i4 = (this.e - i3) - i2;
        this.g.g(i4, i2, new v42(this, j, i), this.f);
        int i5 = i4 + i2;
        this.d = i5;
        if (i5 == this.e) {
            this.d = 0;
            this.e = 0;
        }
    }

    @Override // defpackage.xs30
    public final int d(qt60 qt60Var, int i, boolean z) {
        return e(qt60Var, i, z);
    }

    @Override // defpackage.xs30
    public final int e(qt60 qt60Var, int i, boolean z) throws EOFException {
        if (this.g == null) {
            return this.a.e(qt60Var, i, z);
        }
        g(i);
        int iS = qt60Var.s(this.f, this.e, i);
        if (iS != -1) {
            this.e += iS;
            return iS;
        }
        if (z) {
            return -1;
        }
        k530.g();
        return 0;
    }

    @Override // defpackage.xs30
    public final void f(r670 r670Var) {
        String str = r670Var.m;
        str.getClass();
        i150.d(x540.b(str) == 3);
        boolean zEquals = r670Var.equals(this.h);
        jx30 jx30Var = this.b;
        if (!zEquals) {
            this.h = r670Var;
            this.g = jx30Var.e(r670Var) ? jx30Var.d(r670Var) : null;
        }
        kx30 kx30Var = this.g;
        xs30 xs30Var = this.a;
        if (kx30Var == null) {
            xs30Var.f(r670Var);
            return;
        }
        r570 r570Var = new r570(r670Var);
        r570Var.c("application/x-media3-cues");
        r570Var.i = r670Var.m;
        r570Var.q = Long.MAX_VALUE;
        r570Var.H = jx30Var.g(r670Var);
        xs30Var.f(new r670(r570Var));
    }

    public final void g(int i) {
        int length = this.f.length;
        int i2 = this.e;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.d;
        int iMax = Math.max(i3 + i3, i + i3);
        byte[] bArr = this.f;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.d, bArr2, 0, i3);
        this.d = 0;
        this.e = i3;
        this.f = bArr2;
    }
}
