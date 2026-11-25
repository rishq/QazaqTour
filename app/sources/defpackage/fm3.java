package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fm3 implements ym3, xm3, Cloneable, ByteChannel {
    public pbv b;
    public long c;

    public final cs3 B(int i) {
        if (i == 0) {
            return cs3.e;
        }
        o41.h(this.c, 0L, i);
        pbv pbvVar = this.b;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            pbvVar.getClass();
            int i5 = pbvVar.c;
            int i6 = pbvVar.b;
            if (i5 == i6) {
                k530.h("s.limit == s.pos");
                return null;
            }
            i3 += i5 - i6;
            i4++;
            pbvVar = pbvVar.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        pbv pbvVar2 = this.b;
        int i7 = 0;
        while (i2 < i) {
            pbvVar2.getClass();
            bArr[i7] = pbvVar2.a;
            i2 += pbvVar2.c - pbvVar2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = pbvVar2.b;
            pbvVar2.d = true;
            i7++;
            pbvVar2 = pbvVar2.f;
        }
        return new kdv(bArr, iArr);
    }

    @Override // defpackage.ym3
    public final long C(cs3 cs3Var) {
        cs3Var.getClass();
        return h(0L, cs3Var);
    }

    @Override // defpackage.ym3
    public final void D(fm3 fm3Var, long j) throws EOFException {
        long j2 = this.c;
        if (j2 >= j) {
            fm3Var.S(this, j);
        } else {
            fm3Var.S(this, j2);
            k530.g();
        }
    }

    @Override // defpackage.ym3
    public final long D0(xm3 xm3Var) {
        long j = this.c;
        if (j > 0) {
            xm3Var.S(this, j);
        }
        return j;
    }

    public final pbv E(int i) {
        if (i < 1 || i > 8192) {
            k530.l("unexpected capacity");
            return null;
        }
        pbv pbvVar = this.b;
        if (pbvVar == null) {
            pbv pbvVarB = vcv.b();
            this.b = pbvVarB;
            pbvVarB.g = pbvVarB;
            pbvVarB.f = pbvVarB;
            return pbvVarB;
        }
        pbv pbvVar2 = pbvVar.g;
        pbvVar2.getClass();
        if (pbvVar2.c + i <= 8192 && pbvVar2.e) {
            return pbvVar2;
        }
        pbv pbvVarB2 = vcv.b();
        pbvVar2.b(pbvVarB2);
        return pbvVarB2;
    }

    @Override // defpackage.xm3
    public final /* bridge */ /* synthetic */ xm3 F(cs3 cs3Var) {
        G(cs3Var);
        return this;
    }

    public final void G(cs3 cs3Var) {
        cs3Var.getClass();
        cs3Var.s(this, cs3Var.d());
    }

    public final void H(int i) {
        pbv pbvVarE = E(1);
        byte[] bArr = pbvVarE.a;
        int i2 = pbvVarE.c;
        pbvVarE.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.c++;
    }

    @Override // defpackage.ym3
    public final String J(long j) throws EOFException {
        if (j < 0) {
            wg3.l(d6e.i(j, "limit < 0: "));
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jG = g((byte) 10, 0L, j2);
        if (jG != -1) {
            return b.a(this, jG);
        }
        if (j2 < this.c && f(j2 - 1) == 13 && f(j2) == 10) {
            return b.a(this, j2);
        }
        fm3 fm3Var = new fm3();
        e(fm3Var, 0L, Math.min(32L, this.c));
        throw new EOFException("\\n not found: limit=" + Math.min(this.c, j) + " content=" + fm3Var.o0(fm3Var.c).e() + (char) 8230);
    }

    @Override // defpackage.xm3
    public final /* bridge */ /* synthetic */ xm3 L(String str) {
        Y(str);
        return this;
    }

    @Override // defpackage.ym3
    public final String N0(Charset charset) {
        charset.getClass();
        return r(this.c, charset);
    }

    public final void P(long j) {
        boolean z;
        if (j == 0) {
            H(48);
            return;
        }
        if (j < 0) {
            j = -j;
            if (j < 0) {
                Y("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        byte[] bArr = b.a;
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j)) * 10) >>> 5;
        int i = iNumberOfLeadingZeros + (j > b.b[iNumberOfLeadingZeros] ? 1 : 0);
        if (z) {
            i++;
        }
        pbv pbvVarE = E(i);
        byte[] bArr2 = pbvVarE.a;
        int i2 = pbvVarE.c + i;
        while (j != 0) {
            i2--;
            bArr2[i2] = b.a[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr2[i2 - 1] = 45;
        }
        pbvVarE.c += i;
        this.c += (long) i;
    }

    @Override // defpackage.xm3
    public final /* bridge */ /* synthetic */ xm3 P0(long j) {
        Q(j);
        return this;
    }

    public final void Q(long j) {
        if (j == 0) {
            H(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        pbv pbvVarE = E(i);
        byte[] bArr = pbvVarE.a;
        int i2 = pbvVarE.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = b.a[(int) (15 & j)];
            j >>>= 4;
        }
        pbvVarE.c += i;
        this.c += (long) i;
    }

    public final void R(int i) {
        pbv pbvVarE = E(2);
        byte[] bArr = pbvVarE.a;
        int i2 = pbvVarE.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        pbvVarE.c = i2 + 2;
        this.c += 2;
    }

    @Override // defpackage.ym3
    public final cs3 R0() {
        return o0(this.c);
    }

    @Override // defpackage.ygw
    public final void S(fm3 fm3Var, long j) {
        pbv pbvVarB;
        fm3Var.getClass();
        if (fm3Var == this) {
            k530.l("source == this");
            return;
        }
        o41.h(fm3Var.c, 0L, j);
        while (j > 0) {
            pbv pbvVar = fm3Var.b;
            pbvVar.getClass();
            int i = pbvVar.c;
            pbv pbvVar2 = fm3Var.b;
            pbvVar2.getClass();
            long j2 = i - pbvVar2.b;
            int i2 = 0;
            if (j < j2) {
                pbv pbvVar3 = this.b;
                pbv pbvVar4 = pbvVar3 != null ? pbvVar3.g : null;
                if (pbvVar4 != null && pbvVar4.e) {
                    if ((((long) pbvVar4.c) + j) - ((long) (pbvVar4.d ? 0 : pbvVar4.b)) <= 8192) {
                        pbv pbvVar5 = fm3Var.b;
                        pbvVar5.getClass();
                        pbvVar5.d(pbvVar4, (int) j);
                        fm3Var.c -= j;
                        this.c += j;
                        return;
                    }
                }
                pbv pbvVar6 = fm3Var.b;
                pbvVar6.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > pbvVar6.c - pbvVar6.b) {
                    k530.l("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    pbvVarB = pbvVar6.c();
                } else {
                    pbvVarB = vcv.b();
                    byte[] bArr = pbvVar6.a;
                    byte[] bArr2 = pbvVarB.a;
                    int i4 = pbvVar6.b;
                    t52.e(bArr, 0, i4, i4 + i3, bArr2);
                }
                pbvVarB.c = pbvVarB.b + i3;
                pbvVar6.b += i3;
                pbv pbvVar7 = pbvVar6.g;
                pbvVar7.getClass();
                pbvVar7.b(pbvVarB);
                fm3Var.b = pbvVarB;
            }
            pbv pbvVar8 = fm3Var.b;
            pbvVar8.getClass();
            long j3 = pbvVar8.c - pbvVar8.b;
            fm3Var.b = pbvVar8.a();
            pbv pbvVar9 = this.b;
            if (pbvVar9 == null) {
                this.b = pbvVar8;
                pbvVar8.g = pbvVar8;
                pbvVar8.f = pbvVar8;
            } else {
                pbv pbvVar10 = pbvVar9.g;
                pbvVar10.getClass();
                pbvVar10.b(pbvVar8);
                pbv pbvVar11 = pbvVar8.g;
                if (pbvVar11 == pbvVar8) {
                    k530.f("cannot compact");
                    return;
                }
                pbvVar11.getClass();
                if (pbvVar11.e) {
                    int i5 = pbvVar8.c - pbvVar8.b;
                    pbv pbvVar12 = pbvVar8.g;
                    pbvVar12.getClass();
                    int i6 = 8192 - pbvVar12.c;
                    pbv pbvVar13 = pbvVar8.g;
                    pbvVar13.getClass();
                    if (!pbvVar13.d) {
                        pbv pbvVar14 = pbvVar8.g;
                        pbvVar14.getClass();
                        i2 = pbvVar14.b;
                    }
                    if (i5 <= i6 + i2) {
                        pbv pbvVar15 = pbvVar8.g;
                        pbvVar15.getClass();
                        pbvVar8.d(pbvVar15, i5);
                        pbvVar8.a();
                        vcv.a(pbvVar8);
                    }
                }
            }
            fm3Var.c -= j3;
            this.c += j3;
            j -= j3;
        }
    }

    public final void T(String str, int i, int i2, Charset charset) {
        str.getClass();
        charset.getClass();
        if (i < 0) {
            wg3.l(fbu.f(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            wg3.l(d6e.l("endIndex < beginIndex: ", i2, i, " < "));
            return;
        }
        if (i2 > str.length()) {
            wg3.j(str.length(), fbu.o(i2, "endIndex > string.length: ", " > "));
        } else {
            if (charset.equals(Charsets.UTF_8)) {
                X(i, i2, str);
                return;
            }
            byte[] bytes = str.substring(i, i2).getBytes(charset);
            bytes.getClass();
            m417write(bytes, 0, bytes.length);
        }
    }

    @Override // defpackage.ym3
    public final String W() {
        return J(Long.MAX_VALUE);
    }

    public final void X(int i, int i2, String str) {
        char cCharAt;
        str.getClass();
        if (i < 0) {
            wg3.l(fbu.f(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            wg3.l(d6e.l("endIndex < beginIndex: ", i2, i, " < "));
            return;
        }
        if (i2 > str.length()) {
            wg3.j(str.length(), fbu.o(i2, "endIndex > string.length: ", " > "));
            return;
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                pbv pbvVarE = E(1);
                byte[] bArr = pbvVarE.a;
                int i3 = pbvVarE.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = pbvVarE.c;
                int i6 = (i3 + i) - i5;
                pbvVarE.c = i5 + i6;
                this.c += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    pbv pbvVarE2 = E(2);
                    byte[] bArr2 = pbvVarE2.a;
                    int i7 = pbvVarE2.c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    pbvVarE2.c = i7 + 2;
                    this.c += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    pbv pbvVarE3 = E(3);
                    byte[] bArr3 = pbvVarE3.a;
                    int i8 = pbvVarE3.c;
                    bArr3[i8] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    pbvVarE3.c = i8 + 3;
                    this.c += 3;
                } else {
                    int i9 = i + 1;
                    char cCharAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        H(63);
                        i = i9;
                    } else {
                        int i10 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        pbv pbvVarE4 = E(4);
                        byte[] bArr4 = pbvVarE4.a;
                        int i11 = pbvVarE4.c;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        pbvVarE4.c = i11 + 4;
                        this.c += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    public final void Y(String str) {
        str.getClass();
        X(0, str.length(), str);
    }

    public final void Z(int i) {
        if (i < 128) {
            H(i);
            return;
        }
        if (i < 2048) {
            pbv pbvVarE = E(2);
            byte[] bArr = pbvVarE.a;
            int i2 = pbvVarE.c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            pbvVarE.c = i2 + 2;
            this.c += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            H(63);
            return;
        }
        if (i < 65536) {
            pbv pbvVarE2 = E(3);
            byte[] bArr2 = pbvVarE2.a;
            int i3 = pbvVarE2.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            pbvVarE2.c = i3 + 3;
            this.c += 3;
            return;
        }
        if (i > 1114111) {
            k530.l("Unexpected code point: 0x".concat(o41.f0(i)));
            return;
        }
        pbv pbvVarE3 = E(4);
        byte[] bArr3 = pbvVarE3.a;
        int i4 = pbvVarE3.c;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 3] = (byte) ((i & 63) | 128);
        pbvVarE3.c = i4 + 4;
        this.c += 4;
    }

    public final void a() throws EOFException {
        skip(this.c);
    }

    public final long b() {
        long j = this.c;
        if (j == 0) {
            return 0L;
        }
        pbv pbvVar = this.b;
        pbvVar.getClass();
        pbv pbvVar2 = pbvVar.g;
        pbvVar2.getClass();
        int i = pbvVar2.c;
        return (i >= 8192 || !pbvVar2.e) ? j : j - ((long) (i - pbvVar2.b));
    }

    public final fm3 c() {
        fm3 fm3Var = new fm3();
        if (this.c == 0) {
            return fm3Var;
        }
        pbv pbvVar = this.b;
        pbvVar.getClass();
        pbv pbvVarC = pbvVar.c();
        fm3Var.b = pbvVarC;
        pbvVarC.g = pbvVarC;
        pbvVarC.f = pbvVarC;
        for (pbv pbvVar2 = pbvVar.f; pbvVar2 != pbvVar; pbvVar2 = pbvVar2.f) {
            pbv pbvVar3 = pbvVarC.g;
            pbvVar3.getClass();
            pbvVar2.getClass();
            pbvVar3.b(pbvVar2.c());
        }
        fm3Var.c = this.c;
        return fm3Var;
    }

    public final Object clone() {
        return c();
    }

    public final void e(fm3 fm3Var, long j, long j2) {
        fm3Var.getClass();
        long j3 = j;
        o41.h(this.c, j3, j2);
        if (j2 == 0) {
            return;
        }
        fm3Var.c += j2;
        pbv pbvVar = this.b;
        while (true) {
            pbvVar.getClass();
            long j4 = pbvVar.c - pbvVar.b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            pbvVar = pbvVar.f;
        }
        long j5 = j2;
        while (j5 > 0) {
            pbvVar.getClass();
            pbv pbvVarC = pbvVar.c();
            int i = pbvVarC.b + ((int) j3);
            pbvVarC.b = i;
            pbvVarC.c = Math.min(i + ((int) j5), pbvVarC.c);
            pbv pbvVar2 = fm3Var.b;
            if (pbvVar2 == null) {
                pbvVarC.g = pbvVarC;
                pbvVarC.f = pbvVarC;
                fm3Var.b = pbvVarC;
            } else {
                pbv pbvVar3 = pbvVar2.g;
                pbvVar3.getClass();
                pbvVar3.b(pbvVarC);
            }
            j5 -= (long) (pbvVarC.c - pbvVarC.b);
            pbvVar = pbvVar.f;
            j3 = 0;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fm3)) {
            return false;
        }
        long j = this.c;
        fm3 fm3Var = (fm3) obj;
        if (j != fm3Var.c) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        pbv pbvVar = this.b;
        pbvVar.getClass();
        pbv pbvVar2 = fm3Var.b;
        pbvVar2.getClass();
        int i = pbvVar.b;
        int i2 = pbvVar2.b;
        long j2 = 0;
        while (j2 < this.c) {
            long jMin = Math.min(pbvVar.c - i, pbvVar2.c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (pbvVar.a[i] != pbvVar2.a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == pbvVar.c) {
                pbvVar = pbvVar.f;
                pbvVar.getClass();
                i = pbvVar.b;
            }
            if (i2 == pbvVar2.c) {
                pbvVar2 = pbvVar2.f;
                pbvVar2.getClass();
                i2 = pbvVar2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    public final byte f(long j) {
        o41.h(this.c, j, 1L);
        pbv pbvVar = this.b;
        pbvVar.getClass();
        long j2 = this.c;
        if (j2 - j < j) {
            while (j2 > j) {
                pbvVar = pbvVar.g;
                pbvVar.getClass();
                j2 -= (long) (pbvVar.c - pbvVar.b);
            }
            return pbvVar.a[(int) ((((long) pbvVar.b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = pbvVar.c;
            int i2 = pbvVar.b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return pbvVar.a[(int) ((((long) i2) + j) - j3)];
            }
            pbvVar = pbvVar.f;
            pbvVar.getClass();
            j3 = j4;
        }
    }

    @Override // defpackage.xm3
    public final long f1(tsw tswVar) {
        tswVar.getClass();
        long j = 0;
        while (true) {
            long j2 = tswVar.read(this, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
        }
    }

    public final long g(byte b, long j, long j2) {
        pbv pbvVar;
        long j3 = 0;
        if (0 > j || j > j2) {
            StringBuilder sb = new StringBuilder("size=");
            sb.append(this.c);
            u.B(j, " fromIndex=", " toIndex=", sb);
            sb.append(j2);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j4 = this.c;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (pbvVar = this.b) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                pbvVar = pbvVar.g;
                pbvVar.getClass();
                j4 -= (long) (pbvVar.c - pbvVar.b);
            }
            while (j4 < j2) {
                byte[] bArr = pbvVar.a;
                int iMin = (int) Math.min(pbvVar.c, (((long) pbvVar.b) + j2) - j4);
                for (int i = (int) ((((long) pbvVar.b) + j) - j4); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return ((long) (i - pbvVar.b)) + j4;
                    }
                }
                j4 += (long) (pbvVar.c - pbvVar.b);
                pbvVar = pbvVar.f;
                pbvVar.getClass();
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (pbvVar.c - pbvVar.b)) + j3;
            if (j5 > j) {
                break;
            }
            pbvVar = pbvVar.f;
            pbvVar.getClass();
            j3 = j5;
        }
        while (j3 < j2) {
            byte[] bArr2 = pbvVar.a;
            int iMin2 = (int) Math.min(pbvVar.c, (((long) pbvVar.b) + j2) - j3);
            for (int i2 = (int) ((((long) pbvVar.b) + j) - j3); i2 < iMin2; i2++) {
                if (bArr2[i2] == b) {
                    return ((long) (i2 - pbvVar.b)) + j3;
                }
            }
            j3 += (long) (pbvVar.c - pbvVar.b);
            pbvVar = pbvVar.f;
            pbvVar.getClass();
            j = j3;
        }
        return -1L;
    }

    public final long h(long j, cs3 cs3Var) {
        cs3Var.getClass();
        long j2 = 0;
        if (j < 0) {
            wg3.l(d6e.i(j, "fromIndex < 0: "));
            return 0L;
        }
        pbv pbvVar = this.b;
        if (pbvVar == null) {
            return -1L;
        }
        long j3 = this.c;
        if (j3 - j < j) {
            while (j3 > j) {
                pbvVar = pbvVar.g;
                pbvVar.getClass();
                j3 -= (long) (pbvVar.c - pbvVar.b);
            }
            if (cs3Var.d() == 2) {
                byte bI = cs3Var.i(0);
                byte bI2 = cs3Var.i(1);
                while (j3 < this.c) {
                    byte[] bArr = pbvVar.a;
                    int i = pbvVar.c;
                    for (int i2 = (int) ((((long) pbvVar.b) + j) - j3); i2 < i; i2++) {
                        byte b = bArr[i2];
                        if (b == bI || b == bI2) {
                            return ((long) (i2 - pbvVar.b)) + j3;
                        }
                    }
                    j3 += (long) (pbvVar.c - pbvVar.b);
                    pbvVar = pbvVar.f;
                    pbvVar.getClass();
                    j = j3;
                }
            } else {
                byte[] bArrH = cs3Var.h();
                while (j3 < this.c) {
                    byte[] bArr2 = pbvVar.a;
                    int i3 = pbvVar.c;
                    for (int i4 = (int) ((((long) pbvVar.b) + j) - j3); i4 < i3; i4++) {
                        byte b2 = bArr2[i4];
                        for (byte b3 : bArrH) {
                            if (b2 == b3) {
                                return ((long) (i4 - pbvVar.b)) + j3;
                            }
                        }
                    }
                    j3 += (long) (pbvVar.c - pbvVar.b);
                    pbvVar = pbvVar.f;
                    pbvVar.getClass();
                    j = j3;
                }
            }
            return -1L;
        }
        while (true) {
            long j4 = ((long) (pbvVar.c - pbvVar.b)) + j2;
            if (j4 > j) {
                break;
            }
            pbvVar = pbvVar.f;
            pbvVar.getClass();
            j2 = j4;
        }
        if (cs3Var.d() == 2) {
            byte bI3 = cs3Var.i(0);
            byte bI4 = cs3Var.i(1);
            while (j2 < this.c) {
                byte[] bArr3 = pbvVar.a;
                int i5 = pbvVar.c;
                for (int i6 = (int) ((((long) pbvVar.b) + j) - j2); i6 < i5; i6++) {
                    byte b4 = bArr3[i6];
                    if (b4 == bI3 || b4 == bI4) {
                        return ((long) (i6 - pbvVar.b)) + j2;
                    }
                }
                j2 += (long) (pbvVar.c - pbvVar.b);
                pbvVar = pbvVar.f;
                pbvVar.getClass();
                j = j2;
            }
        } else {
            byte[] bArrH2 = cs3Var.h();
            while (j2 < this.c) {
                byte[] bArr4 = pbvVar.a;
                int i7 = pbvVar.c;
                for (int i8 = (int) ((((long) pbvVar.b) + j) - j2); i8 < i7; i8++) {
                    byte b5 = bArr4[i8];
                    for (byte b6 : bArrH2) {
                        if (b5 == b6) {
                            return ((long) (i8 - pbvVar.b)) + j2;
                        }
                    }
                }
                j2 += (long) (pbvVar.c - pbvVar.b);
                pbvVar = pbvVar.f;
                pbvVar.getClass();
                j = j2;
            }
        }
        return -1L;
    }

    @Override // defpackage.xm3
    public final /* bridge */ /* synthetic */ xm3 h0(long j) {
        P(j);
        return this;
    }

    @Override // defpackage.ym3
    public final long h1() throws EOFException {
        int i;
        if (this.c == 0) {
            k530.g();
            return 0L;
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            pbv pbvVar = this.b;
            pbvVar.getClass();
            byte[] bArr = pbvVar.a;
            int i3 = pbvVar.b;
            int i4 = pbvVar.c;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        if (i2 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(o41.e0(b)));
                        }
                        z = true;
                        break;
                    }
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    fm3 fm3Var = new fm3();
                    fm3Var.Q(j);
                    fm3Var.H(b);
                    throw new NumberFormatException("Number too large: ".concat(fm3Var.w()));
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.b = pbvVar.a();
                vcv.a(pbvVar);
            } else {
                pbvVar.b = i3;
            }
            if (z) {
                break;
            }
        } while (this.b != null);
        this.c -= (long) i2;
        return j;
    }

    public final int hashCode() {
        pbv pbvVar = this.b;
        if (pbvVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = pbvVar.c;
            for (int i3 = pbvVar.b; i3 < i2; i3++) {
                i = (i * 31) + pbvVar.a[i3];
            }
            pbvVar = pbvVar.f;
            pbvVar.getClass();
        } while (pbvVar != this.b);
        return i;
    }

    public final boolean i(long j, cs3 cs3Var) {
        cs3Var.getClass();
        int iD = cs3Var.d();
        if (j >= 0 && iD >= 0 && this.c - j >= iD && cs3Var.d() >= iD) {
            for (int i = 0; i < iD; i++) {
                if (f(((long) i) + j) == cs3Var.i(i)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final bm3 j(bm3 bm3Var) {
        bm3Var.getClass();
        byte[] bArr = b.a;
        bm3Var.getClass();
        if (bm3Var == o41.a) {
            bm3Var = new bm3();
        }
        if (bm3Var.b != null) {
            k530.f("already attached to a buffer");
            return null;
        }
        bm3Var.b = this;
        bm3Var.c = true;
        return bm3Var;
    }

    @Override // defpackage.ym3
    public final InputStream j1() {
        return new cm3(this, (byte) 0);
    }

    public final byte[] m(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            wg3.l(d6e.i(j, "byteCount: "));
            return null;
        }
        if (this.c < j) {
            k530.g();
            return null;
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    @Override // defpackage.ym3
    public final void n(long j) throws EOFException {
        if (this.c >= j) {
            return;
        }
        k530.g();
    }

    public final long o() throws EOFException {
        long j;
        byte b;
        long j2 = 0;
        if (this.c == 0) {
            k530.g();
            return 0L;
        }
        int i = 0;
        boolean z = false;
        long j3 = 0;
        long j4 = -7;
        boolean z2 = false;
        loop0: while (true) {
            pbv pbvVar = this.b;
            pbvVar.getClass();
            byte[] bArr = pbvVar.a;
            int i2 = pbvVar.b;
            int i3 = pbvVar.c;
            while (true) {
                if (i2 >= i3) {
                    j = j2;
                    break;
                }
                b = bArr[i2];
                if (b >= 48 && b <= 57) {
                    int i4 = 48 - b;
                    if (j3 < -922337203685477580L) {
                        break loop0;
                    }
                    j = j2;
                    if (j3 == -922337203685477580L && i4 < j4) {
                        break loop0;
                    }
                    j3 = (j3 * 10) + ((long) i4);
                } else {
                    j = j2;
                    if (b != 45 || i != 0) {
                        z2 = true;
                        break;
                    }
                    j4--;
                    z = true;
                }
                i2++;
                i++;
                j2 = j;
            }
            if (i2 == i3) {
                this.b = pbvVar.a();
                vcv.a(pbvVar);
            } else {
                pbvVar.b = i2;
            }
            if (z2 || this.b == null) {
                long j5 = this.c - ((long) i);
                this.c = j5;
                if (i >= (z ? 2 : 1)) {
                    return z ? j3 : -j3;
                }
                if (j5 != j) {
                    StringBuilder sbV = d6e.v(z ? "Expected a digit" : "Expected a digit or '-'", " but was 0x");
                    sbV.append(o41.e0(f(j)));
                    throw new NumberFormatException(sbV.toString());
                }
                long j6 = j;
                k530.g();
                return j6;
            }
            j2 = j;
        }
        fm3 fm3Var = new fm3();
        fm3Var.P(j3);
        fm3Var.H(b);
        if (!z) {
            fm3Var.readByte();
        }
        throw new NumberFormatException("Number too large: ".concat(fm3Var.w()));
    }

    @Override // defpackage.ym3
    public final cs3 o0(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            wg3.l(d6e.i(j, "byteCount: "));
            return null;
        }
        if (this.c < j) {
            k530.g();
            return null;
        }
        if (j < 4096) {
            return new cs3(m(j));
        }
        cs3 cs3VarB = B((int) j);
        skip(j);
        return cs3VarB;
    }

    @Override // defpackage.xm3
    public final OutputStream outputStream() {
        return new dm3(this);
    }

    public final short q() throws EOFException {
        short s = readShort();
        return (short) (((s & Http2CodecUtil.MAX_UNSIGNED_BYTE) << 8) | ((65280 & s) >>> 8));
    }

    public final String r(long j, Charset charset) throws EOFException {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            wg3.l(d6e.i(j, "byteCount: "));
            return null;
        }
        if (this.c < j) {
            k530.g();
            return null;
        }
        if (j == 0) {
            return "";
        }
        pbv pbvVar = this.b;
        pbvVar.getClass();
        int i = pbvVar.b;
        if (((long) i) + j > pbvVar.c) {
            return new String(m(j), charset);
        }
        int i2 = (int) j;
        String str = new String(pbvVar.a, i, i2, charset);
        int i3 = pbvVar.b + i2;
        pbvVar.b = i3;
        this.c -= j;
        if (i3 == pbvVar.c) {
            this.b = pbvVar.a();
            vcv.a(pbvVar);
        }
        return str;
    }

    @Override // defpackage.ym3
    public final int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        o41.h(bArr.length, i, i2);
        pbv pbvVar = this.b;
        if (pbvVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, pbvVar.c - pbvVar.b);
        byte[] bArr2 = pbvVar.a;
        int i3 = pbvVar.b;
        t52.e(bArr2, i, i3, i3 + iMin, bArr);
        int i4 = pbvVar.b + iMin;
        pbvVar.b = i4;
        this.c -= (long) iMin;
        if (i4 == pbvVar.c) {
            this.b = pbvVar.a();
            vcv.a(pbvVar);
        }
        return iMin;
    }

    @Override // defpackage.ym3
    public final byte readByte() {
        if (this.c == 0) {
            k530.g();
            return (byte) 0;
        }
        pbv pbvVar = this.b;
        pbvVar.getClass();
        int i = pbvVar.b;
        int i2 = pbvVar.c;
        int i3 = i + 1;
        byte b = pbvVar.a[i];
        this.c--;
        if (i3 != i2) {
            pbvVar.b = i3;
            return b;
        }
        this.b = pbvVar.a();
        vcv.a(pbvVar);
        return b;
    }

    @Override // defpackage.ym3
    public final void readFully(byte[] bArr) throws EOFException {
        bArr.getClass();
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                k530.g();
                return;
            }
            i += i2;
        }
    }

    @Override // defpackage.ym3
    public final int readInt() throws EOFException {
        if (this.c < 4) {
            k530.g();
            return 0;
        }
        pbv pbvVar = this.b;
        pbvVar.getClass();
        int i = pbvVar.b;
        int i2 = pbvVar.c;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = pbvVar.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.c -= 4;
        if (i5 != i2) {
            pbvVar.b = i5;
            return i6;
        }
        this.b = pbvVar.a();
        vcv.a(pbvVar);
        return i6;
    }

    @Override // defpackage.ym3
    public final long readLong() throws EOFException {
        if (this.c < 8) {
            k530.g();
            return 0L;
        }
        pbv pbvVar = this.b;
        pbvVar.getClass();
        int i = pbvVar.b;
        int i2 = pbvVar.c;
        if (i2 - i < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = pbvVar.a;
        int i3 = i + 7;
        long j = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
        int i4 = i + 8;
        long j2 = j | (((long) bArr[i3]) & 255);
        this.c -= 8;
        if (i4 != i2) {
            pbvVar.b = i4;
            return j2;
        }
        this.b = pbvVar.a();
        vcv.a(pbvVar);
        return j2;
    }

    @Override // defpackage.ym3
    public final short readShort() throws EOFException {
        if (this.c < 2) {
            k530.g();
            return (short) 0;
        }
        pbv pbvVar = this.b;
        pbvVar.getClass();
        int i = pbvVar.b;
        int i2 = pbvVar.c;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = pbvVar.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.c -= 2;
        if (i5 == i2) {
            this.b = pbvVar.a();
            vcv.a(pbvVar);
        } else {
            pbvVar.b = i5;
        }
        return (short) i6;
    }

    @Override // defpackage.ym3
    public final boolean request(long j) {
        return this.c >= j;
    }

    @Override // defpackage.ym3
    public final void skip(long j) throws EOFException {
        while (j > 0) {
            pbv pbvVar = this.b;
            if (pbvVar == null) {
                k530.g();
                return;
            }
            int iMin = (int) Math.min(j, pbvVar.c - pbvVar.b);
            long j2 = iMin;
            this.c -= j2;
            j -= j2;
            int i = pbvVar.b + iMin;
            pbvVar.b = i;
            if (i == pbvVar.c) {
                this.b = pbvVar.a();
                vcv.a(pbvVar);
            }
        }
    }

    @Override // defpackage.ym3
    public final int t0(cbo cboVar) throws EOFException {
        cboVar.getClass();
        int iB = b.b(this, cboVar, false);
        if (iB == -1) {
            return -1;
        }
        skip(cboVar.c[iB].d());
        return iB;
    }

    @Override // defpackage.tsw
    public final evy timeout() {
        return evy.d;
    }

    public final String toString() {
        return z().toString();
    }

    @Override // defpackage.ym3
    public final byte[] v0() {
        return m(this.c);
    }

    public final String w() {
        return r(this.c, Charsets.UTF_8);
    }

    /* JADX INFO: renamed from: write, reason: collision with other method in class */
    public final void m417write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        long j = i2;
        o41.h(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            pbv pbvVarE = E(1);
            int iMin = Math.min(i3 - i, 8192 - pbvVarE.c);
            int i4 = i + iMin;
            t52.e(bArr, pbvVarE.c, i, i4, pbvVarE.a);
            pbvVarE.c += iMin;
            i = i4;
        }
        this.c += j;
    }

    @Override // defpackage.xm3
    public final /* bridge */ /* synthetic */ xm3 writeByte(int i) {
        H(i);
        return this;
    }

    /* JADX INFO: renamed from: writeInt, reason: collision with other method in class */
    public final void m418writeInt(int i) {
        pbv pbvVarE = E(4);
        byte[] bArr = pbvVarE.a;
        int i2 = pbvVarE.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        pbvVarE.c = i2 + 4;
        this.c += 4;
    }

    @Override // defpackage.xm3
    public final /* bridge */ /* synthetic */ xm3 writeShort(int i) {
        R(i);
        return this;
    }

    public final boolean x0() {
        return this.c == 0;
    }

    public final int y() {
        int i;
        int i2;
        int i3;
        if (this.c == 0) {
            k530.g();
            return 0;
        }
        byte bF = f(0L);
        if ((bF & 128) == 0) {
            i = bF & 127;
            i3 = 0;
            i2 = 1;
        } else if ((bF & 224) == 192) {
            i = bF & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bF & 240) == 224) {
            i = bF & 15;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bF & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i = bF & 7;
            i2 = 4;
            i3 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        long j = i2;
        if (this.c < j) {
            StringBuilder sbO = fbu.o(i2, "size < ", ": ");
            sbO.append(this.c);
            sbO.append(" (to read code point prefixed 0x");
            sbO.append(o41.e0(bF));
            sbO.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
            throw new EOFException(sbO.toString());
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bF2 = f(j2);
            if ((bF2 & 192) != 128) {
                skip(j2);
                return 65533;
            }
            i = (i << 6) | (bF2 & 63);
        }
        skip(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((55296 > i || i >= 57344) && i >= i3) {
            return i;
        }
        return 65533;
    }

    public final cs3 z() {
        long j = this.c;
        if (j <= 2147483647L) {
            return B((int) j);
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.c).toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, defpackage.ygw
    public final void close() {
    }

    @Override // defpackage.xm3, defpackage.ygw, java.io.Flushable
    public final void flush() {
    }

    @Override // defpackage.ym3, defpackage.xm3
    public final fm3 getBuffer() {
        return this;
    }

    @Override // defpackage.xm3
    public final xm3 k() {
        return this;
    }

    @Override // defpackage.xm3
    public final /* bridge */ /* synthetic */ xm3 write(byte[] bArr, int i, int i2) {
        m417write(bArr, i, i2);
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            pbv pbvVarE = E(1);
            int iMin = Math.min(i, 8192 - pbvVarE.c);
            byteBuffer.get(pbvVarE.a, pbvVarE.c, iMin);
            i -= iMin;
            pbvVarE.c += iMin;
        }
        this.c += (long) iRemaining;
        return iRemaining;
    }

    @Override // defpackage.xm3
    public final /* bridge */ /* synthetic */ xm3 writeInt(int i) {
        m418writeInt(i);
        return this;
    }

    @Override // defpackage.xm3
    public final xm3 write(byte[] bArr) {
        bArr.getClass();
        m417write(bArr, 0, bArr.length);
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        pbv pbvVar = this.b;
        if (pbvVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), pbvVar.c - pbvVar.b);
        byteBuffer.put(pbvVar.a, pbvVar.b, iMin);
        int i = pbvVar.b + iMin;
        pbvVar.b = i;
        this.c -= (long) iMin;
        if (i == pbvVar.c) {
            this.b = pbvVar.a();
            vcv.a(pbvVar);
        }
        return iMin;
    }

    @Override // defpackage.tsw
    public final long read(fm3 fm3Var, long j) {
        fm3Var.getClass();
        if (j >= 0) {
            long j2 = this.c;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            fm3Var.S(this, j);
            return j;
        }
        wg3.l(d6e.i(j, "byteCount < 0: "));
        return 0L;
    }
}
