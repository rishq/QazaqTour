package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i1s implements xm3 {
    public final ygw b;
    public final fm3 c;
    public boolean d;

    public i1s(ygw ygwVar) {
        ygwVar.getClass();
        this.b = ygwVar;
        this.c = new fm3();
    }

    @Override // defpackage.xm3
    public final xm3 F(cs3 cs3Var) {
        cs3Var.getClass();
        if (this.d) {
            k530.f("closed");
            return null;
        }
        this.c.G(cs3Var);
        a();
        return this;
    }

    @Override // defpackage.xm3
    public final xm3 L(String str) {
        str.getClass();
        if (this.d) {
            k530.f("closed");
            return null;
        }
        this.c.Y(str);
        a();
        return this;
    }

    @Override // defpackage.xm3
    public final xm3 P0(long j) {
        if (this.d) {
            k530.f("closed");
            return null;
        }
        this.c.Q(j);
        a();
        return this;
    }

    @Override // defpackage.ygw
    public final void S(fm3 fm3Var, long j) {
        fm3Var.getClass();
        if (this.d) {
            k530.f("closed");
        } else {
            this.c.S(fm3Var, j);
            a();
        }
    }

    public final xm3 a() {
        if (this.d) {
            k530.f("closed");
            return null;
        }
        fm3 fm3Var = this.c;
        long jB = fm3Var.b();
        if (jB > 0) {
            this.b.S(fm3Var, jB);
        }
        return this;
    }

    @Override // defpackage.ygw, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        ygw ygwVar = this.b;
        if (this.d) {
            return;
        }
        fm3 fm3Var = this.c;
        long j = fm3Var.c;
        if (j > 0) {
            ygwVar.S(fm3Var, j);
        }
        th = null;
        try {
            ygwVar.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.d = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.xm3
    public final long f1(tsw tswVar) {
        tswVar.getClass();
        long j = 0;
        while (true) {
            long j2 = tswVar.read(this.c, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
            a();
        }
    }

    @Override // defpackage.xm3, defpackage.ygw, java.io.Flushable
    public final void flush() {
        if (this.d) {
            k530.f("closed");
            return;
        }
        fm3 fm3Var = this.c;
        long j = fm3Var.c;
        ygw ygwVar = this.b;
        if (j > 0) {
            ygwVar.S(fm3Var, j);
        }
        ygwVar.flush();
    }

    @Override // defpackage.xm3
    public final fm3 getBuffer() {
        return this.c;
    }

    @Override // defpackage.xm3
    public final xm3 h0(long j) {
        if (this.d) {
            k530.f("closed");
            return null;
        }
        this.c.P(j);
        a();
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.d;
    }

    @Override // defpackage.xm3
    public final xm3 k() {
        if (this.d) {
            k530.f("closed");
            return null;
        }
        fm3 fm3Var = this.c;
        long j = fm3Var.c;
        if (j > 0) {
            this.b.S(fm3Var, j);
        }
        return this;
    }

    @Override // defpackage.xm3
    public final OutputStream outputStream() {
        return new h1s(this);
    }

    @Override // defpackage.ygw
    public final evy timeout() {
        return this.b.timeout();
    }

    public final String toString() {
        return "buffer(" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // defpackage.xm3
    public final xm3 write(byte[] bArr) {
        bArr.getClass();
        if (this.d) {
            k530.f("closed");
            return null;
        }
        this.c.m417write(bArr, 0, bArr.length);
        a();
        return this;
    }

    @Override // defpackage.xm3
    public final xm3 writeByte(int i) {
        if (this.d) {
            k530.f("closed");
            return null;
        }
        this.c.H(i);
        a();
        return this;
    }

    @Override // defpackage.xm3
    public final xm3 writeInt(int i) {
        if (this.d) {
            k530.f("closed");
            return null;
        }
        this.c.m418writeInt(i);
        a();
        return this;
    }

    @Override // defpackage.xm3
    public final xm3 writeShort(int i) {
        if (this.d) {
            k530.f("closed");
            return null;
        }
        this.c.R(i);
        a();
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (!this.d) {
            int iWrite = this.c.write(byteBuffer);
            a();
            return iWrite;
        }
        k530.f("closed");
        return 0;
    }

    @Override // defpackage.xm3
    public final xm3 write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        if (!this.d) {
            this.c.m417write(bArr, i, i2);
            a();
            return this;
        }
        k530.f("closed");
        return null;
    }
}
