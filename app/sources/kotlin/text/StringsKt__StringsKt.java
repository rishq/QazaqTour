package kotlin.text;

import defpackage.fbu;
import defpackage.ixr;
import defpackage.jz4;
import defpackage.rm6;
import defpackage.w52;
import defpackage.wg3;
import defpackage.wv8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"kotlin-stdlib"}, k = 5, mv = {2, 4, 0}, xi = 49, xs = "kotlin/text/StringsKt")
public class StringsKt__StringsKt extends c {
    public static final void A(int i) {
        if (i >= 0) {
            return;
        }
        wg3.l(fbu.f(i, "Limit must be non-negative, but was "));
    }

    public static final List B(int i, CharSequence charSequence, String str, boolean z) {
        A(i);
        int length = 0;
        int iU = u(0, charSequence, str, z);
        if (iU == -1 || i == 1) {
            return kotlin.collections.a.c(charSequence.toString());
        }
        boolean z2 = i > 0;
        int i2 = 10;
        if (z2 && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        do {
            arrayList.add(charSequence.subSequence(length, iU).toString());
            length = str.length() + iU;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            iU = u(length, charSequence, str, z);
        } while (iU != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static final String C(CharSequence charSequence, IntRange intRange) {
        charSequence.getClass();
        intRange.getClass();
        return charSequence.subSequence(intRange.b, intRange.c + 1).toString();
    }

    public static List split$default(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        charSequence.getClass();
        strArr.getClass();
        byte b = 1;
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() > 0) {
                return B(i, charSequence, str, z);
            }
        }
        rm6 rm6Var = new rm6(y(charSequence, strArr, z, i), b);
        ArrayList arrayList = new ArrayList(jz4.q(10, rm6Var));
        Iterator it = rm6Var.iterator();
        while (it.hasNext()) {
            arrayList.add(C(charSequence, (IntRange) it.next()));
        }
        return arrayList;
    }

    public static final int u(int i, CharSequence charSequence, String str, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? v(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final int v(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        kotlin.ranges.a aVarJ;
        if (z2) {
            int iP = StringsKt.P(charSequence);
            if (i > iP) {
                i = iP;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            aVarJ = ixr.j(i, i2);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i2 > length) {
                i2 = length;
            }
            aVarJ = new IntRange(i, i2, 1);
        }
        int i3 = aVarJ.d;
        int i4 = aVarJ.c;
        int i5 = aVarJ.b;
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            if ((i3 <= 0 || i5 > i4) && (i3 >= 0 || i4 > i5)) {
                return -1;
            }
            int i6 = i5;
            while (true) {
                String str = (String) charSequence2;
                boolean z3 = z;
                if (c.o(0, i6, str.length(), str, (String) charSequence, z3)) {
                    return i6;
                }
                if (i6 == i4) {
                    return -1;
                }
                i6 += i3;
                z = z3;
            }
        } else {
            if ((i3 <= 0 || i5 > i4) && (i3 >= 0 || i4 > i5)) {
                return -1;
            }
            int i7 = i5;
            while (true) {
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                if (z(charSequence4, z, 0, charSequence3, i7, charSequence2.length())) {
                    return i7;
                }
                if (i7 == i4) {
                    return -1;
                }
                i7 += i3;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    public static final int w(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        cArr.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(w52.L(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        int iP = StringsKt.P(charSequence);
        if (i > iP) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (a.b(c, cCharAt, z)) {
                    return i;
                }
            }
            if (i == iP) {
                return -1;
            }
            i++;
        }
    }

    public static final int x(CharSequence charSequence, char[] cArr, int i) {
        charSequence.getClass();
        cArr.getClass();
        if (cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(w52.L(cArr), i);
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            i = length;
        }
        while (-1 < i) {
            char cCharAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (a.b(c, cCharAt, false)) {
                    return i;
                }
            }
            i--;
        }
        return -1;
    }

    public static wv8 y(CharSequence charSequence, String[] strArr, final boolean z, int i) {
        A(i);
        final List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        return new wv8(charSequence, i, new Function2() { // from class: kotlin.text.e
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Object next;
                Pair pair;
                String str;
                Pair pair2;
                Object next2;
                String str2;
                CharSequence charSequence2 = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                charSequence2.getClass();
                List list = listAsList;
                boolean z2 = z;
                if (z2 || list.size() != 1) {
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                    IntRange intRange = new IntRange(iIntValue, charSequence2.length(), 1);
                    boolean z3 = charSequence2 instanceof String;
                    int i2 = intRange.d;
                    int i3 = intRange.c;
                    if (z3) {
                        if ((i2 > 0 && iIntValue <= i3) || (i2 < 0 && i3 <= iIntValue)) {
                            int i4 = iIntValue;
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (!it.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it.next();
                                    str2 = (String) next2;
                                } while (!c.o(0, i4, str2.length(), str2, (String) charSequence2, z2));
                                String str3 = (String) next2;
                                if (str3 != null) {
                                    pair = new Pair(Integer.valueOf(i4), str3);
                                    pair2 = pair;
                                } else if (i4 != i3) {
                                    i4 += i2;
                                }
                            }
                        }
                    } else {
                        if ((i2 > 0 && iIntValue <= i3) || (i2 < 0 && i3 <= iIntValue)) {
                            int i5 = iIntValue;
                            while (true) {
                                Iterator it2 = list.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it2.next();
                                    str = (String) next;
                                } while (!StringsKt__StringsKt.z(str, z2, 0, charSequence2, i5, str.length()));
                                String str4 = (String) next;
                                if (str4 != null) {
                                    pair = new Pair(Integer.valueOf(i5), str4);
                                    pair2 = pair;
                                } else if (i5 != i3) {
                                    i5 += i2;
                                }
                            }
                        }
                    }
                } else {
                    String str5 = (String) CollectionsKt.w0(list);
                    int iR = StringsKt.R(charSequence2, str5, iIntValue, false, 4);
                    pair2 = iR < 0 ? null : new Pair(Integer.valueOf(iR), str5);
                }
                if (pair2 != null) {
                    return new Pair(pair2.b, Integer.valueOf(((String) pair2.c).length()));
                }
                return null;
            }
        });
    }

    public static final boolean z(CharSequence charSequence, boolean z, int i, CharSequence charSequence2, int i2, int i3) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!a.b(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }
}
