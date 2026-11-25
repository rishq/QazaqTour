package kotlin.text;

import defpackage.d6e;
import defpackage.jz4;
import defpackage.k530;
import defpackage.rm6;
import defpackage.sdx;
import defpackage.w52;
import defpackage.wv8;
import defpackage.xo00;
import defpackage.zlv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"mdx", "ndx", "odx", "pdx", "qdx", "rdx", "kotlin/text/b", "kotlin/text/StringsKt__StringNumberConversionsKt", "kotlin/text/c", "kotlin/text/StringsKt__StringsKt", "kotlin/text/g", "sdx"}, d2 = {}, k = 4, mv = {2, 4, 0}, xi = 49)
public final class StringsKt extends sdx {
    private StringsKt() {
    }

    public static boolean L(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (charSequence2 instanceof String) {
            if (R(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (StringsKt__StringsKt.v(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean M(CharSequence charSequence, char c) {
        charSequence.getClass();
        return Q(charSequence, c, 0, 2) >= 0;
    }

    public static boolean N(CharSequence charSequence, char c) {
        charSequence.getClass();
        return charSequence.length() > 0 && a.b(charSequence.charAt(charSequence.length() - 1), c, false);
    }

    public static boolean O(CharSequence charSequence, String str) {
        charSequence.getClass();
        return charSequence instanceof String ? c.m((String) charSequence, str, false) : StringsKt__StringsKt.z(charSequence, false, charSequence.length() - str.length(), str, 0, str.length());
    }

    public static int P(CharSequence charSequence) {
        charSequence.getClass();
        return charSequence.length() - 1;
    }

    public static int Q(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? StringsKt__StringsKt.w(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int R(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return StringsKt__StringsKt.u(i, charSequence, str, z);
    }

    public static boolean T(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!CharsKt.c(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static int U(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = P(charSequence);
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? StringsKt__StringsKt.x(charSequence, new char[]{c}, i) : ((String) charSequence).lastIndexOf(c, i);
    }

    public static int V(CharSequence charSequence, String str, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = P(charSequence);
        }
        int i3 = i;
        charSequence.getClass();
        str.getClass();
        return !(charSequence instanceof String) ? StringsKt__StringsKt.v(charSequence, str, i3, 0, false, true) : ((String) charSequence).lastIndexOf(str, i3);
    }

    public static String X(String str, int i, char c) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        if (i < 0) {
            k530.l(d6e.h(i, "Desired length ", " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequenceSubSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append(c);
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequenceSubSequence = sb;
        }
        return charSequenceSubSequence.toString();
    }

    public static String Y(CharSequence charSequence, String str) {
        str.getClass();
        return f0(str, charSequence, false) ? str.substring(charSequence.length()) : str;
    }

    public static String Z(String str, String str2) {
        str.getClass();
        return O(str, str2) ? str.substring(0, str.length() - str2.length()) : str;
    }

    public static String a0(String str) {
        str.getClass();
        return (str.length() >= 2 && f0(str, "\"", false) && O(str, "\"")) ? d6e.g(1, 1, str) : str;
    }

    public static List b0(CharSequence charSequence, final char[] cArr) {
        charSequence.getClass();
        byte b = 1;
        if (cArr.length == 1) {
            return StringsKt__StringsKt.B(0, charSequence, String.valueOf(cArr[0]), false);
        }
        StringsKt__StringsKt.A(0);
        rm6 rm6Var = new rm6(new wv8(charSequence, 0, new Function2() { // from class: kotlin.text.d
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                CharSequence charSequence2 = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                charSequence2.getClass();
                int iW = StringsKt__StringsKt.w(charSequence2, cArr, iIntValue, false);
                if (iW < 0) {
                    return null;
                }
                return new Pair(Integer.valueOf(iW), 1);
            }
        }), b);
        ArrayList arrayList = new ArrayList(jz4.q(10, rm6Var));
        Iterator it = rm6Var.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt__StringsKt.C(charSequence, (IntRange) it.next()));
        }
        return arrayList;
    }

    public static xo00 d0(final String str, String[] strArr) {
        str.getClass();
        return zlv.o(StringsKt__StringsKt.y(str, strArr, false, 0), new Function1() { // from class: kotlin.text.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                IntRange intRange = (IntRange) obj;
                intRange.getClass();
                return StringsKt__StringsKt.C(str, intRange);
            }
        });
    }

    public static boolean e0(CharSequence charSequence, int i) {
        return StringsKt__StringsKt.z(charSequence, true, i, "boundary=", 0, 9);
    }

    public static boolean f0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? c.t((String) charSequence, (String) charSequence2, false) : StringsKt__StringsKt.z(charSequence, z, 0, charSequence2, 0, charSequence2.length());
    }

    public static boolean g0(CharSequence charSequence, char c) {
        charSequence.getClass();
        return charSequence.length() > 0 && a.b(charSequence.charAt(0), c, false);
    }

    public static String h0(String str, IntRange intRange) {
        str.getClass();
        intRange.getClass();
        return str.substring(intRange.b, intRange.c + 1);
    }

    public static String i0(char c, String str, String str2) {
        str.getClass();
        str2.getClass();
        int iQ = Q(str, c, 0, 6);
        return iQ == -1 ? str2 : str.substring(iQ + 1, str.length());
    }

    public static String j0(String str, String str2, String str3) {
        d6e.y(str, str2, str3);
        int iR = R(str, str2, 0, false, 6);
        return iR == -1 ? str3 : str.substring(str2.length() + iR, str.length());
    }

    public static String k0(char c, String str, String str2) {
        str.getClass();
        str2.getClass();
        int iU = U(str, c, 0, 6);
        return iU == -1 ? str2 : str.substring(iU + 1, str.length());
    }

    public static String l0(String str, String str2, String str3) {
        d6e.y(str, str2, str3);
        int iV = V(str, str2, 0, 6);
        return iV == -1 ? str3 : str.substring(str2.length() + iV, str.length());
    }

    public static String m0(char c, String str, String str2) {
        str.getClass();
        str2.getClass();
        int iQ = Q(str, c, 0, 6);
        return iQ == -1 ? str2 : str.substring(0, iQ);
    }

    public static String n0(String str, String str2) {
        str.getClass();
        str.getClass();
        int iR = R(str, str2, 0, false, 6);
        return iR == -1 ? str : str.substring(0, iR);
    }

    public static Boolean o0(String str) {
        str.getClass();
        if (Intrinsics.f(str, "true")) {
            return Boolean.TRUE;
        }
        if (Intrinsics.f(str, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static Long p0(int i, String str) {
        boolean z;
        str.getClass();
        CharsKt__CharJVMKt.checkRadix(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        long j = -9223372036854775807L;
        if (cCharAt < '0') {
            z = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z = false;
                i2 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j = Long.MIN_VALUE;
                i2 = 1;
            }
        } else {
            z = false;
        }
        long j2 = 0;
        long j3 = -256204778801521550L;
        while (i2 < length) {
            int iDigit = Character.digit((int) str.charAt(i2), i);
            if (iDigit < 0) {
                return null;
            }
            if (j2 < j3) {
                if (j3 != -256204778801521550L) {
                    return null;
                }
                j3 = j / ((long) i);
                if (j2 < j3) {
                    return null;
                }
            }
            long j4 = j2 * ((long) i);
            long j5 = iDigit;
            if (j4 < j + j5) {
                return null;
            }
            j2 = j4 - j5;
            i2++;
        }
        return z ? Long.valueOf(j2) : Long.valueOf(-j2);
    }

    public static Long q0(String str) {
        str.getClass();
        return p0(10, str);
    }

    public static CharSequence r0(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zC = CharsKt.c(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static String s0(String str, char... cArr) {
        str.getClass();
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zU = w52.u(cArr, str.charAt(!z ? i : length));
            if (z) {
                if (!zU) {
                    break;
                }
                length--;
            } else if (zU) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    public static CharSequence t0(String str) {
        str.getClass();
        int length = str.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i = length - 1;
            if (!CharsKt.c(str.charAt(length))) {
                return str.subSequence(0, length + 1);
            }
            if (i < 0) {
                return "";
            }
            length = i;
        }
    }

    public static String u0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i = length - 1;
            if (!w52.u(cArr, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i;
        }
        return charSequenceSubSequence.toString();
    }

    public static CharSequence v0(String str) {
        str.getClass();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!CharsKt.c(str.charAt(i))) {
                return str.subSequence(i, str.length());
            }
        }
        return "";
    }

    public static String w0(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!w52.u(cArr, str.charAt(i))) {
                charSequenceSubSequence = str.subSequence(i, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }
}
