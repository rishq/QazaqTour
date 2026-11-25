package defpackage;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class p7g extends q2j {
    public static final int[] e = {1, 1, 1, 1};
    public static final int[] f = {3, 1, 1};
    public static final int[][] g = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};
    public final /* synthetic */ byte d;

    public /* synthetic */ p7g(byte b) {
        this.d = b;
    }

    public static void b0(int[] iArr, int i, boolean[] zArr) {
        int length = iArr.length;
        int i2 = 0;
        while (i2 < length) {
            int i3 = i + 1;
            zArr[i] = iArr[i2] != 0;
            i2++;
            i = i3;
        }
    }

    public static int c0(int i, String str) {
        int iIndexOf = 0;
        int i2 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i2;
            i2++;
            if (i2 > i) {
                i2 = 1;
            }
        }
        return iIndexOf % 47;
    }

    public static bs4 d0(int i, CharSequence charSequence) {
        int length = charSequence.length();
        if (i >= length) {
            return bs4.UNCODABLE;
        }
        char cCharAt = charSequence.charAt(i);
        if (cCharAt == 241) {
            return bs4.FNC_1;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            return bs4.UNCODABLE;
        }
        int i2 = i + 1;
        if (i2 >= length) {
            return bs4.ONE_DIGIT;
        }
        char cCharAt2 = charSequence.charAt(i2);
        return (cCharAt2 < '0' || cCharAt2 > '9') ? bs4.ONE_DIGIT : bs4.TWO_DIGITS;
    }

    public static void e0(int i, int[] iArr) {
        for (int i2 = 0; i2 < 9; i2++) {
            int i3 = 1;
            if (((1 << (8 - i2)) & i) != 0) {
                i3 = 2;
            }
            iArr[i2] = i3;
        }
    }

    public static void f0(int i, int[] iArr) {
        for (int i2 = 0; i2 < 9; i2++) {
            int i3 = 1;
            if (((1 << (8 - i2)) & i) == 0) {
                i3 = 0;
            }
            iArr[i2] = i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0270  */
    /* JADX WARN: Code duplicated, block: B:134:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:66:0x017b  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c0 A[LOOP:4: B:78:0x01be->B:79:0x01c0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x01e1 A[LOOP:5: B:82:0x01df->B:83:0x01e1, LOOP_END] */
    @Override // defpackage.q2j
    public final boolean[] K(String str) {
        char c;
        int i;
        int i2;
        bs4 bs4VarD0;
        int i3;
        int[] iArr;
        int i4;
        int i5;
        boolean[] zArr;
        int[] iArr2;
        int I;
        int i6;
        int i7;
        String string = str;
        char c2 = '`';
        char c3 = ' ';
        int i8 = 9;
        int I2 = 0;
        switch (this.d) {
            case 0:
                int length = string.length();
                if (length % 2 != 0) {
                    k530.l("The length of the input should be even");
                } else {
                    if (length <= 80) {
                        boolean[] zArr2 = new boolean[(length * 9) + 9];
                        int I3 = q2j.I(zArr2, 0, e, true);
                        for (int i9 = 0; i9 < length; i9 += 2) {
                            int iDigit = Character.digit(string.charAt(i9), 10);
                            int iDigit2 = Character.digit(string.charAt(i9 + 1), 10);
                            int[] iArr3 = new int[10];
                            for (int i10 = 0; i10 < 5; i10++) {
                                int i11 = i10 * 2;
                                int[][] iArr4 = g;
                                iArr3[i11] = iArr4[iDigit][i10];
                                iArr3[i11 + 1] = iArr4[iDigit2][i10];
                            }
                            I3 += q2j.I(zArr2, I3, iArr3, true);
                        }
                        q2j.I(zArr2, I3, f, true);
                        return zArr2;
                    }
                    k530.l("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
                }
                return null;
            case 1:
                int[][] iArr5 = zr4.e;
                int length2 = string.length();
                if (length2 <= 0 || length2 > 80) {
                    k530.l("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(length2)));
                } else {
                    for (int i12 = 0; i12 < length2; i12++) {
                        char cCharAt = string.charAt(i12);
                        switch (cCharAt) {
                            case 241:
                            case 242:
                            case 243:
                            case 244:
                                continue;
                                break;
                            default:
                                if (cCharAt > 127) {
                                    k530.l("Bad character in input: ".concat(String.valueOf(cCharAt)));
                                }
                                break;
                        }
                    }
                    ArrayList<int[]> arrayList = new ArrayList();
                    int i13 = 0;
                    int i14 = 0;
                    int i15 = 0;
                    int i16 = 1;
                    while (true) {
                        int i17 = 103;
                        if (i13 >= length2) {
                            arrayList.add(iArr5[i14 % 103]);
                            arrayList.add(iArr5[106]);
                            int i18 = 0;
                            for (int[] iArr6 : arrayList) {
                                for (int i19 : iArr6) {
                                    i18 += i19;
                                }
                            }
                            boolean[] zArr3 = new boolean[i18];
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                I2 += q2j.I(zArr3, I2, (int[]) it.next(), true);
                            }
                            return zArr3;
                        }
                        bs4 bs4VarD1 = d0(i13, string);
                        bs4 bs4Var = bs4.ONE_DIGIT;
                        int iCharAt = 100;
                        if (bs4VarD1 == bs4Var) {
                            c = c3;
                            i2 = 100;
                            i = 96;
                        } else {
                            bs4 bs4Var2 = bs4.UNCODABLE;
                            if (bs4VarD1 != bs4Var2) {
                                c = c3;
                                i = 96;
                                i2 = 99;
                                if (i15 != 99) {
                                    if (i15 == 100) {
                                        bs4 bs4Var3 = bs4.FNC_1;
                                        if (bs4VarD1 != bs4Var3 && (bs4VarD0 = d0(i13 + 2, string)) != bs4Var2 && bs4VarD0 != bs4Var) {
                                            if (bs4VarD0 != bs4Var3) {
                                                int i20 = i13 + 4;
                                                while (true) {
                                                    bs4 bs4VarD2 = d0(i20, string);
                                                    if (bs4VarD2 == bs4.TWO_DIGITS) {
                                                        i20 += 2;
                                                    } else if (bs4VarD2 != bs4.ONE_DIGIT) {
                                                        i2 = 99;
                                                    }
                                                }
                                            } else if (d0(i13 + 3, string) == bs4.TWO_DIGITS) {
                                                i2 = 99;
                                            }
                                        }
                                        i2 = 100;
                                    } else {
                                        if (bs4VarD1 == bs4.FNC_1) {
                                            bs4VarD1 = d0(i13 + 1, string);
                                        }
                                        if (bs4VarD1 == bs4.TWO_DIGITS) {
                                            i2 = 99;
                                        } else {
                                            i2 = 100;
                                        }
                                    }
                                }
                            } else if (i13 >= string.length()) {
                                i3 = 96;
                                c = c3;
                                i = i3;
                                i2 = 100;
                            } else {
                                char cCharAt2 = string.charAt(i13);
                                if (cCharAt2 >= c3) {
                                    if (i15 == 101) {
                                        i3 = 96;
                                        if (cCharAt2 < '`') {
                                        }
                                    } else {
                                        i3 = 96;
                                    }
                                    c = c3;
                                    i = i3;
                                    i2 = 100;
                                } else {
                                    i3 = 96;
                                }
                                c = c3;
                                i = i3;
                                i2 = 101;
                            }
                        }
                        if (i2 == i15) {
                            switch (string.charAt(i13)) {
                                case 241:
                                    iCharAt = 102;
                                    break;
                                case 242:
                                    iCharAt = 97;
                                    break;
                                case 243:
                                    iCharAt = i;
                                    break;
                                case 244:
                                    if (i15 == 101) {
                                        iCharAt = 101;
                                    }
                                    break;
                                default:
                                    if (i15 == 100) {
                                        iCharAt = string.charAt(i13) - ' ';
                                    } else if (i15 != 101) {
                                        iCharAt = Integer.parseInt(string.substring(i13, i13 + 2));
                                        i13++;
                                    } else {
                                        char cCharAt3 = string.charAt(i13);
                                        iCharAt = cCharAt3 - ' ';
                                        if (iCharAt < 0) {
                                            iCharAt = cCharAt3 + '@';
                                        }
                                    }
                                    break;
                            }
                            i13++;
                        } else {
                            if (i15 != 0) {
                                i17 = i2;
                            } else if (i2 == 100) {
                                i17 = SyslogConstants.LOG_AUDIT;
                            } else if (i2 != 101) {
                                i17 = 105;
                            }
                            i15 = i2;
                            iCharAt = i17;
                        }
                        arrayList.add(iArr5[iCharAt]);
                        i14 += iCharAt * i16;
                        if (i13 != 0) {
                            i16++;
                        }
                        c3 = c;
                    }
                }
                return null;
            case 2:
                int[] iArr7 = zr4.f;
                int length3 = string.length();
                if (length3 <= 80) {
                    int i21 = 0;
                    while (i21 < length3) {
                        if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(string.charAt(i21)) < 0) {
                            int length4 = string.length();
                            StringBuilder sb = new StringBuilder();
                            int i22 = 0;
                            while (i22 < length4) {
                                char cCharAt4 = string.charAt(i22);
                                if (cCharAt4 == 0) {
                                    sb.append("%U");
                                } else if (cCharAt4 == ' ') {
                                    sb.append(cCharAt4);
                                } else if (cCharAt4 == '@') {
                                    sb.append("%V");
                                } else if (cCharAt4 == c2) {
                                    sb.append("%W");
                                } else if (cCharAt4 == '-' || cCharAt4 == '.') {
                                    sb.append(cCharAt4);
                                } else if (cCharAt4 <= 26) {
                                    sb.append(CoreConstants.DOLLAR);
                                    sb.append((char) (cCharAt4 + '@'));
                                } else if (cCharAt4 < ' ') {
                                    sb.append(CoreConstants.PERCENT_CHAR);
                                    sb.append((char) (cCharAt4 + '&'));
                                } else if (cCharAt4 <= ',' || cCharAt4 == '/' || cCharAt4 == ':') {
                                    sb.append('/');
                                    sb.append((char) (cCharAt4 + ' '));
                                } else if (cCharAt4 <= '9') {
                                    sb.append(cCharAt4);
                                } else if (cCharAt4 <= '?') {
                                    sb.append(CoreConstants.PERCENT_CHAR);
                                    sb.append((char) (cCharAt4 + 11));
                                } else if (cCharAt4 <= 'Z') {
                                    sb.append(cCharAt4);
                                } else if (cCharAt4 <= '_') {
                                    sb.append(CoreConstants.PERCENT_CHAR);
                                    sb.append((char) (cCharAt4 - 16));
                                } else if (cCharAt4 <= 'z') {
                                    sb.append('+');
                                    sb.append((char) (cCharAt4 - ' '));
                                } else {
                                    if (cCharAt4 > 127) {
                                        throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + string.charAt(i22) + "'");
                                    }
                                    sb.append(CoreConstants.PERCENT_CHAR);
                                    sb.append((char) (cCharAt4 - '+'));
                                }
                                i22++;
                                c2 = '`';
                            }
                            string = sb.toString();
                            length3 = string.length();
                            if (length3 > 80) {
                                k530.l(d6e.h(length3, "Requested contents should be less than 80 digits long, but got ", " (extended full ASCII mode)"));
                            }
                            iArr = new int[9];
                            i4 = length3 + 25;
                            for (i5 = 0; i5 < length3; i5++) {
                                e0(iArr7["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(string.charAt(i5))], iArr);
                                for (i7 = 0; i7 < 9; i7++) {
                                    i4 += iArr[i7];
                                }
                            }
                            zArr = new boolean[i4];
                            e0(148, iArr);
                            int I4 = q2j.I(zArr, 0, iArr, true);
                            iArr2 = new int[]{1};
                            I = q2j.I(zArr, I4, iArr2, false) + I4;
                            for (i6 = 0; i6 < length3; i6++) {
                                e0(iArr7["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(string.charAt(i6))], iArr);
                                int I5 = q2j.I(zArr, I, iArr, true) + I;
                                I = q2j.I(zArr, I5, iArr2, false) + I5;
                            }
                            e0(148, iArr);
                            q2j.I(zArr, I, iArr, true);
                            return zArr;
                        }
                        i21++;
                        c2 = '`';
                    }
                    iArr = new int[9];
                    i4 = length3 + 25;
                    while (i5 < length3) {
                        e0(iArr7["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(string.charAt(i5))], iArr);
                        while (i7 < 9) {
                            i4 += iArr[i7];
                        }
                    }
                    zArr = new boolean[i4];
                    e0(148, iArr);
                    int I6 = q2j.I(zArr, 0, iArr, true);
                    iArr2 = new int[]{1};
                    I = q2j.I(zArr, I6, iArr2, false) + I6;
                    while (i6 < length3) {
                        e0(iArr7["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(string.charAt(i6))], iArr);
                        int I7 = q2j.I(zArr, I, iArr, true) + I;
                        I = q2j.I(zArr, I7, iArr2, false) + I7;
                    }
                    e0(148, iArr);
                    q2j.I(zArr, I, iArr, true);
                    return zArr;
                }
                k530.l("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length3)));
                return null;
            default:
                int[] iArr8 = zr4.g;
                int length5 = string.length();
                if (length5 > 80) {
                    k530.l("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length5)));
                    return null;
                }
                int[] iArr9 = new int[9];
                int length6 = ((string.length() + 4) * 9) + 1;
                f0(iArr8[47], iArr9);
                boolean[] zArr4 = new boolean[length6];
                b0(iArr9, 0, zArr4);
                while (I2 < length5) {
                    f0(iArr8["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(string.charAt(I2))], iArr9);
                    b0(iArr9, i8, zArr4);
                    i8 += 9;
                    I2++;
                }
                int iC0 = c0(20, string);
                f0(iArr8[iC0], iArr9);
                b0(iArr9, i8, zArr4);
                f0(iArr8[c0(15, string + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(iC0))], iArr9);
                b0(iArr9, i8 + 9, zArr4);
                f0(iArr8[47], iArr9);
                b0(iArr9, i8 + 18, zArr4);
                zArr4[i8 + 27] = true;
                return zArr4;
        }
    }

    @Override // defpackage.q2j, defpackage.gb30
    public final cc3 k(String str, l13 l13Var, EnumMap enumMap) {
        switch (this.d) {
            case 0:
                if (l13Var == l13.ITF) {
                    return super.k(str, l13Var, enumMap);
                }
                k530.l("Can only encode ITF, but got ".concat(String.valueOf(l13Var)));
                return null;
            case 1:
                if (l13Var == l13.CODE_128) {
                    return super.k(str, l13Var, enumMap);
                }
                k530.l("Can only encode CODE_128, but got ".concat(String.valueOf(l13Var)));
                return null;
            case 2:
                if (l13Var == l13.CODE_39) {
                    return super.k(str, l13Var, enumMap);
                }
                k530.l("Can only encode CODE_39, but got ".concat(String.valueOf(l13Var)));
                return null;
            default:
                if (l13Var == l13.CODE_93) {
                    return super.k(str, l13Var, enumMap);
                }
                k530.l("Can only encode CODE_93, but got ".concat(String.valueOf(l13Var)));
                return null;
        }
    }
}
