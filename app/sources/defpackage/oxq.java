package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class oxq implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ oxq(float f, tfg tfgVar, vxq vxqVar, efo efoVar, wxq wxqVar, Function1 function1, Function1 function2, Function1 function3, Function0 function0) {
        this.c = f;
        this.d = tfgVar;
        this.e = vxqVar;
        this.f = efoVar;
        this.g = wxqVar;
        this.h = function1;
        this.i = function2;
        this.j = function3;
        this.k = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        syt qytVar;
        List listM0;
        boolean z;
        byte b = this.b;
        Object obj3 = this.k;
        Object obj4 = this.j;
        Object obj5 = this.i;
        Object obj6 = this.h;
        Object obj7 = this.g;
        Object obj8 = this.f;
        Object obj9 = this.e;
        Object obj10 = this.d;
        switch (b) {
            case 0:
                tfg tfgVar = (tfg) obj10;
                final vxq vxqVar = (vxq) obj9;
                Function1 function1 = (Function1) obj6;
                final Function1 function2 = (Function1) obj5;
                Function1 function3 = (Function1) obj4;
                final Function0 function0 = (Function0) obj3;
                fhx fhxVar = (fhx) obj;
                fhxVar.getClass();
                int iN = fhxVar.N(this.c);
                int iH = b96.h(((b96) obj2).a);
                jdq jdqVarS = ((znk) CollectionsKt.U(fhxVar.j(oyt.a, new gh5(true, -1153080159, new d5p(obj8, obj7, (Object) function1, (Object) function2, (byte) 26))))).S(e96.b(0, 0, 0, 0, 15));
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                List list = tfgVar.b;
                int i = 0;
                for (Object obj11 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        iz4.p();
                        throw null;
                    }
                    Function1 function4 = function1;
                    Function1 function5 = function3;
                    function1 = function4;
                    arrayList.add(((znk) CollectionsKt.U(fhxVar.j(new nyt(i2), new gh5(true, -804249615, new bli(obj11, (Object) function5, (Object) function0, (Object) function4, (Object) function2, (byte) 17))))).S(e96.b(0, 0, 0, 0, 15)));
                    tfgVar = tfgVar;
                    function3 = function5;
                    i = i2;
                }
                final Function1 function6 = function3;
                tfg tfgVar2 = tfgVar;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Integer.valueOf(((jdq) it.next()).b));
                }
                if (vxqVar != null) {
                    if (vxqVar instanceof txq) {
                        wm9 wm9Var = ((txq) vxqVar).a;
                        qytVar = new ryt(wm9Var.d, wm9Var.f);
                    } else if (vxqVar instanceof uxq) {
                        qytVar = new qyt(((uxq) vxqVar).b);
                    }
                    final byte b2 = 0;
                    int i3 = ((znk) CollectionsKt.U(fhxVar.j(new pyt(qytVar, false, true), new gh5(true, 1697446761, new Function2() { // from class: pxq
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj12, Object obj13) {
                            byte b3 = b2;
                            rk5 rk5Var = (rk5) obj12;
                            int iIntValue = ((Integer) obj13).intValue();
                            switch (b3) {
                                case 0:
                                    wce wceVar = (wce) rk5Var;
                                    if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        waj.p(vxqVar, function0, function6, function2, false, wceVar, 6);
                                    } else {
                                        wceVar.w0();
                                    }
                                    break;
                                default:
                                    wce wceVar2 = (wce) rk5Var;
                                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        waj.p(vxqVar, function0, function6, function2, true, wceVar2, 6);
                                    } else {
                                        wceVar2.w0();
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    })))).S(e96.b(0, 0, 0, 0, 15)).b;
                    final byte b3 = 1;
                    int i4 = ((znk) CollectionsKt.U(fhxVar.j(new pyt(qytVar, true, true), new gh5(true, -110383830, new Function2() { // from class: pxq
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj12, Object obj13) {
                            byte b4 = b3;
                            rk5 rk5Var = (rk5) obj12;
                            int iIntValue = ((Integer) obj13).intValue();
                            switch (b4) {
                                case 0:
                                    wce wceVar = (wce) rk5Var;
                                    if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        waj.p(vxqVar, function0, function6, function2, false, wceVar, 6);
                                    } else {
                                        wceVar.w0();
                                    }
                                    break;
                                default:
                                    wce wceVar2 = (wce) rk5Var;
                                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                                        waj.p(vxqVar, function0, function6, function2, true, wceVar2, 6);
                                    } else {
                                        wceVar2.w0();
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    })))).S(e96.b(0, 0, 0, 0, 15)).b;
                    int size = (list.size() * iN) + CollectionsKt.D0(arrayList2) + jdqVarS.b + iN;
                    int i5 = i3 + size;
                    int i6 = size + i4;
                    if (i5 <= iH) {
                        listM0 = CollectionsKt.M0(iz4.h(tfgVar2));
                        z = false;
                    } else {
                        if (i6 <= iH) {
                            listM0 = CollectionsKt.M0(iz4.h(tfgVar2));
                        } else {
                            IntRange intRangeH = iz4.h(tfgVar2);
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it2 = intRangeH.iterator();
                            while (((oug) it2).d) {
                                Object next = ((hug) it2).next();
                                if (((Number) next).intValue() != 1) {
                                    arrayList3.add(next);
                                }
                            }
                            listM0 = arrayList3;
                        }
                        z = true;
                    }
                    ArrayList arrayListL = iz4.l(jdqVarS);
                    List list2 = listM0;
                    ArrayList arrayList4 = new ArrayList(jz4.q(10, list2));
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        arrayList4.add((jdq) arrayList.get(((Number) it3.next()).intValue()));
                    }
                    arrayListL.addAll(new ArrayList(arrayList4));
                    Iterator it4 = arrayListL.iterator();
                    int i7 = 0;
                    while (it4.hasNext()) {
                        i7 += ((jdq) it4.next()).b;
                    }
                    int size2 = iH - ((arrayListL.size() * iN) + i7);
                    int i8 = size2 < 0 ? 0 : size2;
                    znk znkVar = (znk) CollectionsKt.U(fhxVar.j(new pyt(qytVar, z, false), new gh5(true, 1218353226, new wk(z, vxqVar, function0, function6, function2))));
                    if (i8 < 0) {
                        img.a("width must be >= 0");
                    }
                    arrayListL.add(znkVar.S(e96.h(i8, i8, 0, Integer.MAX_VALUE)));
                    Iterator it5 = arrayListL.iterator();
                    if (!it5.hasNext()) {
                        ea20.f();
                        return null;
                    }
                    int i9 = ((jdq) it5.next()).c;
                    while (it5.hasNext()) {
                        int i10 = ((jdq) it5.next()).c;
                        if (i9 < i10) {
                            i9 = i10;
                        }
                    }
                    return ook.w0(fhxVar, iH, i9, new ec3(arrayListL, i9, iN, (byte) 4));
                }
                k530.a();
                return null;
            default:
                ((Integer) obj2).getClass();
                zti.w((stt) obj10, (wlt) obj9, this.c, (e000) obj8, (c6x) obj7, (c6x) obj6, (c6x) obj5, (o7l) obj4, (ket) obj3, (rk5) obj, p45.i0(73));
                return Unit.a;
        }
    }

    public /* synthetic */ oxq(stt sttVar, wlt wltVar, float f, e000 e000Var, c6x c6xVar, c6x c6xVar2, c6x c6xVar3, o7l o7lVar, ket ketVar, int i) {
        this.d = sttVar;
        this.e = wltVar;
        this.c = f;
        this.f = e000Var;
        this.g = c6xVar;
        this.h = c6xVar2;
        this.i = c6xVar3;
        this.j = o7lVar;
        this.k = ketVar;
    }
}
