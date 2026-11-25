package defpackage;

import com.google.android.gms.internal.ads.zzgwz;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dh60 extends zq3 {
    public final Iterator c;
    public ByteBuffer d;
    public int e;
    public int f;
    public int h;
    public long j;
    public long k;
    public long l;
    public int g = Integer.MAX_VALUE;
    public int i = 0;

    public /* synthetic */ dh60(int i, ArrayList arrayList) {
        this.e = i;
        this.c = arrayList.iterator();
        if (i != 0) {
            F();
            return;
        }
        this.d = ai60.c;
        this.j = 0L;
        this.k = 0L;
        this.l = 0L;
    }

    @Override // defpackage.zq3
    public final void A() throws zzgwz {
        if (this.h == 0) {
            return;
        }
        vf30.j("Protocol message end-group tag did not match expected tag.");
    }

    @Override // defpackage.zq3
    public final void B(int i) {
        this.g = i;
        int i2 = this.e + this.f;
        this.e = i2;
        if (i2 <= i) {
            this.f = 0;
            return;
        }
        int i3 = i2 - i;
        this.f = i3;
        this.e = i2 - i3;
    }

    public final long C() throws zzgwz {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte bG = G();
            j |= ((long) (bG & 127)) << i;
            if ((bG & 128) == 0) {
                return j;
            }
        }
        vf30.j("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    public final int D() {
        return (int) ((((long) (this.e - this.i)) - this.j) + this.k);
    }

    public final void E(int i, byte[] bArr) throws zzgwz {
        if (i > D()) {
            if (i <= 0) {
                return;
            }
            vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return;
        }
        int i2 = i;
        while (i2 > 0) {
            if (this.l - this.j == 0) {
                if (!this.c.hasNext()) {
                    vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return;
                }
                F();
            }
            int iMin = Math.min(i2, (int) (this.l - this.j));
            long j = iMin;
            cj60.c.w(this.j, bArr, i - i2, j);
            i2 -= iMin;
            this.j += j;
        }
    }

    public final void F() {
        ByteBuffer byteBuffer = (ByteBuffer) this.c.next();
        this.d = byteBuffer;
        this.i += (int) (this.j - this.k);
        long jPosition = byteBuffer.position();
        this.j = jPosition;
        this.k = jPosition;
        this.l = this.d.limit();
        long j = cj60.c.a.getLong(this.d, cj60.g);
        this.j += j;
        this.k += j;
        this.l += j;
    }

    public final byte G() throws zzgwz {
        if (this.l - this.j == 0) {
            if (!this.c.hasNext()) {
                vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return (byte) 0;
            }
            F();
        }
        long j = this.j;
        this.j = 1 + j;
        return cj60.c.k(j);
    }

    public final int H() {
        int iG;
        int i;
        long j = this.l;
        long j2 = this.j;
        if (j - j2 >= 4) {
            this.j = 4 + j2;
            dd10 dd10Var = cj60.c;
            int iK = dd10Var.k(j2) & 255;
            int iK2 = (dd10Var.k(1 + j2) & 255) << 8;
            int iK3 = (dd10Var.k(2 + j2) & 255) << 16;
            iG = (dd10Var.k(j2 + 3) & 255) << 24;
            i = iK | iK2 | iK3;
        } else {
            int iG2 = G() & 255;
            int iG3 = (G() & 255) << 8;
            int iG4 = (G() & 255) << 16;
            iG = (G() & 255) << 24;
            i = iG2 | iG3 | iG4;
        }
        return iG | i;
    }

    public final int I() {
        int i;
        long j = this.j;
        if (this.l != j) {
            long j2 = j + 1;
            dd10 dd10Var = cj60.c;
            byte bK = dd10Var.k(j);
            if (bK >= 0) {
                this.j++;
                return bK;
            }
            if (this.l - this.j >= 10) {
                long j3 = 2 + j;
                int iK = (dd10Var.k(j2) << 7) ^ bK;
                if (iK < 0) {
                    i = iK ^ (-128);
                } else {
                    long j4 = 3 + j;
                    int iK2 = (dd10Var.k(j3) << 14) ^ iK;
                    if (iK2 >= 0) {
                        i = iK2 ^ 16256;
                    } else {
                        long j5 = 4 + j;
                        int iK3 = iK2 ^ (dd10Var.k(j4) << 21);
                        if (iK3 < 0) {
                            i = (-2080896) ^ iK3;
                        } else {
                            j4 = 5 + j;
                            byte bK2 = dd10Var.k(j5);
                            int i2 = (iK3 ^ (bK2 << 28)) ^ 266354560;
                            if (bK2 < 0) {
                                j5 = 6 + j;
                                if (dd10Var.k(j4) < 0) {
                                    j4 = 7 + j;
                                    if (dd10Var.k(j5) < 0) {
                                        j5 = 8 + j;
                                        if (dd10Var.k(j4) < 0) {
                                            j4 = 9 + j;
                                            if (dd10Var.k(j5) < 0) {
                                                long j6 = j + 10;
                                                if (dd10Var.k(j4) >= 0) {
                                                    i = i2;
                                                    j3 = j6;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i2;
                            }
                            i = i2;
                        }
                        j3 = j5;
                    }
                    j3 = j4;
                }
                this.j = j3;
                return i;
            }
        }
        return (int) C();
    }

    public final long J() {
        long j = this.l;
        long j2 = this.j;
        if (j - j2 < 8) {
            long jG = ((long) G()) & 255;
            long jG2 = (((long) G()) & 255) << 8;
            long jG3 = (((long) G()) & 255) << 16;
            long jG4 = (((long) G()) & 255) << 24;
            long jG5 = (((long) G()) & 255) << 32;
            long jG6 = (((long) G()) & 255) << 40;
            return ((((long) G()) & 255) << 56) | jG | jG2 | jG3 | jG4 | jG5 | jG6 | ((((long) G()) & 255) << 48);
        }
        this.j = 8 + j2;
        dd10 dd10Var = cj60.c;
        long jK = ((long) dd10Var.k(j2)) & 255;
        long jK2 = (((long) dd10Var.k(j2 + 1)) & 255) << 8;
        long jK3 = (((long) dd10Var.k(j2 + 2)) & 255) << 16;
        long jK4 = (((long) dd10Var.k(j2 + 3)) & 255) << 24;
        long jK5 = (((long) dd10Var.k(j2 + 4)) & 255) << 32;
        long jK6 = (((long) dd10Var.k(j2 + 5)) & 255) << 40;
        long jK7 = (((long) dd10Var.k(j2 + 6)) & 255) << 48;
        return jK | jK2 | jK3 | jK4 | jK5 | jK6 | jK7 | ((((long) dd10Var.k(j2 + 7)) & 255) << 56);
    }

    public final long K() {
        long j;
        long j2;
        long j3;
        long j4 = this.j;
        if (this.l != j4) {
            long j5 = j4 + 1;
            dd10 dd10Var = cj60.c;
            byte bK = dd10Var.k(j4);
            if (bK >= 0) {
                this.j++;
                return bK;
            }
            if (this.l - this.j >= 10) {
                long j6 = 2 + j4;
                int iK = (dd10Var.k(j5) << 7) ^ bK;
                if (iK < 0) {
                    j = iK ^ (-128);
                } else {
                    long j7 = 3 + j4;
                    int iK2 = (dd10Var.k(j6) << 14) ^ iK;
                    if (iK2 >= 0) {
                        j = iK2 ^ 16256;
                    } else {
                        long j8 = 4 + j4;
                        int iK3 = iK2 ^ (dd10Var.k(j7) << 21);
                        if (iK3 < 0) {
                            j = (-2080896) ^ iK3;
                            j6 = j8;
                        } else {
                            j7 = 5 + j4;
                            long jK = (((long) dd10Var.k(j8)) << 28) ^ ((long) iK3);
                            if (jK >= 0) {
                                j3 = 266354560;
                            } else {
                                long j9 = 6 + j4;
                                long jK2 = jK ^ (((long) dd10Var.k(j7)) << 35);
                                if (jK2 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    j7 = 7 + j4;
                                    jK = jK2 ^ (((long) dd10Var.k(j9)) << 42);
                                    if (jK >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        j9 = 8 + j4;
                                        jK2 = jK ^ (((long) dd10Var.k(j7)) << 49);
                                        if (jK2 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            j7 = 9 + j4;
                                            long jK3 = (jK2 ^ (((long) dd10Var.k(j9)) << 56)) ^ 71499008037633920L;
                                            if (jK3 < 0) {
                                                long j10 = j4 + 10;
                                                if (dd10Var.k(j7) >= 0) {
                                                    j6 = j10;
                                                    j = jK3;
                                                }
                                            } else {
                                                j = jK3;
                                            }
                                        }
                                    }
                                }
                                j = j2 ^ jK2;
                                j6 = j9;
                            }
                            j = j3 ^ jK;
                        }
                    }
                    j6 = j7;
                }
                this.j = j6;
                return j;
            }
        }
        return C();
    }

    @Override // defpackage.zq3
    public final boolean c() {
        return (((long) this.i) + this.j) - this.k == ((long) this.e);
    }

    @Override // defpackage.zq3
    public final boolean d() {
        return K() != 0;
    }

    @Override // defpackage.zq3
    public final double h() {
        return Double.longBitsToDouble(J());
    }

    @Override // defpackage.zq3
    public final float i() {
        return Float.intBitsToFloat(H());
    }

    @Override // defpackage.zq3
    public final int j() {
        return (int) ((((long) this.i) + this.j) - this.k);
    }

    @Override // defpackage.zq3
    public final int k(int i) throws zzgwz {
        if (i < 0) {
            vf30.j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int iJ = j() + i;
        int i2 = this.g;
        if (iJ > i2) {
            vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.g = iJ;
        int i3 = this.e + this.f;
        this.e = i3;
        if (i3 <= iJ) {
            this.f = 0;
            return i2;
        }
        int i4 = i3 - iJ;
        this.f = i4;
        this.e = i3 - i4;
        return i2;
    }

    @Override // defpackage.zq3
    public final int l() {
        return I();
    }

    @Override // defpackage.zq3
    public final int m() {
        return H();
    }

    @Override // defpackage.zq3
    public final int n() {
        return I();
    }

    @Override // defpackage.zq3
    public final int o() {
        return H();
    }

    @Override // defpackage.zq3
    public final int p() {
        return zq3.e(I());
    }

    @Override // defpackage.zq3
    public final int q() throws zzgwz {
        if (c()) {
            this.h = 0;
            return 0;
        }
        int I = I();
        this.h = I;
        if ((I >>> 3) != 0) {
            return I;
        }
        vf30.j("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    @Override // defpackage.zq3
    public final int r() {
        return I();
    }

    @Override // defpackage.zq3
    public final long s() {
        return J();
    }

    @Override // defpackage.zq3
    public final long t() {
        return K();
    }

    @Override // defpackage.zq3
    public final long u() {
        return J();
    }

    @Override // defpackage.zq3
    public final long v() {
        return zq3.f(K());
    }

    @Override // defpackage.zq3
    public final long w() {
        return K();
    }

    @Override // defpackage.zq3
    public final xg60 x() throws zzgwz {
        int I = I();
        if (I > 0) {
            long j = this.l;
            long j2 = this.j;
            long j3 = I;
            if (j3 <= j - j2) {
                byte[] bArr = new byte[I];
                cj60.c.w(j2, bArr, 0L, j3);
                this.j += j3;
                xg60 xg60Var = bh60.c;
                return new xg60(bArr);
            }
        }
        if (I > 0 && I <= D()) {
            byte[] bArr2 = new byte[I];
            E(I, bArr2);
            xg60 xg60Var2 = bh60.c;
            return new xg60(bArr2);
        }
        if (I == 0) {
            return bh60.c;
        }
        if (I < 0) {
            vf30.j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // defpackage.zq3
    public final String y() throws zzgwz {
        int I = I();
        if (I > 0) {
            long j = this.l;
            long j2 = this.j;
            long j3 = I;
            if (j3 <= j - j2) {
                byte[] bArr = new byte[I];
                cj60.c.w(j2, bArr, 0L, j3);
                String str = new String(bArr, ai60.a);
                this.j += j3;
                return str;
            }
        }
        if (I > 0 && I <= D()) {
            byte[] bArr2 = new byte[I];
            E(I, bArr2);
            return new String(bArr2, ai60.a);
        }
        if (I == 0) {
            return "";
        }
        if (I < 0) {
            vf30.j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // defpackage.zq3
    public final String z() throws zzgwz {
        String strE;
        int I = I();
        if (I > 0) {
            long j = this.l;
            long j2 = this.j;
            long j3 = I;
            if (j3 <= j - j2) {
                long j4 = j2 - this.k;
                ByteBuffer byteBuffer = this.d;
                int i = (int) j4;
                sz50 sz50Var = ej60.a;
                if (byteBuffer.hasArray()) {
                    int iArrayOffset = byteBuffer.arrayOffset();
                    sz50Var.getClass();
                    strE = sz50.d(byteBuffer.array(), iArrayOffset + i, I);
                } else {
                    strE = byteBuffer.isDirect() ? sz50.e(byteBuffer, i, I) : sz50.e(byteBuffer, i, I);
                }
                this.j += j3;
                return strE;
            }
        }
        if (I >= 0 && I <= D()) {
            byte[] bArr = new byte[I];
            E(I, bArr);
            ej60.a.getClass();
            return sz50.d(bArr, 0, I);
        }
        if (I == 0) {
            return "";
        }
        if (I <= 0) {
            vf30.j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }
}
