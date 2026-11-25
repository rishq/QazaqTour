package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d4g implements Closeable {
    public static final Logger g = Logger.getLogger(j3g.class.getName());
    public final xm3 b;
    public final fm3 c;
    public int d;
    public boolean e;
    public final y1g f;

    public d4g(i1s i1sVar) {
        i1sVar.getClass();
        this.b = i1sVar;
        fm3 fm3Var = new fm3();
        this.c = fm3Var;
        this.d = 16384;
        this.f = new y1g(fm3Var);
    }

    public final synchronized void a(suv suvVar) {
        try {
            suvVar.getClass();
            if (this.e) {
                throw new IOException("closed");
            }
            int i = this.d;
            int i2 = suvVar.a;
            if ((i2 & 32) != 0) {
                i = suvVar.b[5];
            }
            this.d = i;
            if (((i2 & 2) != 0 ? suvVar.b[1] : -1) != -1) {
                y1g y1gVar = this.f;
                int iMin = Math.min((i2 & 2) != 0 ? suvVar.b[1] : -1, 16384);
                int i3 = y1gVar.d;
                if (i3 != iMin) {
                    if (iMin < i3) {
                        y1gVar.b = Math.min(y1gVar.b, iMin);
                    }
                    y1gVar.c = true;
                    y1gVar.d = iMin;
                    int i4 = y1gVar.h;
                    if (iMin < i4) {
                        if (iMin == 0) {
                            rjf[] rjfVarArr = y1gVar.e;
                            t52.l(0, rjfVarArr.length, null, rjfVarArr);
                            y1gVar.f = y1gVar.e.length - 1;
                            y1gVar.g = 0;
                            y1gVar.h = 0;
                        } else {
                            y1gVar.a(i4 - iMin);
                        }
                    }
                }
            }
            c(0, 0, 4, 1);
            this.b.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(boolean z, int i, fm3 fm3Var, int i2) {
        if (this.e) {
            throw new IOException("closed");
        }
        c(i, i2, 0, z ? 1 : 0);
        if (i2 > 0) {
            xm3 xm3Var = this.b;
            fm3Var.getClass();
            xm3Var.S(fm3Var, i2);
        }
    }

    public final void c(int i, int i2, int i3, int i4) {
        Level level = Level.FINE;
        Logger logger = g;
        if (logger.isLoggable(level)) {
            logger.fine(j3g.a(i, i2, i3, i4, false));
        }
        if (i2 > this.d) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.d + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            wg3.l(fbu.f(i, "reserved bit set: "));
            return;
        }
        byte[] bArr = ua20.a;
        xm3 xm3Var = this.b;
        xm3Var.getClass();
        xm3Var.writeByte((i2 >>> 16) & 255);
        xm3Var.writeByte((i2 >>> 8) & 255);
        xm3Var.writeByte(i2 & 255);
        xm3Var.writeByte(i3 & 255);
        xm3Var.writeByte(i4 & 255);
        xm3Var.writeInt(i & Integer.MAX_VALUE);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.e = true;
        this.b.close();
    }

    public final synchronized void e(int i, eta etaVar, byte[] bArr) {
        etaVar.getClass();
        if (this.e) {
            throw new IOException("closed");
        }
        if (etaVar.getHttpCode() == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        c(0, bArr.length + 8, 7, 0);
        this.b.writeInt(i);
        this.b.writeInt(etaVar.getHttpCode());
        if (bArr.length != 0) {
            this.b.write(bArr);
        }
        this.b.flush();
    }

    public final synchronized void f(boolean z, int i, ArrayList arrayList) {
        if (this.e) {
            throw new IOException("closed");
        }
        this.f.d(arrayList);
        long j = this.c.c;
        long jMin = Math.min(this.d, j);
        int i2 = j == jMin ? 4 : 0;
        if (z) {
            i2 |= 1;
        }
        c(i, (int) jMin, 1, i2);
        this.b.S(this.c, jMin);
        if (j > jMin) {
            long j2 = j - jMin;
            while (j2 > 0) {
                long jMin2 = Math.min(this.d, j2);
                j2 -= jMin2;
                c(i, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                this.b.S(this.c, jMin2);
            }
        }
    }

    public final synchronized void flush() {
        if (this.e) {
            throw new IOException("closed");
        }
        this.b.flush();
    }

    public final synchronized void g(int i, int i2, boolean z) {
        if (this.e) {
            throw new IOException("closed");
        }
        c(0, 8, 6, z ? 1 : 0);
        this.b.writeInt(i);
        this.b.writeInt(i2);
        this.b.flush();
    }

    public final synchronized void h(int i, eta etaVar) {
        etaVar.getClass();
        if (this.e) {
            throw new IOException("closed");
        }
        if (etaVar.getHttpCode() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        c(i, 4, 3, 0);
        this.b.writeInt(etaVar.getHttpCode());
        this.b.flush();
    }

    public final synchronized void i(int i, long j) {
        if (this.e) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        c(i, 4, 8, 0);
        this.b.writeInt((int) j);
        this.b.flush();
    }
}
