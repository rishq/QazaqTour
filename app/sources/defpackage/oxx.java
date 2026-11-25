package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oxx implements add {
    public final /* synthetic */ sxx b;
    public final /* synthetic */ float c;

    public oxx(sxx sxxVar, float f) {
        this.b = sxxVar;
        this.c = f;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        Object obj2;
        int i;
        float f;
        Object obj3;
        float fFloatValue;
        Map map = (Map) obj;
        sxx sxxVar = this.b;
        uhl uhlVar = sxxVar.c;
        te1 te1Var = sxxVar.a;
        Float fK = oo3.K(((nqw) uhlVar).getValue(), map);
        fK.getClass();
        float fFloatValue2 = fK.floatValue();
        float fFloatValue3 = ((Number) sxxVar.e.getValue()).floatValue();
        Set setKeySet = map.keySet();
        Function2 function2 = (Function2) ((nqw) sxxVar.m).getValue();
        float fG = sxxVar.n.g();
        Set set = setKeySet;
        ArrayList arrayList = new ArrayList();
        for (Object obj4 : set) {
            if (((Number) obj4).floatValue() <= ((double) fFloatValue3) + 0.001d) {
                arrayList.add(obj4);
            }
        }
        int i2 = 1;
        if (!arrayList.isEmpty()) {
            obj2 = arrayList.get(0);
            float fFloatValue4 = ((Number) obj2).floatValue();
            int size = arrayList.size() - 1;
            i = 1;
            if (1 <= size) {
                while (true) {
                    Object obj5 = arrayList.get(i2);
                    float fFloatValue5 = ((Number) obj5).floatValue();
                    if (Float.compare(fFloatValue4, fFloatValue5) < 0) {
                        fFloatValue4 = fFloatValue5;
                        obj2 = obj5;
                    }
                    if (i2 == size) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            i = 1;
            obj2 = null;
        }
        Float f2 = (Float) obj2;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj6 : set) {
            if (((Number) obj6).floatValue() >= ((double) fFloatValue3) - 0.001d) {
                arrayList2.add(obj6);
            }
        }
        if (arrayList2.isEmpty()) {
            f = fFloatValue3;
            obj3 = null;
        } else {
            Object obj7 = arrayList2.get(0);
            float fFloatValue6 = ((Number) obj7).floatValue();
            int size2 = arrayList2.size() - 1;
            if (i <= size2) {
                int i3 = 1;
                while (true) {
                    Object obj8 = arrayList2.get(i3);
                    f = fFloatValue3;
                    float fFloatValue7 = ((Number) obj8).floatValue();
                    if (Float.compare(fFloatValue6, fFloatValue7) > 0) {
                        fFloatValue6 = fFloatValue7;
                        obj7 = obj8;
                    }
                    if (i3 == size2) {
                        break;
                    }
                    i3++;
                    fFloatValue3 = f;
                }
            } else {
                f = fFloatValue3;
            }
            obj3 = obj7;
        }
        Float f3 = (Float) obj3;
        List listC = f2 == null ? iz4.k(f3) : (f3 == null || Intrinsics.e(f2, f3)) ? a.c(f2) : iz4.j(f2, f3);
        int size3 = listC.size();
        if (size3 == 0) {
            fFloatValue = fFloatValue2;
        } else if (size3 != 1) {
            fFloatValue = ((Number) listC.get(0)).floatValue();
            float fFloatValue8 = ((Number) listC.get(1)).floatValue();
            float f4 = this.c;
            if (fFloatValue2 > f ? f4 > (-fG) && f > ((Number) function2.invoke(Float.valueOf(fFloatValue8), Float.valueOf(fFloatValue))).floatValue() : f4 >= fG || f >= ((Number) function2.invoke(Float.valueOf(fFloatValue), Float.valueOf(fFloatValue8))).floatValue()) {
                fFloatValue = fFloatValue8;
            }
        } else {
            fFloatValue = ((Number) listC.get(0)).floatValue();
        }
        Object obj9 = map.get(new Float(fFloatValue));
        if (obj9 == null || !((Boolean) sxxVar.b.invoke(obj9)).booleanValue()) {
            Object objA = sxxVar.a(fFloatValue2, te1Var, continuation);
            return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
        }
        Object objCollect = sxxVar.j.collect(new dd1(obj9, sxxVar, te1Var, (byte) 4), continuation);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (objCollect != vo6Var) {
            objCollect = Unit.a;
        }
        return objCollect == vo6Var ? objCollect : Unit.a;
    }
}
