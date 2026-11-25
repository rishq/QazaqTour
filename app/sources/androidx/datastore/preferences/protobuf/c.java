package androidx.datastore.preferences.protobuf;

import defpackage.bi4;
import defpackage.d6e;
import defpackage.fwg;
import defpackage.k530;
import defpackage.na20;
import defpackage.yr3;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class c extends bi4 {
    public final InputStream e;
    public final byte[] f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    public c(InputStream inputStream) {
        super((byte) 2);
        this.l = Integer.MAX_VALUE;
        fwg.a(inputStream, "input");
        this.e = inputStream;
        this.f = new byte[4096];
        this.g = 0;
        this.i = 0;
        this.k = 0;
    }

    @Override // defpackage.bi4
    public final String A() throws IOException {
        int iO = O();
        int i = this.i;
        int i2 = this.g;
        int i3 = i2 - i;
        byte[] bArrI = this.f;
        if (iO <= i3 && iO > 0) {
            this.i = i + iO;
        } else {
            if (iO == 0) {
                return "";
            }
            if (iO < 0) {
                throw InvalidProtocolBufferException.d();
            }
            i = 0;
            if (iO <= i2) {
                S(iO);
                this.i = iO;
            } else {
                bArrI = I(iO);
            }
        }
        return na20.a.a(bArrI, i, iO);
    }

    @Override // defpackage.bi4
    public final int B() throws InvalidProtocolBufferException {
        if (e()) {
            this.j = 0;
            return 0;
        }
        int iO = O();
        this.j = iO;
        if ((iO >>> 3) != 0) {
            return iO;
        }
        throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
    }

    @Override // defpackage.bi4
    public final int C() {
        return O();
    }

    @Override // defpackage.bi4
    public final long D() {
        return P();
    }

    @Override // defpackage.bi4
    public final boolean F(int i) throws com.google.protobuf.InvalidProtocolBufferException, InvalidProtocolBufferException {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                T(8);
                return true;
            }
            if (i2 == 2) {
                T(O());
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
            T(4);
            return true;
        }
        int i4 = this.g - this.i;
        byte[] bArr = this.f;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.i;
                this.i = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw InvalidProtocolBufferException.c();
        }
        while (i3 < 10) {
            if (this.i == this.g) {
                S(1);
            }
            int i6 = this.i;
            this.i = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw InvalidProtocolBufferException.c();
        return true;
    }

    public final byte[] I(int i) throws IOException {
        byte[] bArrJ = J(i);
        if (bArrJ != null) {
            return bArrJ;
        }
        int i2 = this.i;
        int i3 = this.g;
        int length = i3 - i2;
        this.k += i3;
        this.i = 0;
        this.g = 0;
        ArrayList<byte[]> arrayListL = L(i - length);
        byte[] bArr = new byte[i];
        System.arraycopy(this.f, i2, bArr, 0, length);
        for (byte[] bArr2 : arrayListL) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    public final byte[] J(int i) throws IOException {
        if (i == 0) {
            return fwg.b;
        }
        if (i < 0) {
            throw InvalidProtocolBufferException.d();
        }
        int i2 = this.k;
        int i3 = this.i;
        int i4 = i2 + i3 + i;
        if (i4 - Integer.MAX_VALUE > 0) {
            throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i5 = this.l;
        if (i4 > i5) {
            T((i5 - i2) - i3);
            throw InvalidProtocolBufferException.e();
        }
        int i6 = this.g - i3;
        int i7 = i - i6;
        InputStream inputStream = this.e;
        if (i7 >= 4096) {
            try {
                if (i7 > inputStream.available()) {
                    return null;
                }
            } catch (InvalidProtocolBufferException e) {
                e.b = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.f, this.i, bArr, 0, i6);
        this.k += this.g;
        this.i = 0;
        this.g = 0;
        while (i6 < i) {
            try {
                int i8 = inputStream.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    throw InvalidProtocolBufferException.e();
                }
                this.k += i8;
                i6 += i8;
            } catch (InvalidProtocolBufferException e2) {
                e2.b = true;
                throw e2;
            }
        }
        return bArr;
    }

    public final ArrayList L(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                int i3 = this.e.read(bArr, i2, iMin - i2);
                if (i3 == -1) {
                    throw InvalidProtocolBufferException.e();
                }
                this.k += i3;
                i2 += i3;
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int M() throws InvalidProtocolBufferException {
        int i = this.i;
        if (this.g - i < 4) {
            S(4);
            i = this.i;
        }
        this.i = i + 4;
        byte[] bArr = this.f;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public final long N() throws InvalidProtocolBufferException {
        int i = this.i;
        if (this.g - i < 8) {
            S(8);
            i = this.i;
        }
        this.i = i + 8;
        byte[] bArr = this.f;
        return ((((long) bArr[i + 1]) & 255) << 8) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    public final int O() {
        int i;
        int i2 = this.i;
        int i3 = this.g;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f;
            byte b = bArr[i2];
            if (b >= 0) {
                this.i = i4;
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
                this.i = i5;
                return i;
            }
        }
        return (int) Q();
    }

    public final long P() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.i;
        int i2 = this.g;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.f;
            byte b = bArr[i];
            if (b >= 0) {
                this.i = i3;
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
                this.i = i4;
                return j;
            }
        }
        return Q();
    }

    public final long Q() throws InvalidProtocolBufferException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.i == this.g) {
                S(1);
            }
            int i2 = this.i;
            this.i = i2 + 1;
            byte b = this.f[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.c();
    }

    public final void R() {
        int i = this.g + this.h;
        this.g = i;
        int i2 = this.k + i;
        int i3 = this.l;
        if (i2 <= i3) {
            this.h = 0;
            return;
        }
        int i4 = i2 - i3;
        this.h = i4;
        this.g = i - i4;
    }

    public final void S(int i) throws InvalidProtocolBufferException {
        if (U(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.k) - this.i) {
            throw InvalidProtocolBufferException.e();
        }
        throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void T(int i) throws InvalidProtocolBufferException {
        int i2 = this.g;
        int i3 = this.i;
        if (i <= i2 - i3 && i >= 0) {
            this.i = i3 + i;
            return;
        }
        InputStream inputStream = this.e;
        if (i < 0) {
            throw InvalidProtocolBufferException.d();
        }
        int i4 = this.k;
        int i5 = i4 + i3;
        int i6 = i5 + i;
        int i7 = this.l;
        if (i6 > i7) {
            T((i7 - i4) - i3);
            throw InvalidProtocolBufferException.e();
        }
        this.k = i5;
        int i8 = i2 - i3;
        this.g = 0;
        this.i = 0;
        while (i8 < i) {
            long j = i - i8;
            try {
                try {
                    long jSkip = inputStream.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i8 += (int) jSkip;
                    }
                } catch (InvalidProtocolBufferException e) {
                    e.b = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.k += i8;
                R();
                throw th;
            }
        }
        this.k += i8;
        R();
        if (i8 >= i) {
            return;
        }
        int i9 = this.g;
        int i10 = i9 - this.i;
        this.i = i9;
        S(1);
        while (true) {
            int i11 = i - i10;
            int i12 = this.g;
            if (i11 <= i12) {
                this.i = i11;
                return;
            } else {
                i10 += i12;
                this.i = i12;
                S(1);
            }
        }
    }

    public final boolean U(int i) throws IOException {
        InputStream inputStream = this.e;
        int i2 = this.i;
        int i3 = i2 + i;
        int i4 = this.g;
        if (i3 <= i4) {
            k530.f(d6e.h(i, "refillBuffer() called when ", " bytes were already available in buffer"));
            return false;
        }
        int i5 = this.k;
        if (i <= (Integer.MAX_VALUE - i5) - i2 && i5 + i2 + i <= this.l) {
            byte[] bArr = this.f;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                i5 = this.k + i2;
                this.k = i5;
                i4 = this.g - i2;
                this.g = i4;
                this.i = 0;
            }
            try {
                int i6 = inputStream.read(bArr, i4, Math.min(bArr.length - i4, (Integer.MAX_VALUE - i5) - i4));
                if (i6 == 0 || i6 < -1 || i6 > bArr.length) {
                    throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + i6 + "\nThe InputStream implementation is buggy.");
                }
                if (i6 > 0) {
                    this.g += i6;
                    R();
                    if (this.g >= i) {
                        return true;
                    }
                    return U(i);
                }
            } catch (InvalidProtocolBufferException e) {
                e.b = true;
                throw e;
            }
        }
        return false;
    }

    @Override // defpackage.bi4
    public final void a(int i) throws InvalidProtocolBufferException {
        if (this.j != i) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // defpackage.bi4
    public final int d() {
        return this.k + this.i;
    }

    @Override // defpackage.bi4
    public final boolean e() {
        return this.i == this.g && !U(1);
    }

    @Override // defpackage.bi4
    public final void j(int i) {
        this.l = i;
        R();
    }

    @Override // defpackage.bi4
    public final int k(int i) throws InvalidProtocolBufferException {
        if (i < 0) {
            throw InvalidProtocolBufferException.d();
        }
        int i2 = this.k + this.i + i;
        if (i2 < 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
        int i3 = this.l;
        if (i2 > i3) {
            throw InvalidProtocolBufferException.e();
        }
        this.l = i2;
        R();
        return i3;
    }

    @Override // defpackage.bi4
    public final boolean l() {
        return P() != 0;
    }

    @Override // defpackage.bi4
    public final yr3 n() throws IOException {
        int iO = O();
        int i = this.g;
        int i2 = this.i;
        int i3 = i - i2;
        byte[] bArr = this.f;
        if (iO <= i3 && iO > 0) {
            yr3 yr3VarK = yr3.k(bArr, i2, iO);
            this.i += iO;
            return yr3VarK;
        }
        if (iO == 0) {
            return yr3.d;
        }
        if (iO < 0) {
            throw InvalidProtocolBufferException.d();
        }
        byte[] bArrJ = J(iO);
        if (bArrJ != null) {
            return yr3.k(bArrJ, 0, bArrJ.length);
        }
        int i4 = this.i;
        int i5 = this.g;
        int length = i5 - i4;
        this.k += i5;
        this.i = 0;
        this.g = 0;
        ArrayList<byte[]> arrayListL = L(iO - length);
        byte[] bArr2 = new byte[iO];
        System.arraycopy(bArr, i4, bArr2, 0, length);
        for (byte[] bArr3 : arrayListL) {
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        yr3 yr3Var = yr3.d;
        return new yr3(bArr2);
    }

    @Override // defpackage.bi4
    public final double o() {
        return Double.longBitsToDouble(N());
    }

    @Override // defpackage.bi4
    public final int p() {
        return O();
    }

    @Override // defpackage.bi4
    public final int q() {
        return M();
    }

    @Override // defpackage.bi4
    public final long r() {
        return N();
    }

    @Override // defpackage.bi4
    public final float s() {
        return Float.intBitsToFloat(M());
    }

    @Override // defpackage.bi4
    public final int t() {
        return O();
    }

    @Override // defpackage.bi4
    public final long u() {
        return P();
    }

    @Override // defpackage.bi4
    public final int v() {
        return M();
    }

    @Override // defpackage.bi4
    public final long w() {
        return N();
    }

    @Override // defpackage.bi4
    public final int x() {
        int iO = O();
        return (-(iO & 1)) ^ (iO >>> 1);
    }

    @Override // defpackage.bi4
    public final long y() {
        long jP = P();
        return (-(jP & 1)) ^ (jP >>> 1);
    }

    @Override // defpackage.bi4
    public final String z() throws InvalidProtocolBufferException {
        int iO = O();
        byte[] bArr = this.f;
        if (iO > 0) {
            int i = this.g;
            int i2 = this.i;
            if (iO <= i - i2) {
                String str = new String(bArr, i2, iO, fwg.a);
                this.i += iO;
                return str;
            }
        }
        if (iO == 0) {
            return "";
        }
        if (iO < 0) {
            throw InvalidProtocolBufferException.d();
        }
        if (iO > this.g) {
            return new String(I(iO), fwg.a);
        }
        S(iO);
        String str2 = new String(bArr, this.i, iO, fwg.a);
        this.i += iO;
        return str2;
    }
}
