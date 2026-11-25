package defpackage;

import com.google.android.gms.internal.ads.zzcf;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bw40 implements ku40 {
    public int b;
    public float c;
    public float d;
    public jt40 e;
    public jt40 f;
    public jt40 g;
    public jt40 h;
    public boolean i;
    public kv40 j;
    public ByteBuffer k;
    public ShortBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    @Override // defpackage.ku40
    public final void a(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            kv40 kv40Var = this.j;
            kv40Var.getClass();
            ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
            int iRemaining = byteBuffer.remaining();
            this.n += (long) iRemaining;
            int iRemaining2 = shortBufferAsShortBuffer.remaining();
            int i = kv40Var.b;
            int i2 = iRemaining2 / i;
            int i3 = i2 * i;
            short[] sArrF = kv40Var.f(kv40Var.j, kv40Var.k, i2);
            kv40Var.j = sArrF;
            shortBufferAsShortBuffer.get(sArrF, kv40Var.k * i, (i3 + i3) / 2);
            kv40Var.k += i2;
            kv40Var.e();
            byteBuffer.position(byteBuffer.position() + iRemaining);
        }
    }

    @Override // defpackage.ku40
    public final jt40 b(jt40 jt40Var) throws zzcf {
        if (jt40Var.c != 2) {
            throw new zzcf(jt40Var);
        }
        int i = this.b;
        if (i == -1) {
            i = jt40Var.a;
        }
        this.e = jt40Var;
        jt40 jt40Var2 = new jt40(i, jt40Var.b, 2);
        this.f = jt40Var2;
        this.i = true;
        return jt40Var2;
    }

    @Override // defpackage.ku40
    public final void d() {
        this.c = 1.0f;
        this.d = 1.0f;
        jt40 jt40Var = jt40.e;
        this.e = jt40Var;
        this.f = jt40Var;
        this.g = jt40Var;
        this.h = jt40Var;
        ByteBuffer byteBuffer = ku40.a;
        this.k = byteBuffer;
        this.l = byteBuffer.asShortBuffer();
        this.m = byteBuffer;
        this.b = -1;
        this.i = false;
        this.j = null;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // defpackage.ku40
    public final boolean f() {
        if (this.f.a != -1) {
            return Math.abs(this.c + (-1.0f)) >= 1.0E-4f || Math.abs(this.d + (-1.0f)) >= 1.0E-4f || this.f.a != this.e.a;
        }
        return false;
    }

    @Override // defpackage.ku40
    public final ByteBuffer g() {
        kv40 kv40Var = this.j;
        if (kv40Var != null) {
            int i = kv40Var.b;
            i150.f(kv40Var.m >= 0);
            int i2 = kv40Var.m * i;
            int i3 = i2 + i2;
            if (i3 > 0) {
                if (this.k.capacity() < i3) {
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i3).order(ByteOrder.nativeOrder());
                    this.k = byteBufferOrder;
                    this.l = byteBufferOrder.asShortBuffer();
                } else {
                    this.k.clear();
                    this.l.clear();
                }
                ShortBuffer shortBuffer = this.l;
                i150.f(kv40Var.m >= 0);
                int iMin = Math.min(shortBuffer.remaining() / i, kv40Var.m);
                int i4 = iMin * i;
                shortBuffer.put(kv40Var.l, 0, i4);
                int i5 = kv40Var.m - iMin;
                kv40Var.m = i5;
                short[] sArr = kv40Var.l;
                System.arraycopy(sArr, i4, sArr, 0, i5 * i);
                this.o += (long) i3;
                this.k.limit(i3);
                this.m = this.k;
            }
        }
        ByteBuffer byteBuffer = this.m;
        this.m = ku40.a;
        return byteBuffer;
    }

    @Override // defpackage.ku40
    public final boolean h() {
        if (this.p) {
            kv40 kv40Var = this.j;
            if (kv40Var != null) {
                i150.f(kv40Var.m >= 0);
                int i = kv40Var.m * kv40Var.b;
                if (i + i != 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.ku40
    public final void i() {
        if (f()) {
            jt40 jt40Var = this.e;
            this.g = jt40Var;
            jt40 jt40Var2 = this.f;
            this.h = jt40Var2;
            if (this.i) {
                this.j = new kv40(jt40Var.a, jt40Var.b, this.c, this.d, jt40Var2.a);
            } else {
                kv40 kv40Var = this.j;
                if (kv40Var != null) {
                    kv40Var.k = 0;
                    kv40Var.m = 0;
                    kv40Var.o = 0;
                    kv40Var.p = 0;
                    kv40Var.q = 0;
                    kv40Var.r = 0;
                    kv40Var.s = 0;
                    kv40Var.t = 0;
                    kv40Var.u = 0;
                    kv40Var.v = 0;
                    kv40Var.w = 0.0d;
                }
            }
        }
        this.m = ku40.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // defpackage.ku40
    public final void k() {
        kv40 kv40Var = this.j;
        if (kv40Var != null) {
            int i = kv40Var.k;
            int i2 = kv40Var.r;
            int i3 = kv40Var.m;
            float f = kv40Var.c;
            float f2 = kv40Var.d;
            int i4 = i3 + ((int) ((((((((double) (i - i2)) / ((double) (f / f2))) + ((double) i2)) + kv40Var.w) + ((double) kv40Var.o)) / ((double) (kv40Var.e * f2))) + 0.5d));
            kv40Var.w = 0.0d;
            int i5 = kv40Var.h;
            int i6 = i5 + i5;
            kv40Var.j = kv40Var.f(kv40Var.j, i, i6 + i);
            int i7 = 0;
            while (true) {
                int i8 = kv40Var.b;
                if (i7 >= i6 * i8) {
                    break;
                }
                kv40Var.j[(i8 * i) + i7] = 0;
                i7++;
            }
            kv40Var.k += i6;
            kv40Var.e();
            if (kv40Var.m > i4) {
                kv40Var.m = Math.max(i4, 0);
            }
            kv40Var.k = 0;
            kv40Var.r = 0;
            kv40Var.o = 0;
        }
        this.p = true;
    }
}
