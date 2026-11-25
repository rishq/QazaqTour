package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.protobuf.CodedOutputStream$OutOfSpaceException;
import com.google.protobuf.a;
import com.google.protobuf.d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ms4 extends os4 {
    public final byte[] d;
    public final int e;
    public int f;
    public final ByteArrayOutputStream g;

    public ms4(ByteArrayOutputStream byteArrayOutputStream, int i) {
        if (i < 0) {
            k530.l("bufferSize must be >= 0");
            throw null;
        }
        int iMax = Math.max(i, 20);
        this.d = new byte[iMax];
        this.e = iMax;
        this.g = byteArrayOutputStream;
    }

    @Override // defpackage.os4
    public final void A(long j) throws IOException {
        H(10);
        F(j);
    }

    public final void B(int i) {
        int i2 = this.f;
        int i3 = i2 + 1;
        this.f = i3;
        byte[] bArr = this.d;
        bArr[i2] = (byte) (i & 255);
        int i4 = i2 + 2;
        this.f = i4;
        bArr[i3] = (byte) ((i >> 8) & 255);
        int i5 = i2 + 3;
        this.f = i5;
        bArr[i4] = (byte) ((i >> 16) & 255);
        this.f = i2 + 4;
        bArr[i5] = (byte) ((i >> 24) & 255);
    }

    public final void C(long j) {
        int i = this.f;
        int i2 = i + 1;
        this.f = i2;
        byte[] bArr = this.d;
        bArr[i] = (byte) (j & 255);
        int i3 = i + 2;
        this.f = i3;
        bArr[i2] = (byte) ((j >> 8) & 255);
        int i4 = i + 3;
        this.f = i4;
        bArr[i3] = (byte) ((j >> 16) & 255);
        int i5 = i + 4;
        this.f = i5;
        bArr[i4] = (byte) (255 & (j >> 24));
        int i6 = i + 5;
        this.f = i6;
        bArr[i5] = (byte) (((int) (j >> 32)) & 255);
        int i7 = i + 6;
        this.f = i7;
        bArr[i6] = (byte) (((int) (j >> 40)) & 255);
        int i8 = i + 7;
        this.f = i8;
        bArr[i7] = (byte) (((int) (j >> 48)) & 255);
        this.f = i + 8;
        bArr[i8] = (byte) (((int) (j >> 56)) & 255);
    }

    public final void D(int i, int i2) {
        E((i << 3) | i2);
    }

    public final void E(int i) {
        boolean z = os4.c;
        byte[] bArr = this.d;
        if (z) {
            while (true) {
                int i2 = i & (-128);
                int i3 = this.f;
                if (i2 == 0) {
                    this.f = i3 + 1;
                    gd10.l(bArr, i3, (byte) i);
                    return;
                } else {
                    this.f = i3 + 1;
                    gd10.l(bArr, i3, (byte) ((i & ModuleDescriptor.MODULE_VERSION) | 128));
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
                    bArr[i5] = (byte) ((i & ModuleDescriptor.MODULE_VERSION) | 128);
                    i >>>= 7;
                }
            }
        }
    }

    public final void F(long j) {
        boolean z = os4.c;
        byte[] bArr = this.d;
        if (z) {
            while (true) {
                long j2 = j & (-128);
                int i = this.f;
                if (j2 == 0) {
                    this.f = i + 1;
                    gd10.l(bArr, i, (byte) j);
                    return;
                } else {
                    this.f = i + 1;
                    gd10.l(bArr, i, (byte) ((((int) j) & ModuleDescriptor.MODULE_VERSION) | 128));
                    j >>>= 7;
                }
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                int i2 = this.f;
                if (j3 == 0) {
                    this.f = i2 + 1;
                    bArr[i2] = (byte) j;
                    return;
                } else {
                    this.f = i2 + 1;
                    bArr[i2] = (byte) ((((int) j) & ModuleDescriptor.MODULE_VERSION) | 128);
                    j >>>= 7;
                }
            }
        }
    }

    public final void G() throws IOException {
        this.g.write(this.d, 0, this.f);
        this.f = 0;
    }

    public final void H(int i) throws IOException {
        if (this.e - this.f < i) {
            G();
        }
    }

    public final void I(byte[] bArr, int i, int i2) throws IOException {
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
        int i7 = i2 - i5;
        this.f = i4;
        G();
        if (i7 > i4) {
            this.g.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.f = i7;
        }
    }

    @Override // defpackage.os4
    public final void g(byte b) throws IOException {
        if (this.f == this.e) {
            G();
        }
        int i = this.f;
        this.f = i + 1;
        this.d[i] = b;
    }

    @Override // defpackage.os4
    public final void h(int i, boolean z) throws IOException {
        H(11);
        D(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i2 = this.f;
        this.f = i2 + 1;
        this.d[i2] = b;
    }

    @Override // defpackage.os4
    public final void i(int i, byte[] bArr) throws IOException {
        y(i);
        I(bArr, 0, i);
    }

    @Override // defpackage.os4
    public final void j(int i, xr3 xr3Var) throws IOException {
        w(i, 2);
        k(xr3Var);
    }

    @Override // defpackage.os4
    public final void k(xr3 xr3Var) throws IOException {
        y(xr3Var.size());
        r(xr3Var.c, xr3Var.l(), xr3Var.size());
    }

    @Override // defpackage.os4
    public final void l(int i, int i2) throws IOException {
        H(14);
        D(i, 5);
        B(i2);
    }

    @Override // defpackage.os4
    public final void m(int i) throws IOException {
        H(4);
        B(i);
    }

    @Override // defpackage.os4
    public final void n(int i, long j) throws IOException {
        H(18);
        D(i, 1);
        C(j);
    }

    @Override // defpackage.os4
    public final void o(long j) throws IOException {
        H(8);
        C(j);
    }

    @Override // defpackage.os4
    public final void p(int i, int i2) throws IOException {
        H(20);
        D(i, 0);
        if (i2 >= 0) {
            E(i2);
        } else {
            F(i2);
        }
    }

    @Override // defpackage.os4
    public final void q(int i) throws IOException {
        if (i >= 0) {
            y(i);
        } else {
            A(i);
        }
    }

    @Override // defpackage.os4
    public final void r(byte[] bArr, int i, int i2) throws IOException {
        I(bArr, i, i2);
    }

    @Override // defpackage.os4
    public final void s(int i, q1l q1lVar, jwu jwuVar) throws IOException {
        w(i, 2);
        y(((a) q1lVar).h(jwuVar));
        jwuVar.e(q1lVar, this.a);
    }

    @Override // defpackage.os4
    public final void t(q1l q1lVar) throws IOException {
        y(((d) q1lVar).h(null));
        ((d) q1lVar).v(this);
    }

    @Override // defpackage.os4
    public final void u(int i, String str) throws IOException {
        w(i, 2);
        v(str);
    }

    @Override // defpackage.os4
    public final void v(String str) throws IOException {
        try {
            int length = str.length() * 3;
            int iD = os4.d(length);
            int i = iD + length;
            int i2 = this.e;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int iE = ma20.a.e(str, bArr, 0, length);
                y(iE);
                I(bArr, 0, iE);
                return;
            }
            if (i > i2 - this.f) {
                G();
            }
            int iD2 = os4.d(str.length());
            int i3 = this.f;
            byte[] bArr2 = this.d;
            try {
                if (iD2 == iD) {
                    int i4 = i3 + iD2;
                    this.f = i4;
                    int iE2 = ma20.a.e(str, bArr2, i4, i2 - i4);
                    this.f = i3;
                    E((iE2 - i3) - iD2);
                    this.f = iE2;
                } else {
                    int iA = ma20.a(str);
                    E(iA);
                    this.f = ma20.a.e(str, bArr2, this.f, iA);
                }
            } catch (ja20 e) {
                this.f = i3;
                throw e;
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new CodedOutputStream$OutOfSpaceException(e2);
            }
        } catch (ja20 e3) {
            f(str, e3);
        }
    }

    @Override // defpackage.os4
    public final void w(int i, int i2) throws IOException {
        y((i << 3) | i2);
    }

    @Override // defpackage.os4
    public final void x(int i, int i2) throws IOException {
        H(20);
        D(i, 0);
        E(i2);
    }

    @Override // defpackage.os4
    public final void y(int i) throws IOException {
        H(5);
        E(i);
    }

    @Override // defpackage.os4
    public final void z(int i, long j) throws IOException {
        H(20);
        D(i, 0);
        F(j);
    }
}
