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
public final class cyg extends gz4 {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cyg(boolean z, byte b) {
        super(z);
        this.r = b;
    }

    public static double[] l(String str) {
        str.getClass();
        return new double[]{Double.valueOf(Double.parseDouble(str)).doubleValue()};
    }

    @Override // defpackage.yol
    public final Object a(Bundle bundle, String str) {
        byte b = this.r;
        bg3 bg3Var = yol.o;
        ArrayList arrayList = null;
        switch (b) {
            case 0:
                bundle.getClass();
                str.getClass();
                if (!bundle.containsKey(str) || x9j.U(bundle, str)) {
                    return null;
                }
                double[] doubleArray = bundle.getDoubleArray(str);
                if (doubleArray != null) {
                    return doubleArray;
                }
                baj.X(str);
                throw null;
            case 1:
                bundle.getClass();
                str.getClass();
                if (!bundle.containsKey(str) || x9j.U(bundle, str)) {
                    return null;
                }
                double[] doubleArray2 = bundle.getDoubleArray(str);
                if (doubleArray2 != null) {
                    return w52.T(doubleArray2);
                }
                baj.X(str);
                throw null;
            case 2:
                bundle.getClass();
                str.getClass();
                if (!bundle.containsKey(str) || x9j.U(bundle, str)) {
                    return null;
                }
                String[] strArrO = x9j.O(bundle, str);
                ArrayList arrayList2 = new ArrayList(strArrO.length);
                for (String str2 : strArrO) {
                    arrayList2.add((String) bg3Var.f(str2));
                }
                return (String[]) arrayList2.toArray(new String[0]);
            default:
                bundle.getClass();
                str.getClass();
                if (bundle.containsKey(str) && !x9j.U(bundle, str)) {
                    List listX = w52.X(x9j.O(bundle, str));
                    arrayList = new ArrayList(jz4.q(10, listX));
                    Iterator it = listX.iterator();
                    while (it.hasNext()) {
                        arrayList.add((String) bg3Var.f((String) it.next()));
                    }
                }
                return arrayList;
        }
    }

    @Override // defpackage.yol
    public final String b() {
        switch (this.r) {
            case 0:
                return "double[]";
            case 1:
                return "List<Double>";
            case 2:
                return "string_nullable[]";
            default:
                return "List<String?>";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yol
    public final Object e(Object obj, String str) {
        byte b = this.r;
        bg3 bg3Var = yol.o;
        switch (b) {
            case 0:
                double[] dArr = (double[]) obj;
                if (dArr == null) {
                    return l(str);
                }
                double[] dArrL = l(str);
                int length = dArr.length;
                double[] dArrCopyOf = Arrays.copyOf(dArr, length + 1);
                System.arraycopy(dArrL, 0, dArrCopyOf, length, 1);
                return dArrCopyOf;
            case 1:
                List list = (List) obj;
                return list != null ? CollectionsKt.s0(list, a.c(Double.valueOf(Double.parseDouble(str)))) : a.c(Double.valueOf(Double.parseDouble(str)));
            case 2:
                String[] strArr = (String[]) obj;
                return strArr != null ? (String[]) t52.p(strArr, new String[]{bg3Var.f(str)}) : new String[]{bg3Var.f(str)};
            default:
                List list2 = (List) obj;
                return list2 != null ? CollectionsKt.s0(list2, a.c(bg3Var.f(str))) : a.c(bg3Var.f(str));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yol
    public final Object f(String str) {
        byte b = this.r;
        bg3 bg3Var = yol.o;
        switch (b) {
            case 0:
                return l(str);
            case 1:
                str.getClass();
                return a.c(Double.valueOf(Double.parseDouble(str)));
            case 2:
                str.getClass();
                return new String[]{bg3Var.f(str)};
            default:
                str.getClass();
                return a.c(bg3Var.f(str));
        }
    }

    @Override // defpackage.yol
    public final void g(Bundle bundle, String str, Object obj) {
        switch (this.r) {
            case 0:
                double[] dArr = (double[]) obj;
                str.getClass();
                if (dArr == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putDoubleArray(str, dArr);
                }
                break;
            case 1:
                List list = (List) obj;
                str.getClass();
                if (list == null) {
                    bundle.putString(str, null);
                } else {
                    bundle.putDoubleArray(str, CollectionsKt.I0(list));
                }
                break;
            case 2:
                String[] strArr = (String[]) obj;
                str.getClass();
                if (strArr == null) {
                    bundle.putString(str, null);
                } else {
                    ArrayList arrayList = new ArrayList(strArr.length);
                    for (String str2 : strArr) {
                        if (str2 == null) {
                            str2 = "null";
                        }
                        arrayList.add(str2);
                    }
                    String[] strArr2 = (String[]) arrayList.toArray(new String[0]);
                    strArr2.getClass();
                    bundle.putStringArray(str, strArr2);
                }
                break;
            default:
                List list2 = (List) obj;
                str.getClass();
                if (list2 == null) {
                    bundle.putString(str, null);
                } else {
                    List<String> list3 = list2;
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, list3));
                    for (String str3 : list3) {
                        if (str3 == null) {
                            str3 = "null";
                        }
                        arrayList2.add(str3);
                    }
                    String[] strArr3 = (String[]) arrayList2.toArray(new String[0]);
                    strArr3.getClass();
                    bundle.putStringArray(str, strArr3);
                }
                break;
        }
    }

    @Override // defpackage.yol
    public final boolean i(Object obj, Object obj2) {
        switch (this.r) {
            case 0:
                double[] dArr = (double[]) obj;
                double[] dArr2 = (double[]) obj2;
                return r52.b(dArr != null ? t52.q(dArr) : null, dArr2 != null ? t52.q(dArr2) : null);
            case 1:
                List list = (List) obj;
                List list2 = (List) obj2;
                return r52.b(list != null ? (Double[]) list.toArray(new Double[0]) : null, list2 != null ? (Double[]) list2.toArray(new Double[0]) : null);
            case 2:
                return r52.b((String[]) obj, (String[]) obj2);
            default:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                return r52.b(list3 != null ? (String[]) list3.toArray(new String[0]) : null, list4 != null ? (String[]) list4.toArray(new String[0]) : null);
        }
    }

    @Override // defpackage.gz4
    public final Object j() {
        switch (this.r) {
            case 0:
                return new double[0];
            case 1:
                return y9a.b;
            case 2:
                return new String[0];
            default:
                return y9a.b;
        }
    }

    @Override // defpackage.gz4
    public final List k(Object obj) {
        List listT;
        String strEncode;
        String strEncode2;
        switch (this.r) {
            case 0:
                double[] dArr = (double[]) obj;
                if (dArr == null || (listT = w52.T(dArr)) == null) {
                    return y9a.b;
                }
                List list = listT;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(String.valueOf(((Number) it.next()).doubleValue()));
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
                    arrayList2.add(String.valueOf(((Number) it2.next()).doubleValue()));
                }
                return arrayList2;
            case 2:
                String[] strArr = (String[]) obj;
                if (strArr == null) {
                    return y9a.b;
                }
                ArrayList arrayList3 = new ArrayList(strArr.length);
                for (String str : strArr) {
                    if (str != null) {
                        strEncode = Uri.encode(str, null);
                        strEncode.getClass();
                    } else {
                        strEncode = "null";
                    }
                    arrayList3.add(strEncode);
                }
                return arrayList3;
            default:
                List list4 = (List) obj;
                if (list4 == null) {
                    return y9a.b;
                }
                List<String> list5 = list4;
                ArrayList arrayList4 = new ArrayList(jz4.q(10, list5));
                for (String str2 : list5) {
                    if (str2 != null) {
                        strEncode2 = Uri.encode(str2, null);
                        strEncode2.getClass();
                    } else {
                        strEncode2 = "null";
                    }
                    arrayList4.add(strEncode2);
                }
                return arrayList4;
        }
    }
}
