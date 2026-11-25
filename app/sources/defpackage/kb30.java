package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kb30 implements mok {
    public final /* synthetic */ tfg a;
    public final /* synthetic */ r03 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ tfg d;

    public kb30(tfg tfgVar, r03 r03Var, int i, tfg tfgVar2) {
        this.a = tfgVar;
        this.b = r03Var;
        this.c = i;
        this.d = tfgVar2;
    }

    @Override // defpackage.mok
    public final nok b(ook ookVar, List list, long j) {
        byte b;
        Function2 ih10Var;
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (true) {
            b = 15;
            if (!it.hasNext()) {
                break;
            }
            arrayList.add(((znk) it.next()).S(e96.b(0, 0, 0, 0, 15)));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = this.a.b.iterator();
        int i = -1;
        int i2 = 0;
        while (true) {
            Integer num = null;
            rnhVar = null;
            rnh rnhVar = null;
            if (!it2.hasNext()) {
                if (arrayList2.isEmpty()) {
                    ih10Var = new ih10((byte) 16);
                } else {
                    r03 r03Var = r03.EvenDistribution;
                    r03 r03Var2 = this.b;
                    int i3 = this.c;
                    if (r03Var2 == r03Var) {
                        cls clsVar = new cls();
                        baj.N(arrayList2, i3, new pu10((byte) 25), new xj00(clsVar, b));
                        Iterator it3 = arrayList2.iterator();
                        if (!it3.hasNext()) {
                            ea20.f();
                            return null;
                        }
                        int i4 = ((rnh) it3.next()).a;
                        while (it3.hasNext()) {
                            int i5 = ((rnh) it3.next()).a;
                            if (i4 < i5) {
                                i4 = i5;
                            }
                        }
                        ih10Var = new y0y(i4, clsVar);
                    } else if (r03Var2 == r03.DropOverlaps) {
                        els elsVar = new els();
                        elsVar.b = jaa.b;
                        baj.N(arrayList2, i3, new f3b(elsVar, (byte) 5), new zar(elsVar, (byte) 1));
                        ih10Var = new zar(elsVar, (byte) 2);
                    } else if (r03Var2 == r03.StartMidEnd) {
                        Iterator it4 = arrayList2.iterator();
                        if (!it4.hasNext()) {
                            ea20.f();
                            return null;
                        }
                        final int i6 = ((rnh) it4.next()).a;
                        while (it4.hasNext()) {
                            int i7 = ((rnh) it4.next()).a;
                            if (i6 > i7) {
                                i6 = i7;
                            }
                        }
                        Iterator it5 = arrayList2.iterator();
                        if (!it5.hasNext()) {
                            ea20.f();
                            return null;
                        }
                        final int i8 = ((rnh) it5.next()).a;
                        while (it5.hasNext()) {
                            int i9 = ((rnh) it5.next()).a;
                            if (i8 < i9) {
                                i8 = i9;
                            }
                        }
                        final int i10 = ((i8 - i6) / 2) + i6;
                        ih10Var = new Function2() { // from class: jb30
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int iIntValue = ((Integer) obj).intValue();
                                return Boolean.valueOf(iIntValue == i6 || iIntValue == i10 || iIntValue == i8);
                            }
                        };
                    } else {
                        ih10Var = new ih10((byte) 15);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                int i11 = 0;
                for (Object obj : arrayList2) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        iz4.p();
                        throw null;
                    }
                    if (((Boolean) ih10Var.invoke(Integer.valueOf(i11), obj)).booleanValue()) {
                        arrayList3.add(obj);
                    }
                    i11 = i12;
                }
                Iterator it6 = arrayList.iterator();
                if (it6.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((jdq) it6.next()).c);
                    loop3: while (true) {
                        num = numValueOf;
                        do {
                            if (!it6.hasNext()) {
                                break loop3;
                            }
                            numValueOf = Integer.valueOf(((jdq) it6.next()).c);
                        } while (num.compareTo(numValueOf) >= 0);
                    }
                }
                return ook.w0(ookVar, b96.h(j), num != null ? num.intValue() : 0, new z320(arrayList3, arrayList, (byte) 14));
            }
            Object next = it2.next();
            int i13 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            long j2 = ((z1o) next).a;
            h13 h13Var = (h13) CollectionsKt.W(i2, this.d);
            if ((h13Var != null ? h13Var.b : null) != null) {
                i++;
                jdq jdqVar = (jdq) CollectionsKt.W(i, arrayList);
                if (jdqVar != null) {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
                    int i14 = jdqVar.b;
                    rnhVar = new rnh(i, (int) (fIntBitsToFloat - (i14 / 2)), i14);
                }
            }
            if (rnhVar != null) {
                arrayList2.add(rnhVar);
            }
            i2 = i13;
        }
    }
}
