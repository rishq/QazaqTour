package defpackage;

import java.util.ArrayList;
import kotlin.text.g;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class sdx extends g {
    public static ArrayList D(int i, String str) {
        str.getClass();
        cn1.B(i, i);
        int length = str.length();
        int i2 = 0;
        ArrayList arrayList = new ArrayList((length / i) + (length % i == 0 ? 0 : 1));
        while (i2 >= 0 && i2 < length) {
            int i3 = i2 + i;
            CharSequence charSequenceSubSequence = str.subSequence(i2, (i3 < 0 || i3 > length) ? length : i3);
            charSequenceSubSequence.getClass();
            arrayList.add(charSequenceSubSequence.toString());
            i2 = i3;
        }
        return arrayList;
    }

    public static String E(int i, String str) {
        str.getClass();
        if (i < 0) {
            wg3.l(d6e.h(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(i);
    }

    public static String F(int i, String str) {
        str.getClass();
        if (i < 0) {
            wg3.l(d6e.h(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length() - i;
        if (length < 0) {
            length = 0;
        }
        return J(length, str);
    }

    public static char G(String str) {
        if (str.length() != 0) {
            return str.charAt(0);
        }
        wg3.r("Char sequence is empty.");
        return (char) 0;
    }

    public static char H(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(charSequence.length() - 1);
        }
        wg3.r("Char sequence is empty.");
        return (char) 0;
    }

    public static char I(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            wg3.r("Char sequence is empty.");
            return (char) 0;
        }
        if (length == 1) {
            return str.charAt(0);
        }
        k530.l("Char sequence has more than one element.");
        return (char) 0;
    }

    public static String J(int i, String str) {
        str.getClass();
        if (i < 0) {
            wg3.l(d6e.h(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static String K(int i, String str) {
        str.getClass();
        if (i < 0) {
            wg3.l(d6e.h(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(length - i);
    }
}
