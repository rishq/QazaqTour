package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xf1 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ xf1(ArrayList arrayList, byte b) {
        this.b = b;
        this.c = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ArrayList<jdq> arrayList = this.c;
        switch (b) {
            case 0:
                idq idqVar = (idq) obj;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    idqVar.r((jdq) arrayList.get(i), 0, 0, 0.0f);
                }
                return Unit.a;
            case 1:
                idq idqVar2 = (idq) obj;
                idqVar2.getClass();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    idqVar2.h((jdq) it.next(), 0, 0, 0.0f);
                }
                return Unit.a;
            case 2:
                yho yhoVar = (yho) obj;
                yhoVar.getClass();
                return Boolean.valueOf(arrayList.contains(yhoVar.a()));
            case 3:
                idq idqVar3 = (idq) obj;
                int size2 = arrayList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    qok qokVar = (qok) arrayList.get(i2);
                    List list = qokVar.b;
                    boolean z = qokVar.g;
                    if (qokVar.k == Integer.MIN_VALUE) {
                        jmg.a("position() should be called first");
                    }
                    int size3 = list.size();
                    for (int i3 = 0; i3 < size3; i3++) {
                        jdq jdqVar = (jdq) list.get(i3);
                        int[] iArr = qokVar.i;
                        int i4 = i3 * 2;
                        long jD = mug.d((((long) iArr[i4]) << 32) | (((long) iArr[i4 + 1]) & 4294967295L), qokVar.c);
                        if (z) {
                            idq.A(idqVar3, jdqVar, jD);
                        } else {
                            idq.w(idqVar3, jdqVar, jD);
                        }
                    }
                }
                return Unit.a;
            case 4:
                h9 h9Var = (h9) obj;
                h9Var.getClass();
                e1j e1jVarB = h9Var.b();
                boolean z2 = e1jVarB.a instanceof z0j;
                z0j[] z0jVarArr = h9Var.b;
                int length = z0jVarArr.length;
                for (int i5 = 0; i5 < length; i5++) {
                    z0jVarArr[i5] = null;
                }
                if (z2) {
                    h1j h1jVar = h1j.REFRESH;
                    arrayList.add(h1jVar);
                    h9Var.e(h1jVar, e9.UNBLOCKED);
                }
                if (e1jVarB.c instanceof z0j) {
                    if (!z2) {
                        arrayList.add(h1j.APPEND);
                    }
                    h9Var.a(h1j.APPEND);
                }
                if (e1jVarB.b instanceof z0j) {
                    if (!z2) {
                        arrayList.add(h1j.PREPEND);
                    }
                    h9Var.a(h1j.PREPEND);
                }
                return Unit.a;
            case 5:
                idq idqVar4 = (idq) obj;
                idqVar4.getClass();
                int i6 = 0;
                for (jdq jdqVar2 : arrayList) {
                    idqVar4.h(jdqVar2, i6, 0, 0.0f);
                    i6 += (int) (((double) jdqVar2.b) * 0.5625d);
                }
                return Unit.a;
            case 6:
                idq idqVar5 = (idq) obj;
                int size4 = arrayList.size();
                for (int i7 = 0; i7 < size4; i7++) {
                    idqVar5.h((jdq) arrayList.get(i7), 0, 0, 0.0f);
                }
                return Unit.a;
            case 7:
                idq idqVar6 = (idq) obj;
                idqVar6.getClass();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    idqVar6.r((jdq) pair.b, ((Number) pair.c).intValue(), 0, 0.0f);
                }
                return Unit.a;
            case 8:
                wq10 wq10Var = (wq10) obj;
                wq10Var.getClass();
                wq10Var.setServerPreviewableFeatures(arrayList);
                return Unit.a;
            default:
                idq idqVar7 = (idq) obj;
                idqVar7.getClass();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    idqVar7.r((jdq) it3.next(), 0, 0, 0.0f);
                }
                return Unit.a;
        }
    }
}
