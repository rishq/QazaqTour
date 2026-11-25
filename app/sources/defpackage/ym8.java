package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ym8 implements d7c {
    public final s88 c;
    public final long d;
    public long e;
    public int g;
    public int h;
    public byte[] f = new byte[AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM];
    public final byte[] b = new byte[4096];

    static {
        iqk.a("media3.extractor");
    }

    public ym8(s88 s88Var, long j, long j2) {
        this.c = s88Var;
        this.e = j;
        this.d = j2;
    }

    @Override // defpackage.d7c
    public final int G(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        ym8 ym8Var;
        int iMin;
        b(i2);
        int i3 = this.h;
        int i4 = this.g;
        int i5 = i3 - i4;
        if (i5 == 0) {
            ym8Var = this;
            iMin = ym8Var.c(i4, true, this.f, i2, 0);
            if (iMin == -1) {
                return -1;
            }
            ym8Var.h += iMin;
        } else {
            ym8Var = this;
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(ym8Var.f, ym8Var.g, bArr, i, iMin);
        ym8Var.g += iMin;
        return iMin;
    }

    @Override // defpackage.d7c
    public final void H(int i) throws EOFException, InterruptedIOException {
        f(i, false);
    }

    @Override // defpackage.d7c
    public final void J(byte[] bArr, int i, int i2) {
        g(bArr, i, i2, false);
    }

    public final boolean a(int i, boolean z) {
        b(i);
        int iC = this.h - this.g;
        while (iC < i) {
            ym8 ym8Var = this;
            int i2 = i;
            boolean z2 = z;
            iC = ym8Var.c(this.g, z2, this.f, i2, iC);
            if (iC == -1) {
                return false;
            }
            ym8Var.h = ym8Var.g + iC;
            this = ym8Var;
            z = z2;
            i = i2;
        }
        this.g += i;
        return true;
    }

    public final void b(int i) {
        int i2 = this.g + i;
        byte[] bArr = this.f;
        if (i2 > bArr.length) {
            this.f = Arrays.copyOf(this.f, va20.j(bArr.length * 2, AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM + i2, i2 + 524288));
        }
    }

    public final int c(int i, boolean z, byte[] bArr, int i2, int i3) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i4 = this.c.read(bArr, i + i3, i2 - i3);
        if (i4 != -1) {
            return i3 + i4;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        k530.g();
        return 0;
    }

    public final void d(int i) {
        int i2 = this.h - i;
        this.h = i2;
        this.g = 0;
        byte[] bArr = this.f;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.f = bArr2;
    }

    @Override // defpackage.d7c
    public final boolean f(int i, boolean z) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.h, i);
        d(iMin);
        int iC = iMin;
        while (iC < i && iC != -1) {
            byte[] bArr = this.b;
            iC = c(-iC, z, bArr, Math.min(i, bArr.length + iC), iC);
        }
        if (iC != -1) {
            this.e += (long) iC;
        }
        return iC != -1;
    }

    @Override // defpackage.d7c
    public final boolean g(byte[] bArr, int i, int i2, boolean z) {
        if (!a(i2, z)) {
            return false;
        }
        System.arraycopy(this.f, this.g - i2, bArr, i, i2);
        return true;
    }

    @Override // defpackage.d7c
    public final long getLength() {
        return this.d;
    }

    @Override // defpackage.d7c
    public final long getPosition() {
        return this.e;
    }

    @Override // defpackage.d7c
    public final void l() {
        this.g = 0;
    }

    @Override // defpackage.d7c
    public final boolean o(byte[] bArr, int i, int i2, boolean z) throws EOFException, InterruptedIOException {
        int iMin;
        int i3 = this.h;
        if (i3 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i3, i2);
            System.arraycopy(this.f, 0, bArr, i, iMin);
            d(iMin);
        }
        int iC = iMin;
        while (iC < i2 && iC != -1) {
            iC = c(i, z, bArr, i2, iC);
        }
        if (iC != -1) {
            this.e += (long) iC;
        }
        return iC != -1;
    }

    @Override // defpackage.d7c
    public final long q() {
        return this.e + ((long) this.g);
    }

    @Override // defpackage.d7c
    public final void r(int i) {
        a(i, false);
    }

    @Override // defpackage.s88
    public final int read(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        ym8 ym8Var;
        int i3 = this.h;
        int iC = 0;
        if (i3 != 0) {
            int iMin = Math.min(i3, i2);
            System.arraycopy(this.f, 0, bArr, i, iMin);
            d(iMin);
            iC = iMin;
        }
        if (iC == 0) {
            ym8Var = this;
            iC = ym8Var.c(i, true, bArr, i2, 0);
        } else {
            ym8Var = this;
        }
        if (iC != -1) {
            ym8Var.e += (long) iC;
        }
        return iC;
    }

    @Override // defpackage.d7c
    public final void readFully(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        o(bArr, i, i2, false);
    }

    @Override // defpackage.d7c
    public final int x(int i) throws EOFException, InterruptedIOException {
        ym8 ym8Var;
        int iMin = Math.min(this.h, i);
        d(iMin);
        if (iMin == 0) {
            byte[] bArr = this.b;
            ym8Var = this;
            iMin = ym8Var.c(0, true, bArr, Math.min(i, bArr.length), 0);
        } else {
            ym8Var = this;
        }
        if (iMin != -1) {
            ym8Var.e += (long) iMin;
        }
        return iMin;
    }
}
