package defpackage;

import com.google.android.gms.internal.ads.zzcf;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t070 extends wu40 {
    public int i;
    public int j;
    public boolean k;
    public int l;
    public byte[] m;
    public int n;
    public long o;

    @Override // defpackage.ku40
    public final void a(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i == 0) {
            return;
        }
        int iMin = Math.min(i, this.l);
        this.o += (long) (iMin / this.b.d);
        this.l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.l <= 0) {
            int i2 = i - iMin;
            int length = (this.n + i2) - this.m.length;
            ByteBuffer byteBufferE = e(length);
            int i3 = this.n;
            int i4 = vi50.a;
            int iMax = Math.max(0, Math.min(length, i3));
            byteBufferE.put(this.m, 0, iMax);
            int iMax2 = Math.max(0, Math.min(length - iMax, i2));
            byteBuffer.limit(byteBuffer.position() + iMax2);
            byteBufferE.put(byteBuffer);
            byteBuffer.limit(iLimit);
            int i5 = i2 - iMax2;
            int i6 = this.n - iMax;
            this.n = i6;
            byte[] bArr = this.m;
            System.arraycopy(bArr, iMax, bArr, 0, i6);
            byteBuffer.get(this.m, this.n, i5);
            this.n += i5;
            byteBufferE.flip();
        }
    }

    @Override // defpackage.wu40
    public final jt40 c(jt40 jt40Var) throws zzcf {
        if (jt40Var.c != 2) {
            throw new zzcf(jt40Var);
        }
        this.k = true;
        return (this.i == 0 && this.j == 0) ? jt40.e : jt40Var;
    }

    @Override // defpackage.wu40, defpackage.ku40
    public final ByteBuffer g() {
        int i;
        if (super.h() && (i = this.n) > 0) {
            e(i).put(this.m, 0, this.n).flip();
            this.n = 0;
        }
        return super.g();
    }

    @Override // defpackage.wu40, defpackage.ku40
    public final boolean h() {
        return super.h() && this.n == 0;
    }

    @Override // defpackage.wu40
    public final void j() {
        if (this.k) {
            this.k = false;
            int i = this.j;
            int i2 = this.b.d;
            this.m = new byte[i * i2];
            this.l = this.i * i2;
        }
        this.n = 0;
    }

    @Override // defpackage.wu40
    public final void l() {
        if (this.k) {
            int i = this.n;
            if (i > 0) {
                this.o += (long) (i / this.b.d);
            }
            this.n = 0;
        }
    }

    @Override // defpackage.wu40
    public final void m() {
        this.m = vi50.f;
    }
}
