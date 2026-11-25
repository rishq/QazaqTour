package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xsg implements egh {
    public static final xsg a = new xsg();
    public static final i5r b = new i5r("kotlin.time.Instant", e5r.C);

    /* JADX WARN: Code duplicated, block: B:196:0x0463  */
    /* JADX WARN: Code duplicated, block: B:197:0x0479  */
    /* JADX WARN: Instruction removed from duplicated block: B:197:0x0479, please report this as an issue */
    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        usg usgVarL;
        int i2;
        int i3;
        int i4;
        int i5;
        char cCharAt;
        char cCharAt2;
        osg osgVar = osg.d;
        String strB = xh8Var.B();
        strB.getClass();
        if (strB.length() == 0) {
            usgVarL = new ssg("An empty string is not a valid Instant", strB);
        } else {
            char cCharAt3 = strB.charAt(0);
            if (cCharAt3 == '+' || cCharAt3 == '-') {
                i = 1;
            } else {
                i = 0;
                cCharAt3 = ' ';
            }
            int iCharAt = 0;
            int i6 = i;
            while (i6 < strB.length() && '0' <= (cCharAt2 = strB.charAt(i6)) && cCharAt2 < ':') {
                iCharAt = (iCharAt * 10) + (strB.charAt(i6) - '0');
                i6++;
            }
            int i7 = i6 - i;
            if (i7 > 10) {
                usgVarL = fos.M(strB, "Expected at most 10 digits for the year number, got " + i7 + " digits");
            } else if (i7 == 10 && strB.charAt(i) >= '2') {
                usgVarL = fos.M(strB, "Expected at most 9 digits for the year number or year 1000000000, got " + i7 + " digits");
            } else if (i7 < 4) {
                usgVarL = fos.M(strB, "The year number must be padded to 4 digits, got " + i7 + " digits");
            } else if (cCharAt3 == '+' && i7 == 4) {
                usgVarL = fos.M(strB, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
            } else if (cCharAt3 != ' ' || i7 == 4) {
                if (cCharAt3 == '-') {
                    iCharAt = -iCharAt;
                }
                int i8 = i6 + 16;
                if (strB.length() < i8) {
                    usgVarL = fos.M(strB, "The input string is too short");
                } else {
                    ssg ssgVarL = fos.L(strB, "'-'", i6, new cpg((byte) 2));
                    if (ssgVarL != null) {
                        usgVarL = ssgVarL;
                    } else {
                        usgVarL = fos.L(strB, "'-'", i6 + 3, new cpg((byte) 3));
                        if (usgVarL == null && (usgVarL = fos.L(strB, "'T' or 't'", i6 + 6, new cpg((byte) 4))) == null && (usgVarL = fos.L(strB, "':'", i6 + 9, new cpg((byte) 5))) == null && (usgVarL = fos.L(strB, "':'", i6 + 12, new cpg((byte) 6))) == null) {
                            int[] iArr = fos.g;
                            for (int i9 = 0; i9 < 10; i9++) {
                                ssg ssgVarL2 = fos.L(strB, "an ASCII digit", iArr[i9] + i6, new cpg((byte) 7));
                                if (ssgVarL2 != null) {
                                    usgVarL = ssgVarL2;
                                }
                            }
                            int iN = fos.N(i6 + 1, strB);
                            int iN2 = fos.N(i6 + 4, strB);
                            int iN3 = fos.N(i6 + 7, strB);
                            int iN4 = fos.N(i6 + 10, strB);
                            int iN5 = fos.N(i6 + 13, strB);
                            int i10 = i6 + 15;
                            if (strB.charAt(i10) == '.') {
                                i10 = i8;
                                int iCharAt2 = 0;
                                while (i10 < strB.length() && '0' <= (cCharAt = strB.charAt(i10)) && cCharAt < ':') {
                                    iCharAt2 = (iCharAt2 * 10) + (strB.charAt(i10) - '0');
                                    i10++;
                                }
                                int i11 = i10 - i8;
                                if (1 > i11 || i11 >= 10) {
                                    usgVarL = fos.M(strB, "1..9 digits are supported for the fraction of the second, got " + i11 + " digits");
                                } else {
                                    i2 = iCharAt2 * fos.f[9 - i11];
                                }
                            } else {
                                i2 = 0;
                            }
                            if (i10 >= strB.length()) {
                                usgVarL = fos.M(strB, "The UTC offset at the end of the string is missing");
                            } else {
                                char cCharAt4 = strB.charAt(i10);
                                if (cCharAt4 == '+' || cCharAt4 == '-') {
                                    int length = strB.length() - i10;
                                    if (length > 9) {
                                        usgVarL = fos.M(strB, "The UTC offset string \"" + fos.T(16, strB.subSequence(i10, strB.length()).toString()) + "\" is too long");
                                    } else if (length % 3 != 0) {
                                        usgVarL = fos.M(strB, "Invalid UTC offset string \"" + strB.subSequence(i10, strB.length()).toString() + '\"');
                                    } else {
                                        int[] iArr2 = fos.h;
                                        for (int i12 = 0; i12 < 2 && (i5 = iArr2[i12] + i10) < strB.length(); i12++) {
                                            if (strB.charAt(i5) != ':') {
                                                StringBuilder sbO = fbu.o(i5, "Expected ':' at index ", ", got '");
                                                sbO.append(strB.charAt(i5));
                                                sbO.append(CoreConstants.SINGLE_QUOTE_CHAR);
                                                usgVarL = fos.M(strB, sbO.toString());
                                            }
                                        }
                                        int[] iArr3 = fos.i;
                                        int i13 = 0;
                                        while (i13 < 6 && (i4 = iArr3[i13] + i10) < strB.length()) {
                                            char cCharAt5 = strB.charAt(i4);
                                            int[] iArr4 = iArr3;
                                            if ('0' > cCharAt5 || cCharAt5 >= ':') {
                                                StringBuilder sbO2 = fbu.o(i4, "Expected an ASCII digit at index ", ", got '");
                                                sbO2.append(strB.charAt(i4));
                                                sbO2.append(CoreConstants.SINGLE_QUOTE_CHAR);
                                                usgVarL = fos.M(strB, sbO2.toString());
                                            } else {
                                                i13++;
                                                iArr3 = iArr4;
                                            }
                                        }
                                        int iN6 = fos.N(i10 + 1, strB);
                                        int iN7 = length > 3 ? fos.N(i10 + 4, strB) : 0;
                                        int iN8 = length > 6 ? fos.N(i10 + 7, strB) : 0;
                                        if (iN7 > 59) {
                                            usgVarL = fos.M(strB, "Expected offset-minute-of-hour in 0..59, got " + iN7);
                                        } else if (iN8 > 59) {
                                            usgVarL = fos.M(strB, "Expected offset-second-of-minute in 0..59, got " + iN8);
                                        } else if (iN6 <= 17 || (iN6 == 18 && iN7 == 0 && iN8 == 0)) {
                                            i3 = ((iN7 * 60) + (iN6 * 3600) + iN8) * (cCharAt4 == '-' ? -1 : 1);
                                            if (1 <= iN || iN >= 13) {
                                                usgVarL = fos.M(strB, "Expected a month number in 1..12, got " + iN);
                                            } else if (1 > iN2) {
                                                StringBuilder sbS = d6e.s(iN, iCharAt, "Expected a valid day-of-month for month ", " of year ", ", got ");
                                                sbS.append(iN2);
                                                usgVarL = fos.M(strB, sbS.toString());
                                            } else {
                                                int i14 = iCharAt & 3;
                                                if (iN2 > (iN != 2 ? (iN == 4 || iN == 6 || iN == 9 || iN == 11) ? 30 : 31 : i14 == 0 && (iCharAt % 100 != 0 || iCharAt % 400 == 0) ? 29 : 28)) {
                                                    StringBuilder sbS2 = d6e.s(iN, iCharAt, "Expected a valid day-of-month for month ", " of year ", ", got ");
                                                    sbS2.append(iN2);
                                                    usgVarL = fos.M(strB, sbS2.toString());
                                                } else if (iN3 > 23) {
                                                    usgVarL = fos.M(strB, "Expected hour in 0..23, got " + iN3);
                                                } else if (iN4 > 59) {
                                                    usgVarL = fos.M(strB, "Expected minute-of-hour in 0..59, got " + iN4);
                                                } else if (iN5 > 59) {
                                                    usgVarL = fos.M(strB, "Expected second-of-minute in 0..59, got " + iN5);
                                                } else {
                                                    long j = iCharAt;
                                                    long j2 = 365 * j;
                                                    long j3 = (j >= 0 ? ((j + 399) / 400) + (((j + 3) / 4) - ((j + 99) / 100)) + j2 : j2 - ((j / (-400)) + ((j / (-4)) - (j / (-100))))) + ((long) (((iN * 367) - 362) / 12)) + ((long) (iN2 - 1));
                                                    if (iN > 2) {
                                                        j3 = (i14 != 0 || (iCharAt % 100 == 0 && iCharAt % 400 != 0)) ? j3 - 2 : (-1) + j3;
                                                    }
                                                    usgVarL = new tsg((((j3 - 719528) * 86400) + ((long) (((iN4 * 60) + (iN3 * 3600)) + iN5))) - ((long) i3), i2);
                                                }
                                            }
                                        } else {
                                            usgVarL = fos.M(strB, "Expected an offset in -18:00..+18:00, got " + strB.subSequence(i10, strB.length()).toString());
                                        }
                                    }
                                } else if (cCharAt4 == 'Z' || cCharAt4 == 'z') {
                                    int i15 = i10 + 1;
                                    if (strB.length() == i15) {
                                        i3 = 0;
                                        if (1 <= iN) {
                                            usgVarL = fos.M(strB, "Expected a month number in 1..12, got " + iN);
                                        } else {
                                            usgVarL = fos.M(strB, "Expected a month number in 1..12, got " + iN);
                                        }
                                    } else {
                                        usgVarL = fos.M(strB, "Extra text after the instant at position " + i15);
                                    }
                                } else {
                                    usgVarL = fos.M(strB, "Expected the UTC offset at position " + i10 + ", got '" + cCharAt4 + CoreConstants.SINGLE_QUOTE_CHAR);
                                }
                            }
                        }
                    }
                }
            } else {
                usgVarL = fos.M(strB, "A '+' or '-' sign is required for year numbers longer than 4 digits");
            }
        }
        return usgVarL.toInstant();
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return b;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        osg osgVar = (osg) obj;
        osgVar.getClass();
        taaVar.G(osgVar.toString());
    }
}
