package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class teo implements mok {
    public final Function1 a;
    public final boolean b;
    public final float c;
    public final aso d;

    public teo(Function1 function1, boolean z, float f, aso asoVar) {
        this.a = function1;
        this.b = z;
        this.c = f;
        this.d = asoVar;
    }

    @Override // defpackage.mok
    public final int a(azg azgVar, List list, int i) {
        return g(azgVar, list, i, new gsn((byte) 9));
    }

    @Override // defpackage.mok
    public final nok b(final ook ookVar, List list, long j) {
        Object obj;
        Object obj2;
        Object obj3;
        long jFloatToRawIntBits;
        List list2;
        String str;
        Object obj4;
        final teo teoVar = this;
        aso asoVar = teoVar.d;
        int iN = ookVar.N(asoVar.a());
        long jA = b96.a(j, 0, 0, 0, 0, 10);
        List list3 = list;
        int size = list3.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (Intrinsics.f(hzg.x((znk) obj), "Leading")) {
                break;
            }
            i++;
        }
        znk znkVar = (znk) obj;
        jdq jdqVarS = znkVar != null ? znkVar.S(jA) : null;
        int i2 = jdqVarS != null ? jdqVarS.b : 0;
        int size2 = list3.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i3);
            if (Intrinsics.f(hzg.x((znk) obj2), "Trailing")) {
                break;
            }
            i3++;
        }
        znk znkVar2 = (znk) obj2;
        char c = 2;
        jdq jdqVarS2 = znkVar2 != null ? znkVar2.S(e96.j(-i2, jA, 0, 2)) : null;
        int i4 = i2 + (jdqVarS2 != null ? jdqVarS2.b : 0);
        int iN2 = ookVar.N(asoVar.c(ookVar.getLayoutDirection())) + ookVar.N(asoVar.b(ookVar.getLayoutDirection()));
        int i5 = -i4;
        int i6 = -iN;
        long jI = e96.i(p45.W(i5 - iN2, teoVar.c, -iN2), i6, jA);
        int size3 = list3.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i7);
            char c2 = c;
            if (Intrinsics.f(hzg.x((znk) obj3), "Label")) {
                break;
            }
            i7++;
            c = c2;
        }
        znk znkVar3 = (znk) obj3;
        jdq jdqVarS3 = znkVar3 != null ? znkVar3.S(jI) : null;
        if (jdqVarS3 != null) {
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(jdqVarS3.c)) & 4294967295L) | (((long) Float.floatToRawIntBits(jdqVarS3.b)) << 32);
        } else {
            jFloatToRawIntBits = 0;
        }
        teoVar.a.invoke(new bhw(jFloatToRawIntBits));
        long jA2 = b96.a(e96.i(i5, i6 - Math.max((jdqVarS3 != null ? jdqVarS3.c : 0) / 2, ookVar.N(asoVar.d())), j), 0, 0, 0, 0, 11);
        int size4 = list3.size();
        int i8 = 0;
        while (true) {
            String str2 = "Collection contains no element matching the predicate.";
            if (i8 >= size4) {
                ioi.c("Collection contains no element matching the predicate.");
                lr6.f();
                return null;
            }
            znk znkVar4 = (znk) list.get(i8);
            if (Intrinsics.f(hzg.x(znkVar4), "TextField")) {
                final jdq jdqVarS4 = znkVar4.S(jA2);
                long jA3 = b96.a(jA2, 0, 0, 0, 0, 14);
                List list4 = list;
                int size5 = list4.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size5) {
                        list2 = list4;
                        str = str2;
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i9);
                    list2 = list4;
                    str = str2;
                    if (Intrinsics.f(hzg.x((znk) obj4), "Hint")) {
                        break;
                    }
                    i9++;
                    list4 = list2;
                    str2 = str;
                }
                znk znkVar5 = (znk) obj4;
                final jdq jdqVarS5 = znkVar5 != null ? znkVar5.S(jA3) : null;
                final jdq jdqVar = jdqVarS2;
                final int iD = reo.d(jdqVarS != null ? jdqVarS.b : 0, jdqVarS2 != null ? jdqVarS2.b : 0, jdqVarS4.b, jdqVarS3 != null ? jdqVarS3.b : 0, jdqVarS5 != null ? jdqVarS5.b : 0, teoVar.c, j, ookVar.b(), teoVar.d);
                final int iC = reo.c(jdqVarS != null ? jdqVarS.c : 0, jdqVar != null ? jdqVar.c : 0, jdqVarS4.c, jdqVarS3 != null ? jdqVarS3.c : 0, jdqVarS5 != null ? jdqVarS5.c : 0, teoVar.c, j, ookVar.b(), teoVar.d);
                int size6 = list2.size();
                int i10 = 0;
                while (i10 < size6) {
                    znk znkVar6 = (znk) list.get(i10);
                    if (Intrinsics.f(hzg.x(znkVar6), "border")) {
                        final jdq jdqVarS6 = znkVar6.S(e96.a(iD != Integer.MAX_VALUE ? iD : 0, iD, iC != Integer.MAX_VALUE ? iC : 0, iC));
                        final jdq jdqVar2 = jdqVarS;
                        final jdq jdqVar3 = jdqVarS3;
                        return ook.w0(ookVar, iD, iC, new Function1() { // from class: seo
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                float f;
                                idq idqVar = (idq) obj5;
                                teo teoVar2 = teoVar;
                                float f2 = teoVar2.c;
                                boolean z = teoVar2.b;
                                ook ookVar2 = ookVar;
                                float fB = ookVar2.b();
                                huh layoutDirection = ookVar2.getLayoutDirection();
                                aso asoVar2 = teoVar2.d;
                                int i11 = reo.a;
                                int iB = gmk.b(asoVar2.d() * fB);
                                int iB2 = gmk.b(ut3.Z(asoVar2, layoutDirection) * fB);
                                float f3 = 12.0f * fB;
                                int i12 = iC;
                                jdq jdqVar4 = jdqVar2;
                                if (jdqVar4 != null) {
                                    idqVar.r(jdqVar4, 0, Math.round(((i12 - jdqVar4.c) / 2.0f) * 1.0f), 0.0f);
                                }
                                jdq jdqVar5 = jdqVar;
                                if (jdqVar5 != null) {
                                    idqVar.r(jdqVar5, iD - jdqVar5.b, Math.round(((i12 - jdqVar5.c) / 2.0f) * 1.0f), 0.0f);
                                }
                                jdq jdqVar6 = jdqVar3;
                                if (jdqVar6 != null) {
                                    int iW = p45.W(z ? Math.round(((i12 - jdqVar6.c) / 2.0f) * 1.0f) : iB, f2, -(jdqVar6.c / 2));
                                    if (jdqVar4 == null) {
                                        f = 0.0f;
                                    } else {
                                        f = (1.0f - f2) * (jdqVar4.b - f3);
                                    }
                                    idqVar.r(jdqVar6, gmk.b(f) + iB2, iW, 0.0f);
                                }
                                jdq jdqVar7 = jdqVarS4;
                                idqVar.r(jdqVar7, jdqVar4 != null ? jdqVar4.b : 0, Math.max(z ? Math.round(((i12 - jdqVar7.c) / 2.0f) * 1.0f) : iB, (jdqVar6 != null ? jdqVar6.c : 0) / 2), 0.0f);
                                jdq jdqVar8 = jdqVarS5;
                                if (jdqVar8 != null) {
                                    if (z) {
                                        iB = Math.round(((i12 - jdqVar8.c) / 2.0f) * 1.0f);
                                    }
                                    idqVar.r(jdqVar8, jdqVar4 != null ? jdqVar4.b : 0, Math.max(iB, (jdqVar6 != null ? jdqVar6.c : 0) / 2), 0.0f);
                                }
                                idq.n(idqVar, jdqVarS6, 0L);
                                return Unit.a;
                            }
                        });
                    }
                    i10++;
                    jdqVarS = jdqVarS;
                    jdqVarS3 = jdqVarS3;
                    teoVar = this;
                    jdqVar = jdqVar;
                }
                ioi.c(str);
                lr6.f();
                return null;
            }
            i8++;
            jdqVarS = jdqVarS;
            jdqVarS3 = jdqVarS3;
            teoVar = this;
            jA2 = jA2;
        }
    }

    @Override // defpackage.mok
    public final int c(azg azgVar, List list, int i) {
        return g(azgVar, list, i, new gsn((byte) 10));
    }

    @Override // defpackage.mok
    public final int d(azg azgVar, List list, int i) {
        return f(azgVar, list, i, new gsn((byte) 11));
    }

    @Override // defpackage.mok
    public final int e(azg azgVar, List list, int i) {
        return f(azgVar, list, i, new gsn((byte) 8));
    }

    public final int f(azg azgVar, List list, int i, Function2 function2) {
        Object obj;
        Object obj2;
        int iU;
        int iIntValue;
        Object obj3;
        int iIntValue2;
        Object obj4;
        List list2 = list;
        int size = list2.size();
        int i2 = 0;
        while (true) {
            obj = null;
            if (i2 >= size) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i2);
            if (Intrinsics.f(a930.F((znk) obj2), "Leading")) {
                break;
            }
            i2++;
        }
        znk znkVar = (znk) obj2;
        if (znkVar != null) {
            iU = nh60.u(i, znkVar.M(Integer.MAX_VALUE));
            iIntValue = ((Number) function2.invoke(znkVar, Integer.valueOf(i))).intValue();
        } else {
            iU = i;
            iIntValue = 0;
        }
        int size2 = list2.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i3);
            if (Intrinsics.f(a930.F((znk) obj3), "Trailing")) {
                break;
            }
            i3++;
        }
        znk znkVar2 = (znk) obj3;
        if (znkVar2 != null) {
            iU = nh60.u(iU, znkVar2.M(Integer.MAX_VALUE));
            iIntValue2 = ((Number) function2.invoke(znkVar2, Integer.valueOf(i))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list2.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i4);
            if (Intrinsics.f(a930.F((znk) obj4), "Label")) {
                break;
            }
            i4++;
        }
        Object obj5 = (znk) obj4;
        int iIntValue3 = obj5 != null ? ((Number) function2.invoke(obj5, Integer.valueOf(p45.W(iU, this.c, i)))).intValue() : 0;
        int size4 = list2.size();
        for (int i5 = 0; i5 < size4; i5++) {
            Object obj6 = list.get(i5);
            if (Intrinsics.f(a930.F((znk) obj6), "TextField")) {
                int iIntValue4 = ((Number) function2.invoke(obj6, Integer.valueOf(iU))).intValue();
                int size5 = list2.size();
                for (int i6 = 0; i6 < size5; i6++) {
                    Object obj7 = list.get(i6);
                    if (Intrinsics.f(a930.F((znk) obj7), "Hint")) {
                        obj = obj7;
                        break;
                    }
                }
                Object obj8 = (znk) obj;
                return reo.c(iIntValue, iIntValue2, iIntValue4, iIntValue3, obj8 != null ? ((Number) function2.invoke(obj8, Integer.valueOf(iU))).intValue() : 0, this.c, e96.b(0, 0, 0, 0, 15), azgVar.b(), this.d);
            }
        }
        ioi.c("Collection contains no element matching the predicate.");
        lr6.f();
        return 0;
    }

    public final int g(azg azgVar, List list, int i, Function2 function2) {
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
                return reo.d(iIntValue4, iIntValue3, iIntValue, iIntValue2, znkVar4 != null ? ((Number) function2.invoke(znkVar4, Integer.valueOf(i))).intValue() : 0, this.c, e96.b(0, 0, 0, 0, 15), azgVar.b(), this.d);
            }
        }
        ioi.c("Collection contains no element matching the predicate.");
        lr6.f();
        return 0;
    }
}
