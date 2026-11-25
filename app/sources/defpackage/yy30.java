package defpackage;

import com.google.android.gms.internal.ads.zzaz;
import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yy30 implements zy30 {
    public final rd50 a;
    public final String c;
    public final int d;
    public String e;
    public xs30 f;
    public int h;
    public int i;
    public long j;
    public r670 k;
    public int l;
    public int m;
    public byte g = 0;
    public long p = -9223372036854775807L;
    public final AtomicInteger b = new AtomicInteger();
    public int n = -1;
    public int o = -1;

    public yy30(String str, int i, int i2) {
        this.a = new rd50(new byte[i2]);
        this.c = str;
        this.d = i;
    }

    public final void a(o0 o0Var) {
        int i = o0Var.a;
        String str = o0Var.c;
        int i2 = o0Var.b;
        if (i == -2147483647 || i2 == -1) {
            return;
        }
        r670 r670Var = this.k;
        if (r670Var != null && i2 == r670Var.C && i == r670Var.D) {
            String str2 = r670Var.m;
            int i3 = vi50.a;
            if (str.equals(str2)) {
                return;
            }
        }
        r670 r670Var2 = this.k;
        r570 r570Var = r670Var2 == null ? new r570() : new r570(r670Var2);
        r570Var.a = this.e;
        r570Var.a("video/mp2t");
        r570Var.c(str);
        r570Var.B = i2;
        r570Var.C = i;
        r570Var.d = this.c;
        r570Var.f = this.d;
        r670 r670Var3 = new r670(r570Var);
        this.k = r670Var3;
        this.f.f(r670Var3);
    }

    @Override // defpackage.zy30
    public final void c() {
        this.g = (byte) 0;
        this.h = 0;
        this.i = 0;
        this.p = -9223372036854775807L;
        this.b.set(0);
    }

    /* JADX WARN: Code duplicated, block: B:189:0x0477  */
    /* JADX WARN: Code duplicated, block: B:192:0x047f  */
    /* JADX WARN: Code duplicated, block: B:194:0x0482 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:195:0x0484  */
    /* JADX WARN: Code duplicated, block: B:198:0x0494  */
    /* JADX WARN: Code duplicated, block: B:200:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:201:0x04b2  */
    @Override // defpackage.zy30
    public final void d(rd50 rd50Var) throws zzaz {
        long jV;
        int i;
        int i2;
        int i3;
        int i4;
        int iV;
        int iV2;
        long jV2;
        int i5;
        int i6;
        int i7;
        byte b;
        boolean z;
        int i8;
        int i9;
        byte b2;
        int i10;
        byte b3;
        int i11;
        int i12;
        byte b4;
        int i13;
        i150.c(this.f);
        while (rd50Var.n() > 0) {
            byte b5 = this.g;
            rd50 rd50Var2 = this.a;
            if (b5 == 0) {
                while (rd50Var.n() > 0) {
                    int i14 = this.i << 8;
                    this.i = i14;
                    int iT = i14 | rd50Var.t();
                    this.i = iT;
                    if (iT == 2147385345 || iT == -25230976 || iT == 536864768 || iT == -14745368) {
                        i13 = 1;
                    } else if (iT == 1683496997 || iT == 622876772) {
                        i13 = 2;
                    } else if (iT == 1078008818 || iT == -233094848) {
                        i13 = 3;
                    } else {
                        i13 = (iT == 1908687592 || iT == -398277519) ? 4 : 0;
                    }
                    this.m = i13;
                    if (i13 != 0) {
                        byte[] bArr = rd50Var2.a;
                        bArr[0] = (byte) ((iT >> 24) & 255);
                        bArr[1] = (byte) ((iT >> 16) & 255);
                        bArr[2] = (byte) ((iT >> 8) & 255);
                        bArr[3] = (byte) (iT & 255);
                        this.h = 4;
                        this.i = 0;
                        if (i13 != 3 && i13 != 4) {
                            if (i13 == 1) {
                                this.g = (byte) 1;
                                break;
                            } else {
                                this.g = (byte) 2;
                                break;
                            }
                        }
                        this.g = (byte) 4;
                        break;
                    }
                }
            } else if (b5 != 1) {
                if (b5 != 2) {
                    int iV3 = -2147483647;
                    int i15 = 8;
                    if (b5 != 3) {
                        if (b5 != 4) {
                            if (b5 != 5) {
                                int iMin = Math.min(rd50Var.n(), this.l - this.h);
                                this.f.b(iMin, rd50Var);
                                int i16 = this.h + iMin;
                                this.h = i16;
                                if (i16 == this.l) {
                                    i150.f(this.p != -9223372036854775807L);
                                    this.f.c(this.p, this.m == 4 ? 0 : 1, this.l, 0, null);
                                    this.p += this.j;
                                    this.g = (byte) 0;
                                }
                            } else if (e(rd50Var, rd50Var2.a, this.o)) {
                                byte[] bArr2 = rd50Var2.a;
                                xb4 xb4VarN = cm60.N(bArr2);
                                int iV4 = xb4VarN.v(32);
                                int iM = cm60.M(xb4VarN, cm60.n);
                                int i17 = iM + 1;
                                char c = iV4 == 1078008818 ? (char) 1 : (char) 0;
                                if (c == 0) {
                                    jV = -9223372036854775807L;
                                } else {
                                    if (!xb4VarN.M()) {
                                        throw zzaz.b("Only supports full channel mask-based audio presentation");
                                    }
                                    int i18 = iM - 1;
                                    int i19 = bArr2[i18] << 8;
                                    int i20 = bArr2[iM] & 255;
                                    int i21 = vi50.a;
                                    char c2 = 65535;
                                    for (int i22 = 0; i22 < i18; i22++) {
                                        byte b6 = bArr2[i22];
                                        int[] iArr = vi50.l;
                                        char c3 = (char) (iArr[(c2 >> '\f') ^ ((b6 & 255) >> 4)] ^ ((char) (c2 << 4)));
                                        c2 = (char) (((char) (c3 << 4)) ^ iArr[(b6 & 15) ^ (c3 >> '\f')]);
                                    }
                                    if ((((char) i19) | i20) != c2) {
                                        throw zzaz.a(null, "CRC check failed");
                                    }
                                    int iV5 = xb4VarN.v(2);
                                    if (iV5 != 0) {
                                        if (iV5 == 1) {
                                            i2 = 480;
                                        } else {
                                            if (iV5 != 2) {
                                                throw zzaz.a(null, "Unsupported base duration index in DTS UHD header: " + iV5);
                                            }
                                            i2 = 384;
                                        }
                                        i = 3;
                                    } else {
                                        i = 3;
                                        i2 = 512;
                                    }
                                    int iV6 = xb4VarN.v(i) + 1;
                                    int iV7 = xb4VarN.v(2);
                                    if (iV7 == 0) {
                                        i3 = 32000;
                                    } else if (iV7 == 1) {
                                        i3 = 44100;
                                    } else {
                                        if (iV7 != 2) {
                                            throw zzaz.a(null, "Unsupported clock rate index in DTS UHD header: " + iV7);
                                        }
                                        i3 = 48000;
                                    }
                                    if (xb4VarN.M()) {
                                        xb4VarN.K(36);
                                    }
                                    iV3 = i3 * (1 << xb4VarN.v(2));
                                    jV = vi50.v(i2 * iV6, 1000000L, i3, RoundingMode.DOWN);
                                }
                                int iM2 = 0;
                                for (char c4 = 0; c4 < c; c4 = 1) {
                                    iM2 += cm60.M(xb4VarN, cm60.o);
                                }
                                for (int i23 = 0; i23 <= 0; i23++) {
                                    AtomicInteger atomicInteger = this.b;
                                    if (c != 0) {
                                        atomicInteger.set(cm60.M(xb4VarN, cm60.p));
                                    }
                                    iM2 += atomicInteger.get() != 0 ? cm60.M(xb4VarN, cm60.q) : 0;
                                }
                                int i24 = i17 + iM2;
                                long j = jV;
                                o0 o0Var = new o0(j, "audio/vnd.dts.uhd;profile=p2", 2, iV3, i24);
                                if (this.m == 3) {
                                    a(o0Var);
                                }
                                this.l = i24;
                                if (j == -9223372036854775807L) {
                                    j = 0;
                                }
                                this.j = j;
                                rd50Var2.j(0);
                                this.f.b(this.o, rd50Var2);
                                this.g = (byte) 6;
                            } else {
                                continue;
                            }
                        } else if (e(rd50Var, rd50Var2.a, 6)) {
                            xb4 xb4VarN2 = cm60.N(rd50Var2.a);
                            xb4VarN2.K(32);
                            int iM3 = cm60.M(xb4VarN2, cm60.r) + 1;
                            this.o = iM3;
                            int i25 = this.h;
                            if (i25 > iM3) {
                                int i26 = i25 - iM3;
                                this.h = i25 - i26;
                                rd50Var.j(rd50Var.b - i26);
                            }
                            this.g = (byte) 5;
                        }
                    } else if (e(rd50Var, rd50Var2.a, this.n)) {
                        xb4 xb4VarN3 = cm60.N(rd50Var2.a);
                        xb4VarN3.K(40);
                        int iV8 = xb4VarN3.v(2);
                        boolean zM = xb4VarN3.M();
                        int i27 = true != zM ? 16 : 20;
                        xb4VarN3.K(true != zM ? 8 : 12);
                        int iV9 = xb4VarN3.v(i27) + 1;
                        boolean zM2 = xb4VarN3.M();
                        if (zM2) {
                            iV = xb4VarN3.v(2);
                            int iV10 = xb4VarN3.v(3) + 1;
                            if (xb4VarN3.M()) {
                                xb4VarN3.K(36);
                            }
                            int iV11 = xb4VarN3.v(3) + 1;
                            int iV12 = xb4VarN3.v(3) + 1;
                            if (iV11 != 1 || iV12 != 1) {
                                throw zzaz.b("Multiple audio presentations or assets not supported");
                            }
                            int i28 = iV8 + 1;
                            int iV13 = xb4VarN3.v(i28);
                            int i29 = 0;
                            while (i29 < i28) {
                                if (((iV13 >> i29) & 1) == 1) {
                                    xb4VarN3.K(i15);
                                }
                                i29++;
                                i15 = 8;
                            }
                            i4 = iV10 * 512;
                            if (xb4VarN3.M()) {
                                xb4VarN3.K(2);
                                int iV14 = (xb4VarN3.v(2) + 1) << 2;
                                int iV15 = xb4VarN3.v(2) + 1;
                                for (int i30 = 0; i30 < iV15; i30++) {
                                    xb4VarN3.K(iV14);
                                }
                            }
                        } else {
                            i4 = 0;
                            iV = -1;
                        }
                        xb4VarN3.K(i27);
                        xb4VarN3.K(12);
                        if (zM2) {
                            if (xb4VarN3.M()) {
                                xb4VarN3.K(4);
                            }
                            if (xb4VarN3.M()) {
                                xb4VarN3.K(24);
                            }
                            if (xb4VarN3.M()) {
                                xb4VarN3.L(xb4VarN3.v(10) + 1);
                            }
                            xb4VarN3.K(5);
                            iV3 = cm60.m[xb4VarN3.v(4)];
                            iV2 = xb4VarN3.v(8) + 1;
                        } else {
                            iV2 = -1;
                        }
                        int i31 = iV3;
                        if (zM2) {
                            if (iV == 0) {
                                i5 = 32000;
                            } else if (iV == 1) {
                                i5 = 44100;
                            } else {
                                if (iV != 2) {
                                    throw zzaz.a(null, "Unsupported reference clock code in DTS HD header: " + iV);
                                }
                                i5 = 48000;
                            }
                            jV2 = vi50.v(i4, 1000000L, i5, RoundingMode.DOWN);
                        } else {
                            jV2 = -9223372036854775807L;
                        }
                        a(new o0(jV2, "audio/vnd.dts.hd;profile=lbr", iV2, i31, iV9));
                        this.l = iV9;
                        this.j = jV2 == -9223372036854775807L ? 0L : jV2;
                        rd50Var2.j(0);
                        this.f.b(this.n, rd50Var2);
                        this.g = (byte) 6;
                    } else {
                        continue;
                    }
                } else if (e(rd50Var, rd50Var2.a, 7)) {
                    xb4 xb4VarN4 = cm60.N(rd50Var2.a);
                    xb4VarN4.K(42);
                    this.n = xb4VarN4.v(true != xb4VarN4.M() ? 8 : 12) + 1;
                    this.g = (byte) 3;
                }
            } else if (e(rd50Var, rd50Var2.a, 18)) {
                byte[] bArr3 = rd50Var2.a;
                if (this.k == null) {
                    String str = this.e;
                    xb4 xb4VarN5 = cm60.N(bArr3);
                    xb4VarN5.K(60);
                    int i32 = cm60.j[xb4VarN5.v(6)];
                    int i33 = cm60.k[xb4VarN5.v(4)];
                    int iV16 = xb4VarN5.v(5);
                    int i34 = iV16 >= 29 ? -1 : (cm60.l[iV16] * 1000) / 2;
                    xb4VarN5.K(10);
                    int i35 = i32 + (xb4VarN5.v(2) > 0 ? 1 : 0);
                    r570 r570Var = new r570();
                    r570Var.a = str;
                    r570Var.a("video/mp2t");
                    r570Var.c("audio/vnd.dts");
                    r570Var.g = i34;
                    r570Var.B = i35;
                    r570Var.C = i33;
                    r570Var.p = null;
                    r570Var.d = this.c;
                    r570Var.f = this.d;
                    r670 r670Var = new r670(r570Var);
                    this.k = r670Var;
                    this.f.f(r670Var);
                }
                byte b7 = bArr3[0];
                if (b7 != -2) {
                    if (b7 == -1) {
                        i11 = (bArr3[7] & 3) << 12;
                        i12 = (bArr3[6] & 255) << 4;
                        b4 = bArr3[9];
                    } else if (b7 != 31) {
                        i6 = (bArr3[5] & 3) << 12;
                        i7 = (bArr3[6] & 255) << 4;
                        b = bArr3[7];
                    } else {
                        i11 = (bArr3[6] & 3) << 12;
                        i12 = (bArr3[7] & 255) << 4;
                        b4 = bArr3[8];
                    }
                    i8 = (i11 | i12 | ((b4 & 60) >> 2)) + 1;
                    z = true;
                    if (z) {
                        i8 = (i8 * 16) / 14;
                    }
                    this.l = i8;
                    if (b7 != -2) {
                        if (b7 != -1) {
                            i9 = (bArr3[4] & 7) << 4;
                            b3 = bArr3[7];
                        } else if (b7 != 31) {
                            i9 = (bArr3[4] & 1) << 6;
                            b2 = bArr3[5];
                        } else {
                            i9 = (bArr3[5] & 7) << 4;
                            b3 = bArr3[6];
                        }
                        i10 = b3 & 60;
                        this.j = dz40.b(vi50.u(this.k.D, (((i10 >> 2) | i9) + 1) * 32));
                        rd50Var2.j(0);
                        this.f.b(18, rd50Var2);
                        this.g = (byte) 6;
                    } else {
                        i9 = (bArr3[5] & 1) << 6;
                        b2 = bArr3[4];
                    }
                    i10 = b2 & 252;
                    this.j = dz40.b(vi50.u(this.k.D, (((i10 >> 2) | i9) + 1) * 32));
                    rd50Var2.j(0);
                    this.f.b(18, rd50Var2);
                    this.g = (byte) 6;
                } else {
                    i6 = (bArr3[4] & 3) << 12;
                    i7 = (bArr3[7] & 255) << 4;
                    b = bArr3[6];
                }
                i8 = (i6 | i7 | ((b & 240) >> 4)) + 1;
                z = false;
                if (z) {
                    i8 = (i8 * 16) / 14;
                }
                this.l = i8;
                if (b7 != -2) {
                    if (b7 != -1) {
                        i9 = (bArr3[4] & 7) << 4;
                        b3 = bArr3[7];
                    } else if (b7 != 31) {
                        i9 = (bArr3[4] & 1) << 6;
                        b2 = bArr3[5];
                    } else {
                        i9 = (bArr3[5] & 7) << 4;
                        b3 = bArr3[6];
                    }
                    i10 = b3 & 60;
                    this.j = dz40.b(vi50.u(this.k.D, (((i10 >> 2) | i9) + 1) * 32));
                    rd50Var2.j(0);
                    this.f.b(18, rd50Var2);
                    this.g = (byte) 6;
                } else {
                    i9 = (bArr3[5] & 1) << 6;
                    b2 = bArr3[4];
                }
                i10 = b2 & 252;
                this.j = dz40.b(vi50.u(this.k.D, (((i10 >> 2) | i9) + 1) * 32));
                rd50Var2.j(0);
                this.f.b(18, rd50Var2);
                this.g = (byte) 6;
            }
        }
    }

    public final boolean e(rd50 rd50Var, byte[] bArr, int i) {
        int iMin = Math.min(rd50Var.n(), i - this.h);
        rd50Var.f(bArr, this.h, iMin);
        int i2 = this.h + iMin;
        this.h = i2;
        return i2 == i;
    }

    @Override // defpackage.zy30
    public final void h(int i, long j) {
        this.p = j;
    }

    @Override // defpackage.zy30
    public final void i(es30 es30Var, a010 a010Var) {
        a010Var.c();
        a010Var.d();
        this.e = a010Var.e;
        a010Var.d();
        this.f = es30Var.v(a010Var.d, 1);
    }

    @Override // defpackage.zy30
    public final void b(boolean z) {
    }
}
