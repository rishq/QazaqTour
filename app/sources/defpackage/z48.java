package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z48 {
    public final yfy a;
    public final n030 b;

    public z48(yfy yfyVar, n030 n030Var) {
        yfyVar.getClass();
        this.a = yfyVar;
        this.b = n030Var;
    }

    public static r48 b(ArrayList arrayList, Function1 function1) {
        cpy cpyVarH;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            pz20 pz20Var = (pz20) obj;
            apy apyVarF = dpy.f(pz20Var.a);
            boolean zBooleanValue = ((Boolean) function1.invoke(Integer.valueOf(i))).booleanValue();
            mz20 mz20Var = pz20Var.b;
            if (mz20Var instanceof oz20) {
                cpyVarH = dpy.f(mz20Var.getValue());
            } else {
                if (!(mz20Var instanceof nz20)) {
                    k530.a();
                    return null;
                }
                cpyVarH = dpy.h(mz20Var.getValue());
            }
            arrayList2.add(new q48(apyVarF, cpyVarH, zBooleanValue));
            i = i2;
        }
        return new r48(isg.c0(arrayList2));
    }

    public final u48 a(ArrayList arrayList, Function1 function1, Function1 function2) {
        Double dValueOf;
        Double dValueOf2;
        float f;
        yl3 wrwVar;
        vok vokVarK = this.b.k();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            double value = ((tz20) it.next()).c.a(vokVarK).getValue();
            while (it.hasNext()) {
                value = Math.min(value, ((tz20) it.next()).c.a(vokVarK).getValue());
            }
            dValueOf = Double.valueOf(value);
        } else {
            dValueOf = null;
        }
        float fDoubleValue = dValueOf != null ? (float) dValueOf.doubleValue() : 0.0f;
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            double value2 = ((tz20) it2.next()).b.a(vokVarK).getValue();
            while (it2.hasNext()) {
                value2 = Math.max(value2, ((tz20) it2.next()).b.a(vokVarK).getValue());
            }
            dValueOf2 = Double.valueOf(value2);
        } else {
            dValueOf2 = null;
        }
        float fDoubleValue2 = dValueOf2 != null ? (float) dValueOf2.doubleValue() : 0.0f;
        int i = 10;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            tz20 tz20Var = (tz20) obj;
            boolean zBooleanValue = ((Boolean) function1.invoke(Integer.valueOf(i2))).booleanValue();
            ub10 ub10Var = tz20Var.c;
            ub10 ub10Var2 = tz20Var.b;
            yfy yfyVar = this.a;
            uoy uoyVarA = yfyVar.a(ub10Var);
            apy apyVarF = dpy.f(tz20Var.a);
            uoy uoyVarA2 = yfyVar.a(ub10Var2);
            int i4 = i2;
            float value3 = (float) tz20Var.c.a(vokVarK).getValue();
            float value4 = (float) ub10Var2.a(vokVarK).getValue();
            ArrayList<sz20> arrayList3 = tz20Var.d;
            int size = arrayList3.size();
            if (size == 0) {
                f = value3;
                wrwVar = new wrw(vz4.i);
            } else if (size != 1) {
                ArrayList arrayList4 = new ArrayList(jz4.q(i, arrayList3));
                for (sz20 sz20Var : arrayList3) {
                    arrayList4.add(new Pair(Float.valueOf(sz20Var.a), new vz4(uq50.c(sz20Var.b))));
                    value3 = value3;
                }
                f = value3;
                Pair[] pairArr = (Pair[]) arrayList4.toArray(new Pair[0]);
                wrwVar = ofj.C((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
            } else {
                f = value3;
                wrwVar = new wrw(uq50.c(((sz20) CollectionsKt.U(arrayList3)).b));
            }
            yl3 yl3Var = wrwVar;
            Object objInvoke = function2.invoke(Integer.valueOf(i4));
            if (!zBooleanValue) {
                objInvoke = null;
            }
            arrayList2.add(new s48(apyVarF, uoyVarA, uoyVarA2, new t48(fDoubleValue, fDoubleValue2, f, value4, yl3Var, (Float) objInvoke), zBooleanValue));
            i2 = i3;
            i = 10;
        }
        return new u48(isg.c0(arrayList2));
    }
}
