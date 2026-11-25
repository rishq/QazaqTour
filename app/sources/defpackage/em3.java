package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class em3 implements ssw, zgw {
    public obv b;
    public obv c;
    public long d;

    @Override // defpackage.zgw
    public final void A(ssw sswVar, long j) throws EOFException {
        if (j < 0) {
            wg3.l(d6e.j(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = j;
        while (j2 > 0) {
            long atMostTo = sswVar.readAtMostTo(this, j2);
            if (atMostTo == -1) {
                throw new EOFException(d6e.r(fbu.p(j, "Source exhausted before reading ", " bytes. Only "), " were read.", j - j2));
            }
            j2 -= atMostTo;
        }
    }

    @Override // defpackage.zgw
    public final void A0(byte b) {
        obv obvVarF = f(1);
        byte[] bArr = obvVarF.a;
        int i = obvVarF.c;
        obvVarF.c = i + 1;
        bArr[i] = b;
        this.d++;
    }

    @Override // defpackage.ssw
    public final long K(mzr mzrVar) {
        mzrVar.getClass();
        long j = this.d;
        if (j > 0) {
            mzrVar.write(this, j);
        }
        return j;
    }

    @Override // defpackage.ssw
    public final void O0(mzr mzrVar, long j) {
        mzrVar.getClass();
        if (j < 0) {
            wg3.l(d6e.j(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = this.d;
        if (j2 >= j) {
            mzrVar.write(this, j);
        } else {
            mzrVar.write(this, j2);
            throw new EOFException(d6e.r(fbu.p(j, "Buffer exhausted before writing ", " bytes. Only "), " bytes were written.", this.d));
        }
    }

    @Override // defpackage.zgw
    public final long V(nzr nzrVar) {
        nzrVar.getClass();
        long j = 0;
        while (true) {
            long atMostTo = nzrVar.readAtMostTo(this, 8192L);
            if (atMostTo == -1) {
                return j;
            }
            j += atMostTo;
        }
    }

    public final long a() {
        long j = this.d;
        if (j == 0) {
            return 0L;
        }
        obv obvVar = this.c;
        obvVar.getClass();
        int i = obvVar.c;
        return (i >= 8192 || !obvVar.e) ? j : j - ((long) (i - obvVar.b));
    }

    public final void b() {
        obv obvVar = this.b;
        obvVar.getClass();
        obv obvVar2 = obvVar.f;
        this.b = obvVar2;
        if (obvVar2 == null) {
            this.c = null;
        } else {
            obvVar2.g = null;
        }
        obvVar.f = null;
        wcv.a(obvVar);
    }

    public final /* synthetic */ void c() {
        obv obvVar = this.c;
        obvVar.getClass();
        obv obvVar2 = obvVar.g;
        this.c = obvVar2;
        if (obvVar2 == null) {
            this.b = null;
        } else {
            obvVar2.f = null;
        }
        obvVar.g = null;
        wcv.a(obvVar);
    }

    public final void e(long j) throws EOFException {
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.d + ", required: " + j + CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public final /* synthetic */ obv f(int i) {
        if (i < 1 || i > 8192) {
            wg3.l(d6e.h(i, "unexpected capacity (", "), should be in range [1, 8192]"));
            return null;
        }
        obv obvVar = this.c;
        if (obvVar == null) {
            obv obvVarB = wcv.b();
            this.b = obvVarB;
            this.c = obvVarB;
            return obvVarB;
        }
        if (obvVar.c + i <= 8192 && obvVar.e) {
            return obvVar;
        }
        obv obvVarB2 = wcv.b();
        obvVar.e(obvVarB2);
        this.c = obvVarB2;
        return obvVarB2;
    }

    @Override // defpackage.ssw
    public final void n(long j) throws EOFException {
        if (j < 0) {
            wg3.l(d6e.i(j, "byteCount: "));
            return;
        }
        if (this.d >= j) {
            return;
        }
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.d + ", required: " + j + CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    @Override // defpackage.ssw
    public final c2s peek() {
        return new c2s(new jup(this));
    }

    @Override // defpackage.nzr
    public final long readAtMostTo(em3 em3Var, long j) {
        em3Var.getClass();
        if (j < 0) {
            wg3.l(d6e.j(j, "byteCount (", ") < 0"));
            return 0L;
        }
        long j2 = this.d;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        em3Var.write(this, j);
        return j;
    }

    @Override // defpackage.ssw
    public final byte readByte() throws EOFException {
        obv obvVar = this.b;
        if (obvVar == null) {
            e(1L);
            throw null;
        }
        int iB = obvVar.b();
        if (iB == 0) {
            b();
            return readByte();
        }
        byte[] bArr = obvVar.a;
        int i = obvVar.b;
        obvVar.b = i + 1;
        byte b = bArr[i];
        this.d--;
        if (iB == 1) {
            b();
        }
        return b;
    }

    @Override // defpackage.ssw
    public final int readInt() throws EOFException {
        obv obvVar = this.b;
        if (obvVar == null) {
            e(4L);
            throw null;
        }
        int iB = obvVar.b();
        if (iB < 4) {
            n(4L);
            if (iB == 0) {
                b();
                return readInt();
            }
            return (readShort() & 65535) | (readShort() << 16);
        }
        byte[] bArr = obvVar.a;
        int i = obvVar.b;
        int i2 = (bArr[i + 3] & 255) | ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        obvVar.b = i + 4;
        this.d -= 4;
        if (iB == 4) {
            b();
        }
        return i2;
    }

    @Override // defpackage.ssw
    public final long readLong() throws EOFException {
        obv obvVar = this.b;
        if (obvVar == null) {
            e(8L);
            throw null;
        }
        int iB = obvVar.b();
        if (iB < 8) {
            n(8L);
            if (iB != 0) {
                return (((long) readInt()) << 32) | (((long) readInt()) & 4294967295L);
            }
            b();
            return readLong();
        }
        byte[] bArr = obvVar.a;
        int i = obvVar.b;
        long j = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8) | (((long) bArr[i + 7]) & 255);
        obvVar.b = i + 8;
        this.d -= 8;
        if (iB == 8) {
            b();
        }
        return j;
    }

    @Override // defpackage.ssw
    public final short readShort() throws EOFException {
        obv obvVar = this.b;
        if (obvVar == null) {
            e(2L);
            throw null;
        }
        int iB = obvVar.b();
        if (iB < 2) {
            n(2L);
            if (iB == 0) {
                b();
                return readShort();
            }
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = obvVar.a;
        int i = obvVar.b;
        short s = (short) ((bArr[i + 1] & 255) | ((bArr[i] & 255) << 8));
        obvVar.b = i + 2;
        this.d -= 2;
        if (iB == 2) {
            b();
        }
        return s;
    }

    @Override // defpackage.ssw
    public final boolean request(long j) {
        if (j >= 0) {
            return this.d >= j;
        }
        wg3.l(d6e.j(j, "byteCount: ", " < 0"));
        return false;
    }

    @Override // defpackage.zgw
    public final void s0(short s) {
        obv obvVarF = f(2);
        byte[] bArr = obvVarF.a;
        int i = obvVarF.c;
        bArr[i] = (byte) ((s >>> 8) & 255);
        bArr[i + 1] = (byte) (s & Http2CodecUtil.MAX_UNSIGNED_BYTE);
        obvVarF.c = i + 2;
        this.d += 2;
    }

    public final void skip(long j) {
        if (j < 0) {
            wg3.l(d6e.j(j, "byteCount (", ") < 0"));
            return;
        }
        long j2 = j;
        while (j2 > 0) {
            obv obvVar = this.b;
            if (obvVar == null) {
                throw new EOFException(d6e.j(j, "Buffer exhausted before skipping ", " bytes."));
            }
            int iMin = (int) Math.min(j2, obvVar.c - obvVar.b);
            long j3 = iMin;
            this.d -= j3;
            j2 -= j3;
            int i = obvVar.b + iMin;
            obvVar.b = i;
            if (i == obvVar.c) {
                b();
            }
        }
    }

    public final String toString() {
        long j = this.d;
        if (j == 0) {
            return "Buffer(size=0)";
        }
        int iMin = (int) Math.min(64L, j);
        StringBuilder sb = new StringBuilder((iMin * 2) + (this.d > 64 ? 1 : 0));
        int i = 0;
        for (obv obvVar = this.b; obvVar != null; obvVar = obvVar.f) {
            int i2 = 0;
            while (i < iMin && i2 < obvVar.b()) {
                int i3 = i2 + 1;
                byte bC = obvVar.c(i2);
                i++;
                char[] cArr = eg4.p;
                sb.append(cArr[(bC >> 4) & 15]);
                sb.append(cArr[bC & 15]);
                i2 = i3;
            }
        }
        if (this.d > 64) {
            sb.append((char) 8230);
        }
        return "Buffer(size=" + this.d + " hex=" + ((Object) sb) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // defpackage.mzr
    public final void write(em3 em3Var, long j) {
        obv obvVarB;
        em3Var.getClass();
        if (em3Var == this) {
            k530.l("source == this");
            return;
        }
        eg4.B(em3Var.d, 0L, j);
        while (j > 0) {
            obv obvVar = em3Var.b;
            obvVar.getClass();
            int i = 0;
            if (j < obvVar.b()) {
                obv obvVar2 = this.c;
                if (obvVar2 != null && obvVar2.e) {
                    long j2 = ((long) obvVar2.c) + j;
                    fls flsVar = obvVar2.d;
                    if (j2 - ((long) ((flsVar == null || flsVar.a <= 0) ? obvVar2.b : 0)) <= 8192) {
                        obv obvVar3 = em3Var.b;
                        obvVar3.getClass();
                        obvVar3.g(obvVar2, (int) j);
                        em3Var.d -= j;
                        this.d += j;
                        return;
                    }
                }
                obv obvVar4 = em3Var.b;
                obvVar4.getClass();
                int i2 = (int) j;
                if (i2 <= 0 || i2 > obvVar4.c - obvVar4.b) {
                    k530.l("byteCount out of range");
                    return;
                }
                if (i2 >= 1024) {
                    obvVarB = obvVar4.f();
                } else {
                    obvVarB = wcv.b();
                    byte[] bArr = obvVar4.a;
                    byte[] bArr2 = obvVarB.a;
                    int i3 = obvVar4.b;
                    t52.e(bArr, 0, i3, i3 + i2, bArr2);
                }
                obvVarB.c = obvVarB.b + i2;
                obvVar4.b += i2;
                obv obvVar5 = obvVar4.g;
                if (obvVar5 != null) {
                    obvVar5.e(obvVarB);
                } else {
                    obvVarB.f = obvVar4;
                    obvVar4.g = obvVarB;
                }
                em3Var.b = obvVarB;
            }
            obv obvVar6 = em3Var.b;
            obvVar6.getClass();
            long jB = obvVar6.b();
            obv obvVarD = obvVar6.d();
            em3Var.b = obvVarD;
            if (obvVarD == null) {
                em3Var.c = null;
            }
            if (this.b == null) {
                this.b = obvVar6;
                this.c = obvVar6;
            } else {
                obv obvVar7 = this.c;
                obvVar7.getClass();
                obvVar7.e(obvVar6);
                obv obvVar8 = obvVar6.g;
                if (obvVar8 == null) {
                    k530.f("cannot compact");
                    return;
                }
                if (obvVar8.e) {
                    int i4 = obvVar6.c - obvVar6.b;
                    int i5 = 8192 - obvVar8.c;
                    obvVar8.getClass();
                    fls flsVar2 = obvVar8.d;
                    if (flsVar2 == null || flsVar2.a <= 0) {
                        obv obvVar9 = obvVar6.g;
                        obvVar9.getClass();
                        i = obvVar9.b;
                    }
                    if (i4 <= i5 + i) {
                        obv obvVar10 = obvVar6.g;
                        obvVar10.getClass();
                        obvVar6.g(obvVar10, i4);
                        if (obvVar6.d() != null) {
                            k530.f("Check failed.");
                            return;
                        } else {
                            wcv.a(obvVar6);
                            obvVar6 = obvVar10;
                        }
                    }
                }
                this.c = obvVar6;
                if (obvVar6.g == null) {
                    this.b = obvVar6;
                }
            }
            em3Var.d -= jB;
            this.d += jB;
            j -= jB;
        }
    }

    @Override // defpackage.zgw
    public final void writeInt(int i) {
        obv obvVarF = f(4);
        byte[] bArr = obvVarF.a;
        int i2 = obvVarF.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        obvVarF.c = i2 + 4;
        this.d += 4;
    }

    @Override // defpackage.zgw
    public final void writeLong(long j) {
        obv obvVarF = f(8);
        byte[] bArr = obvVarF.a;
        int i = obvVarF.c;
        bArr[i] = (byte) ((j >>> 56) & 255);
        bArr[i + 1] = (byte) ((j >>> 48) & 255);
        bArr[i + 2] = (byte) ((j >>> 40) & 255);
        bArr[i + 3] = (byte) ((j >>> 32) & 255);
        bArr[i + 4] = (byte) ((j >>> 24) & 255);
        bArr[i + 5] = (byte) ((j >>> 16) & 255);
        bArr[i + 6] = (byte) ((j >>> 8) & 255);
        bArr[i + 7] = (byte) (j & 255);
        obvVarF.c = i + 8;
        this.d += 8;
    }

    @Override // defpackage.ssw
    public final boolean x0() {
        return this.d == 0;
    }

    @Override // defpackage.ssw
    public final int z0(byte[] bArr, int i, int i2) {
        bArr.getClass();
        eg4.A(bArr.length, i, i2);
        obv obvVar = this.b;
        if (obvVar == null) {
            return -1;
        }
        int iMin = Math.min(i2 - i, obvVar.b());
        int i3 = (i + iMin) - i;
        byte[] bArr2 = obvVar.a;
        int i4 = obvVar.b;
        t52.e(bArr2, i, i4, i4 + i3, bArr);
        obvVar.b += i3;
        this.d -= (long) iMin;
        if (waj.U(obvVar)) {
            b();
        }
        return iMin;
    }

    @Override // defpackage.zgw
    public final void U() {
    }

    @Override // java.lang.AutoCloseable, defpackage.mzr
    public final void close() {
    }

    @Override // defpackage.mzr, java.io.Flushable
    public final void flush() {
    }

    @Override // defpackage.ssw
    public final em3 getBuffer() {
        return this;
    }

    @Override // defpackage.zgw
    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        eg4.A(bArr.length, i, i2);
        int i3 = i;
        while (i3 < i2) {
            obv obvVarF = f(1);
            int iMin = Math.min(i2 - i3, obvVarF.a()) + i3;
            t52.e(bArr, obvVarF.c, i3, iMin, obvVarF.a);
            obvVarF.c = (iMin - i3) + obvVarF.c;
            i3 = iMin;
        }
        this.d += (long) (i2 - i);
    }
}
