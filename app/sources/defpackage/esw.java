package defpackage;

import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import ch.qos.logback.core.util.FileSize;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class esw implements nd2 {
    public float b;
    public float c;
    public ld2 d;
    public ld2 e;
    public ld2 f;
    public ld2 g;
    public boolean h;
    public dsw i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override // defpackage.nd2
    public final boolean b() {
        if (this.n) {
            dsw dswVar = this.i;
            if (dswVar != null) {
                ln1.F(dswVar.k >= 0);
                if (dswVar.i.q() * dswVar.k * dswVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.nd2
    public final ByteBuffer c() {
        dsw dswVar = this.i;
        if (dswVar != null) {
            bsw bswVar = dswVar.i;
            int i = dswVar.b;
            ln1.F(dswVar.k >= 0);
            int iQ = bswVar.q() * dswVar.k * i;
            if (iQ > 0) {
                if (this.j.capacity() < iQ) {
                    this.j = ByteBuffer.allocateDirect(iQ).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                ln1.F(dswVar.k >= 0);
                int iMin = Math.min(byteBuffer.remaining() / (bswVar.q() * i), dswVar.k);
                bswVar.b(iMin, byteBuffer);
                dswVar.k -= iMin;
                System.arraycopy(bswVar.n(), iMin * i, bswVar.n(), 0, dswVar.k * i);
                this.j.flip();
                this.m += (long) iQ;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = nd2.a;
        return byteBuffer2;
    }

    @Override // defpackage.nd2
    public final void d(md2 md2Var) {
        if (isActive()) {
            ld2 ld2Var = this.d;
            this.f = ld2Var;
            ld2 ld2Var2 = this.e;
            this.g = ld2Var2;
            if (this.h) {
                this.i = new dsw(ld2Var.a, ld2Var.b, this.b, this.c, ld2Var2.a, ld2Var.c == 4);
            } else {
                dsw dswVar = this.i;
                if (dswVar != null) {
                    dswVar.j = 0;
                    dswVar.k = 0;
                    dswVar.l = 0;
                    dswVar.m = 0;
                    dswVar.n = 0;
                    dswVar.o = 0;
                    dswVar.p = 0;
                    dswVar.q = 0.0d;
                    dswVar.i.flush();
                }
            }
        }
        this.k = nd2.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override // defpackage.nd2
    public final void e(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            dsw dswVar = this.i;
            dswVar.getClass();
            this.l += (long) byteBuffer.remaining();
            int iRemaining = byteBuffer.remaining();
            int i = dswVar.b;
            bsw bswVar = dswVar.i;
            int iQ = iRemaining / (bswVar.q() * i);
            bswVar.j(iQ);
            bswVar.a(iRemaining, byteBuffer);
            dswVar.j += iQ;
            dswVar.b();
        }
    }

    @Override // defpackage.nd2
    public final ld2 f(ld2 ld2Var) throws AudioProcessor$UnhandledAudioFormatException {
        int i = ld2Var.c;
        if (i != 2 && i != 4) {
            throw new AudioProcessor$UnhandledAudioFormatException(ld2Var);
        }
        int i2 = ld2Var.a;
        this.d = ld2Var;
        ld2 ld2Var2 = new ld2(i2, ld2Var.b, i);
        this.e = ld2Var2;
        this.h = true;
        return ld2Var2;
    }

    @Override // defpackage.nd2
    public final void g() {
        dsw dswVar = this.i;
        if (dswVar != null) {
            int i = dswVar.j;
            float f = dswVar.c;
            float f2 = dswVar.d;
            double d = f / f2;
            double d2 = dswVar.e * f2;
            int i2 = dswVar.o;
            int i3 = dswVar.k + ((int) ((((((((double) (i - i2)) / d) + ((double) i2)) + dswVar.q) + ((double) dswVar.l)) / d2) + 0.5d));
            dswVar.q = 0.0d;
            bsw bswVar = dswVar.i;
            int i4 = dswVar.h * 2;
            bswVar.j(i4 + i);
            bswVar.c(i * dswVar.b, i4);
            dswVar.j = i4 + dswVar.j;
            dswVar.b();
            if (dswVar.k > i3) {
                dswVar.k = Math.max(i3, 0);
            }
            dswVar.j = 0;
            dswVar.o = 0;
            dswVar.l = 0;
        }
        this.n = true;
    }

    @Override // defpackage.nd2
    public final long h(long j) {
        if (this.m < FileSize.KB_COEFFICIENT) {
            return (long) (j / ((double) this.b));
        }
        long j2 = this.l;
        dsw dswVar = this.i;
        dswVar.getClass();
        long jQ = j2 - ((long) (dswVar.i.q() * (dswVar.j * dswVar.b)));
        int i = this.g.a;
        int i2 = this.f.a;
        long j3 = this.m;
        return i == i2 ? va20.X(j, j3, jQ, RoundingMode.DOWN) : va20.X(j, j3 * ((long) i2), jQ * ((long) i), RoundingMode.DOWN);
    }

    @Override // defpackage.nd2
    public final boolean isActive() {
        if (this.e.a != -1) {
            return Math.abs(this.b - 1.0f) >= 1.0E-4f || Math.abs(this.c - 1.0f) >= 1.0E-4f || this.e.a != this.d.a;
        }
        return false;
    }

    @Override // defpackage.nd2
    public final void reset() {
        this.b = 1.0f;
        this.c = 1.0f;
        ld2 ld2Var = ld2.e;
        this.d = ld2Var;
        this.e = ld2Var;
        this.f = ld2Var;
        this.g = ld2Var;
        ByteBuffer byteBuffer = nd2.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
