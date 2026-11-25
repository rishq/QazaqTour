package defpackage;

import com.google.android.gms.internal.ads.zzgvm;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fh60 extends hh60 {
    public final byte[] d;
    public final int e;
    public int f;

    public fh60(byte[] bArr, int i) {
        int length = bArr.length;
        if (((length - i) | i) < 0) {
            Locale locale = Locale.US;
            k530.l(d6e.l("Array range is invalid. Buffer.length=", length, i, ", offset=0, length="));
            throw null;
        }
        this.d = bArr;
        this.f = 0;
        this.e = i;
    }

    @Override // defpackage.hh60
    public final void e(byte b) throws zzgvm {
        int i = this.f;
        try {
            int i2 = i + 1;
            try {
                this.d[i] = b;
                this.f = i2;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i = i2;
                throw new zzgvm(i, this.e, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // defpackage.hh60
    public final void f(int i, boolean z) throws zzgvm {
        s(i << 3);
        e(z ? (byte) 1 : (byte) 0);
    }

    @Override // defpackage.hh60
    public final void g(int i, bh60 bh60Var) throws zzgvm {
        s((i << 3) | 2);
        s(bh60Var.n());
        bh60Var.v(this);
    }

    @Override // defpackage.hh60
    public final void h(byte[] bArr, int i, int i2) throws zzgvm {
        try {
            System.arraycopy(bArr, i, this.d, this.f, i2);
            this.f += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new zzgvm(this.f, this.e, i2, e);
        }
    }

    @Override // defpackage.hh60
    public final void i(int i, int i2) throws zzgvm {
        s((i << 3) | 5);
        j(i2);
    }

    @Override // defpackage.hh60
    public final void j(int i) throws zzgvm {
        int i2 = this.f;
        try {
            byte[] bArr = this.d;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.f = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new zzgvm(i2, this.e, 4, e);
        }
    }

    @Override // defpackage.hh60
    public final void k(int i, long j) throws zzgvm {
        s((i << 3) | 1);
        l(j);
    }

    @Override // defpackage.hh60
    public final void l(long j) throws zzgvm {
        int i = this.f;
        try {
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
        } catch (IndexOutOfBoundsException e) {
            throw new zzgvm(i, this.e, 8, e);
        }
    }

    @Override // defpackage.hh60
    public final void m(int i, int i2) throws zzgvm {
        s(i << 3);
        n(i2);
    }

    @Override // defpackage.hh60
    public final void n(int i) throws zzgvm {
        if (i >= 0) {
            s(i);
        } else {
            u(i);
        }
    }

    @Override // defpackage.hh60
    public final void o(int i, rg60 rg60Var, xi60 xi60Var) throws zzgvm {
        s((i << 3) | 2);
        s(rg60Var.a(xi60Var));
        xi60Var.e(rg60Var, this.a);
    }

    @Override // defpackage.hh60
    public final void p(int i, String str) throws zzgvm {
        s((i << 3) | 2);
        int i2 = this.f;
        try {
            int iB = hh60.b(str.length() * 3);
            int iB2 = hh60.b(str.length());
            int i3 = this.e;
            byte[] bArr = this.d;
            if (iB2 != iB) {
                s(ej60.c(str));
                int i4 = this.f;
                this.f = ej60.b(str, bArr, i4, i3 - i4);
            } else {
                int i5 = i2 + iB2;
                this.f = i5;
                int iB3 = ej60.b(str, bArr, i5, i3 - i5);
                this.f = i2;
                s((iB3 - i2) - iB2);
                this.f = iB3;
            }
        } catch (dj60 e) {
            this.f = i2;
            d(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzgvm(e2);
        }
    }

    @Override // defpackage.hh60
    public final void q(int i, int i2) throws zzgvm {
        s((i << 3) | i2);
    }

    @Override // defpackage.hh60
    public final void r(int i, int i2) throws zzgvm {
        s(i << 3);
        s(i2);
    }

    @Override // defpackage.hh60
    public final void s(int i) throws zzgvm {
        int i2;
        int i3 = this.f;
        while (true) {
            int i4 = i & (-128);
            byte[] bArr = this.d;
            if (i4 == 0) {
                i2 = i3 + 1;
                bArr[i3] = (byte) i;
                this.f = i2;
                return;
            } else {
                i2 = i3 + 1;
                try {
                    bArr[i3] = (byte) (i | 128);
                    i >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzgvm(i2, this.e, 1, e);
                }
            }
            throw new zzgvm(i2, this.e, 1, e);
        }
    }

    @Override // defpackage.hh60
    public final void t(int i, long j) throws zzgvm {
        s(i << 3);
        u(j);
    }

    @Override // defpackage.hh60
    public final void u(long j) throws zzgvm {
        int i;
        int i2 = this.f;
        boolean z = hh60.c;
        byte[] bArr = this.d;
        int i3 = this.e;
        if (!z || i3 - i2 < 10) {
            int i4 = i2;
            long j2 = j;
            while ((j2 & (-128)) != 0) {
                int i5 = i4 + 1;
                try {
                    bArr[i4] = (byte) (((int) j2) | 128);
                    j2 >>>= 7;
                    i4 = i5;
                } catch (IndexOutOfBoundsException e) {
                    e = e;
                    i = i5;
                    throw new zzgvm(i, i3, 1, e);
                }
            }
            i = i4 + 1;
            try {
                bArr[i4] = (byte) j2;
            } catch (IndexOutOfBoundsException e2) {
                e = e2;
                throw new zzgvm(i, i3, 1, e);
            }
        } else {
            int i6 = i2;
            long j3 = j;
            while ((j3 & (-128)) != 0) {
                cj60.i(bArr, i6, (byte) (((int) j3) | 128));
                j3 >>>= 7;
                i6++;
            }
            i = i6 + 1;
            cj60.i(bArr, i6, (byte) j3);
        }
        this.f = i;
    }
}
