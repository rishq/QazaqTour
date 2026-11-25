package defpackage;

import com.google.android.gms.wearable.Asset;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g060 {
    public static c060 a(c060 c060Var) {
        if ((c060Var instanceof f060) || (c060Var instanceof d060)) {
            return c060Var;
        }
        return c060Var instanceof Serializable ? new d060(c060Var) : new f060(c060Var);
    }

    /* JADX WARN: Code duplicated, block: B:88:0x024b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x023e A[SYNTHETIC] */
    public static v370 b(Object obj, ArrayList arrayList) {
        xy60 xy60VarL = v370.l();
        xy60VarL.d(1);
        if (obj == null) {
            xy60VarL.d(14);
            return (v370) xy60VarL.a();
        }
        f270 f270VarQ = c370.q();
        if (obj instanceof String) {
            xy60VarL.d(2);
            f270VarQ.c();
            c370.y((c370) f270VarQ.c, (String) obj);
        } else if (obj instanceof Integer) {
            xy60VarL.d(6);
            int iIntValue = ((Integer) obj).intValue();
            f270VarQ.c();
            c370.t((c370) f270VarQ.c, iIntValue);
        } else if (obj instanceof Long) {
            xy60VarL.d(5);
            long jLongValue = ((Long) obj).longValue();
            f270VarQ.c();
            c370.s((c370) f270VarQ.c, jLongValue);
        } else if (obj instanceof Double) {
            xy60VarL.d(3);
            double dDoubleValue = ((Double) obj).doubleValue();
            f270VarQ.c();
            c370.o((c370) f270VarQ.c, dDoubleValue);
        } else if (obj instanceof Float) {
            xy60VarL.d(4);
            float fFloatValue = ((Float) obj).floatValue();
            f270VarQ.c();
            c370.p((c370) f270VarQ.c, fFloatValue);
        } else if (obj instanceof Boolean) {
            xy60VarL.d(8);
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            f270VarQ.c();
            c370.v((c370) f270VarQ.c, zBooleanValue);
        } else if (obj instanceof Byte) {
            xy60VarL.d(7);
            byte bByteValue = ((Byte) obj).byteValue();
            f270VarQ.c();
            c370.u((c370) f270VarQ.c, bByteValue);
        } else {
            int i = 0;
            if (obj instanceof byte[]) {
                xy60VarL.d(1);
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                re40.l(length, bArr.length);
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArr, 0, bArr2, 0, length);
                rc40 rc40Var = new rc40(bArr2);
                f270VarQ.c();
                c370.r((c370) f270VarQ.c, rc40Var);
            } else if (obj instanceof String[]) {
                xy60VarL.d(11);
                List listAsList = Arrays.asList((String[]) obj);
                f270VarQ.c();
                c370.z((c370) f270VarQ.c, listAsList);
            } else if (obj instanceof long[]) {
                xy60VarL.d(12);
                long[] jArr = (long[]) obj;
                int length2 = jArr.length;
                List d040Var = length2 == 0 ? Collections.EMPTY_LIST : new d040(jArr, 0, length2);
                f270VarQ.c();
                c370.l((c370) f270VarQ.c, d040Var);
            } else if (obj instanceof float[]) {
                xy60VarL.d(15);
                float[] fArr = (float[]) obj;
                int length3 = fArr.length;
                List uy30Var = length3 == 0 ? Collections.EMPTY_LIST : new uy30(0, length3, fArr);
                f270VarQ.c();
                c370.m((c370) f270VarQ.c, uy30Var);
            } else if (obj instanceof Asset) {
                xy60VarL.d(13);
                arrayList.add((Asset) obj);
                long size = arrayList.size() - 1;
                f270VarQ.c();
                c370.n((c370) f270VarQ.c, size);
            } else if (obj instanceof w78) {
                xy60VarL.d(9);
                HashMap map = ((w78) obj).a;
                TreeSet<String> treeSet = new TreeSet(map.keySet());
                t470[] t470VarArr = new t470[treeSet.size()];
                for (String str : treeSet) {
                    nx60 nx60VarL = t470.l();
                    nx60VarL.c();
                    t470.m((t470) nx60VarL.c, str);
                    v370 v370VarB = b(map.get(str), arrayList);
                    nx60VarL.c();
                    t470.n((t470) nx60VarL.c, v370VarB);
                    t470VarArr[i] = (t470) nx60VarL.a();
                    i++;
                }
                List listAsList2 = Arrays.asList(t470VarArr);
                f270VarQ.c();
                c370.w((c370) f270VarQ.c, listAsList2);
            } else {
                if (!(obj instanceof ArrayList)) {
                    k530.m("newFieldValueFromValue: unexpected value ".concat(obj.getClass().getSimpleName()));
                    return null;
                }
                xy60VarL.d(10);
                ArrayList arrayList2 = (ArrayList) obj;
                int size2 = arrayList2.size();
                int iN = 14;
                Object obj2 = null;
                while (i < size2) {
                    Object obj3 = arrayList2.get(i);
                    v370 v370VarB2 = b(obj3, arrayList);
                    if (v370VarB2.n() != 14 && v370VarB2.n() != 2 && v370VarB2.n() != 6 && v370VarB2.n() != 9) {
                        k530.l("The only ArrayList element types supported by DataBundleUtil are String, Integer, Bundle, and null, but this ArrayList contains a ".concat(String.valueOf(obj3.getClass())));
                        return null;
                    }
                    if (iN != 14) {
                        if (v370VarB2.n() == iN) {
                            k530.l(u.j("ArrayList elements must all be of the sameclass, but this one contains a ", String.valueOf(obj2.getClass()), " and a ", String.valueOf(obj3.getClass())));
                            return null;
                        }
                    } else if (v370VarB2.n() != 14) {
                        iN = v370VarB2.n();
                        obj2 = obj3;
                    } else {
                        iN = 14;
                        if (v370VarB2.n() == iN) {
                            k530.l(u.j("ArrayList elements must all be of the sameclass, but this one contains a ", String.valueOf(obj2.getClass()), " and a ", String.valueOf(obj3.getClass())));
                            return null;
                        }
                    }
                    f270VarQ.c();
                    c370.x((c370) f270VarQ.c, v370VarB2);
                    i++;
                }
            }
        }
        xy60VarL.c();
        v370.m((c370) f270VarQ.a(), (v370) xy60VarL.c);
        return (v370) xy60VarL.a();
    }
}
