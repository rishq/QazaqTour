package androidx.datastore.preferences.protobuf;

import defpackage.bi4;
import defpackage.fwg;
import defpackage.na20;
import defpackage.yr3;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b extends bi4 {
    public final byte[] e;
    public int f;
    public int g;
    public int h;
    public final int i;
    public int j;
    public int k;

    public b(byte[] bArr, int i, int i2, boolean z) {
        super((byte) 2);
        this.k = Integer.MAX_VALUE;
        this.e = bArr;
        this.f = i2 + i;
        this.h = i;
        this.i = i;
    }

    @Override // defpackage.bi4
    public final String A() throws InvalidProtocolBufferException {
        int iL = L();
        if (iL > 0) {
            int i = this.f;
            int i2 = this.h;
            if (iL <= i - i2) {
                String strA = na20.a.a(this.e, i2, iL);
                this.h += iL;
                return strA;
            }
        }
        if (iL == 0) {
            return "";
        }
        if (iL <= 0) {
            throw InvalidProtocolBufferException.d();
        }
        throw InvalidProtocolBufferException.e();
    }

    @Override // defpackage.bi4
    public final int B() throws InvalidProtocolBufferException {
        if (e()) {
            this.j = 0;
            return 0;
        }
        int iL = L();
        this.j = iL;
        if ((iL >>> 3) != 0) {
            return iL;
        }
        throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
    }

    @Override // defpackage.bi4
    public final int C() {
        return L();
    }

    @Override // defpackage.bi4
    public final long D() {
        return M();
    }

    @Override // defpackage.bi4
    public final boolean F(int i) throws com.google.protobuf.InvalidProtocolBufferException, InvalidProtocolBufferException {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                P(8);
                return true;
            }
            if (i2 == 2) {
                P(L());
                return true;
            }
            if (i2 == 3) {
                G();
                a(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw InvalidProtocolBufferException.b();
            }
            P(4);
            return true;
        }
        int i4 = this.f - this.h;
        byte[] bArr = this.e;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.h;
                this.h = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw InvalidProtocolBufferException.c();
        }
        while (i3 < 10) {
            int i6 = this.h;
            if (i6 == this.f) {
                throw InvalidProtocolBufferException.e();
            }
            this.h = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw InvalidProtocolBufferException.c();
        return true;
    }

    public final int I() throws InvalidProtocolBufferException {
        int i = this.h;
        if (this.f - i < 4) {
            throw InvalidProtocolBufferException.e();
        }
        this.h = i + 4;
        byte[] bArr = this.e;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public final long J() throws InvalidProtocolBufferException {
        int i = this.h;
        if (this.f - i < 8) {
            throw InvalidProtocolBufferException.e();
        }
        this.h = i + 8;
        byte[] bArr = this.e;
        return ((((long) bArr[i + 1]) & 255) << 8) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    public final int L() {
        int i;
        int i2 = this.h;
        int i3 = this.f;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.e;
            byte b = bArr[i2];
            if (b >= 0) {
                this.h = i4;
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
                this.h = i5;
                return i;
            }
        }
        return (int) N();
    }

    public final long M() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.h;
        int i2 = this.f;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.e;
            byte b = bArr[i];
            if (b >= 0) {
                this.h = i3;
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
                        i4 = i6;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            j4 = (-2080896) ^ i9;
                        } else {
                            long j5 = i9;
                            i4 = i + 5;
                            long j6 = j5 ^ (((long) bArr[i8]) << 28);
                            if (j6 >= 0) {
                                j3 = 266354560;
                            } else {
                                i8 = i + 6;
                                long j7 = j6 ^ (((long) bArr[i4]) << 35);
                                if (j7 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i4 = i + 7;
                                    j6 = j7 ^ (((long) bArr[i8]) << 42);
                                    if (j6 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i8 = i + 8;
                                        j7 = j6 ^ (((long) bArr[i4]) << 49);
                                        if (j7 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            long j8 = (j7 ^ (((long) bArr[i8]) << 56)) ^ 71499008037633920L;
                                            if (j8 < 0) {
                                                int i10 = i + 10;
                                                if (bArr[i4] >= 0) {
                                                    i4 = i10;
                                                }
                                            }
                                            j = j8;
                                        }
                                    }
                                }
                                j4 = j2 ^ j7;
                            }
                            j = j3 ^ j6;
                        }
                        i4 = i8;
                        j = j4;
                    }
                }
                this.h = i4;
                return j;
            }
        }
        return N();
    }

    public final long N() throws InvalidProtocolBufferException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.h;
            if (i2 == this.f) {
                throw InvalidProtocolBufferException.e();
            }
            this.h = i2 + 1;
            byte b = this.e[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.c();
    }

    public final void O() {
        int i = this.f + this.g;
        this.f = i;
        int i2 = i - this.i;
        int i3 = this.k;
        if (i2 <= i3) {
            this.g = 0;
            return;
        }
        int i4 = i2 - i3;
        this.g = i4;
        this.f = i - i4;
    }

    public final void P(int i) throws InvalidProtocolBufferException {
        if (i >= 0) {
            int i2 = this.f;
            int i3 = this.h;
            if (i <= i2 - i3) {
                this.h = i3 + i;
                return;
            }
        }
        if (i >= 0) {
            throw InvalidProtocolBufferException.e();
        }
        throw InvalidProtocolBufferException.d();
    }

    @Override // defpackage.bi4
    public final void a(int i) throws InvalidProtocolBufferException {
        if (this.j != i) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // defpackage.bi4
    public final int d() {
        return this.h - this.i;
    }

    @Override // defpackage.bi4
    public final boolean e() {
        return this.h == this.f;
    }

    @Override // defpackage.bi4
    public final void j(int i) {
        this.k = i;
        O();
    }

    @Override // defpackage.bi4
    public final int k(int i) {
        if (i < 0) {
            throw InvalidProtocolBufferException.d();
        }
        int iD = d() + i;
        if (iD < 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
        int i2 = this.k;
        if (iD > i2) {
            throw InvalidProtocolBufferException.e();
        }
        this.k = iD;
        O();
        return i2;
    }

    @Override // defpackage.bi4
    public final boolean l() {
        return M() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    @Override // defpackage.bi4
    public final yr3 n() throws InvalidProtocolBufferException {
        byte[] bArrCopyOfRange;
        int iL = L();
        byte[] bArr = this.e;
        if (iL > 0) {
            int i = this.f;
            int i2 = this.h;
            if (iL <= i - i2) {
                yr3 yr3VarK = yr3.k(bArr, i2, iL);
                this.h += iL;
                return yr3VarK;
            }
        }
        if (iL == 0) {
            return yr3.d;
        }
        if (iL > 0) {
            int i3 = this.f;
            int i4 = this.h;
            if (iL <= i3 - i4) {
                int i5 = iL + i4;
                this.h = i5;
                bArrCopyOfRange = Arrays.copyOfRange(bArr, i4, i5);
            } else {
                if (iL <= 0) {
                    throw InvalidProtocolBufferException.e();
                }
                if (iL == 0) {
                    throw InvalidProtocolBufferException.d();
                }
                bArrCopyOfRange = fwg.b;
            }
        } else {
            if (iL <= 0) {
                throw InvalidProtocolBufferException.e();
            }
            if (iL == 0) {
                throw InvalidProtocolBufferException.d();
            }
            bArrCopyOfRange = fwg.b;
        }
        yr3 yr3Var = yr3.d;
        return new yr3(bArrCopyOfRange);
    }

    @Override // defpackage.bi4
    public final double o() {
        return Double.longBitsToDouble(J());
    }

    @Override // defpackage.bi4
    public final int p() {
        return L();
    }

    @Override // defpackage.bi4
    public final int q() {
        return I();
    }

    @Override // defpackage.bi4
    public final long r() {
        return J();
    }

    @Override // defpackage.bi4
    public final float s() {
        return Float.intBitsToFloat(I());
    }

    @Override // defpackage.bi4
    public final int t() {
        return L();
    }

    @Override // defpackage.bi4
    public final long u() {
        return M();
    }

    @Override // defpackage.bi4
    public final int v() {
        return I();
    }

    @Override // defpackage.bi4
    public final long w() {
        return J();
    }

    @Override // defpackage.bi4
    public final int x() {
        int iL = L();
        return (-(iL & 1)) ^ (iL >>> 1);
    }

    @Override // defpackage.bi4
    public final long y() {
        long jM = M();
        return (-(jM & 1)) ^ (jM >>> 1);
    }

    @Override // defpackage.bi4
    public final String z() throws InvalidProtocolBufferException {
        int iL = L();
        if (iL > 0) {
            int i = this.f;
            int i2 = this.h;
            if (iL <= i - i2) {
                String str = new String(this.e, i2, iL, fwg.a);
                this.h += iL;
                return str;
            }
        }
        if (iL == 0) {
            return "";
        }
        if (iL < 0) {
            throw InvalidProtocolBufferException.d();
        }
        throw InvalidProtocolBufferException.e();
    }
}
