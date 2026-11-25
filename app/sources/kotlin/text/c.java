package kotlin.text;

import ch.qos.logback.core.CoreConstants;
import defpackage.d6e;
import defpackage.r3;
import defpackage.v3;
import defpackage.wg3;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class c extends StringsKt__StringNumberConversionsKt {
    public static String h(String str, Locale locale) {
        str.getClass();
        locale.getClass();
        if (str.length() <= 0) {
            return str;
        }
        char cCharAt = str.charAt(0);
        if (!Character.isLowerCase(cCharAt)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char titleCase = Character.toTitleCase(cCharAt);
        if (titleCase != Character.toUpperCase(cCharAt)) {
            sb.append(titleCase);
        } else {
            String upperCase = str.substring(0, 1).toUpperCase(locale);
            upperCase.getClass();
            sb.append(upperCase);
        }
        sb.append(str.substring(1));
        return sb.toString();
    }

    public static String i(char[] cArr, int i, int i2) {
        cArr.getClass();
        r3 r3Var = v3.b;
        int length = cArr.length;
        r3Var.getClass();
        r3.a(i, i2, length);
        return new String(cArr, i, i2 - i);
    }

    public static String j(byte[] bArr) {
        bArr.getClass();
        return new String(bArr, Charsets.UTF_8);
    }

    public static String k(byte[] bArr, int i, int i2) {
        bArr.getClass();
        r3 r3Var = v3.b;
        int length = bArr.length;
        r3Var.getClass();
        r3.a(i, i2, length);
        return new String(bArr, i, i2 - i, Charsets.UTF_8);
    }

    public static byte[] l(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        return bytes;
    }

    public static boolean m(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.endsWith(str2) : str.regionMatches(true, str.length() - str2.length(), str2, 0, str2.length());
    }

    public static boolean n(String str, String str2, boolean z) {
        if (str == null) {
            return str2 == null;
        }
        return !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static boolean o(int i, int i2, int i3, String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static String p(int i, String str) {
        str.getClass();
        if (i < 0) {
            wg3.l(d6e.k("Count 'n' must be non-negative, but was ", i, CoreConstants.DOT));
            return null;
        }
        if (i == 0) {
            return "";
        }
        int i2 = 1;
        if (i == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length != 1) {
            StringBuilder sb = new StringBuilder(str.length() * i);
            if (1 <= i) {
                while (true) {
                    sb.append((CharSequence) str);
                    if (i2 == i) {
                        break;
                    }
                    i2++;
                }
            }
            return sb.toString();
        }
        char cCharAt = str.charAt(0);
        char[] cArr = new char[i];
        for (int i3 = 0; i3 < i; i3++) {
            cArr[i3] = cCharAt;
        }
        return new String(cArr);
    }

    public static String q(String str, String str2, String str3, boolean z) {
        d6e.y(str, str2, str3);
        int i = 0;
        int iU = StringsKt__StringsKt.u(0, str, str2, z);
        if (iU < 0) {
            return str;
        }
        int length = str2.length();
        int i2 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i, iU);
            sb.append(str3);
            i = iU + length;
            if (iU >= str.length()) {
                break;
            }
            iU = StringsKt__StringsKt.u(iU + i2, str, str2, z);
        } while (iU > 0);
        sb.append((CharSequence) str, i, str.length());
        return sb.toString();
    }

    public static String r(String str, char c, char c2) {
        str.getClass();
        String strReplace = str.replace(c, c2);
        strReplace.getClass();
        return strReplace;
    }

    public static boolean s(int i, boolean z, String str, String str2) {
        str.getClass();
        return !z ? str.startsWith(str2, i) : o(i, 0, str2.length(), str, str2, z);
    }

    public static boolean t(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.startsWith(str2) : o(0, 0, str2.length(), str, str2, z);
    }
}
