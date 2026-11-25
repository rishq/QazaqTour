package defpackage;

import com.google.android.gms.internal.ads.zzgwz;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class eh60 extends zq3 {
    public final InputStream c;
    public final byte[] d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j = Integer.MAX_VALUE;

    public /* synthetic */ eh60(InputStream inputStream) {
        Charset charset = ai60.a;
        this.c = inputStream;
        this.d = new byte[4096];
        this.e = 0;
        this.g = 0;
        this.i = 0;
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
        this.j = i;
        E();
    }

    public final void C(int i) throws zzgwz {
        InputStream inputStream = this.c;
        int i2 = this.e;
        int i3 = this.g;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.g = i3 + i;
            return;
        }
        if (i < 0) {
            vf30.j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return;
        }
        int i5 = this.i;
        int i6 = i5 + i3;
        int i7 = this.j;
        if (i6 + i > i7) {
            C((i7 - i5) - i3);
            vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return;
        }
        this.i = i6;
        this.e = 0;
        this.g = 0;
        while (i4 < i) {
            long j = i - i4;
            try {
                try {
                    long jSkip = inputStream.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        throw new IllegalStateException(String.valueOf(inputStream.getClass()) + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i4 += (int) jSkip;
                    }
                } catch (zzgwz e) {
                    e.b = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.i += i4;
                E();
                throw th;
            }
        }
        this.i += i4;
        E();
        if (i4 >= i) {
            return;
        }
        int i8 = this.e;
        int i9 = i8 - this.g;
        this.g = i8;
        F(1);
        while (true) {
            int i10 = i - i9;
            int i11 = this.e;
            if (i10 <= i11) {
                this.g = i10;
                return;
            } else {
                i9 += i11;
                this.g = i11;
                F(1);
            }
        }
    }

    public final ArrayList D(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                int i3 = this.c.read(bArr, i2, iMin - i2);
                if (i3 == -1) {
                    vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return null;
                }
                this.i += i3;
                i2 += i3;
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final void E() {
        int i = this.e + this.f;
        this.e = i;
        int i2 = this.i + i;
        int i3 = this.j;
        if (i2 <= i3) {
            this.f = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f = i4;
        this.e = i - i4;
    }

    public final void F(int i) throws zzgwz {
        if (G(i)) {
            return;
        }
        if (i > (Integer.MAX_VALUE - this.i) - this.g) {
            vf30.j("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        } else {
            vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public final boolean G(int i) throws IOException {
        InputStream inputStream = this.c;
        int i2 = this.g;
        int i3 = i2 + i;
        int i4 = this.e;
        if (i3 <= i4) {
            k530.f(d6e.h(i, "refillBuffer() called when ", " bytes were already available in buffer"));
            return false;
        }
        int i5 = this.i;
        if (i <= (Integer.MAX_VALUE - i5) - i2 && i5 + i2 + i <= this.j) {
            byte[] bArr = this.d;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                i5 = this.i + i2;
                this.i = i5;
                i4 = this.e - i2;
                this.e = i4;
                this.g = 0;
            }
            try {
                int i6 = inputStream.read(bArr, i4, Math.min(4096 - i4, (Integer.MAX_VALUE - i5) - i4));
                if (i6 == 0 || i6 < -1 || i6 > 4096) {
                    throw new IllegalStateException(String.valueOf(inputStream.getClass()) + "#read(byte[]) returned invalid result: " + i6 + "\nThe InputStream implementation is buggy.");
                }
                if (i6 > 0) {
                    this.e += i6;
                    E();
                    if (this.e >= i) {
                        return true;
                    }
                    return G(i);
                }
            } catch (zzgwz e) {
                e.b = true;
                throw e;
            }
        }
        return false;
    }

    public final byte[] H(int i) throws IOException {
        byte[] bArrI = I(i);
        if (bArrI != null) {
            return bArrI;
        }
        int i2 = this.g;
        int i3 = this.e;
        int i4 = i3 - i2;
        this.i += i3;
        this.g = 0;
        this.e = 0;
        ArrayList<byte[]> arrayListD = D(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.d, i2, bArr, 0, i4);
        for (byte[] bArr2 : arrayListD) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i4, length);
            i4 += length;
        }
        return bArr;
    }

    public final byte[] I(int i) throws IOException {
        if (i == 0) {
            return ai60.b;
        }
        int i2 = this.i;
        int i3 = this.g;
        int i4 = i2 + i3 + i;
        if ((-2147483647) + i4 > 0) {
            vf30.j("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
            return null;
        }
        int i5 = this.j;
        if (i4 > i5) {
            C((i5 - i2) - i3);
            vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
        int i6 = this.e - i3;
        int i7 = i - i6;
        InputStream inputStream = this.c;
        if (i7 >= 4096) {
            try {
                if (i7 > inputStream.available()) {
                    return null;
                }
            } catch (zzgwz e) {
                e.b = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.d, this.g, bArr, 0, i6);
        this.i += this.e;
        this.g = 0;
        this.e = 0;
        while (i6 < i) {
            try {
                int i8 = inputStream.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return null;
                }
                this.i += i8;
                i6 += i8;
            } catch (zzgwz e2) {
                e2.b = true;
                throw e2;
            }
        }
        return bArr;
    }

    public final int J() throws zzgwz {
        int i = this.g;
        if (this.e - i < 4) {
            F(4);
            i = this.g;
        }
        this.g = i + 4;
        byte[] bArr = this.d;
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public final int K() {
        int i;
        int i2 = this.g;
        int i3 = this.e;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.d;
            byte b = bArr[i2];
            if (b >= 0) {
                this.g = i4;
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
                this.g = i5;
                return i;
            }
        }
        return (int) N();
    }

    public final long L() throws zzgwz {
        int i = this.g;
        if (this.e - i < 8) {
            F(8);
            i = this.g;
        }
        this.g = i + 8;
        byte[] bArr = this.d;
        long j = bArr[i];
        long j2 = (((long) bArr[i + 1]) & 255) << 8;
        long j3 = bArr[i + 2];
        long j4 = bArr[i + 3];
        long j5 = bArr[i + 4];
        return ((((long) bArr[i + 7]) & 255) << 56) | j2 | (j & 255) | ((j3 & 255) << 16) | ((j4 & 255) << 24) | ((j5 & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    public final long M() {
        long j;
        long j2;
        long j3;
        int i = this.g;
        int i2 = this.e;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.d;
            byte b = bArr[i];
            if (b >= 0) {
                this.g = i3;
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
                this.g = i4;
                return j;
            }
        }
        return N();
    }

    public final long N() throws zzgwz {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.g == this.e) {
                F(1);
            }
            int i2 = this.g;
            this.g = i2 + 1;
            byte b = this.d[i2];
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
        return this.g == this.e && !G(1);
    }

    @Override // defpackage.zq3
    public final boolean d() {
        return M() != 0;
    }

    @Override // defpackage.zq3
    public final double h() {
        return Double.longBitsToDouble(L());
    }

    @Override // defpackage.zq3
    public final float i() {
        return Float.intBitsToFloat(J());
    }

    @Override // defpackage.zq3
    public final int j() {
        return this.i + this.g;
    }

    @Override // defpackage.zq3
    public final int k(int i) throws zzgwz {
        if (i < 0) {
            vf30.j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int i2 = this.i + this.g + i;
        if (i2 < 0) {
            vf30.j("Failed to parse the message.");
            return 0;
        }
        int i3 = this.j;
        if (i2 > i3) {
            vf30.j("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.j = i2;
        E();
        return i3;
    }

    @Override // defpackage.zq3
    public final int l() {
        return K();
    }

    @Override // defpackage.zq3
    public final int m() {
        return J();
    }

    @Override // defpackage.zq3
    public final int n() {
        return K();
    }

    @Override // defpackage.zq3
    public final int o() {
        return J();
    }

    @Override // defpackage.zq3
    public final int p() {
        return zq3.e(K());
    }

    @Override // defpackage.zq3
    public final int q() throws zzgwz {
        if (c()) {
            this.h = 0;
            return 0;
        }
        int iK = K();
        this.h = iK;
        if ((iK >>> 3) != 0) {
            return iK;
        }
        vf30.j("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    @Override // defpackage.zq3
    public final int r() {
        return K();
    }

    @Override // defpackage.zq3
    public final long s() {
        return L();
    }

    @Override // defpackage.zq3
    public final long t() {
        return M();
    }

    @Override // defpackage.zq3
    public final long u() {
        return L();
    }

    @Override // defpackage.zq3
    public final long v() {
        return zq3.f(M());
    }

    @Override // defpackage.zq3
    public final long w() {
        return M();
    }

    @Override // defpackage.zq3
    public final xg60 x() throws IOException {
        int iK = K();
        int i = this.e;
        int i2 = this.g;
        int i3 = i - i2;
        byte[] bArr = this.d;
        if (iK <= i3 && iK > 0) {
            xg60 xg60VarA = bh60.A(bArr, i2, iK);
            this.g += iK;
            return xg60VarA;
        }
        if (iK == 0) {
            return bh60.c;
        }
        if (iK < 0) {
            vf30.j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        byte[] bArrI = I(iK);
        if (bArrI != null) {
            return bh60.A(bArrI, 0, bArrI.length);
        }
        int i4 = this.g;
        int i5 = this.e;
        int i6 = i5 - i4;
        this.i += i5;
        this.g = 0;
        this.e = 0;
        ArrayList<byte[]> arrayListD = D(iK - i6);
        byte[] bArr2 = new byte[iK];
        System.arraycopy(bArr, i4, bArr2, 0, i6);
        for (byte[] bArr3 : arrayListD) {
            int length = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i6, length);
            i6 += length;
        }
        xg60 xg60Var = bh60.c;
        return new xg60(bArr2);
    }

    @Override // defpackage.zq3
    public final String y() throws zzgwz {
        int iK = K();
        byte[] bArr = this.d;
        if (iK > 0) {
            int i = this.e;
            int i2 = this.g;
            if (iK <= i - i2) {
                String str = new String(bArr, i2, iK, ai60.a);
                this.g += iK;
                return str;
            }
        }
        if (iK == 0) {
            return "";
        }
        if (iK < 0) {
            vf30.j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        if (iK > this.e) {
            return new String(H(iK), ai60.a);
        }
        F(iK);
        String str2 = new String(bArr, this.g, iK, ai60.a);
        this.g += iK;
        return str2;
    }

    @Override // defpackage.zq3
    public final String z() throws IOException {
        int iK = K();
        int i = this.g;
        int i2 = this.e;
        int i3 = i2 - i;
        byte[] bArrH = this.d;
        if (iK <= i3 && iK > 0) {
            this.g = i + iK;
        } else {
            if (iK == 0) {
                return "";
            }
            if (iK < 0) {
                vf30.j("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return null;
            }
            i = 0;
            if (iK <= i2) {
                F(iK);
                this.g = iK;
            } else {
                bArrH = H(iK);
            }
        }
        ej60.a.getClass();
        return sz50.d(bArrH, i, iK);
    }
}
