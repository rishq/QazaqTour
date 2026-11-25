package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tr30 implements ds30 {
    public final qt60 c;
    public final long d;
    public long e;
    public int g;
    public int h;
    public byte[] f = new byte[AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM];
    public final byte[] b = new byte[4096];

    static {
        a140.a("media3.extractor");
    }

    public tr30(qt60 qt60Var, long j, long j2) {
        this.c = qt60Var;
        this.e = j;
        this.d = j2;
    }

    @Override // defpackage.ds30
    public final boolean A(byte[] bArr, int i, int i2, boolean z) throws EOFException, InterruptedIOException {
        int iMin;
        int i3 = this.h;
        if (i3 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i3, i2);
            System.arraycopy(this.f, 0, bArr, i, iMin);
            h(iMin);
        }
        int iF = iMin;
        while (iF < i2 && iF != -1) {
            iF = f(i, z, bArr, i2, iF);
        }
        if (iF != -1) {
            this.e += (long) iF;
        }
        return iF != -1;
    }

    @Override // defpackage.ds30
    public final boolean B(byte[] bArr, int i, int i2, boolean z) {
        if (!a(i2, z)) {
            return false;
        }
        System.arraycopy(this.f, this.g - i2, bArr, i, i2);
        return true;
    }

    @Override // defpackage.ds30
    public final int C(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        tr30 tr30Var;
        int iMin;
        g(i2);
        int i3 = this.h;
        int i4 = this.g;
        int i5 = i3 - i4;
        if (i5 == 0) {
            tr30Var = this;
            iMin = tr30Var.f(i4, true, this.f, i2, 0);
            if (iMin == -1) {
                return -1;
            }
            tr30Var.h += iMin;
        } else {
            tr30Var = this;
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(tr30Var.f, tr30Var.g, bArr, i, iMin);
        tr30Var.g += iMin;
        return iMin;
    }

    @Override // defpackage.ds30
    public final void D(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        A(bArr, i, i2, false);
    }

    @Override // defpackage.ds30
    public final void F(byte[] bArr, int i, int i2) {
        B(bArr, i, i2, false);
    }

    public final boolean a(int i, boolean z) throws EOFException, InterruptedIOException {
        g(i);
        int iF = this.h - this.g;
        while (iF < i) {
            tr30 tr30Var = this;
            int i2 = i;
            boolean z2 = z;
            iF = tr30Var.f(this.g, z2, this.f, i2, iF);
            if (iF == -1) {
                return false;
            }
            tr30Var.h = tr30Var.g + iF;
            this = tr30Var;
            z = z2;
            i = i2;
        }
        this.g += i;
        return true;
    }

    @Override // defpackage.ds30
    public final long c() {
        return this.e + ((long) this.g);
    }

    @Override // defpackage.ds30
    public final long d() {
        return this.e;
    }

    public final void e(int i) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.h, i);
        h(iMin);
        int iF = iMin;
        while (iF < i && iF != -1) {
            iF = f(-iF, false, this.b, Math.min(i, iF + 4096), iF);
        }
        if (iF != -1) {
            this.e += (long) iF;
        }
    }

    public final int f(int i, boolean z, byte[] bArr, int i2, int i3) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int iS = this.c.s(bArr, i + i3, i2 - i3);
        if (iS != -1) {
            return i3 + iS;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        k530.g();
        return 0;
    }

    public final void g(int i) {
        int i2 = this.g + i;
        int length = this.f.length;
        if (i2 > length) {
            int i3 = vi50.a;
            this.f = Arrays.copyOf(this.f, Math.max(AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM + i2, Math.min(length + length, i2 + 524288)));
        }
    }

    public final void h(int i) {
        int i2 = this.h - i;
        this.h = i2;
        this.g = 0;
        byte[] bArr = this.f;
        byte[] bArr2 = i2 < bArr.length + (-524288) ? new byte[AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.f = bArr2;
    }

    @Override // defpackage.ds30
    public final int i() throws EOFException, InterruptedIOException {
        tr30 tr30Var;
        int iMin = Math.min(this.h, 1);
        h(iMin);
        if (iMin == 0) {
            tr30Var = this;
            iMin = tr30Var.f(0, true, this.b, Math.min(1, 4096), 0);
        } else {
            tr30Var = this;
        }
        if (iMin != -1) {
            tr30Var.e += (long) iMin;
        }
        return iMin;
    }

    @Override // defpackage.ds30
    public final void j() {
        this.g = 0;
    }

    @Override // defpackage.ds30
    public final long k() {
        return this.d;
    }

    @Override // defpackage.qt60
    public final int s(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        tr30 tr30Var;
        int i3 = this.h;
        int iF = 0;
        if (i3 != 0) {
            int iMin = Math.min(i3, i2);
            System.arraycopy(this.f, 0, bArr, i, iMin);
            h(iMin);
            iF = iMin;
        }
        if (iF == 0) {
            tr30Var = this;
            iF = tr30Var.f(i, true, bArr, i2, 0);
        } else {
            tr30Var = this;
        }
        if (iF != -1) {
            tr30Var.e += (long) iF;
        }
        return iF;
    }

    @Override // defpackage.ds30
    public final void y(int i) throws EOFException, InterruptedIOException {
        a(i, false);
    }

    @Override // defpackage.ds30
    public final void z(int i) throws EOFException, InterruptedIOException {
        e(i);
    }
}
