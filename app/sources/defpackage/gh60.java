package defpackage;

import com.google.android.gms.internal.ads.zzgvm;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gh60 extends hh60 {
    public final byte[] d;
    public final int e;
    public int f;
    public final ByteArrayOutputStream g;

    public gh60(ByteArrayOutputStream byteArrayOutputStream, int i) {
        if (i < 0) {
            k530.l("bufferSize must be >= 0");
            throw null;
        }
        int iMax = Math.max(i, 20);
        this.d = new byte[iMax];
        this.e = iMax;
        this.g = byteArrayOutputStream;
    }

    public final void A(long j) {
        boolean z = hh60.c;
        byte[] bArr = this.d;
        if (z) {
            while (true) {
                long j2 = j & (-128);
                int i = (int) j;
                int i2 = this.f;
                if (j2 == 0) {
                    this.f = i2 + 1;
                    cj60.i(bArr, i2, (byte) i);
                    return;
                } else {
                    this.f = i2 + 1;
                    cj60.i(bArr, i2, (byte) (i | 128));
                    j >>>= 7;
                }
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                int i3 = (int) j;
                int i4 = this.f;
                if (j3 == 0) {
                    this.f = i4 + 1;
                    bArr[i4] = (byte) i3;
                    return;
                } else {
                    this.f = i4 + 1;
                    bArr[i4] = (byte) (i3 | 128);
                    j >>>= 7;
                }
            }
        }
    }

    public final void B(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f;
        int i4 = this.e;
        int i5 = i4 - i3;
        byte[] bArr2 = this.d;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.f += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        this.f = i4;
        v();
        int i7 = i2 - i5;
        if (i7 > i4) {
            this.g.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.f = i7;
        }
    }

    @Override // defpackage.hh60
    public final void e(byte b) throws IOException {
        if (this.f == this.e) {
            v();
        }
        int i = this.f;
        this.d[i] = b;
        this.f = i + 1;
    }

    @Override // defpackage.hh60
    public final void f(int i, boolean z) throws IOException {
        w(11);
        z(i << 3);
        int i2 = this.f;
        this.d[i2] = z ? (byte) 1 : (byte) 0;
        this.f = i2 + 1;
    }

    @Override // defpackage.hh60
    public final void g(int i, bh60 bh60Var) throws IOException {
        s((i << 3) | 2);
        s(bh60Var.n());
        bh60Var.v(this);
    }

    @Override // defpackage.hh60
    public final void h(byte[] bArr, int i, int i2) throws IOException {
        B(bArr, i, i2);
    }

    @Override // defpackage.hh60
    public final void i(int i, int i2) throws IOException {
        w(14);
        z((i << 3) | 5);
        x(i2);
    }

    @Override // defpackage.hh60
    public final void j(int i) throws IOException {
        w(4);
        x(i);
    }

    @Override // defpackage.hh60
    public final void k(int i, long j) throws IOException {
        w(18);
        z((i << 3) | 1);
        y(j);
    }

    @Override // defpackage.hh60
    public final void l(long j) throws IOException {
        w(8);
        y(j);
    }

    @Override // defpackage.hh60
    public final void m(int i, int i2) throws IOException {
        w(20);
        z(i << 3);
        if (i2 >= 0) {
            z(i2);
        } else {
            A(i2);
        }
    }

    @Override // defpackage.hh60
    public final void n(int i) throws IOException {
        if (i >= 0) {
            s(i);
        } else {
            u(i);
        }
    }

    @Override // defpackage.hh60
    public final void o(int i, rg60 rg60Var, xi60 xi60Var) throws IOException {
        s((i << 3) | 2);
        s(rg60Var.a(xi60Var));
        xi60Var.e(rg60Var, this.a);
    }

    @Override // defpackage.hh60
    public final void p(int i, String str) throws IOException {
        s((i << 3) | 2);
        try {
            int length = str.length() * 3;
            int iB = hh60.b(length);
            int i2 = iB + length;
            int i3 = this.e;
            if (i2 > i3) {
                byte[] bArr = new byte[length];
                int iB2 = ej60.b(str, bArr, 0, length);
                s(iB2);
                B(bArr, 0, iB2);
                return;
            }
            if (i2 > i3 - this.f) {
                v();
            }
            int iB3 = hh60.b(str.length());
            int i4 = this.f;
            byte[] bArr2 = this.d;
            try {
                if (iB3 == iB) {
                    int i5 = i4 + iB3;
                    this.f = i5;
                    int iB4 = ej60.b(str, bArr2, i5, i3 - i5);
                    this.f = i4;
                    z((iB4 - i4) - iB3);
                    this.f = iB4;
                } else {
                    int iC = ej60.c(str);
                    z(iC);
                    this.f = ej60.b(str, bArr2, this.f, iC);
                }
            } catch (dj60 e) {
                this.f = i4;
                throw e;
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new zzgvm(e2);
            }
        } catch (dj60 e3) {
            d(str, e3);
        }
    }

    @Override // defpackage.hh60
    public final void q(int i, int i2) throws IOException {
        s((i << 3) | i2);
    }

    @Override // defpackage.hh60
    public final void r(int i, int i2) throws IOException {
        w(20);
        z(i << 3);
        z(i2);
    }

    @Override // defpackage.hh60
    public final void s(int i) throws IOException {
        w(5);
        z(i);
    }

    @Override // defpackage.hh60
    public final void t(int i, long j) throws IOException {
        w(20);
        z(i << 3);
        A(j);
    }

    @Override // defpackage.hh60
    public final void u(long j) throws IOException {
        w(10);
        A(j);
    }

    public final void v() throws IOException {
        this.g.write(this.d, 0, this.f);
        this.f = 0;
    }

    public final void w(int i) throws IOException {
        if (this.e - this.f < i) {
            v();
        }
    }

    public final void x(int i) {
        int i2 = this.f;
        byte[] bArr = this.d;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = (byte) (i >> 24);
        this.f = i2 + 4;
    }

    public final void y(long j) {
        int i = this.f;
        byte[] bArr = this.d;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
        this.f = i + 8;
    }

    public final void z(int i) {
        boolean z = hh60.c;
        byte[] bArr = this.d;
        if (z) {
            while (true) {
                int i2 = i & (-128);
                int i3 = this.f;
                if (i2 == 0) {
                    this.f = i3 + 1;
                    cj60.i(bArr, i3, (byte) i);
                    return;
                } else {
                    this.f = i3 + 1;
                    cj60.i(bArr, i3, (byte) (i | 128));
                    i >>>= 7;
                }
            }
        } else {
            while (true) {
                int i4 = i & (-128);
                int i5 = this.f;
                if (i4 == 0) {
                    this.f = i5 + 1;
                    bArr[i5] = (byte) i;
                    return;
                } else {
                    this.f = i5 + 1;
                    bArr[i5] = (byte) (i | 128);
                    i >>>= 7;
                }
            }
        }
    }
}
