package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rfn {
    public static final z340 c = new z340((byte) 1);
    public String a;
    public String b;

    public static String a(String str) {
        int i;
        char[] cArr;
        boolean[] zArr = (boolean[]) c.c;
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= zArr.length || !zArr[cCharAt]) {
                int length2 = str.length();
                char[] cArr2 = (char[]) afq.a.get();
                int i3 = 0;
                int length3 = 0;
                while (i2 < length2) {
                    if (i2 >= length2) {
                        wg3.m("Index exceeds specified range");
                        return null;
                    }
                    int i4 = i2 + 1;
                    char cCharAt2 = str.charAt(i2);
                    int codePoint = cCharAt2;
                    if (cCharAt2 >= 55296) {
                        codePoint = cCharAt2;
                        if (cCharAt2 <= 57343) {
                            if (cCharAt2 > 56319) {
                                throw new IllegalArgumentException("Unexpected low surrogate character '" + cCharAt2 + "' with value " + ((int) cCharAt2) + " at index " + i2);
                            }
                            if (i4 == length2) {
                                codePoint = -cCharAt2;
                            } else {
                                char cCharAt3 = str.charAt(i4);
                                if (!Character.isLowSurrogate(cCharAt3)) {
                                    throw new IllegalArgumentException("Expected low surrogate but got char '" + cCharAt3 + "' with value " + ((int) cCharAt3) + " at index " + i4);
                                }
                                codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            }
                        }
                    }
                    if (codePoint < 0) {
                        k530.l("Trailing high surrogate at end of input");
                        return null;
                    }
                    if (codePoint >= zArr.length || !zArr[codePoint]) {
                        char[] cArr3 = z340.d;
                        if (codePoint <= 127) {
                            cArr = new char[]{CoreConstants.PERCENT_CHAR, cArr3[codePoint >>> 4], cArr3[codePoint & 15]};
                            i = 1;
                        } else {
                            i = 1;
                            if (codePoint <= 2047) {
                                cArr = new char[]{CoreConstants.PERCENT_CHAR, cArr3[12 | (codePoint >>> 10)], cArr3[(codePoint >>> 6) & 15], CoreConstants.PERCENT_CHAR, cArr3[((codePoint >>> 4) & 3) | 8], cArr3[codePoint & 15]};
                            } else if (codePoint <= 65535) {
                                cArr = new char[]{CoreConstants.PERCENT_CHAR, 'E', cArr3[codePoint >>> 12], CoreConstants.PERCENT_CHAR, cArr3[((codePoint >>> 10) & 3) | 8], cArr3[(codePoint >>> 6) & 15], CoreConstants.PERCENT_CHAR, cArr3[((codePoint >>> 4) & 3) | 8], cArr3[codePoint & 15]};
                            } else {
                                if (codePoint > 1114111) {
                                    k530.l(fbu.f(codePoint, "Invalid unicode character value "));
                                    return null;
                                }
                                cArr = new char[]{CoreConstants.PERCENT_CHAR, 'F', cArr3[(codePoint >>> 18) & 7], CoreConstants.PERCENT_CHAR, cArr3[((codePoint >>> 16) & 3) | 8], cArr3[(codePoint >>> 12) & 15], CoreConstants.PERCENT_CHAR, cArr3[((codePoint >>> 10) & 3) | 8], cArr3[(codePoint >>> 6) & 15], CoreConstants.PERCENT_CHAR, cArr3[((codePoint >>> 4) & 3) | 8], cArr3[codePoint & 15]};
                            }
                        }
                    } else {
                        i = 1;
                        cArr = null;
                    }
                    int i5 = (Character.isSupplementaryCodePoint(codePoint) ? 2 : i) + i2;
                    if (cArr != null) {
                        int i6 = i2 - i3;
                        int i7 = length3 + i6;
                        int length4 = cArr.length + i7;
                        if (cArr2.length < length4) {
                            char[] cArr4 = new char[((length4 + length2) - i2) + 32];
                            if (length3 > 0) {
                                System.arraycopy(cArr2, 0, cArr4, 0, length3);
                            }
                            cArr2 = cArr4;
                        }
                        if (i6 > 0) {
                            str.getChars(i3, i2, cArr2, length3);
                            length3 = i7;
                        }
                        if (cArr.length > 0) {
                            System.arraycopy(cArr, 0, cArr2, length3, cArr.length);
                            length3 += cArr.length;
                        }
                        i3 = i5;
                    }
                    i2 = i5;
                    while (i2 < length2) {
                        char cCharAt4 = str.charAt(i2);
                        if (cCharAt4 >= zArr.length || !zArr[cCharAt4]) {
                            break;
                        }
                        i2++;
                    }
                }
                int i8 = length2 - i3;
                if (i8 > 0) {
                    int i9 = i8 + length3;
                    if (cArr2.length < i9) {
                        char[] cArr5 = new char[i9];
                        if (length3 > 0) {
                            System.arraycopy(cArr2, 0, cArr5, 0, length3);
                        }
                        cArr2 = cArr5;
                    }
                    str.getChars(i3, length2, cArr2, length3);
                    length3 = i9;
                }
                return new String(cArr2, 0, length3);
            }
            i2++;
        }
        return str;
    }
}
