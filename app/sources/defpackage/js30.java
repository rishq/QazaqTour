package defpackage;

import com.google.android.gms.internal.ads.zzaz;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class js30 {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final float j;
    public final int k;
    public final String l;
    public final gi40 m;

    public js30(List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f, int i9, String str, gi40 gi40Var) {
        this.a = list;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
        this.j = f;
        this.k = i9;
        this.l = str;
        this.m = gi40Var;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0253  */
    /* JADX WARN: Code duplicated, block: B:117:0x0256  */
    public static js30 a(rd50 rd50Var, boolean z, gi40 gi40Var) {
        boolean z2;
        boolean z3;
        String str;
        int i;
        int i2;
        char c;
        ad2 ad2Var;
        int i3 = 4;
        boolean z4 = true;
        if (z) {
            try {
                rd50Var.k(4);
            } catch (ArrayIndexOutOfBoundsException e) {
                e = e;
                z3 = true;
                if (z3 != z) {
                    str = "HEVC config";
                } else {
                    str = "L-HEVC config";
                }
                throw zzaz.a(e, "Error parsing".concat(str));
            }
        } else {
            try {
                rd50Var.k(21);
            } catch (ArrayIndexOutOfBoundsException e2) {
                e = e2;
                z2 = z4;
                z3 = z2;
                if (z3 != z) {
                    str = "HEVC config";
                } else {
                    str = "L-HEVC config";
                }
                throw zzaz.a(e, "Error parsing".concat(str));
            }
        }
        int iT = rd50Var.t() & 3;
        int iT2 = rd50Var.t();
        int i4 = rd50Var.b;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < iT2; i7++) {
            rd50Var.k(1);
            int iX = rd50Var.x();
            for (int i8 = 0; i8 < iX; i8++) {
                int iX2 = rd50Var.x();
                i6 += iX2 + 4;
                rd50Var.k(iX2);
            }
        }
        rd50Var.j(i4);
        byte[] bArr = new byte[i6];
        gi40 gi40Var2 = gi40Var;
        int i9 = 0;
        float f = 1.0f;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        int i15 = -1;
        int i16 = -1;
        int i17 = -1;
        String strC = null;
        int i18 = 0;
        while (i18 < iT2) {
            int iT3 = rd50Var.t() & 63;
            int iX3 = rd50Var.x();
            z2 = z4;
            int i19 = i5;
            gi40 gi40VarL = gi40Var2;
            while (i19 < iX3) {
                try {
                    int iX4 = rd50Var.x();
                    int i20 = i19;
                    System.arraycopy(cm60.s, i5, bArr, i9, i3);
                    int i21 = i9 + 4;
                    System.arraycopy(rd50Var.a, rd50Var.b, bArr, i21, iX4);
                    int i22 = 32;
                    if (iT3 == 32) {
                        if (i20 == 0) {
                            gi40VarL = cm60.L(bArr, i21, i21 + iX4);
                            i2 = i21;
                            i = iT;
                            c = '?';
                            i5 = 0;
                            i20 = 0;
                        }
                        i9 = i2 + iX4;
                        rd50Var.k(iX4);
                        iT = i;
                        i19 = i20 + 1;
                        i3 = 4;
                    } else {
                        i22 = iT3;
                    }
                    i = iT;
                    int i23 = 8;
                    if (i22 == 33) {
                        if (i20 == 0) {
                            eo50 eo50VarK = cm60.K(bArr, i21, i21 + iX4, gi40VarL);
                            int i24 = eo50VarK.a + 1;
                            int i25 = eo50VarK.c + 8;
                            int i26 = eo50VarK.d + 8;
                            int i27 = eo50VarK.i;
                            i2 = i21;
                            int i28 = eo50VarK.j;
                            int i29 = eo50VarK.k;
                            float f2 = eo50VarK.g;
                            int i30 = eo50VarK.h;
                            sm50 sm50Var = eo50VarK.b;
                            if (sm50Var != null) {
                                strC = i250.c(sm50Var.a, sm50Var.b, sm50Var.c, sm50Var.d, sm50Var.e, sm50Var.f);
                            }
                            i15 = i29;
                            f = f2;
                            i17 = i30;
                            c = '?';
                            i13 = i27;
                            i12 = i26;
                            i14 = i28;
                            i10 = i24;
                            i11 = i25;
                        } else {
                            i2 = i21;
                            c = '?';
                        }
                        i5 = 0;
                    } else {
                        i2 = i21;
                        if (i22 == 39 && i20 == 0) {
                            int i31 = i9 + 6;
                            int i32 = (i2 + iX4) - 1;
                            while (true) {
                                byte b = bArr[i32];
                                if (b != 0) {
                                    if (b == 0) {
                                        c = '?';
                                        ad2Var = null;
                                        break;
                                    }
                                    if (i32 > i31) {
                                        xb4 xb4Var = new xb4(bArr, i31, i32 + 1);
                                        while (true) {
                                            if (xb4Var.B(16)) {
                                                int iR = xb4Var.r(i23);
                                                int i33 = 0;
                                                while (iR == 255) {
                                                    i33 += 255;
                                                    iR = xb4Var.r(i23);
                                                }
                                                int i34 = i33 + iR;
                                                int iR2 = xb4Var.r(i23);
                                                int i35 = 0;
                                                while (iR2 == 255) {
                                                    i35 += 255;
                                                    iR2 = xb4Var.r(8);
                                                }
                                                int i36 = i35 + iR2;
                                                if (i36 != 0) {
                                                    if (xb4Var.B(i36)) {
                                                        if (i34 == 176) {
                                                            int iE = xb4Var.E();
                                                            boolean zD = xb4Var.D();
                                                            int iE2 = zD ? xb4Var.E() : 0;
                                                            int iE3 = xb4Var.E();
                                                            int i37 = -1;
                                                            int i38 = 0;
                                                            while (true) {
                                                                if (i38 > iE3) {
                                                                    c = '?';
                                                                    ad2Var = new ad2(i37, (byte) 9);
                                                                    break;
                                                                }
                                                                int iE4 = xb4Var.E();
                                                                xb4Var.E();
                                                                int i39 = i38;
                                                                int iR3 = xb4Var.r(6);
                                                                c = '?';
                                                                if (iR3 != 63) {
                                                                    xb4Var.r(iR3 == 0 ? Math.max(0, iE - 30) : Math.max(0, (iR3 + iE) - 31));
                                                                    if (zD) {
                                                                        int iR4 = xb4Var.r(6);
                                                                        if (iR4 == 63) {
                                                                            c = '?';
                                                                        } else {
                                                                            xb4Var.r(iR4 == 0 ? Math.max(0, iE2 - 30) : Math.max(0, (iR4 + iE2) - 31));
                                                                        }
                                                                    }
                                                                    if (xb4Var.D()) {
                                                                        xb4Var.A(10);
                                                                    }
                                                                    i38 = i39 + 1;
                                                                    i37 = iE4;
                                                                }
                                                                ad2Var = null;
                                                                break;
                                                            }
                                                        }
                                                        i23 = 8;
                                                    }
                                                }
                                            }
                                            c = '?';
                                            ad2Var = null;
                                            break;
                                        }
                                    }
                                } else if (i32 > i31) {
                                    i32--;
                                }
                                ad2Var = null;
                                c = '?';
                                break;
                            }
                            if (ad2Var != null && gi40VarL != null) {
                                i5 = 0;
                                i16 = ad2Var.c == ((wl50) ((o160) gi40VarL.c).get(0)).b ? 4 : 5;
                            }
                        } else {
                            c = '?';
                        }
                        i5 = 0;
                    }
                    i9 = i2 + iX4;
                    rd50Var.k(iX4);
                    iT = i;
                    i19 = i20 + 1;
                    i3 = 4;
                } catch (ArrayIndexOutOfBoundsException e3) {
                    e = e3;
                    z3 = z2;
                    if (z3 != z) {
                        str = "HEVC config";
                    } else {
                        str = "L-HEVC config";
                    }
                    throw zzaz.a(e, "Error parsing".concat(str));
                }
            }
            i18++;
            gi40Var2 = gi40VarL;
            z4 = z2;
            i3 = 4;
        }
        z2 = z4;
        return new js30(i6 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iT + 1, i10, i11, i12, i13, i14, i15, i16, f, i17, strC, gi40Var2);
    }
}
