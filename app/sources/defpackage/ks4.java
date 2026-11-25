package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.protobuf.CodedOutputStream$OutOfSpaceException;
import com.google.protobuf.a;
import com.google.protobuf.d;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ks4 extends os4 {
    public final byte[] d;
    public final int e;
    public int f;

    public ks4(byte[] bArr, int i) {
        if (((bArr.length - i) | i) < 0) {
            i1f.o("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(bArr.length), 0, Integer.valueOf(i)});
            throw null;
        }
        this.d = bArr;
        this.f = 0;
        this.e = i;
    }

    @Override // defpackage.os4
    public final void A(long j) throws CodedOutputStream$OutOfSpaceException {
        boolean z = os4.c;
        byte[] bArr = this.d;
        if (!z || B() < 10) {
            while (true) {
                long j2 = j & (-128);
                int i = this.f;
                if (j2 == 0) {
                    this.f = i + 1;
                    bArr[i] = (byte) j;
                    return;
                } else {
                    try {
                        this.f = i + 1;
                        bArr[i] = (byte) ((((int) j) & ModuleDescriptor.MODULE_VERSION) | 128);
                        j >>>= 7;
                    } catch (IndexOutOfBoundsException e) {
                        throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
                    }
                }
                throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }
        while (true) {
            long j3 = j & (-128);
            int i2 = this.f;
            if (j3 == 0) {
                this.f = i2 + 1;
                gd10.l(bArr, i2, (byte) j);
                return;
            } else {
                this.f = i2 + 1;
                gd10.l(bArr, i2, (byte) ((((int) j) & ModuleDescriptor.MODULE_VERSION) | 128));
                j >>>= 7;
            }
        }
    }

    public final int B() {
        return this.e - this.f;
    }

    public final void C(byte[] bArr, int i, int i2) throws CodedOutputStream$OutOfSpaceException {
        try {
            System.arraycopy(bArr, i, this.d, this.f, i2);
            this.f += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), Integer.valueOf(i2)), e);
        }
    }

    @Override // defpackage.os4
    public final void g(byte b) throws CodedOutputStream$OutOfSpaceException {
        try {
            byte[] bArr = this.d;
            int i = this.f;
            this.f = i + 1;
            bArr[i] = b;
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // defpackage.os4
    public final void h(int i, boolean z) throws CodedOutputStream$OutOfSpaceException {
        w(i, 0);
        g(z ? (byte) 1 : (byte) 0);
    }

    @Override // defpackage.os4
    public final void i(int i, byte[] bArr) throws CodedOutputStream$OutOfSpaceException {
        y(i);
        C(bArr, 0, i);
    }

    @Override // defpackage.os4
    public final void j(int i, xr3 xr3Var) throws CodedOutputStream$OutOfSpaceException {
        w(i, 2);
        k(xr3Var);
    }

    @Override // defpackage.os4
    public final void k(xr3 xr3Var) throws CodedOutputStream$OutOfSpaceException {
        y(xr3Var.size());
        r(xr3Var.c, xr3Var.l(), xr3Var.size());
    }

    @Override // defpackage.os4
    public final void l(int i, int i2) throws CodedOutputStream$OutOfSpaceException {
        w(i, 5);
        m(i2);
    }

    @Override // defpackage.os4
    public final void m(int i) throws CodedOutputStream$OutOfSpaceException {
        try {
            byte[] bArr = this.d;
            int i2 = this.f;
            int i3 = i2 + 1;
            this.f = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i2 + 2;
            this.f = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i2 + 3;
            this.f = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.f = i2 + 4;
            bArr[i5] = (byte) ((i >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // defpackage.os4
    public final void n(int i, long j) throws CodedOutputStream$OutOfSpaceException {
        w(i, 1);
        o(j);
    }

    @Override // defpackage.os4
    public final void o(long j) throws CodedOutputStream$OutOfSpaceException {
        try {
            byte[] bArr = this.d;
            int i = this.f;
            int i2 = i + 1;
            this.f = i2;
            bArr[i] = (byte) (((int) j) & 255);
            int i3 = i + 2;
            this.f = i3;
            bArr[i2] = (byte) (((int) (j >> 8)) & 255);
            int i4 = i + 3;
            this.f = i4;
            bArr[i3] = (byte) (((int) (j >> 16)) & 255);
            int i5 = i + 4;
            this.f = i5;
            bArr[i4] = (byte) (((int) (j >> 24)) & 255);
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
        } catch (IndexOutOfBoundsException e) {
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // defpackage.os4
    public final void p(int i, int i2) throws CodedOutputStream$OutOfSpaceException {
        w(i, 0);
        q(i2);
    }

    @Override // defpackage.os4
    public final void q(int i) throws CodedOutputStream$OutOfSpaceException {
        if (i >= 0) {
            y(i);
        } else {
            A(i);
        }
    }

    @Override // defpackage.os4
    public final void r(byte[] bArr, int i, int i2) throws CodedOutputStream$OutOfSpaceException {
        C(bArr, i, i2);
    }

    @Override // defpackage.os4
    public final void s(int i, q1l q1lVar, jwu jwuVar) throws CodedOutputStream$OutOfSpaceException {
        w(i, 2);
        y(((a) q1lVar).h(jwuVar));
        jwuVar.e(q1lVar, this.a);
    }

    @Override // defpackage.os4
    public final void t(q1l q1lVar) throws CodedOutputStream$OutOfSpaceException {
        y(((d) q1lVar).h(null));
        ((d) q1lVar).v(this);
    }

    @Override // defpackage.os4
    public final void u(int i, String str) throws CodedOutputStream$OutOfSpaceException {
        w(i, 2);
        v(str);
    }

    @Override // defpackage.os4
    public final void v(String str) throws CodedOutputStream$OutOfSpaceException {
        int i = this.f;
        try {
            int iD = os4.d(str.length() * 3);
            int iD2 = os4.d(str.length());
            byte[] bArr = this.d;
            if (iD2 != iD) {
                y(ma20.a(str));
                this.f = ma20.a.e(str, bArr, this.f, B());
                return;
            }
            int i2 = i + iD2;
            this.f = i2;
            int iE = ma20.a.e(str, bArr, i2, B());
            this.f = i;
            y((iE - i) - iD2);
            this.f = iE;
        } catch (ja20 e) {
            this.f = i;
            f(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new CodedOutputStream$OutOfSpaceException(e2);
        }
    }

    @Override // defpackage.os4
    public final void w(int i, int i2) throws CodedOutputStream$OutOfSpaceException {
        y((i << 3) | i2);
    }

    @Override // defpackage.os4
    public final void x(int i, int i2) throws CodedOutputStream$OutOfSpaceException {
        w(i, 0);
        y(i2);
    }

    @Override // defpackage.os4
    public final void y(int i) throws CodedOutputStream$OutOfSpaceException {
        while (true) {
            int i2 = i & (-128);
            int i3 = this.f;
            byte[] bArr = this.d;
            if (i2 == 0) {
                this.f = i3 + 1;
                bArr[i3] = (byte) i;
                return;
            } else {
                try {
                    this.f = i3 + 1;
                    bArr[i3] = (byte) ((i & ModuleDescriptor.MODULE_VERSION) | 128);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
                }
            }
            throw new CodedOutputStream$OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // defpackage.os4
    public final void z(int i, long j) throws CodedOutputStream$OutOfSpaceException {
        w(i, 0);
        A(j);
    }
}
