package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zky implements mok {
    public final boolean a;
    public final float b;
    public final aso c;

    public zky(boolean z, float f, aso asoVar) {
        this.a = z;
        this.b = f;
        this.c = asoVar;
    }

    public static int g(List list, int i, Function2 function2) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        List list2 = list;
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj5 = list.get(i2);
            if (Intrinsics.f(a930.F((znk) obj5), "TextField")) {
                int iIntValue = ((Number) function2.invoke(obj5, Integer.valueOf(i))).intValue();
                int size2 = list2.size();
                int i3 = 0;
                while (true) {
                    obj = null;
                    if (i3 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i3);
                    if (Intrinsics.f(a930.F((znk) obj2), "Label")) {
                        break;
                    }
                    i3++;
                }
                znk znkVar = (znk) obj2;
                int iIntValue2 = znkVar != null ? ((Number) function2.invoke(znkVar, Integer.valueOf(i))).intValue() : 0;
                int size3 = list2.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i4);
                    if (Intrinsics.f(a930.F((znk) obj3), "Trailing")) {
                        break;
                    }
                    i4++;
                }
                znk znkVar2 = (znk) obj3;
                int iIntValue3 = znkVar2 != null ? ((Number) function2.invoke(znkVar2, Integer.valueOf(i))).intValue() : 0;
                int size4 = list2.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i5);
                    if (Intrinsics.f(a930.F((znk) obj4), "Leading")) {
                        break;
                    }
                    i5++;
                }
                znk znkVar3 = (znk) obj4;
                int iIntValue4 = znkVar3 != null ? ((Number) function2.invoke(znkVar3, Integer.valueOf(i))).intValue() : 0;
                int size5 = list2.size();
                for (int i6 = 0; i6 < size5; i6++) {
                    Object obj6 = list.get(i6);
                    if (Intrinsics.f(a930.F((znk) obj6), "Hint")) {
                        obj = obj6;
                        break;
                    }
                }
                znk znkVar4 = (znk) obj;
                return e96.g(Math.max(iIntValue, Math.max(iIntValue2, znkVar4 != null ? ((Number) function2.invoke(znkVar4, Integer.valueOf(i))).intValue() : 0)) + iIntValue4 + iIntValue3, e96.b(0, 0, 0, 0, 15));
            }
        }
        ioi.c("Collection contains no element matching the predicate.");
        lr6.f();
        return 0;
    }

    @Override // defpackage.mok
    public final int a(azg azgVar, List list, int i) {
        return g(list, i, new xhw((byte) 16));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [jdq] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [jdq] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [jdq] */
    /* JADX WARN: Type inference failed for: r9v4 */
    @Override // defpackage.mok
    public final nok b(final ook ookVar, List list, long j) {
        Object obj;
        nok nokVar;
        Object obj2;
        int i;
        final ?? S;
        int i2;
        Object obj3;
        int iZ;
        Object obj4;
        final zky zkyVar = this;
        List list2 = list;
        aso asoVar = zkyVar.c;
        int iN = ookVar.N(asoVar.d());
        int iN2 = ookVar.N(asoVar.a());
        final int iN3 = ookVar.N(2.0f);
        long jA = b96.a(j, 0, 0, 0, 0, 10);
        List list3 = list2;
        int size = list3.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = list2.get(i3);
            if (Intrinsics.f(hzg.x((znk) obj), "Leading")) {
                break;
            }
            i3++;
        }
        znk znkVar = (znk) obj;
        final jdq jdqVarS = znkVar != null ? znkVar.S(jA) : null;
        int i4 = jdqVarS != null ? jdqVarS.b : 0;
        int size2 = list3.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size2) {
                nokVar = null;
                obj2 = null;
                break;
            }
            obj2 = list2.get(i5);
            nokVar = null;
            if (Intrinsics.f(hzg.x((znk) obj2), "Trailing")) {
                break;
            }
            i5++;
        }
        znk znkVar2 = (znk) obj2;
        if (znkVar2 != null) {
            i = 0;
            S = znkVar2.S(e96.j(-i4, jA, 0, 2));
        } else {
            i = 0;
            S = nokVar;
        }
        int i6 = -iN2;
        int i7 = -(i4 + (S != 0 ? S.b : i));
        long jI = e96.i(i7, i6, jA);
        int size3 = list3.size();
        int i8 = i;
        while (true) {
            if (i8 >= size3) {
                i2 = iN2;
                obj3 = nokVar;
                break;
            }
            obj3 = list2.get(i8);
            i2 = iN2;
            if (Intrinsics.f(hzg.x((znk) obj3), "Label")) {
                break;
            }
            i8++;
            iN2 = i2;
        }
        znk znkVar3 = (znk) obj3;
        final ?? S2 = znkVar3 != null ? znkVar3.S(jI) : nokVar;
        if (S2 != 0) {
            iZ = S2.Z(dz.b);
            if (iZ == Integer.MIN_VALUE) {
                iZ = S2.c;
            }
        } else {
            iZ = 0;
        }
        final int iMax = Math.max(iZ, iN);
        long jI2 = e96.i(i7, S2 != 0 ? (i6 - iN3) - iMax : (-iN) - i2, b96.a(j, 0, 0, 0, 0, 11));
        int size4 = list3.size();
        int i9 = 0;
        while (i9 < size4) {
            znk znkVar4 = (znk) list2.get(i9);
            final int i10 = iN;
            if (Intrinsics.f(hzg.x(znkVar4), "TextField")) {
                final jdq jdqVarS2 = znkVar4.S(jI2);
                long jA2 = b96.a(jI2, 0, 0, 0, 0, 14);
                int size5 = list2.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size5) {
                        obj4 = nokVar;
                        break;
                    }
                    obj4 = list2.get(i11);
                    if (Intrinsics.f(hzg.x((znk) obj4), "Hint")) {
                        break;
                    }
                    i11++;
                    list2 = list;
                }
                znk znkVar5 = (znk) obj4;
                final ?? S3 = znkVar5 != null ? znkVar5.S(jA2) : nokVar;
                final int iG = e96.g(Math.max(jdqVarS2.b, Math.max(S2 != 0 ? S2.b : 0, S3 != 0 ? S3.b : 0)) + (jdqVarS != null ? jdqVarS.b : 0) + (S != 0 ? S.b : 0), j);
                final int iP = j740.p(jdqVarS2.c, S2 != 0, iMax, jdqVarS != null ? jdqVarS.c : 0, S != 0 ? S.c : 0, S3 != 0 ? S3.c : 0, j, ookVar.b(), zkyVar.c);
                final int i12 = iZ;
                return ook.w0(ookVar, iG, iP, new Function1() { // from class: yky
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj5) {
                        zky zkyVar2 = zkyVar;
                        boolean z = zkyVar2.a;
                        idq idqVar = (idq) obj5;
                        jdq jdqVar = S2;
                        int i13 = iG;
                        int i14 = iP;
                        jdq jdqVar2 = jdqVarS2;
                        jdq jdqVar3 = S3;
                        jdq jdqVar4 = jdqVarS;
                        jdq jdqVar5 = S;
                        ook ookVar2 = ookVar;
                        if (jdqVar != null) {
                            int i15 = i10 - i12;
                            if (i15 < 0) {
                                i15 = 0;
                            }
                            int i16 = iMax + iN3;
                            float f = zkyVar2.b;
                            float fB = ookVar2.b();
                            if (jdqVar4 != null) {
                                idqVar.r(jdqVar4, 0, Math.round(((i14 - jdqVar4.c) / 2.0f) * 1.0f), 0.0f);
                            }
                            if (jdqVar5 != null) {
                                idqVar.r(jdqVar5, i13 - jdqVar5.b, Math.round(((i14 - jdqVar5.c) / 2.0f) * 1.0f), 0.0f);
                            }
                            int iRound = z ? Math.round(((i14 - jdqVar.c) / 2.0f) * 1.0f) : gmk.b(16.0f * fB);
                            idqVar.r(jdqVar, jdqVar4 != null ? jdqVar4.b : 0, iRound - gmk.b((iRound - i15) * f), 0.0f);
                            idqVar.r(jdqVar2, jdqVar4 != null ? jdqVar4.b : 0, i16, 0.0f);
                            if (jdqVar3 != null) {
                                idqVar.r(jdqVar3, jdqVar4 != null ? jdqVar4.b : 0, i16, 0.0f);
                            }
                        } else {
                            int iB = gmk.b(zkyVar2.c.d() * ookVar2.b());
                            if (jdqVar4 != null) {
                                idqVar.r(jdqVar4, 0, Math.round(((i14 - jdqVar4.c) / 2.0f) * 1.0f), 0.0f);
                            }
                            if (jdqVar5 != null) {
                                idqVar.r(jdqVar5, i13 - jdqVar5.b, Math.round(((i14 - jdqVar5.c) / 2.0f) * 1.0f), 0.0f);
                            }
                            idqVar.r(jdqVar2, jdqVar4 != null ? jdqVar4.b : 0, z ? Math.round(((i14 - jdqVar2.c) / 2.0f) * 1.0f) : iB, 0.0f);
                            if (jdqVar3 != null) {
                                if (z) {
                                    iB = Math.round(((i14 - jdqVar3.c) / 2.0f) * 1.0f);
                                }
                                idqVar.r(jdqVar3, jdqVar4 != null ? jdqVar4.b : 0, iB, 0.0f);
                            }
                        }
                        return Unit.a;
                    }
                });
            }
            iN = i10;
            i9++;
            zkyVar = this;
            list2 = list;
        }
        ioi.c("Collection contains no element matching the predicate.");
        lr6.f();
        return nokVar;
    }

    @Override // defpackage.mok
    public final int c(azg azgVar, List list, int i) {
        return g(list, i, new xhw((byte) 19));
    }

    @Override // defpackage.mok
    public final int d(azg azgVar, List list, int i) {
        return f(azgVar, list, i, new xhw((byte) 18));
    }

    @Override // defpackage.mok
    public final int e(azg azgVar, List list, int i) {
        return f(azgVar, list, i, new xhw((byte) 17));
    }

    public final int f(azg azgVar, List list, int i, Function2 function2) {
        Object obj;
        Object obj2;
        int i2;
        int iIntValue;
        int iU;
        Object obj3;
        int iIntValue2;
        Object obj4;
        List list2 = list;
        int size = list2.size();
        int i3 = 0;
        while (true) {
            obj = null;
            if (i3 >= size) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i3);
            if (Intrinsics.f(a930.F((znk) obj2), "Leading")) {
                break;
            }
            i3++;
        }
        znk znkVar = (znk) obj2;
        if (znkVar != null) {
            i2 = i;
            iU = nh60.u(i2, znkVar.M(Integer.MAX_VALUE));
            iIntValue = ((Number) function2.invoke(znkVar, Integer.valueOf(i2))).intValue();
        } else {
            i2 = i;
            iIntValue = 0;
            iU = i2;
        }
        int size2 = list2.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size2) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i4);
            if (Intrinsics.f(a930.F((znk) obj3), "Trailing")) {
                break;
            }
            i4++;
        }
        znk znkVar2 = (znk) obj3;
        if (znkVar2 != null) {
            iU = nh60.u(iU, znkVar2.M(Integer.MAX_VALUE));
            iIntValue2 = ((Number) function2.invoke(znkVar2, Integer.valueOf(i2))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list2.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size3) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i5);
            if (Intrinsics.f(a930.F((znk) obj4), "Label")) {
                break;
            }
            i5++;
        }
        Object obj5 = (znk) obj4;
        int iIntValue3 = obj5 != null ? ((Number) function2.invoke(obj5, Integer.valueOf(iU))).intValue() : 0;
        int size4 = list2.size();
        for (int i6 = 0; i6 < size4; i6++) {
            Object obj6 = list.get(i6);
            if (Intrinsics.f(a930.F((znk) obj6), "TextField")) {
                int iIntValue4 = ((Number) function2.invoke(obj6, Integer.valueOf(iU))).intValue();
                int size5 = list2.size();
                for (int i7 = 0; i7 < size5; i7++) {
                    Object obj7 = list.get(i7);
                    if (Intrinsics.f(a930.F((znk) obj7), "Hint")) {
                        obj = obj7;
                        break;
                    }
                }
                Object obj8 = (znk) obj;
                return j740.p(iIntValue4, iIntValue3 > 0, iIntValue3, iIntValue, iIntValue2, obj8 != null ? ((Number) function2.invoke(obj8, Integer.valueOf(iU))).intValue() : 0, e96.b(0, 0, 0, 0, 15), azgVar.b(), this.c);
            }
        }
        ioi.c("Collection contains no element matching the predicate.");
        lr6.f();
        return 0;
    }
}
