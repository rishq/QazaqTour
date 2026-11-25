package defpackage;

import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class w52 extends t52 {
    public static int A(Object[] objArr) {
        objArr.getClass();
        return objArr.length - 1;
    }

    public static Integer B(int i, int[] iArr) {
        if (i < 0 || i >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i]);
    }

    public static Object C(int i, Object[] objArr) {
        objArr.getClass();
        if (i < 0 || i >= objArr.length) {
            return null;
        }
        return objArr[i];
    }

    public static int D(Object[] objArr, Object obj) {
        objArr.getClass();
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final void E(Object[] objArr, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, Function1 function1) {
        objArr.getClass();
        sb.append(charSequence2);
        int i = 0;
        for (Object obj : objArr) {
            i++;
            if (i > 1) {
                sb.append(charSequence);
            }
            mdx.a(sb, obj, function1);
        }
        sb.append(charSequence3);
    }

    public static String F(byte[] bArr, String str, fmy fmyVar, int i) {
        String str2 = (i & 2) != 0 ? "" : "[";
        String str3 = (i & 4) == 0 ? "]" : "";
        if ((i & 32) != 0) {
            fmyVar = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) str2);
        int i2 = 0;
        for (byte b : bArr) {
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            if (fmyVar != null) {
                sb.append((CharSequence) fmyVar.invoke(Byte.valueOf(b)));
            } else {
                sb.append((CharSequence) String.valueOf((int) b));
            }
        }
        sb.append((CharSequence) str3);
        return sb.toString();
    }

    public static String G(int[] iArr) {
        iArr.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (int i2 : iArr) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) String.valueOf(i2));
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static String H(Object[] objArr, String str, String str2, String str3, Function1 function1, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 2) != 0 ? "" : str2;
        String str6 = (i & 4) != 0 ? "" : str3;
        if ((i & 32) != 0) {
            function1 = null;
        }
        objArr.getClass();
        StringBuilder sb = new StringBuilder();
        E(objArr, sb, str4, str5, str6, "...", function1);
        return sb.toString();
    }

    public static double I(double[] dArr) {
        if (dArr.length != 0) {
            return dArr[dArr.length - 1];
        }
        wg3.r("Array is empty.");
        return 0.0d;
    }

    public static Object J(Object[] objArr) {
        objArr.getClass();
        if (objArr.length != 0) {
            return objArr[objArr.length - 1];
        }
        wg3.r("Array is empty.");
        return null;
    }

    public static Object K(Object[] objArr) {
        objArr.getClass();
        if (objArr.length == 0) {
            return null;
        }
        return objArr[objArr.length - 1];
    }

    public static char L(char[] cArr) {
        cArr.getClass();
        int length = cArr.length;
        if (length == 0) {
            wg3.r("Array is empty.");
            return (char) 0;
        }
        if (length == 1) {
            return cArr[0];
        }
        k530.l("Array has more than one element.");
        return (char) 0;
    }

    public static Object M(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length == 0) {
            wg3.r("Array is empty.");
            return null;
        }
        if (length == 1) {
            return objArr[0];
        }
        k530.l("Array has more than one element.");
        return null;
    }

    public static Object N(Object[] objArr) {
        objArr.getClass();
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    public static Object[] O(Object[] objArr, IntRange intRange) {
        objArr.getClass();
        intRange.getClass();
        return intRange.isEmpty() ? t52.k(0, 0, objArr) : t52.k(intRange.b, intRange.c + 1, objArr);
    }

    public static List P(Object[] objArr, Comparator comparator) {
        objArr.getClass();
        if (objArr.length != 0) {
            objArr = Arrays.copyOf(objArr, objArr.length);
            if (objArr.length > 1) {
                Arrays.sort(objArr, comparator);
            }
        }
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        return listAsList;
    }

    public static List Q(int i, int[] iArr) {
        iArr.getClass();
        if (i < 0) {
            wg3.l(d6e.h(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return y9a.b;
        }
        if (i >= iArr.length) {
            return V(iArr);
        }
        if (i == 1) {
            return a.c(Integer.valueOf(iArr[0]));
        }
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        for (int i3 : iArr) {
            arrayList.add(Integer.valueOf(i3));
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return arrayList;
    }

    public static List R(int i, Object[] objArr) {
        objArr.getClass();
        if (i < 0) {
            wg3.l(d6e.h(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return y9a.b;
        }
        if (i >= objArr.length) {
            return X(objArr);
        }
        return i == 1 ? a.c(objArr[0]) : t52.c(t52.k(0, i, objArr));
    }

    public static final void S(Object[] objArr, AbstractSet abstractSet) {
        objArr.getClass();
        for (Object obj : objArr) {
            abstractSet.add(obj);
        }
    }

    public static List T(double[] dArr) {
        int length = dArr.length;
        if (length == 0) {
            return y9a.b;
        }
        if (length == 1) {
            return a.c(Double.valueOf(dArr[0]));
        }
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d : dArr) {
            arrayList.add(Double.valueOf(d));
        }
        return arrayList;
    }

    public static List U(float[] fArr) {
        int length = fArr.length;
        if (length == 0) {
            return y9a.b;
        }
        if (length == 1) {
            return a.c(Float.valueOf(fArr[0]));
        }
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f : fArr) {
            arrayList.add(Float.valueOf(f));
        }
        return arrayList;
    }

    public static List V(int[] iArr) {
        iArr.getClass();
        int length = iArr.length;
        if (length == 0) {
            return y9a.b;
        }
        if (length == 1) {
            return a.c(Integer.valueOf(iArr[0]));
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static List W(long[] jArr) {
        int length = jArr.length;
        if (length == 0) {
            return y9a.b;
        }
        if (length == 1) {
            return a.c(Long.valueOf(jArr[0]));
        }
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j : jArr) {
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    public static List X(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length == 0) {
            return y9a.b;
        }
        if (length == 1) {
            return a.c(objArr[0]);
        }
        List listAsList = Arrays.asList(Arrays.copyOf(objArr, objArr.length));
        listAsList.getClass();
        return listAsList;
    }

    public static List Y(boolean[] zArr) {
        int length = zArr.length;
        if (length == 0) {
            return y9a.b;
        }
        if (length == 1) {
            return a.c(Boolean.valueOf(zArr[0]));
        }
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z : zArr) {
            arrayList.add(Boolean.valueOf(z));
        }
        return arrayList;
    }

    public static Set Z(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return jaa.b;
        }
        if (length == 1) {
            return luv.b(Integer.valueOf(iArr[0]));
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(rjk.a(iArr.length));
        for (int i : iArr) {
            linkedHashSet.add(Integer.valueOf(i));
        }
        return linkedHashSet;
    }

    public static Set a0(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        if (length == 0) {
            return jaa.b;
        }
        if (length == 1) {
            return luv.b(objArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(rjk.a(objArr.length));
        S(objArr, linkedHashSet);
        return linkedHashSet;
    }

    public static LinkedHashSet b0(Object[] objArr, ArrayList arrayList) {
        objArr.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet(rjk.a(objArr.length));
        S(objArr, linkedHashSet);
        oz4.w(linkedHashSet, arrayList);
        return linkedHashSet;
    }

    public static u52 c0(Object[] objArr) {
        objArr.getClass();
        byte b = 1;
        return new u52(new de1(objArr, b), b);
    }

    public static ArrayList d0(Iterable iterable, Object[] objArr) {
        objArr.getClass();
        iterable.getClass();
        int length = objArr.length;
        ArrayList arrayList = new ArrayList(Math.min(jz4.q(10, iterable), length));
        int i = 0;
        for (Object obj : iterable) {
            if (i >= length) {
                break;
            }
            arrayList.add(new Pair(objArr[i], obj));
            i++;
        }
        return arrayList;
    }

    public static ArrayList e0(Object[] objArr, Object[] objArr2) {
        objArr.getClass();
        objArr2.getClass();
        int iMin = Math.min(objArr.length, objArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(new Pair(objArr[i], objArr2[i]));
        }
        return arrayList;
    }

    public static Iterable r(Object[] objArr) {
        objArr.getClass();
        return objArr.length == 0 ? y9a.b : new u52(objArr, (byte) 0);
    }

    public static Sequence s(Object[] objArr) {
        objArr.getClass();
        return objArr.length == 0 ? iaa.a : new v52(objArr, (byte) 0);
    }

    public static boolean t(Object obj, Object[] objArr) {
        objArr.getClass();
        return D(objArr, obj) >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0016 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0018 A[RETURN] */
    public static boolean u(char[] cArr, char c) {
        cArr.getClass();
        cArr.getClass();
        int length = cArr.length;
        int i = 0;
        while (i < length) {
            if (c == cArr[i]) {
                if (i >= 0) {
                    return true;
                }
                return false;
            }
            i++;
        }
        i = -1;
        if (i >= 0) {
            return true;
        }
        return false;
    }

    public static ArrayList v(Object[] objArr) {
        objArr.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Object w(Object[] objArr) {
        objArr.getClass();
        if (objArr.length != 0) {
            return objArr[0];
        }
        wg3.r("Array is empty.");
        return null;
    }

    public static Object x(Object[] objArr) {
        objArr.getClass();
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    public static IntRange y(int[] iArr) {
        return new IntRange(0, iArr.length - 1, 1);
    }

    public static int z(long[] jArr) {
        jArr.getClass();
        return jArr.length - 1;
    }
}
