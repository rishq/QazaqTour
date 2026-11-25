package defpackage;

import android.util.Pair;
import androidx.media3.common.ParserException;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wq20 implements c7c {
    public e7c a;
    public jbz b;
    public uq20 e;
    public int c = 0;
    public long d = -1;
    public int f = -1;
    public long g = -1;

    /* JADX WARN: Code duplicated, block: B:67:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:71:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:74:0x0206  */
    /* JADX WARN: Code duplicated, block: B:75:0x0208 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x020a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x020c  */
    /* JADX WARN: Code duplicated, block: B:78:0x020f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0218  */
    /* JADX WARN: Code duplicated, block: B:82:0x0221  */
    /* JADX WARN: Code duplicated, block: B:85:0x0237  */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x0237, please report this as an issue */
    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) throws ParserException {
        byte[] bArr;
        int i;
        int i2;
        byte[] bArr2;
        xq20 xq20Var;
        int iD;
        int i3;
        this.b.getClass();
        String str = va20.a;
        int i4 = this.c;
        if (i4 == 0) {
            ln1.F(d7cVar.getPosition() == 0);
            int i5 = this.f;
            if (i5 != -1) {
                d7cVar.H(i5);
                this.c = 4;
                return 0;
            }
            if (!p510.N(d7cVar)) {
                throw ParserException.a("Unsupported or unrecognized wav file type.", null);
            }
            d7cVar.H((int) (d7cVar.q() - d7cVar.getPosition()));
            this.c = 1;
            return 0;
        }
        long jP = -1;
        if (i4 == 1) {
            lop lopVar = new lop(8);
            tsg tsgVarA = tsg.a(d7cVar, lopVar);
            if (tsgVarA.a != 1685272116) {
                d7cVar.l();
            } else {
                d7cVar.r(8);
                lopVar.M(0);
                d7cVar.J(lopVar.a, 0, 8);
                jP = lopVar.p();
                d7cVar.H(((int) tsgVarA.b) + 8);
            }
            this.d = jP;
            this.c = 2;
            return 0;
        }
        if (i4 != 2) {
            if (i4 != 3) {
                if (i4 != 4) {
                    ea20.q();
                    return 0;
                }
                ln1.F(this.g != -1);
                long position = this.g - d7cVar.getPosition();
                uq20 uq20Var = this.e;
                uq20Var.getClass();
                return uq20Var.d(d7cVar, position) ? -1 : 0;
            }
            d7cVar.l();
            tsg tsgVarA0 = p510.a0(1684108385, d7cVar, new lop(8));
            d7cVar.H(8);
            Pair pairCreate = Pair.create(Long.valueOf(d7cVar.getPosition()), Long.valueOf(tsgVarA0.b));
            this.f = ((Long) pairCreate.first).intValue();
            long jLongValue = ((Long) pairCreate.second).longValue();
            long j = this.d;
            if (j != -1 && jLongValue == 4294967295L) {
                jLongValue = j;
            }
            this.g = ((long) this.f) + jLongValue;
            long length = d7cVar.getLength();
            if (length != -1 && this.g > length) {
                sm30.I("WavExtractor", "Data exceeds input length: " + this.g + ", " + length);
                this.g = length;
            }
            uq20 uq20Var2 = this.e;
            uq20Var2.getClass();
            uq20Var2.b(this.f, this.g);
            this.c = 4;
            return 0;
        }
        lop lopVar2 = new lop(16);
        long j2 = p510.a0(1718449184, d7cVar, lopVar2).b;
        ln1.F(j2 >= 16);
        d7cVar.J(lopVar2.a, 0, 16);
        lopVar2.M(0);
        int iS = lopVar2.s();
        int iS2 = lopVar2.s();
        int iR = lopVar2.r();
        lopVar2.r();
        int iS3 = lopVar2.s();
        int iS4 = lopVar2.s();
        int i6 = ((int) j2) - 16;
        if (i6 > 0) {
            bArr = new byte[i6];
            d7cVar.J(bArr, 0, i6);
            if (iS == 65534 && i6 == 24) {
                lop lopVar3 = new lop(bArr);
                lopVar3.s();
                int iS5 = lopVar3.s();
                if (iS5 != 0 && iS5 != iS4) {
                    throw ParserException.d("validBits ( " + iS5 + ")  != bitsPerSample( " + iS4 + ") are not supported");
                }
                int iR2 = lopVar3.r();
                if ((iR2 >> 18) != 0 || (iR2 != 0 && Integer.bitCount(iR2) != iS2)) {
                    throw ParserException.d("Channel mask " + iR2 + " is invalid or does not match channel count " + iS2);
                }
                int iS6 = lopVar3.s();
                byte[] bArr3 = new byte[14];
                lopVar3.k(bArr3, 0, 14);
                if (!Arrays.equals(bArr3, p510.g) && !Arrays.equals(bArr3, p510.h)) {
                    throw ParserException.d("invalid wav format extension guid");
                }
                i2 = iR2;
                bArr2 = bArr;
                i = iS6;
            }
            d7cVar.H((int) (d7cVar.q() - d7cVar.getPosition()));
            xq20Var = new xq20(i, iS2, iR, iS3, iS4, i2, bArr2);
            if (i == 17) {
                this.e = new tq20(this.a, this.b, xq20Var);
            } else if (i == 6) {
                this.e = new vq20(this.a, this.b, xq20Var, "audio/g711-alaw", -1);
            } else if (i == 7) {
                this.e = new vq20(this.a, this.b, xq20Var, "audio/g711-mlaw", -1);
            } else {
                if (i == 1) {
                    iD = va20.D(iS4, ByteOrder.LITTLE_ENDIAN);
                    i3 = iD;
                } else if (i != 3) {
                    iD = va20.A(iS4, ByteOrder.LITTLE_ENDIAN);
                    i3 = iD;
                } else if (i != 65534) {
                    i3 = 0;
                } else {
                    iD = va20.D(iS4, ByteOrder.LITTLE_ENDIAN);
                    i3 = iD;
                }
                if (i3 != 0) {
                    throw ParserException.d("Unsupported WAV format type: " + i);
                }
                this.e = new vq20(this.a, this.b, xq20Var, "audio/raw", i3);
            }
            this.c = 3;
            return 0;
        }
        bArr = va20.b;
        i = iS;
        i2 = 0;
        bArr2 = bArr;
        d7cVar.H((int) (d7cVar.q() - d7cVar.getPosition()));
        xq20Var = new xq20(i, iS2, iR, iS3, iS4, i2, bArr2);
        if (i == 17) {
            this.e = new tq20(this.a, this.b, xq20Var);
        } else if (i == 6) {
            this.e = new vq20(this.a, this.b, xq20Var, "audio/g711-alaw", -1);
        } else if (i == 7) {
            this.e = new vq20(this.a, this.b, xq20Var, "audio/g711-mlaw", -1);
        } else {
            if (i == 1) {
                iD = va20.D(iS4, ByteOrder.LITTLE_ENDIAN);
                i3 = iD;
            } else if (i != 3) {
                iD = va20.A(iS4, ByteOrder.LITTLE_ENDIAN);
                i3 = iD;
            } else if (i != 65534) {
                i3 = 0;
            } else {
                iD = va20.D(iS4, ByteOrder.LITTLE_ENDIAN);
                i3 = iD;
            }
            if (i3 != 0) {
                throw ParserException.d("Unsupported WAV format type: " + i);
            }
            this.e = new vq20(this.a, this.b, xq20Var, "audio/raw", i3);
        }
        this.c = 3;
        return 0;
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) {
        return p510.N(d7cVar);
    }

    @Override // defpackage.c7c
    public final void c(long j, long j2) {
        this.c = j == 0 ? 0 : 4;
        uq20 uq20Var = this.e;
        if (uq20Var != null) {
            uq20Var.c(j2);
        }
    }

    @Override // defpackage.c7c
    public final void f(e7c e7cVar) {
        this.a = e7cVar;
        this.b = e7cVar.I(0, 1);
        e7cVar.E();
    }

    @Override // defpackage.c7c
    public final void release() {
    }
}
