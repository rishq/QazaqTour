package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j1s implements ym3 {
    public final tsw b;
    public final fm3 c;
    public boolean d;

    public j1s(tsw tswVar) {
        tswVar.getClass();
        this.b = tswVar;
        this.c = new fm3();
    }

    @Override // defpackage.ym3
    public final long C(cs3 cs3Var) {
        cs3Var.getClass();
        long jMax = 0;
        if (this.d) {
            k530.f("closed");
            return 0L;
        }
        while (true) {
            fm3 fm3Var = this.c;
            long jH = fm3Var.h(jMax, cs3Var);
            if (jH != -1) {
                return jH;
            }
            long j = fm3Var.c;
            if (this.b.read(fm3Var, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j);
        }
    }

    @Override // defpackage.ym3
    public final void D(fm3 fm3Var, long j) throws EOFException {
        fm3 fm3Var2 = this.c;
        try {
            n(j);
            fm3Var2.D(fm3Var, j);
        } catch (EOFException e) {
            fm3Var.f1(fm3Var2);
            throw e;
        }
    }

    @Override // defpackage.ym3
    public final long D0(xm3 xm3Var) {
        fm3 fm3Var;
        long j = 0;
        while (true) {
            tsw tswVar = this.b;
            fm3Var = this.c;
            if (tswVar.read(fm3Var, 8192L) == -1) {
                break;
            }
            long jB = fm3Var.b();
            if (jB > 0) {
                j += jB;
                xm3Var.S(fm3Var, jB);
            }
        }
        long j2 = fm3Var.c;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        xm3Var.S(fm3Var, j2);
        return j3;
    }

    @Override // defpackage.ym3
    public final String J(long j) {
        if (j < 0) {
            wg3.l(d6e.i(j, "limit < 0: "));
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jA = a((byte) 10, 0L, j2);
        fm3 fm3Var = this.c;
        if (jA != -1) {
            return b.a(fm3Var, jA);
        }
        if (j2 < Long.MAX_VALUE && request(j2) && fm3Var.f(j2 - 1) == 13 && request(j2 + 1) && fm3Var.f(j2) == 10) {
            return b.a(fm3Var, j2);
        }
        fm3 fm3Var2 = new fm3();
        fm3Var.e(fm3Var2, 0L, Math.min(32L, fm3Var.c));
        throw new EOFException("\\n not found: limit=" + Math.min(fm3Var.c, j) + " content=" + fm3Var2.o0(fm3Var2.c).e() + (char) 8230);
    }

    @Override // defpackage.ym3
    public final String N0(Charset charset) {
        charset.getClass();
        tsw tswVar = this.b;
        fm3 fm3Var = this.c;
        fm3Var.f1(tswVar);
        return fm3Var.r(fm3Var.c, charset);
    }

    @Override // defpackage.ym3
    public final cs3 R0() {
        tsw tswVar = this.b;
        fm3 fm3Var = this.c;
        fm3Var.f1(tswVar);
        return fm3Var.o0(fm3Var.c);
    }

    @Override // defpackage.ym3
    public final String W() {
        return J(Long.MAX_VALUE);
    }

    public final long a(byte b, long j, long j2) {
        if (this.d) {
            k530.f("closed");
            return 0L;
        }
        if (0 > j2) {
            wg3.l(d6e.i(j2, "fromIndex=0 toIndex="));
            return 0L;
        }
        long jMax = 0;
        while (jMax < j2) {
            fm3 fm3Var = this.c;
            byte b2 = b;
            long j3 = j2;
            long jG = fm3Var.g(b2, jMax, j3);
            if (jG != -1) {
                return jG;
            }
            long j4 = fm3Var.c;
            if (j4 >= j3 || this.b.read(fm3Var, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    public final j1s b() {
        return new j1s(new iup(this));
    }

    public final int c() throws EOFException {
        n(4L);
        int i = this.c.readInt();
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.b.close();
        this.c.a();
    }

    public final long e() throws EOFException {
        n(8L);
        long j = this.c.readLong();
        return ((j & 255) << 56) | (((-72057594037927936L) & j) >>> 56) | ((71776119061217280L & j) >>> 40) | ((280375465082880L & j) >>> 24) | ((1095216660480L & j) >>> 8) | ((4278190080L & j) << 8) | ((16711680 & j) << 24) | ((65280 & j) << 40);
    }

    public final short f() {
        n(2L);
        return this.c.q();
    }

    public final String g(long j) {
        n(j);
        return this.c.r(j, Charsets.UTF_8);
    }

    @Override // defpackage.ym3, defpackage.xm3
    public final fm3 getBuffer() {
        return this.c;
    }

    @Override // defpackage.ym3
    public final long h1() {
        fm3 fm3Var;
        n(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            boolean zRequest = request(i2);
            fm3Var = this.c;
            if (!zRequest) {
                break;
            }
            byte bF = fm3Var.f(i);
            if ((bF < 48 || bF > 57) && ((bF < 97 || bF > 102) && (bF < 65 || bF > 70))) {
                if (i != 0) {
                    break;
                }
                String string = Integer.toString(bF, CharsKt.checkRadix(16));
                string.getClass();
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
            }
            i = i2;
        }
        return fm3Var.h1();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.d;
    }

    @Override // defpackage.ym3
    public final InputStream j1() {
        return new cm3(this, (byte) 1);
    }

    @Override // defpackage.ym3
    public final void n(long j) {
        if (request(j)) {
            return;
        }
        k530.g();
    }

    @Override // defpackage.ym3
    public final cs3 o0(long j) {
        n(j);
        return this.c.o0(j);
    }

    @Override // defpackage.tsw
    public final long read(fm3 fm3Var, long j) {
        fm3Var.getClass();
        if (j < 0) {
            wg3.l(d6e.i(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.d) {
            k530.f("closed");
            return 0L;
        }
        fm3 fm3Var2 = this.c;
        if (fm3Var2.c == 0) {
            if (j == 0) {
                return 0L;
            }
            if (this.b.read(fm3Var2, 8192L) == -1) {
                return -1L;
            }
        }
        return fm3Var2.read(fm3Var, Math.min(j, fm3Var2.c));
    }

    @Override // defpackage.ym3
    public final byte readByte() {
        n(1L);
        return this.c.readByte();
    }

    @Override // defpackage.ym3
    public final void readFully(byte[] bArr) throws EOFException {
        fm3 fm3Var = this.c;
        bArr.getClass();
        try {
            n(bArr.length);
            fm3Var.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                long j = fm3Var.c;
                if (j <= 0) {
                    throw e;
                }
                int i2 = fm3Var.read(bArr, i, (int) j);
                if (i2 == -1) {
                    throw new AssertionError();
                }
                i += i2;
            }
        }
    }

    @Override // defpackage.ym3
    public final int readInt() {
        n(4L);
        return this.c.readInt();
    }

    @Override // defpackage.ym3
    public final long readLong() {
        n(8L);
        return this.c.readLong();
    }

    @Override // defpackage.ym3
    public final short readShort() {
        n(2L);
        return this.c.readShort();
    }

    @Override // defpackage.ym3
    public final boolean request(long j) {
        fm3 fm3Var;
        if (j < 0) {
            wg3.l(d6e.i(j, "byteCount < 0: "));
            return false;
        }
        if (this.d) {
            k530.f("closed");
            return false;
        }
        do {
            fm3Var = this.c;
            if (fm3Var.c >= j) {
                return true;
            }
        } while (this.b.read(fm3Var, 8192L) != -1);
        return false;
    }

    @Override // defpackage.ym3
    public final void skip(long j) throws EOFException {
        if (this.d) {
            k530.f("closed");
            return;
        }
        while (j > 0) {
            fm3 fm3Var = this.c;
            if (fm3Var.c == 0 && this.b.read(fm3Var, 8192L) == -1) {
                k530.g();
                return;
            } else {
                long jMin = Math.min(j, fm3Var.c);
                fm3Var.skip(jMin);
                j -= jMin;
            }
        }
    }

    @Override // defpackage.ym3
    public final int t0(cbo cboVar) throws EOFException {
        fm3 fm3Var;
        cboVar.getClass();
        if (this.d) {
            k530.f("closed");
            return 0;
        }
        do {
            fm3Var = this.c;
            int iB = b.b(fm3Var, cboVar, true);
            if (iB != -2) {
                if (iB == -1) {
                    break;
                }
                fm3Var.skip(cboVar.c[iB].d());
                return iB;
            }
        } while (this.b.read(fm3Var, 8192L) != -1);
        return -1;
    }

    @Override // defpackage.tsw
    public final evy timeout() {
        return this.b.timeout();
    }

    public final String toString() {
        return "buffer(" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // defpackage.ym3
    public final byte[] v0() {
        tsw tswVar = this.b;
        fm3 fm3Var = this.c;
        fm3Var.f1(tswVar);
        return fm3Var.m(fm3Var.c);
    }

    public final boolean x0() {
        if (this.d) {
            k530.f("closed");
            return false;
        }
        fm3 fm3Var = this.c;
        return fm3Var.x0() && this.b.read(fm3Var, 8192L) == -1;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        fm3 fm3Var = this.c;
        if (fm3Var.c == 0 && this.b.read(fm3Var, 8192L) == -1) {
            return -1;
        }
        return fm3Var.read(byteBuffer);
    }

    @Override // defpackage.ym3
    public final int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        o41.h(bArr.length, 0L, 3145728L);
        fm3 fm3Var = this.c;
        if (fm3Var.c == 0 && this.b.read(fm3Var, 8192L) == -1) {
            return -1;
        }
        return fm3Var.read(bArr, 0, (int) Math.min(3145728L, fm3Var.c));
    }
}
