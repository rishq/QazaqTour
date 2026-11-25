package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ag3 extends gz4 {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ag3(boolean z, byte b) {
        super(z);
        this.r = b;
    }

    public static float[] l(String str) {
        str.getClass();
        return new float[]{Float.valueOf(Float.parseFloat(str)).floatValue()};
    }

    public static int[] m(String str) {
        str.getClass();
        return new int[]{((Number) yol.b.f(str)).intValue()};
    }

    public static long[] n(String str) {
        str.getClass();
        return new long[]{((Number) yol.f.f(str)).longValue()};
    }

    public static boolean[] o(String str) {
        str.getClass();
        return new boolean[]{((Boolean) yol.l.f(str)).booleanValue()};
    }

    @Override // defpackage.yol
    public final Object a(Bundle bundle, String str) {
        switch (this.r) {
            case 0:
                bundle.getClass();
                str.getClass();
                if (!bundle.containsKey(str) || x9j.U(bundle, str)) {
                    return null;
                }
                boolean[] booleanArray = bundle.getBooleanArray(str);
                if (booleanArray != null) {
                    return booleanArray;
                }
                baj.X(str);
                throw null;
            case 1:
                bundle.getClass();
                str.getClass();
                if (!bundle.containsKey(str) || x9j.U(bundle, str)) {
                    return null;
                }
                boolean[] booleanArray2 = bundle.getBooleanArray(str);
                if (booleanArray2 != null) {
                    return w52.Y(booleanArray2);
                }
                baj.X(str);
                throw null;
            case 2:
                bundle.getClass();
                str.getClass();
                if (!bundle.containsKey(str) || x9j.U(bundle, str)) {
                    return null;
                }
                float[] floatArray = bundle.getFloatArray(str);
                if (floatArray != null) {
                    return floatArray;
                }
                baj.X(str);
                throw null;
            case 3:
                bundle.getClass();
                str.getClass();
                if (!bundle.containsKey(str) || x9j.U(bundle, str)) {
                    return null;
                }
                float[] floatArray2 = bundle.getFloatArray(str);
                if (floatArray2 != null) {
                    return w52.U(floatArray2);
                }
                baj.X(str);
                throw null;
            case 4:
                bundle.getClass();
                str.getClass();
                if (!x9j.v(bundle, str) || x9j.U(bundle, str)) {
                    return null;
                }
                return x9j.H(bundle, str);
            case 5:
                bundle.getClass();
                str.getClass();
                if (!x9j.v(bundle, str) || x9j.U(bundle, str)) {
                    return null;
                }
                return w52.V(x9j.H(bundle, str));
            case 6:
                bundle.getClass();
                str.getClass();
                if (!bundle.containsKey(str) || x9j.U(bundle, str)) {
                    return null;
                }
                long[] longArray = bundle.getLongArray(str);
                if (longArray != null) {
                    return longArray;
                }
                baj.X(str);
                throw null;
            case 7:
                bundle.getClass();
                str.getClass();
                if (!bundle.containsKey(str) || x9j.U(bundle, str)) {
                    return null;
                }
                long[] longArray2 = bundle.getLongArray(str);
                if (longArray2 != null) {
                    return w52.W(longArray2);
                }
                baj.X(str);
                throw null;
            case 8:
                bundle.getClass();
                str.getClass();
                if (!x9j.v(bundle, str) || x9j.U(bundle, str)) {
                    return null;
                }
                return x9j.O(bundle, str);
            default:
                bundle.getClass();
                str.getClass();
                if (!x9j.v(bundle, str) || x9j.U(bundle, str)) {
                    return null;
                }
                return w52.X(x9j.O(bundle, str));
        }
    }

    @Override // defpackage.yol
    public final String b() {
        switch (this.r) {
            case 0:
                return "boolean[]";
            case 1:
                return "List<Boolean>";
            case 2:
                return "float[]";
            case 3:
                return "List<Float>";
            case 4:
                return "integer[]";
            case 5:
                return "List<Int>";
            case 6:
                return "long[]";
            case 7:
                return "List<Long>";
            case 8:
                return "string[]";
            default:
                return "List<String>";
        }
    }

    @Override // defpackage.yol
    public final Object e(Object obj, String str) {
        switch (this.r) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                if (zArr == null) {
                    return o(str);
                }
                boolean[] zArrO = o(str);
                int length = zArr.length;
                boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + 1);
                System.arraycopy(zArrO, 0, zArrCopyOf, length, 1);
                return zArrCopyOf;
            case 1:
                List list = (List) obj;
                bg3 bg3Var = yol.l;
                return list != null ? CollectionsKt.s0(list, a.c(bg3Var.f(str))) : a.c(bg3Var.f(str));
            case 2:
                float[] fArr = (float[]) obj;
                if (fArr == null) {
                    return l(str);
                }
                float[] fArrL = l(str);
                int length2 = fArr.length;
                float[] fArrCopyOf = Arrays.copyOf(fArr, length2 + 1);
                System.arraycopy(fArrL, 0, fArrCopyOf, length2, 1);
                return fArrCopyOf;
            case 3:
                List list2 = (List) obj;
                return list2 != null ? CollectionsKt.s0(list2, a.c(Float.valueOf(Float.parseFloat(str)))) : a.c(Float.valueOf(Float.parseFloat(str)));
            case 4:
                int[] iArr = (int[]) obj;
                int[] iArrM = m(str);
                return iArr != null ? t52.o(iArr, iArrM) : iArrM;
            case 5:
                List list3 = (List) obj;
                bg3 bg3Var2 = yol.b;
                return list3 != null ? CollectionsKt.s0(list3, a.c(bg3Var2.f(str))) : a.c(bg3Var2.f(str));
            case 6:
                long[] jArr = (long[]) obj;
                if (jArr == null) {
                    return n(str);
                }
                long[] jArrN = n(str);
                int length3 = jArr.length;
                long[] jArrCopyOf = Arrays.copyOf(jArr, length3 + 1);
                System.arraycopy(jArrN, 0, jArrCopyOf, length3, 1);
                return jArrCopyOf;
            case 7:
                List list4 = (List) obj;
                bg3 bg3Var3 = yol.f;
                return list4 != null ? CollectionsKt.s0(list4, a.c(bg3Var3.f(str))) : a.c(bg3Var3.f(str));
            case 8:
                String[] strArr = (String[]) obj;
                return strArr != null ? (String[]) t52.p(strArr, new String[]{str}) : new String[]{str};
            default:
                List list5 = (List) obj;
                return list5 != null ? CollectionsKt.s0(list5, a.c(str)) : a.c(str);
        }
    }

    @Override // defpackage.yol
    public final Object f(String str) {
        switch (this.r) {
            case 0:
                return o(str);
            case 1:
                str.getClass();
                return a.c(yol.l.f(str));
            case 2:
                return l(str);
            case 3:
                str.getClass();
                return a.c(Float.valueOf(Float.parseFloat(str)));
            case 4:
                return m(str);
            case 5:
                str.getClass();
                return a.c(yol.b.f(str));
            case 6:
                return n(str);
            case 7:
                str.getClass();
                return a.c(yol.f.f(str));
            case 8:
                str.getClass();
                return new String[]{str};
            default:
                str.getClass();
                return a.c(str);
        }
    }

    @Override // defpackage.yol
    public final void g(Bundle bundle, String str, Object obj) {
        switch (this.r) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                str.getClass();
                if (zArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putBooleanArray(str, zArr);
                }
                break;
            case 1:
                List list = (List) obj;
                str.getClass();
                if (list == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putBooleanArray(str, CollectionsKt.H0(list));
                }
                break;
            case 2:
                float[] fArr = (float[]) obj;
                str.getClass();
                if (fArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putFloatArray(str, fArr);
                }
                break;
            case 3:
                List list2 = (List) obj;
                str.getClass();
                if (list2 == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putFloatArray(str, CollectionsKt.J0(list2));
                }
                break;
            case 4:
                int[] iArr = (int[]) obj;
                str.getClass();
                if (iArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putIntArray(str, iArr);
                }
                break;
            case 5:
                List list3 = (List) obj;
                str.getClass();
                if (list3 != null) {
                    bundle.putIntArray(str, CollectionsKt.L0(list3));
                }
                break;
            case 6:
                long[] jArr = (long[]) obj;
                str.getClass();
                if (jArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putLongArray(str, jArr);
                }
                break;
            case 7:
                List list4 = (List) obj;
                str.getClass();
                if (list4 == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putLongArray(str, CollectionsKt.N0(list4));
                }
                break;
            case 8:
                String[] strArr = (String[]) obj;
                str.getClass();
                if (strArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putStringArray(str, strArr);
                }
                break;
            default:
                List list5 = (List) obj;
                str.getClass();
                if (list5 == null) {
                    bundle.putString(str, null);
                } else {
                    String[] strArr2 = (String[]) list5.toArray(new String[0]);
                    strArr2.getClass();
                    bundle.putStringArray(str, strArr2);
                }
                break;
        }
    }

    @Override // defpackage.yol
    public final boolean i(Object obj, Object obj2) {
        Boolean[] boolArr;
        Float[] fArr;
        Integer[] numArr;
        Long[] lArr;
        int i = 0;
        Object[] objArr = null;
        switch (this.r) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                boolean[] zArr2 = (boolean[]) obj2;
                if (zArr != null) {
                    boolArr = new Boolean[zArr.length];
                    int length = zArr.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        boolArr[i2] = Boolean.valueOf(zArr[i2]);
                    }
                } else {
                    boolArr = null;
                }
                if (zArr2 != null) {
                    objArr = new Boolean[zArr2.length];
                    int length2 = zArr2.length;
                    while (i < length2) {
                        objArr[i] = Boolean.valueOf(zArr2[i]);
                        i++;
                    }
                }
                return r52.b(boolArr, objArr);
            case 1:
                List list = (List) obj;
                List list2 = (List) obj2;
                return r52.b(list != null ? (Boolean[]) list.toArray(new Boolean[0]) : null, list2 != null ? (Boolean[]) list2.toArray(new Boolean[0]) : null);
            case 2:
                float[] fArr2 = (float[]) obj;
                float[] fArr3 = (float[]) obj2;
                if (fArr2 != null) {
                    fArr = new Float[fArr2.length];
                    int length3 = fArr2.length;
                    for (int i3 = 0; i3 < length3; i3++) {
                        fArr[i3] = Float.valueOf(fArr2[i3]);
                    }
                } else {
                    fArr = null;
                }
                if (fArr3 != null) {
                    objArr = new Float[fArr3.length];
                    int length4 = fArr3.length;
                    while (i < length4) {
                        objArr[i] = Float.valueOf(fArr3[i]);
                        i++;
                    }
                }
                return r52.b(fArr, objArr);
            case 3:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                return r52.b(list3 != null ? (Float[]) list3.toArray(new Float[0]) : null, list4 != null ? (Float[]) list4.toArray(new Float[0]) : null);
            case 4:
                int[] iArr = (int[]) obj;
                int[] iArr2 = (int[]) obj2;
                if (iArr != null) {
                    numArr = new Integer[iArr.length];
                    int length5 = iArr.length;
                    for (int i4 = 0; i4 < length5; i4++) {
                        numArr[i4] = Integer.valueOf(iArr[i4]);
                    }
                } else {
                    numArr = null;
                }
                if (iArr2 != null) {
                    objArr = new Integer[iArr2.length];
                    int length6 = iArr2.length;
                    while (i < length6) {
                        objArr[i] = Integer.valueOf(iArr2[i]);
                        i++;
                    }
                }
                return r52.b(numArr, objArr);
            case 5:
                List list5 = (List) obj;
                List list6 = (List) obj2;
                return r52.b(list5 != null ? (Integer[]) list5.toArray(new Integer[0]) : null, list6 != null ? (Integer[]) list6.toArray(new Integer[0]) : null);
            case 6:
                long[] jArr = (long[]) obj;
                long[] jArr2 = (long[]) obj2;
                if (jArr != null) {
                    lArr = new Long[jArr.length];
                    int length7 = jArr.length;
                    for (int i5 = 0; i5 < length7; i5++) {
                        lArr[i5] = Long.valueOf(jArr[i5]);
                    }
                } else {
                    lArr = null;
                }
                if (jArr2 != null) {
                    objArr = new Long[jArr2.length];
                    int length8 = jArr2.length;
                    while (i < length8) {
                        objArr[i] = Long.valueOf(jArr2[i]);
                        i++;
                    }
                }
                return r52.b(lArr, objArr);
            case 7:
                List list7 = (List) obj;
                List list8 = (List) obj2;
                return r52.b(list7 != null ? (Long[]) list7.toArray(new Long[0]) : null, list8 != null ? (Long[]) list8.toArray(new Long[0]) : null);
            case 8:
                return r52.b((String[]) obj, (String[]) obj2);
            default:
                List list9 = (List) obj;
                List list10 = (List) obj2;
                return r52.b(list9 != null ? (String[]) list9.toArray(new String[0]) : null, list10 != null ? (String[]) list10.toArray(new String[0]) : null);
        }
    }

    @Override // defpackage.gz4
    public final Object j() {
        switch (this.r) {
            case 0:
                return new boolean[0];
            case 1:
                return y9a.b;
            case 2:
                return new float[0];
            case 3:
                return y9a.b;
            case 4:
                return new int[0];
            case 5:
                return y9a.b;
            case 6:
                return new long[0];
            case 7:
                return y9a.b;
            case 8:
                return new String[0];
            default:
                return y9a.b;
        }
    }

    @Override // defpackage.gz4
    public final List k(Object obj) {
        List listY;
        List listU;
        List listV;
        List listW;
        switch (this.r) {
            case 0:
                boolean[] zArr = (boolean[]) obj;
                if (zArr == null || (listY = w52.Y(zArr)) == null) {
                    return y9a.b;
                }
                List list = listY;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(String.valueOf(((Boolean) it.next()).booleanValue()));
                }
                return arrayList;
            case 1:
                List list2 = (List) obj;
                if (list2 == null) {
                    return y9a.b;
                }
                List list3 = list2;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list3));
                Iterator it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(String.valueOf(((Boolean) it2.next()).booleanValue()));
                }
                return arrayList2;
            case 2:
                float[] fArr = (float[]) obj;
                if (fArr == null || (listU = w52.U(fArr)) == null) {
                    return y9a.b;
                }
                List list4 = listU;
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list4));
                Iterator it3 = list4.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(String.valueOf(((Number) it3.next()).floatValue()));
                }
                return arrayList3;
            case 3:
                List list5 = (List) obj;
                if (list5 == null) {
                    return y9a.b;
                }
                List list6 = list5;
                ArrayList arrayList4 = new ArrayList(jz4.q(10, list6));
                Iterator it4 = list6.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(String.valueOf(((Number) it4.next()).floatValue()));
                }
                return arrayList4;
            case 4:
                int[] iArr = (int[]) obj;
                if (iArr == null || (listV = w52.V(iArr)) == null) {
                    return y9a.b;
                }
                List list7 = listV;
                ArrayList arrayList5 = new ArrayList(jz4.q(10, list7));
                Iterator it5 = list7.iterator();
                while (it5.hasNext()) {
                    arrayList5.add(String.valueOf(((Number) it5.next()).intValue()));
                }
                return arrayList5;
            case 5:
                List list8 = (List) obj;
                if (list8 == null) {
                    return y9a.b;
                }
                List list9 = list8;
                ArrayList arrayList6 = new ArrayList(jz4.q(10, list9));
                Iterator it6 = list9.iterator();
                while (it6.hasNext()) {
                    arrayList6.add(String.valueOf(((Number) it6.next()).intValue()));
                }
                return arrayList6;
            case 6:
                long[] jArr = (long[]) obj;
                if (jArr == null || (listW = w52.W(jArr)) == null) {
                    return y9a.b;
                }
                List list10 = listW;
                ArrayList arrayList7 = new ArrayList(jz4.q(10, list10));
                Iterator it7 = list10.iterator();
                while (it7.hasNext()) {
                    arrayList7.add(String.valueOf(((Number) it7.next()).longValue()));
                }
                return arrayList7;
            case 7:
                List list11 = (List) obj;
                if (list11 == null) {
                    return y9a.b;
                }
                List list12 = list11;
                ArrayList arrayList8 = new ArrayList(jz4.q(10, list12));
                Iterator it8 = list12.iterator();
                while (it8.hasNext()) {
                    arrayList8.add(String.valueOf(((Number) it8.next()).longValue()));
                }
                return arrayList8;
            case 8:
                String[] strArr = (String[]) obj;
                if (strArr == null) {
                    return y9a.b;
                }
                ArrayList arrayList9 = new ArrayList(strArr.length);
                for (String str : strArr) {
                    str.getClass();
                    String strEncode = Uri.encode(str, null);
                    strEncode.getClass();
                    arrayList9.add(strEncode);
                }
                return arrayList9;
            default:
                List list13 = (List) obj;
                if (list13 == null) {
                    return y9a.b;
                }
                List<String> list14 = list13;
                ArrayList arrayList10 = new ArrayList(jz4.q(10, list14));
                for (String str2 : list14) {
                    str2.getClass();
                    String strEncode2 = Uri.encode(str2, null);
                    strEncode2.getClass();
                    arrayList10.add(strEncode2);
                }
                return arrayList10;
        }
    }
}
