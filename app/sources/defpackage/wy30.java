package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wy30 implements zy30 {
    public final /* synthetic */ byte a;
    public final xb4 b;
    public final rd50 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public xs30 h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public r670 m;
    public int n;
    public long o;

    public wy30(byte b, int i, String str, String str2) {
        this.a = b;
        switch (b) {
            case 1:
                xb4 xb4Var = new xb4(new byte[16], 16, (byte) 4);
                this.b = xb4Var;
                this.c = new rd50(xb4Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                break;
            default:
                xb4 xb4Var2 = new xb4(new byte[128], 128, (byte) 4);
                this.b = xb4Var2;
                this.c = new rd50(xb4Var2.b);
                this.i = (byte) 0;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                break;
        }
    }

    @Override // defpackage.zy30
    public final void b(boolean z) {
        byte b = this.a;
    }

    @Override // defpackage.zy30
    public final void c() {
        switch (this.a) {
            case 0:
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                break;
            default:
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:175:0x0355  */
    /* JADX WARN: Code duplicated, block: B:178:0x0363  */
    /* JADX WARN: Code duplicated, block: B:180:0x036b  */
    /* JADX WARN: Code duplicated, block: B:187:0x037f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x0381  */
    /* JADX WARN: Code duplicated, block: B:190:0x0388  */
    /* JADX WARN: Code duplicated, block: B:193:0x038c  */
    /* JADX WARN: Code duplicated, block: B:195:0x0392  */
    /* JADX WARN: Code duplicated, block: B:197:0x0398  */
    /* JADX WARN: Code duplicated, block: B:198:0x039b  */
    /* JADX WARN: Code duplicated, block: B:267:0x047c  */
    /* JADX WARN: Code duplicated, block: B:269:0x049b  */
    /* JADX WARN: Code duplicated, block: B:322:0x0395 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zy30
    public final void d(rd50 rd50Var) {
        int i;
        int iX;
        int i2;
        int i3;
        int i4;
        String str;
        int i5;
        r570 r570Var;
        byte b;
        int iV;
        int i6;
        int i7;
        int i8;
        byte b2;
        byte b3;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        long j;
        rd50Var = rd50Var;
        byte b4 = this.a;
        int i17 = this.e;
        String str2 = this.d;
        String str3 = this.f;
        long j2 = -9223372036854775807L;
        byte b5 = 0;
        byte b6 = 1;
        rd50 rd50Var2 = this.c;
        byte b7 = 2;
        int i18 = 16;
        xb4 xb4Var = this.b;
        switch (b4) {
            case 0:
                i150.c(this.h);
                while (rd50Var.n() > 0) {
                    byte b8 = this.i;
                    if (b8 == 0) {
                        while (true) {
                            if (rd50Var.n() <= 0) {
                                b5 = 0;
                                b6 = 1;
                                b7 = 2;
                            } else if (this.k) {
                                int iT = rd50Var.t();
                                if (iT == 119) {
                                    b5 = 0;
                                    this.k = false;
                                    this.i = (byte) 1;
                                    byte[] bArr = rd50Var2.a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.j = 2;
                                    b7 = 2;
                                    b6 = 1;
                                } else {
                                    this.k = iT == 11;
                                }
                            } else {
                                this.k = rd50Var.t() == 11;
                            }
                        }
                    } else if (b8 != b6) {
                        int iMin = Math.min(rd50Var.n(), this.n - this.j);
                        this.h.b(iMin, rd50Var);
                        int i19 = this.j + iMin;
                        this.j = i19;
                        if (i19 == this.n) {
                            i150.f(this.o != -9223372036854775807L ? b6 : b5);
                            this.h.c(this.o, 1, this.n, 0, null);
                            this.o += this.l;
                            this.i = b5;
                        }
                    } else {
                        byte[] bArr2 = rd50Var2.a;
                        int iMin2 = Math.min(rd50Var.n(), 128 - this.j);
                        rd50Var.f(bArr2, this.j, iMin2);
                        int i20 = this.j + iMin2;
                        this.j = i20;
                        if (i20 == 128) {
                            xb4Var.I(b5);
                            int[] iArr = kf60.r;
                            int[] iArr2 = kf60.p;
                            int i21 = (xb4Var.c * 8) + xb4Var.d;
                            xb4Var.K(40);
                            int iV2 = xb4Var.v(5);
                            xb4Var.I(i21);
                            if (iV2 > 10) {
                                xb4Var.K(i18);
                                int iV3 = xb4Var.v(b7);
                                if (iV3 == 0) {
                                    b = 0;
                                } else if (iV3 != b6) {
                                    b = iV3 != b7 ? (byte) -1 : b7;
                                } else {
                                    b = b6;
                                }
                                xb4Var.K(3);
                                int iV4 = xb4Var.v(11) + b6;
                                int iV5 = xb4Var.v(b7);
                                if (iV5 == 3) {
                                    i5 = kf60.q[xb4Var.v(b7)];
                                    iV = 3;
                                    i6 = 6;
                                } else {
                                    iV = xb4Var.v(b7);
                                    int i22 = kf60.o[iV];
                                    i5 = iArr2[iV5];
                                    i6 = i22;
                                }
                                iX = iV4 + iV4;
                                int i23 = (iX * i5) / (i6 * 32);
                                int iV6 = xb4Var.v(3);
                                boolean zM = xb4Var.M();
                                i3 = iArr[iV6] + (zM ? 1 : 0);
                                xb4Var.K(10);
                                if (xb4Var.M()) {
                                    i7 = 8;
                                    xb4Var.K(8);
                                } else {
                                    i7 = 8;
                                }
                                if (iV6 == 0) {
                                    xb4Var.K(5);
                                    if (xb4Var.M()) {
                                        xb4Var.K(i7);
                                    }
                                    i8 = 0;
                                    b2 = 1;
                                    iV6 = 0;
                                } else {
                                    i8 = iV6;
                                    b2 = 1;
                                }
                                if (b == b2) {
                                    if (xb4Var.M()) {
                                        xb4Var.K(16);
                                    }
                                    b = 1;
                                }
                                if (xb4Var.M()) {
                                    if (i8 > 2) {
                                        xb4Var.K(2);
                                    }
                                    if ((i8 & 1) == 0 || i8 <= 2) {
                                        i13 = 6;
                                    } else {
                                        i13 = 6;
                                        xb4Var.K(6);
                                    }
                                    if ((i8 & 4) != 0) {
                                        xb4Var.K(i13);
                                    }
                                    if (zM && xb4Var.M()) {
                                        xb4Var.K(5);
                                    }
                                    if (b == 0) {
                                        if (xb4Var.M()) {
                                            xb4Var.K(6);
                                        }
                                        if (i8 == 0 && xb4Var.M()) {
                                            xb4Var.K(6);
                                        }
                                        if (xb4Var.M()) {
                                            xb4Var.K(6);
                                        }
                                        int iV7 = xb4Var.v(2);
                                        if (iV7 == 1) {
                                            xb4Var.K(5);
                                        } else if (iV7 == 2) {
                                            xb4Var.K(12);
                                        } else {
                                            if (iV7 == 3) {
                                                int iV8 = xb4Var.v(5);
                                                if (xb4Var.M()) {
                                                    xb4Var.K(5);
                                                    if (xb4Var.M()) {
                                                        i15 = 4;
                                                        xb4Var.K(4);
                                                    } else {
                                                        i15 = 4;
                                                    }
                                                    if (xb4Var.M()) {
                                                        xb4Var.K(i15);
                                                    }
                                                    if (xb4Var.M()) {
                                                        xb4Var.K(i15);
                                                    }
                                                    if (xb4Var.M()) {
                                                        xb4Var.K(i15);
                                                    }
                                                    if (xb4Var.M()) {
                                                        xb4Var.K(i15);
                                                    }
                                                    if (xb4Var.M()) {
                                                        xb4Var.K(i15);
                                                    }
                                                    if (xb4Var.M()) {
                                                        xb4Var.K(i15);
                                                    }
                                                    if (xb4Var.M()) {
                                                        if (xb4Var.M()) {
                                                            xb4Var.K(i15);
                                                        }
                                                        if (xb4Var.M()) {
                                                            xb4Var.K(i15);
                                                        }
                                                    }
                                                }
                                                if (xb4Var.M()) {
                                                    xb4Var.K(5);
                                                    if (xb4Var.M()) {
                                                        xb4Var.K(7);
                                                        if (xb4Var.M()) {
                                                            xb4Var.K(8);
                                                            i14 = 2;
                                                        } else {
                                                            i14 = 2;
                                                        }
                                                    } else {
                                                        i14 = 2;
                                                    }
                                                } else {
                                                    i14 = 2;
                                                }
                                                xb4Var.K((iV8 + i14) * 8);
                                                xb4Var.z();
                                            }
                                            if (i8 < i14) {
                                                if (xb4Var.M()) {
                                                    xb4Var.K(14);
                                                }
                                                if (iV6 == 0 && xb4Var.M()) {
                                                    xb4Var.K(14);
                                                }
                                            }
                                            if (!xb4Var.M()) {
                                                i9 = iV;
                                            } else if (iV == 0) {
                                                xb4Var.K(5);
                                                i9 = 0;
                                            } else {
                                                for (i16 = 0; i16 < i6; i16++) {
                                                    if (xb4Var.M()) {
                                                        xb4Var.K(5);
                                                    }
                                                }
                                                i9 = iV;
                                            }
                                            b3 = 0;
                                        }
                                        i14 = 2;
                                        if (i8 < i14) {
                                            if (xb4Var.M()) {
                                                xb4Var.K(14);
                                            }
                                            if (iV6 == 0) {
                                                xb4Var.K(14);
                                            }
                                        }
                                        if (!xb4Var.M()) {
                                            i9 = iV;
                                        } else if (iV == 0) {
                                            xb4Var.K(5);
                                            i9 = 0;
                                        } else {
                                            while (i16 < i6) {
                                                if (xb4Var.M()) {
                                                    xb4Var.K(5);
                                                }
                                            }
                                            i9 = iV;
                                        }
                                        b3 = 0;
                                    } else {
                                        b3 = b;
                                        i9 = iV;
                                    }
                                } else {
                                    b3 = b;
                                    i9 = iV;
                                }
                                if (xb4Var.M()) {
                                    xb4Var.K(5);
                                    if (i8 == 2) {
                                        xb4Var.K(4);
                                        i8 = 2;
                                    }
                                    if (i8 >= 6) {
                                        xb4Var.K(2);
                                    }
                                    if (xb4Var.M()) {
                                        i12 = 8;
                                        xb4Var.K(8);
                                    } else {
                                        i12 = 8;
                                    }
                                    if (i8 == 0 && xb4Var.M()) {
                                        xb4Var.K(i12);
                                    }
                                    i10 = 3;
                                    if (iV5 < 3) {
                                        xb4Var.J();
                                    }
                                } else {
                                    i10 = 3;
                                }
                                if (b3 == 0 && i9 != i10) {
                                    xb4Var.J();
                                }
                                if (b3 == 2 && (i9 == i10 || xb4Var.M())) {
                                    i11 = 6;
                                    xb4Var.K(6);
                                } else {
                                    i11 = 6;
                                }
                                str = (xb4Var.M() && xb4Var.v(i11) == 1 && xb4Var.v(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
                                i4 = i6 * 256;
                                i = i23;
                            } else {
                                xb4Var.K(32);
                                int iV9 = xb4Var.v(2);
                                String str4 = iV9 == 3 ? null : "audio/ac3";
                                int iV10 = xb4Var.v(6);
                                i = kf60.s[iV10 / 2] * 1000;
                                iX = kf60.X(iV9, iV10);
                                xb4Var.K(8);
                                int iV11 = xb4Var.v(3);
                                if ((iV11 & 1) == 0 || iV11 == 1) {
                                    i2 = 2;
                                } else {
                                    i2 = 2;
                                    xb4Var.K(2);
                                }
                                if ((iV11 & 4) != 0) {
                                    xb4Var.K(i2);
                                }
                                if (iV11 == i2) {
                                    xb4Var.K(i2);
                                }
                                int i24 = iV9 < 3 ? iArr2[iV9] : -1;
                                i3 = iArr[iV11] + (xb4Var.M() ? 1 : 0);
                                i4 = 1536;
                                str = str4;
                                i5 = i24;
                            }
                            r670 r670Var = this.m;
                            if (r670Var != null && i3 == r670Var.C && i5 == r670Var.D) {
                                String str5 = r670Var.m;
                                int i25 = vi50.a;
                                if (!Objects.equals(str, str5)) {
                                    r570Var = new r570();
                                    r570Var.a = this.g;
                                    r570Var.a(str3);
                                    r570Var.c(str);
                                    r570Var.B = i3;
                                    r570Var.C = i5;
                                    r570Var.d = str2;
                                    r570Var.f = i17;
                                    r570Var.h = i;
                                    if ("audio/ac3".equals(str)) {
                                        r570Var.g = i;
                                    }
                                    r670 r670Var2 = new r670(r570Var);
                                    this.m = r670Var2;
                                    this.h.f(r670Var2);
                                }
                            } else {
                                r570Var = new r570();
                                r570Var.a = this.g;
                                r570Var.a(str3);
                                r570Var.c(str);
                                r570Var.B = i3;
                                r570Var.C = i5;
                                r570Var.d = str2;
                                r570Var.f = i17;
                                r570Var.h = i;
                                if ("audio/ac3".equals(str)) {
                                    r570Var.g = i;
                                }
                                r670 r670Var3 = new r670(r570Var);
                                this.m = r670Var3;
                                this.h.f(r670Var3);
                            }
                            this.n = iX;
                            this.l = (((long) i4) * 1000000) / ((long) this.m.D);
                            rd50Var2.j(0);
                            this.h.b(128, rd50Var2);
                            this.i = (byte) 2;
                            b7 = 2;
                            b5 = 0;
                            b6 = 1;
                        } else {
                            rd50Var = rd50Var;
                        }
                    }
                    i18 = 16;
                }
                break;
            default:
                i150.c(this.h);
                while (rd50Var.n() > 0) {
                    byte b9 = this.i;
                    if (b9 == 0) {
                        j = j2;
                        while (true) {
                            if (rd50Var.n() > 0) {
                                if (this.k) {
                                    int iT2 = rd50Var.t();
                                    this.k = iT2 == 172;
                                    if (iT2 != 64) {
                                        if (iT2 == 65) {
                                            iT2 = 65;
                                        }
                                    }
                                    this.i = (byte) 1;
                                    byte[] bArr3 = rd50Var2.a;
                                    bArr3[0] = -84;
                                    bArr3[1] = iT2 == 65 ? (byte) 65 : (byte) 64;
                                    this.j = 2;
                                } else {
                                    this.k = rd50Var.t() == 172;
                                }
                            }
                        }
                    } else if (b9 != 1) {
                        int iMin3 = Math.min(rd50Var.n(), this.n - this.j);
                        this.h.b(iMin3, rd50Var);
                        int i26 = this.j + iMin3;
                        this.j = i26;
                        if (i26 == this.n) {
                            i150.f(this.o != j2);
                            j = j2;
                            this.h.c(this.o, 1, this.n, 0, null);
                            this.o += this.l;
                            this.i = (byte) 0;
                        }
                    } else {
                        j = j2;
                        byte[] bArr4 = rd50Var2.a;
                        int iMin4 = Math.min(rd50Var.n(), 16 - this.j);
                        rd50Var.f(bArr4, this.j, iMin4);
                        int i27 = this.j + iMin4;
                        this.j = i27;
                        if (i27 == 16) {
                            xb4Var.I(0);
                            t6 t6VarB = nh60.B(xb4Var);
                            int i28 = t6VarB.a;
                            r670 r670Var4 = this.m;
                            if (r670Var4 == null || r670Var4.C != 2 || i28 != r670Var4.D || !"audio/ac4".equals(r670Var4.m)) {
                                r570 r570Var2 = new r570();
                                r570Var2.a = this.g;
                                r570Var2.a(str3);
                                r570Var2.c("audio/ac4");
                                r570Var2.B = 2;
                                r570Var2.C = i28;
                                r570Var2.d = str2;
                                r570Var2.f = i17;
                                r670 r670Var5 = new r670(r570Var2);
                                this.m = r670Var5;
                                this.h.f(r670Var5);
                            }
                            this.n = t6VarB.b;
                            this.l = (((long) t6VarB.c) * 1000000) / ((long) this.m.D);
                            rd50Var2.j(0);
                            this.h.b(16, rd50Var2);
                            this.i = (byte) 2;
                        }
                    }
                    j2 = j;
                }
                break;
        }
    }

    @Override // defpackage.zy30
    public final void h(int i, long j) {
        switch (this.a) {
            case 0:
                this.o = j;
                break;
            default:
                this.o = j;
                break;
        }
    }

    @Override // defpackage.zy30
    public final void i(es30 es30Var, a010 a010Var) {
        switch (this.a) {
            case 0:
                a010Var.c();
                a010Var.d();
                this.g = a010Var.e;
                a010Var.d();
                this.h = es30Var.v(a010Var.d, 1);
                break;
            default:
                a010Var.c();
                a010Var.d();
                this.g = a010Var.e;
                a010Var.d();
                this.h = es30Var.v(a010Var.d, 1);
                break;
        }
    }

    private final void a(boolean z) {
    }

    private final void e(boolean z) {
    }
}
