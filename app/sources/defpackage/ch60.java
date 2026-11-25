package defpackage;

import com.google.android.gms.internal.ads.zzgwz;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ch60 extends zq3 {
    public final byte[] c;
    public int d;
    public int e;
    public int f;
    public final int g;
    public int h;
    public int i = Integer.MAX_VALUE;

    public /* synthetic */ ch60(byte[] bArr, int i, int i2) {
        this.c = bArr;
        this.d = i2 + i;
        this.f = i;
        this.g = i;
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
        this.i = i;
        C();
    }

    public final void C() {
        int i = this.d + this.e;
        this.d = i;
        int i2 = i - this.g;
        int i3 = this.i;
        if (i2 <= i3) {
            this.e = 0;
            return;
        }
        int i4 = i2 - i3;
        this.e = i4;
        this.d = i - i4;
    }

    public final int D() throws zzgwz {
        int i = this.f;
        if (this.d - i < 4) {
            vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.f = i + 4;
        byte[] bArr = this.c;
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public final int E() {
        int i;
        int i2 = this.f;
        int i3 = this.d;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.c;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[i9];
                            int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i9] < 0) {
                                        i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i9] < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i11;
                            }
                            i = i11;
                        }
                        i5 = i9;
                    }
                    i5 = i7;
                }
                this.f = i5;
                return i;
            }
        }
        return (int) H();
    }

    public final long F() throws zzgwz {
        int i = this.f;
        if (this.d - i < 8) {
            vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0L;
        }
        this.f = i + 8;
        byte[] bArr = this.c;
        long j = bArr[i];
        long j2 = (((long) bArr[i + 1]) & 255) << 8;
        long j3 = bArr[i + 2];
        long j4 = bArr[i + 3];
        long j5 = bArr[i + 4];
        return ((((long) bArr[i + 7]) & 255) << 56) | j2 | (j & 255) | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((j5 & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    public final long G() {
        long j;
        long j2;
        long j3;
        int i = this.f;
        int i2 = this.d;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.c;
            byte b = bArr[i];
            if (b >= 0) {
                this.f = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            long j4 = (-2080896) ^ i9;
                            i4 = i8;
                            j = j4;
                        } else {
                            i6 = i + 5;
                            long j5 = ((long) i9) ^ (((long) bArr[i8]) << 28);
                            if (j5 >= 0) {
                                j3 = 266354560;
                            } else {
                                int i10 = i + 6;
                                long j6 = j5 ^ (((long) bArr[i6]) << 35);
                                if (j6 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i6 = i + 7;
                                    j5 = j6 ^ (((long) bArr[i10]) << 42);
                                    if (j5 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i10 = i + 8;
                                        j6 = j5 ^ (((long) bArr[i6]) << 49);
                                        if (j6 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i6 = i + 9;
                                            long j7 = (j6 ^ (((long) bArr[i10]) << 56)) ^ 71499008037633920L;
                                            if (j7 < 0) {
                                                int i11 = i + 10;
                                                if (bArr[i6] >= 0) {
                                                    j = j7;
                                                    i4 = i11;
                                                }
                                            } else {
                                                j = j7;
                                            }
                                        }
                                    }
                                }
                                j = j6 ^ j2;
                                i4 = i10;
                            }
                            j = j5 ^ j3;
                        }
                    }
                    i4 = i6;
                }
                this.f = i4;
                return j;
            }
        }
        return H();
    }

    public final long H() throws zzgwz {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.f;
            if (i2 == this.d) {
                vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0L;
            }
            this.f = i2 + 1;
            byte b = this.c[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        vf30.j("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    @Override // defpackage.zq3
    public final boolean c() {
        return this.f == this.d;
    }

    @Override // defpackage.zq3
    public final boolean d() {
        return G() != 0;
    }

    @Override // defpackage.zq3
    public final double h() {
        return Double.longBitsToDouble(F());
    }

    @Override // defpackage.zq3
    public final float i() {
        return Float.intBitsToFloat(D());
    }

    @Override // defpackage.zq3
    public final int j() {
        return this.f - this.g;
    }

    @Override // defpackage.zq3
    public final int k(int i) throws zzgwz {
        if (i < 0) {
            vf30.j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int i2 = (this.f - this.g) + i;
        if (i2 < 0) {
            vf30.j("Failed to parse the message.");
            return 0;
        }
        int i3 = this.i;
        if (i2 > i3) {
            vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.i = i2;
        C();
        return i3;
    }

    @Override // defpackage.zq3
    public final int l() {
        return E();
    }

    @Override // defpackage.zq3
    public final int m() {
        return D();
    }

    @Override // defpackage.zq3
    public final int n() {
        return E();
    }

    @Override // defpackage.zq3
    public final int o() {
        return D();
    }

    @Override // defpackage.zq3
    public final int p() {
        return zq3.e(E());
    }

    @Override // defpackage.zq3
    public final int q() throws zzgwz {
        if (c()) {
            this.h = 0;
            return 0;
        }
        int iE = E();
        this.h = iE;
        if ((iE >>> 3) != 0) {
            return iE;
        }
        vf30.j("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    @Override // defpackage.zq3
    public final int r() {
        return E();
    }

    @Override // defpackage.zq3
    public final long s() {
        return F();
    }

    @Override // defpackage.zq3
    public final long t() {
        return G();
    }

    @Override // defpackage.zq3
    public final long u() {
        return F();
    }

    @Override // defpackage.zq3
    public final long v() {
        return zq3.f(G());
    }

    @Override // defpackage.zq3
    public final long w() {
        return G();
    }

    @Override // defpackage.zq3
    public final xg60 x() throws zzgwz {
        int iE = E();
        byte[] bArr = this.c;
        if (iE > 0) {
            int i = this.d;
            int i2 = this.f;
            if (iE <= i - i2) {
                xg60 xg60VarA = bh60.A(bArr, i2, iE);
                this.f += iE;
                return xg60VarA;
            }
        }
        if (iE == 0) {
            return bh60.c;
        }
        if (iE > 0) {
            int i3 = this.d;
            int i4 = this.f;
            if (iE <= i3 - i4) {
                int i5 = iE + i4;
                this.f = i5;
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5);
                xg60 xg60Var = bh60.c;
                return new xg60(bArrCopyOfRange);
            }
        }
        if (iE <= 0) {
            vf30.j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // defpackage.zq3
    public final String y() throws zzgwz {
        int iE = E();
        if (iE > 0) {
            int i = this.d;
            int i2 = this.f;
            if (iE <= i - i2) {
                String str = new String(this.c, i2, iE, ai60.a);
                this.f += iE;
                return str;
            }
        }
        if (iE == 0) {
            return "";
        }
        if (iE < 0) {
            vf30.j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // defpackage.zq3
    public final String z() throws zzgwz {
        int iE = E();
        if (iE > 0) {
            int i = this.d;
            int i2 = this.f;
            if (iE <= i - i2) {
                ej60.a.getClass();
                String strD = sz50.d(this.c, i2, iE);
                this.f += iE;
                return strD;
            }
        }
        if (iE == 0) {
            return "";
        }
        if (iE <= 0) {
            vf30.j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }
}
