package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class lih {
    public static final fzq a = fzq.O("k");

    public static ArrayList a(mah mahVar, elj eljVar, float f, mc20 mc20Var, boolean z) {
        mah mahVar2;
        elj eljVar2;
        float f2;
        mc20 mc20Var2;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        if (mahVar.o() == lah.STRING) {
            eljVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        mahVar.b();
        while (mahVar.g()) {
            if (mahVar.r(a) != 0) {
                mahVar.y();
            } else if (mahVar.o() == lah.BEGIN_ARRAY) {
                mahVar.a();
                if (mahVar.o() == lah.NUMBER) {
                    mah mahVar3 = mahVar;
                    elj eljVar3 = eljVar;
                    float f3 = f;
                    mc20 mc20Var3 = mc20Var;
                    boolean z3 = z;
                    iih iihVarB = kih.b(mahVar3, eljVar3, f3, mc20Var3, false, z3);
                    mahVar2 = mahVar3;
                    eljVar2 = eljVar3;
                    f2 = f3;
                    mc20Var2 = mc20Var3;
                    z2 = z3;
                    arrayList.add(iihVarB);
                } else {
                    mahVar2 = mahVar;
                    eljVar2 = eljVar;
                    f2 = f;
                    mc20Var2 = mc20Var;
                    z2 = z;
                    while (mahVar2.g()) {
                        arrayList.add(kih.b(mahVar2, eljVar2, f2, mc20Var2, true, z2));
                    }
                }
                mahVar2.c();
                mahVar = mahVar2;
                eljVar = eljVar2;
                f = f2;
                mc20Var = mc20Var2;
                z = z2;
            } else {
                mah mahVar4 = mahVar;
                arrayList.add(kih.b(mahVar4, eljVar, f, mc20Var, false, z));
                mahVar = mahVar4;
            }
        }
        mahVar.e();
        b(arrayList);
        return arrayList;
    }

    public static void b(ArrayList arrayList) {
        int i;
        Object obj;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            iih iihVar = (iih) arrayList.get(i2);
            i2++;
            iih iihVar2 = (iih) arrayList.get(i2);
            iihVar.h = Float.valueOf(iihVar2.g);
            if (iihVar.c == null && (obj = iihVar2.b) != null) {
                iihVar.c = obj;
                if (iihVar instanceof wqp) {
                    ((wqp) iihVar).d();
                }
            }
        }
        iih iihVar3 = (iih) arrayList.get(i);
        if ((iihVar3.b == null || iihVar3.c == null) && arrayList.size() > 1) {
            arrayList.remove(iihVar3);
        }
    }
}
