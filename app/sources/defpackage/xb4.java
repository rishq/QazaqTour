package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xb4 {
    public final /* synthetic */ byte a;
    public byte[] b;
    public int c;
    public int d;
    public int e;

    public xb4(byte[] bArr, byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = bArr;
                this.c = bArr.length;
                break;
            default:
                this.b = bArr;
                this.c = bArr.length;
                break;
        }
    }

    public void A(int i) {
        int i2 = this.d;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.d = i4;
        int i5 = (i - (i3 * 8)) + this.e;
        this.e = i5;
        if (i5 > 7) {
            this.d = i4 + 1;
            this.e = i5 - 8;
        }
        while (true) {
            i2++;
            if (i2 > this.d) {
                F();
                return;
            } else if (H(i2)) {
                this.d++;
                i2 += 2;
            }
        }
    }

    public boolean B(int i) {
        int i2 = this.c;
        int i3 = this.d;
        int i4 = i / 8;
        int i5 = i3 + i4;
        int i6 = (this.e + i) - (i4 * 8);
        if (i6 > 7) {
            i5++;
            i6 -= 8;
        }
        while (true) {
            i3++;
            if (i3 > i5 || i5 >= i2) {
                break;
            }
            if (H(i3)) {
                i5++;
                i3 += 2;
            }
        }
        if (i5 >= i2) {
            return i5 == i2 && i6 == 0;
        }
        return true;
    }

    public void C(int i, byte[] bArr) {
        int i2;
        int i3 = 0;
        while (true) {
            i2 = i >> 3;
            if (i3 >= i2) {
                break;
            }
            byte[] bArr2 = this.b;
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            byte b = bArr2[i4];
            int i6 = this.d;
            byte b2 = (byte) (b << i6);
            bArr[i3] = b2;
            bArr[i3] = (byte) (((bArr2[i5] & 255) >> (8 - i6)) | b2);
            i3++;
        }
        int i7 = i & 7;
        if (i7 == 0) {
            return;
        }
        byte b3 = (byte) (bArr[i2] & (255 >> i7));
        bArr[i2] = b3;
        int i8 = this.d;
        if (i8 + i7 > 8) {
            byte[] bArr3 = this.b;
            int i9 = this.c;
            this.c = i9 + 1;
            b3 = (byte) (b3 | ((bArr3[i9] & 255) << i8));
            bArr[i2] = b3;
            i8 -= 8;
        }
        int i10 = i8 + i7;
        this.d = i10;
        byte[] bArr4 = this.b;
        int i11 = this.c;
        bArr[i2] = (byte) (((byte) (((255 & bArr4[i11]) >> (8 - i10)) << (8 - i7))) | b3);
        if (i10 == 8) {
            this.d = 0;
            this.c = i11 + 1;
        }
        N();
    }

    public boolean D() {
        int i = this.b[this.d] & (128 >> this.e);
        y();
        return i != 0;
    }

    public int E() {
        int i = 0;
        while (!D()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? r(i) : 0);
    }

    public void F() {
        int i;
        int i2 = this.d;
        boolean z = false;
        if (i2 >= 0 && (i2 < (i = this.c) || (i2 == i && this.e == 0))) {
            z = true;
        }
        i150.f(z);
    }

    public void G(rd50 rd50Var) {
        byte[] bArr = rd50Var.a;
        int i = rd50Var.c;
        this.b = bArr;
        this.c = 0;
        this.d = 0;
        this.e = i;
        I(rd50Var.b * 8);
    }

    public boolean H(int i) {
        if (i < 2 || i >= this.c) {
            return false;
        }
        byte[] bArr = this.b;
        return bArr[i] == 3 && bArr[i + (-2)] == 0 && bArr[i + (-1)] == 0;
    }

    public void I(int i) {
        int i2 = i / 8;
        this.c = i2;
        this.d = i - (i2 * 8);
        N();
    }

    public void J() {
        int i = this.d + 1;
        this.d = i;
        if (i == 8) {
            this.d = 0;
            this.c++;
        }
        N();
    }

    public void K(int i) {
        int i2 = i / 8;
        int i3 = this.c + i2;
        this.c = i3;
        int i4 = (i - (i2 * 8)) + this.d;
        this.d = i4;
        if (i4 > 7) {
            this.c = i3 + 1;
            this.d = i4 - 8;
        }
        N();
    }

    public void L(int i) {
        i150.f(this.d == 0);
        this.c += i;
        N();
    }

    public boolean M() {
        int i = this.b[this.c] & (128 >> this.d);
        J();
        return i != 0;
    }

    public void N() {
        int i;
        int i2 = this.c;
        boolean z = false;
        if (i2 >= 0 && (i2 < (i = this.e) || (i2 == i && this.d == 0))) {
            z = true;
        }
        i150.f(z);
    }

    public void a() {
        int i;
        int i2 = this.c;
        ln1.F(i2 >= 0 && (i2 < (i = this.e) || (i2 == i && this.d == 0)));
    }

    public int b() {
        return ((this.e - this.c) * 8) - this.d;
    }

    public void c() {
        if (this.d == 0) {
            return;
        }
        this.d = 0;
        this.c++;
        a();
    }

    public int d() {
        ln1.F(this.d == 0);
        return this.c;
    }

    public int e() {
        return (this.c * 8) + this.d;
    }

    public boolean f() {
        switch (this.a) {
            case 1:
                boolean z = (this.b[this.c] & (128 >> this.d)) != 0;
                n();
                return z;
            default:
                boolean z2 = (((this.b[this.d] & 255) >> this.e) & 1) == 1;
                o(1);
                return z2;
        }
    }

    public int g(int i) {
        switch (this.a) {
            case 1:
                if (i == 0) {
                    return 0;
                }
                this.d += i;
                int i2 = 0;
                while (true) {
                    int i3 = this.d;
                    if (i3 <= 8) {
                        byte[] bArr = this.b;
                        int i4 = this.c;
                        int i5 = ((-1) >>> (32 - i)) & (((255 & bArr[i4]) >> (8 - i3)) | i2);
                        if (i3 == 8) {
                            this.d = 0;
                            this.c = i4 + 1;
                        }
                        a();
                        return i5;
                    }
                    int i6 = i3 - 8;
                    this.d = i6;
                    byte[] bArr2 = this.b;
                    int i7 = this.c;
                    this.c = i7 + 1;
                    i2 |= (bArr2[i7] & 255) << i6;
                }
                break;
            default:
                int i8 = this.d;
                int iMin = Math.min(i, 8 - this.e);
                byte[] bArr3 = this.b;
                int i9 = i8 + 1;
                int i10 = ((bArr3[i8] & 255) >> this.e) & (255 >> (8 - iMin));
                while (iMin < i) {
                    i10 |= (bArr3[i9] & 255) << iMin;
                    iMin += 8;
                    i9++;
                }
                int i11 = i10 & ((-1) >>> (32 - i));
                o(i);
                return i11;
        }
    }

    public void h(int i, byte[] bArr) {
        int i2 = i >> 3;
        for (int i3 = 0; i3 < i2; i3++) {
            byte[] bArr2 = this.b;
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            byte b = bArr2[i4];
            int i6 = this.d;
            byte b2 = (byte) (b << i6);
            bArr[i3] = b2;
            bArr[i3] = (byte) (((255 & bArr2[i5]) >> (8 - i6)) | b2);
        }
        int i7 = i & 7;
        if (i7 == 0) {
            return;
        }
        byte b3 = (byte) (bArr[i2] & (255 >> i7));
        bArr[i2] = b3;
        int i8 = this.d;
        if (i8 + i7 > 8) {
            byte[] bArr3 = this.b;
            int i9 = this.c;
            this.c = i9 + 1;
            bArr[i2] = (byte) (b3 | ((bArr3[i9] & 255) << i8));
            i8 -= 8;
            this.d = i8;
        }
        int i10 = i8 + i7;
        this.d = i10;
        byte[] bArr4 = this.b;
        int i11 = this.c;
        bArr[i2] = (byte) (((byte) (((bArr4[i11] & 255) >> (8 - i10)) << (8 - i7))) | bArr[i2]);
        if (i10 == 8) {
            this.d = 0;
            this.c = i11 + 1;
        }
        a();
    }

    public long i(int i) {
        if (i <= 32) {
            int iG = g(i);
            String str = va20.a;
            return ((long) iG) & 4294967295L;
        }
        int iG2 = g(i - 32);
        int iG3 = g(32);
        String str2 = va20.a;
        return (((long) iG3) & 4294967295L) | ((((long) iG2) & 4294967295L) << 32);
    }

    public void j(int i, byte[] bArr) {
        ln1.F(this.d == 0);
        System.arraycopy(this.b, this.c, bArr, 0, i);
        this.c += i;
        a();
    }

    public void k(int i, byte[] bArr) {
        this.b = bArr;
        this.c = 0;
        this.d = 0;
        this.e = i;
    }

    public void l(lop lopVar) {
        k(lopVar.c, lopVar.a);
        m(lopVar.b * 8);
    }

    public void m(int i) {
        int i2 = i / 8;
        this.c = i2;
        this.d = i - (i2 * 8);
        a();
    }

    public void n() {
        int i = this.d + 1;
        this.d = i;
        if (i == 8) {
            this.d = 0;
            this.c++;
        }
        a();
    }

    public void o(int i) {
        int i2;
        switch (this.a) {
            case 1:
                int i3 = i / 8;
                int i4 = this.c + i3;
                this.c = i4;
                int i5 = (i - (i3 * 8)) + this.d;
                this.d = i5;
                if (i5 > 7) {
                    this.c = i4 + 1;
                    this.d = i5 - 8;
                }
                a();
                break;
            default:
                int i6 = i / 8;
                int i7 = this.d + i6;
                this.d = i7;
                int i8 = (i - (i6 * 8)) + this.e;
                this.e = i8;
                if (i8 > 7) {
                    i7++;
                    this.d = i7;
                    i8 -= 8;
                    this.e = i8;
                }
                ln1.F(i7 >= 0 && (i7 < (i2 = this.c) || (i7 == i2 && i8 == 0)));
                break;
        }
    }

    public void p(int i) {
        ln1.F(this.d == 0);
        this.c += i;
        a();
    }

    public int q() {
        return ((this.e - this.c) * 8) - this.d;
    }

    public int r(int i) {
        int i2;
        byte[] bArr = this.b;
        this.e += i;
        int i3 = 0;
        while (true) {
            i2 = this.e;
            int i4 = 2;
            if (i2 <= 8) {
                break;
            }
            int i5 = i2 - 8;
            this.e = i5;
            int i6 = this.d;
            i3 |= (bArr[i6] & 255) << i5;
            if (true != H(i6 + 1)) {
                i4 = 1;
            }
            this.d = i6 + i4;
        }
        int i7 = this.d;
        int i8 = ((bArr[i7] & 255) >> (8 - i2)) | i3;
        int i9 = 32 - i;
        if (i2 == 8) {
            this.e = 0;
            this.d = i7 + (true != H(i7 + 1) ? 1 : 2);
        }
        int i10 = ((-1) >>> i9) & i8;
        F();
        return i10;
    }

    public int s() {
        switch (this.a) {
            case 4:
                i150.f(this.d == 0);
                return this.c;
            default:
                int iE = E();
                int i = iE % 2;
                return ((iE + 1) / 2) * (i == 0 ? -1 : 1);
        }
    }

    public int t(int i) {
        int i2 = this.d;
        int i3 = 8 - this.e;
        int i4 = i2 + 1;
        byte[] bArr = this.b;
        int iMin = Math.min(i, i3);
        int i5 = ((bArr[i2] & 255) >> this.e) & (255 >> (8 - iMin));
        while (iMin < i) {
            i5 |= (bArr[i4] & 255) << iMin;
            iMin += 8;
            i4++;
        }
        int i6 = i5 & ((-1) >>> (32 - i));
        u(i);
        return i6;
    }

    public void u(int i) {
        int i2;
        int i3 = i / 8;
        int i4 = this.d + i3;
        this.d = i4;
        int i5 = (i - (i3 * 8)) + this.e;
        this.e = i5;
        if (i5 > 7) {
            i4++;
            this.d = i4;
            i5 -= 8;
            this.e = i5;
        }
        boolean z = false;
        if (i4 >= 0 && (i4 < (i2 = this.c) || (i4 == i2 && i5 == 0))) {
            z = true;
        }
        i150.f(z);
    }

    public int v(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.d += i;
        int i3 = 0;
        while (true) {
            i2 = this.d;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.d = i4;
            byte[] bArr = this.b;
            int i5 = this.c;
            this.c = i5 + 1;
            i3 |= (bArr[i5] & 255) << i4;
        }
        byte[] bArr2 = this.b;
        int i6 = this.c;
        int i7 = i3 | ((bArr2[i6] & 255) >> (8 - i2));
        int i8 = 32 - i;
        if (i2 == 8) {
            this.d = 0;
            this.c = i6 + 1;
        }
        int i9 = ((-1) >>> i8) & i7;
        N();
        return i9;
    }

    public boolean w() {
        int i = (this.b[this.d] & 255) >> this.e;
        u(1);
        return 1 == (i & 1);
    }

    public long x(int i) {
        if (i <= 32) {
            int iV = v(i);
            int i2 = vi50.a;
            return ((long) iV) & 4294967295L;
        }
        int iV2 = v(i - 32);
        int iV3 = v(32);
        int i3 = vi50.a;
        return ((((long) iV2) & 4294967295L) << 32) | (4294967295L & ((long) iV3));
    }

    public void y() {
        int i = this.e + 1;
        this.e = i;
        if (i == 8) {
            this.e = 0;
            int i2 = this.d;
            this.d = i2 + (true == H(i2 + 1) ? 2 : 1);
        }
        F();
    }

    public void z() {
        if (this.d == 0) {
            return;
        }
        this.d = 0;
        this.c++;
        N();
    }

    public xb4(byte[] bArr, int i, int i2) {
        this.a = (byte) 5;
        this.b = bArr;
        this.d = i;
        this.c = i2;
        this.e = 0;
        F();
    }

    public xb4(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                this.b = vi50.f;
                break;
            default:
                this.b = va20.b;
                break;
        }
    }

    public /* synthetic */ xb4(byte[] bArr, int i, byte b) {
        this.a = b;
        this.b = bArr;
        this.e = i;
    }

    public xb4(int i, int i2) {
        this.a = (byte) 0;
        this.c = i;
        this.d = i2;
        this.b = new byte[(i2 * 2) - 1];
        this.e = 0;
    }
}
