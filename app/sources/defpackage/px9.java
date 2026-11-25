package defpackage;

import com.google.zxing.FormatException;
import java.util.EnumMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class px9 extends q2j {
    public final /* synthetic */ byte d;

    public /* synthetic */ px9(byte b) {
        this.d = b;
    }

    @Override // defpackage.q2j
    public final boolean[] K(String str) {
        boolean[] zArr = null;
        switch (this.d) {
            case 0:
                int length = str.length();
                if (length != 12) {
                    if (length == 13) {
                        try {
                            if (!s610.T(str)) {
                                throw new IllegalArgumentException("Contents do not pass checksum");
                            }
                        } catch (FormatException unused) {
                            k530.l("Illegal contents");
                        }
                    } else {
                        k530.l("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
                    }
                    return zArr;
                }
                try {
                    str = fbu.f(s610.U(str), str);
                } catch (FormatException e) {
                    throw new IllegalArgumentException(e);
                }
                int i = ox9.h[Character.digit(str.charAt(0), 10)];
                zArr = new boolean[95];
                int I = q2j.I(zArr, 0, s610.c, true);
                for (int i2 = 1; i2 <= 6; i2++) {
                    int iDigit = Character.digit(str.charAt(i2), 10);
                    if (((i >> (6 - i2)) & 1) == 1) {
                        iDigit += 10;
                    }
                    I += q2j.I(zArr, I, s610.g[iDigit], false);
                }
                int I2 = q2j.I(zArr, I, s610.d, false) + I;
                for (int i3 = 7; i3 <= 12; i3++) {
                    I2 += q2j.I(zArr, I2, s610.f[Character.digit(str.charAt(i3), 10)], true);
                }
                q2j.I(zArr, I2, s610.c, true);
                return zArr;
            case 1:
                int length2 = str.length();
                if (length2 != 7) {
                    if (length2 == 8) {
                        try {
                            if (!s610.T(str)) {
                                throw new IllegalArgumentException("Contents do not pass checksum");
                            }
                        } catch (FormatException unused2) {
                            k530.l("Illegal contents");
                        }
                    } else {
                        k530.l("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length2)));
                    }
                    return zArr;
                }
                try {
                    str = fbu.f(s610.U(str), str);
                } catch (FormatException e2) {
                    throw new IllegalArgumentException(e2);
                }
                zArr = new boolean[67];
                int I3 = q2j.I(zArr, 0, s610.c, true);
                for (int i4 = 0; i4 <= 3; i4++) {
                    I3 += q2j.I(zArr, I3, s610.f[Character.digit(str.charAt(i4), 10)], false);
                }
                int I4 = q2j.I(zArr, I3, s610.d, false) + I3;
                for (int i5 = 4; i5 <= 7; i5++) {
                    I4 += q2j.I(zArr, I4, s610.f[Character.digit(str.charAt(i5), 10)], true);
                }
                q2j.I(zArr, I4, s610.c, true);
                return zArr;
            default:
                int length3 = str.length();
                if (length3 != 7) {
                    if (length3 == 8) {
                        try {
                            if (!s610.T(str)) {
                                throw new IllegalArgumentException("Contents do not pass checksum");
                            }
                        } catch (FormatException unused3) {
                            k530.l("Illegal contents");
                        }
                    } else {
                        k530.l("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length3)));
                    }
                    return zArr;
                }
                try {
                    str = fbu.f(s610.U(ox9.V(str)), str);
                } catch (FormatException e3) {
                    throw new IllegalArgumentException(e3);
                }
                int iDigit2 = Character.digit(str.charAt(0), 10);
                if (iDigit2 == 0 || iDigit2 == 1) {
                    int i6 = ox9.i[iDigit2][Character.digit(str.charAt(7), 10)];
                    zArr = new boolean[51];
                    int I5 = q2j.I(zArr, 0, s610.c, true);
                    for (int i7 = 1; i7 <= 6; i7++) {
                        int iDigit3 = Character.digit(str.charAt(i7), 10);
                        if (((i6 >> (6 - i7)) & 1) == 1) {
                            iDigit3 += 10;
                        }
                        I5 += q2j.I(zArr, I5, s610.g[iDigit3], false);
                    }
                    q2j.I(zArr, I5, s610.e, false);
                } else {
                    k530.l("Number system must be 0 or 1");
                }
                return zArr;
        }
    }

    @Override // defpackage.q2j
    public final int M() {
        return 9;
    }

    @Override // defpackage.q2j, defpackage.gb30
    public final cc3 k(String str, l13 l13Var, EnumMap enumMap) {
        switch (this.d) {
            case 0:
                if (l13Var == l13.EAN_13) {
                    return super.k(str, l13Var, enumMap);
                }
                k530.l("Can only encode EAN_13, but got ".concat(String.valueOf(l13Var)));
                return null;
            case 1:
                if (l13Var == l13.EAN_8) {
                    return super.k(str, l13Var, enumMap);
                }
                k530.l("Can only encode EAN_8, but got ".concat(String.valueOf(l13Var)));
                return null;
            default:
                if (l13Var == l13.UPC_E) {
                    return super.k(str, l13Var, enumMap);
                }
                k530.l("Can only encode UPC_E, but got ".concat(String.valueOf(l13Var)));
                return null;
        }
    }
}
