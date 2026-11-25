package defpackage;

import com.google.android.gms.internal.ads.zzcf;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r070 extends wu40 {
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public byte[] n;
    public int o;
    public int p;
    public byte[] q;

    @Override // defpackage.ku40
    public final void a(ByteBuffer byteBuffer) {
        int iLimit;
        int i;
        int iPosition;
        while (byteBuffer.hasRemaining() && !this.g.hasRemaining()) {
            if (this.k) {
                i150.f(this.o < this.n.length);
                int iLimit2 = byteBuffer.limit();
                int iPosition2 = byteBuffer.position() + 1;
                while (true) {
                    if (iPosition2 >= byteBuffer.limit()) {
                        iLimit = byteBuffer.limit();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(iPosition2) << 8) | (byteBuffer.get(iPosition2 - 1) & 255)) > 1024) {
                        int i2 = this.i;
                        iLimit = (iPosition2 / i2) * i2;
                        break;
                    }
                    iPosition2 += 2;
                }
                int iPosition3 = iLimit - byteBuffer.position();
                int i3 = this.o;
                int i4 = this.p;
                int i5 = i3 + i4;
                int length = this.n.length;
                if (i5 < length) {
                    i = length - i5;
                } else {
                    i5 = i4 - (length - i3);
                    i = i3 - i5;
                }
                int iMin = Math.min(iPosition3, i);
                byteBuffer.limit(byteBuffer.position() + iMin);
                byteBuffer.get(this.n, i5, iMin);
                int i6 = this.p + iMin;
                this.p = i6;
                i150.f(i6 <= this.n.length);
                boolean z = iLimit < iLimit2 && iPosition3 < i;
                o(z);
                if (z) {
                    this.k = false;
                    this.m = 0;
                }
                byteBuffer.limit(iLimit2);
            } else {
                int iLimit3 = byteBuffer.limit();
                byteBuffer.limit(Math.min(iLimit3, byteBuffer.position() + this.n.length));
                int iLimit4 = byteBuffer.limit() - 1;
                while (true) {
                    if (iLimit4 < byteBuffer.position()) {
                        iPosition = byteBuffer.position();
                        break;
                    }
                    if (Math.abs((byteBuffer.get(iLimit4) << 8) | (byteBuffer.get(iLimit4 - 1) & 255)) > 1024) {
                        int i7 = this.i;
                        iPosition = d6e.b(iLimit4, i7, i7, i7);
                        break;
                    }
                    iLimit4 -= 2;
                }
                if (iPosition == byteBuffer.position()) {
                    this.k = true;
                } else {
                    byteBuffer.limit(Math.min(iPosition, byteBuffer.capacity()));
                    e(byteBuffer.remaining()).put(byteBuffer).flip();
                }
                byteBuffer.limit(iLimit3);
            }
        }
    }

    @Override // defpackage.wu40
    public final jt40 c(jt40 jt40Var) throws zzcf {
        if (jt40Var.c == 2) {
            return jt40Var.a == -1 ? jt40.e : jt40Var;
        }
        throw new zzcf(jt40Var);
    }

    @Override // defpackage.wu40, defpackage.ku40
    public final boolean f() {
        return super.f() && this.j;
    }

    @Override // defpackage.wu40
    public final void j() {
        if (f()) {
            jt40 jt40Var = this.b;
            int i = jt40Var.b;
            int i2 = i + i;
            this.i = i2;
            int i3 = ((((int) ((100000 * ((long) jt40Var.a)) / 1000000)) / 2) / i2) * i2;
            int i4 = i3 + i3;
            if (this.n.length != i4) {
                this.n = new byte[i4];
                this.q = new byte[i4];
            }
        }
        this.k = false;
        this.l = 0L;
        this.m = 0;
        this.o = 0;
        this.p = 0;
    }

    @Override // defpackage.wu40
    public final void l() {
        if (this.p > 0) {
            o(true);
            this.m = 0;
        }
    }

    @Override // defpackage.wu40
    public final void m() {
        this.j = false;
        byte[] bArr = vi50.f;
        this.n = bArr;
        this.q = bArr;
    }

    public final int n(int i) {
        int length = ((((int) ((2000000 * ((long) this.b.a)) / 1000000)) - this.m) * this.i) - (this.n.length >> 1);
        i150.f(length >= 0);
        int iMin = (int) Math.min((i * 0.2f) + 0.5f, length);
        int i2 = this.i;
        return (iMin / i2) * i2;
    }

    public final void o(boolean z) {
        int i;
        int length;
        int i2 = this.p;
        int length2 = this.n.length;
        if (i2 != length2) {
            if (!z) {
                return;
            } else {
                z = true;
            }
        }
        if (this.m == 0) {
            if (z) {
                p(i2, 3);
                length = i2;
            } else {
                i150.f(i2 >= (length2 >> 1));
                length = this.n.length >> 1;
                p(length, 0);
            }
            i = length;
        } else {
            int i3 = length2 >> 1;
            int i4 = i2 - i3;
            if (z) {
                int iN = n(i4) + (this.n.length >> 1);
                p(iN, 2);
                int i5 = i3 + i4;
                i = iN;
                length = i5;
            } else {
                int iN2 = n(i4);
                p(iN2, 1);
                i = iN2;
                length = i4;
            }
        }
        boolean z2 = length % this.i == 0;
        String strF = fbu.f(length, "bytesConsumed is not aligned to frame size: %s");
        if (!z2) {
            k530.f(strF);
            return;
        }
        i150.f(i2 >= i);
        this.p -= length;
        int i6 = this.o + length;
        this.o = i6;
        this.o = i6 % this.n.length;
        int i7 = this.m;
        int i8 = this.i;
        this.m = (i / i8) + i7;
        this.l += (long) ((length - i) / i8);
    }

    public final void p(int i, int i2) {
        int i3;
        if (i == 0) {
            return;
        }
        i150.d(this.p >= i);
        int i4 = this.o;
        if (i2 == 2) {
            int i5 = this.p;
            int i6 = i4 + i5;
            byte[] bArr = this.n;
            int length = bArr.length;
            byte[] bArr2 = this.q;
            if (i6 <= length) {
                System.arraycopy(bArr, i6 - i, bArr2, 0, i);
            } else {
                int i7 = i5 - (length - i4);
                if (i7 >= i) {
                    System.arraycopy(bArr, i7 - i, bArr2, 0, i);
                } else {
                    int i8 = i - i7;
                    System.arraycopy(bArr, length - i8, bArr2, 0, i8);
                    System.arraycopy(this.n, 0, this.q, i8, i7);
                }
            }
        } else {
            int i9 = i4 + i;
            byte[] bArr3 = this.n;
            int length2 = bArr3.length;
            byte[] bArr4 = this.q;
            if (i9 <= length2) {
                System.arraycopy(bArr3, i4, bArr4, 0, i);
            } else {
                int i10 = length2 - i4;
                System.arraycopy(bArr3, i4, bArr4, 0, i10);
                System.arraycopy(this.n, 0, this.q, i10, i - i10);
            }
        }
        i150.e("sizeToOutput is not aligned to frame size: " + i, i % this.i == 0);
        i150.f(this.o < this.n.length);
        byte[] bArr5 = this.q;
        i150.e(fbu.f(i, "byteOutput size is not aligned to frame size "), i % this.i == 0);
        if (i2 != 3) {
            for (int i11 = 0; i11 < i; i11 += 2) {
                int i12 = i11 + 1;
                int i13 = (bArr5[i12] << 8) | (bArr5[i11] & 255);
                if (i2 == 0) {
                    i3 = ((((i11 * 1000) / (i - 1)) * (-90)) / 1000) + 100;
                } else {
                    i3 = 10;
                    if (i2 == 2) {
                        i3 = 10 + (((90000 * i11) / (i - 1)) / 1000);
                    }
                }
                int i14 = (i13 * i3) / 100;
                if (i14 >= 32767) {
                    bArr5[i11] = -1;
                    bArr5[i12] = 127;
                } else if (i14 <= -32768) {
                    bArr5[i11] = 0;
                    bArr5[i12] = -128;
                } else {
                    bArr5[i11] = (byte) (i14 & 255);
                    bArr5[i12] = (byte) (i14 >> 8);
                }
            }
        }
        e(i).put(bArr5, 0, i).flip();
    }
}
