package defpackage;

import androidx.media3.decoder.DecoderException;
import androidx.media3.exoplayer.image.ImageDecoderException;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fcw implements yh8 {
    public final ec9 a;
    public final ai8[] e;
    public final bi8[] f;
    public int g;
    public int h;
    public ai8 i;
    public DecoderException j;
    public boolean k;
    public boolean l;
    public final Object b = new Object();
    public long m = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public fcw(ai8[] ai8VarArr, bi8[] bi8VarArr) {
        this.e = ai8VarArr;
        this.g = ai8VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = bi8VarArr;
        this.h = bi8VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        ec9 ec9Var = new ec9(this);
        this.a = ec9Var;
        ec9Var.start();
    }

    @Override // defpackage.yh8
    public final void d(long j) {
        synchronized (this.b) {
            try {
                ln1.F(this.g == this.e.length || this.k);
                this.m = j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.yh8
    public final Object e() {
        ai8 ai8Var;
        synchronized (this.b) {
            try {
                DecoderException decoderException = this.j;
                if (decoderException != null) {
                    throw decoderException;
                }
                ln1.F(this.i == null);
                int i = this.g;
                if (i == 0) {
                    ai8Var = null;
                } else {
                    ai8[] ai8VarArr = this.e;
                    int i2 = i - 1;
                    this.g = i2;
                    ai8Var = ai8VarArr[i2];
                }
                this.i = ai8Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ai8Var;
    }

    public ai8 f() {
        return new ai8(1);
    }

    @Override // defpackage.yh8
    public final void flush() {
        synchronized (this.b) {
            try {
                this.k = true;
                ai8 ai8Var = this.i;
                if (ai8Var != null) {
                    ai8Var.g();
                    ai8[] ai8VarArr = this.e;
                    int i = this.g;
                    this.g = i + 1;
                    ai8VarArr[i] = ai8Var;
                    this.i = null;
                }
                while (!this.c.isEmpty()) {
                    ai8 ai8Var2 = (ai8) this.c.removeFirst();
                    ai8Var2.g();
                    ai8[] ai8VarArr2 = this.e;
                    int i2 = this.g;
                    this.g = i2 + 1;
                    ai8VarArr2[i2] = ai8Var2;
                }
                while (!this.d.isEmpty()) {
                    ((bi8) this.d.removeFirst()).h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract bi8 g();

    public DecoderException h(Throwable th) {
        return new ImageDecoderException("Unexpected decode error", th);
    }

    public abstract DecoderException i(ai8 ai8Var, bi8 bi8Var, boolean z);

    public final boolean j() {
        boolean z;
        DecoderException decoderExceptionH;
        synchronized (this.b) {
            while (!this.l) {
                try {
                    if (!this.c.isEmpty() && this.h > 0) {
                        break;
                    }
                    this.b.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.l) {
                return false;
            }
            ai8 ai8Var = (ai8) this.c.removeFirst();
            bi8[] bi8VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            bi8 bi8Var = bi8VarArr[i];
            boolean z2 = this.k;
            this.k = false;
            if (ai8Var.e(4)) {
                bi8Var.b(4);
            } else {
                bi8Var.d = ai8Var.h;
                if (ai8Var.e(134217728)) {
                    bi8Var.b(134217728);
                }
                long j = ai8Var.h;
                synchronized (this.b) {
                    long j2 = this.m;
                    z = j2 == -9223372036854775807L || j >= j2;
                }
                if (!z) {
                    bi8Var.e = true;
                }
                try {
                    decoderExceptionH = i(ai8Var, bi8Var, z2);
                } catch (OutOfMemoryError e) {
                    decoderExceptionH = h(e);
                } catch (RuntimeException e2) {
                    decoderExceptionH = h(e2);
                }
                if (decoderExceptionH != null) {
                    synchronized (this.b) {
                        this.j = decoderExceptionH;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                try {
                    if (this.k || bi8Var.e) {
                        bi8Var.h();
                    } else {
                        this.d.addLast(bi8Var);
                    }
                    ai8Var.g();
                    ai8[] ai8VarArr = this.e;
                    int i2 = this.g;
                    this.g = i2 + 1;
                    ai8VarArr[i2] = ai8Var;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
    }

    @Override // defpackage.yh8
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final bi8 b() {
        synchronized (this.b) {
            try {
                DecoderException decoderException = this.j;
                if (decoderException != null) {
                    throw decoderException;
                }
                if (this.d.isEmpty()) {
                    return null;
                }
                return (bi8) this.d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.yh8
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void c(ai8 ai8Var) {
        synchronized (this.b) {
            try {
                DecoderException decoderException = this.j;
                if (decoderException != null) {
                    throw decoderException;
                }
                ln1.w(ai8Var == this.i);
                this.c.addLast(ai8Var);
                if (!this.c.isEmpty() && this.h > 0) {
                    this.b.notify();
                }
                this.i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(bi8 bi8Var) {
        synchronized (this.b) {
            bi8Var.g();
            bi8[] bi8VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            bi8VarArr[i] = bi8Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    @Override // defpackage.yh8
    public final void release() {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
