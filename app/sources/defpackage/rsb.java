package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.homepage.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rsb implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ rsb(g6v g6vVar, Function0 function0, Function2 function2, y3e y3eVar, Function1 function1, Function2 function3, Function1 function4, Function0 function5, z7b z7bVar, z7b z7bVar2) {
        this.b = (byte) 2;
        this.c = g6vVar;
        this.d = function0;
        this.e = function2;
        this.f = y3eVar;
        this.i = function1;
        this.j = function3;
        this.k = function4;
        this.l = function5;
        this.g = z7bVar;
        this.h = z7bVar2;
    }

    /* JADX WARN: Code duplicated, block: B:161:0x0355  */
    /* JADX WARN: Code duplicated, block: B:236:0x0488  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        pce pceVar;
        boolean z;
        boolean z2;
        Pair pair;
        fpb fpbVar;
        Long l;
        y3v y3vVar;
        yob.a aVar;
        List list;
        int size;
        char c;
        j7v j7vVar;
        yob.b bVar;
        yob.b bVar2;
        p3v p3vVar;
        yob.b bVar3;
        byte b = this.b;
        byte b2 = 18;
        pk5 pk5Var = qk5.a;
        Object obj4 = this.l;
        Object obj5 = this.k;
        Object obj6 = this.j;
        Object obj7 = this.i;
        Object obj8 = this.h;
        Object obj9 = this.g;
        Object obj10 = this.f;
        Object obj11 = this.e;
        Object obj12 = this.d;
        Object obj13 = this.c;
        switch (b) {
            case 0:
                k7w k7wVar = (k7w) obj13;
                q3c q3cVar = (q3c) obj12;
                c cVar = (c) obj11;
                vzf vzfVar = (vzf) obj10;
                z7b z7bVar = (z7b) obj9;
                z7b z7bVar2 = (z7b) obj8;
                z7b z7bVar3 = (z7b) obj7;
                q5z q5zVar = (q5z) obj6;
                acb acbVar = (acb) obj5;
                vi7 vi7Var = (vi7) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    Boolean boolValueOf = Boolean.valueOf(k7wVar.h);
                    boolean zH = wceVar.h(k7wVar) | wceVar.h(q3cVar);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new mf9(k7wVar, q3cVar, null, (byte) 8);
                        wceVar.R0(objO0);
                    }
                    isg.k(wceVar, boolValueOf, (Function2) objO0);
                    Unit unit = Unit.a;
                    boolean zJ = wceVar.j(cVar);
                    Object objO1 = wceVar.o0();
                    if (zJ || objO1 == pk5Var) {
                        objO1 = new or(cVar, null, (byte) 27);
                        wceVar.R0(objO1);
                    }
                    isg.k(wceVar, unit, (Function2) objO1);
                    g6v g6vVar = (g6v) hvo.u(cVar.C, wceVar, 0).getValue();
                    boolean zJ2 = wceVar.j(vzfVar);
                    Object objO2 = wceVar.o0();
                    if (zJ2 || objO2 == pk5Var) {
                        objO2 = new ijb(0, vzfVar, vzf.class, "onTripAssistantViewed", "onTripAssistantViewed()V", 0, (byte) 10);
                        wceVar.R0(objO2);
                    }
                    dfh dfhVar = (dfh) objO2;
                    boolean zJ3 = wceVar.j(vzfVar) | wceVar.h(z7bVar3);
                    Object objO3 = wceVar.o0();
                    if (zJ3 || objO3 == pk5Var) {
                        objO3 = new p2a(vzfVar, z7bVar3, (byte) 11);
                        wceVar.R0(objO3);
                    }
                    Function0 function0 = (Function0) objO3;
                    boolean zJ4 = wceVar.j(cVar) | wceVar.j(vzfVar) | wceVar.h(z7bVar3);
                    Object objO4 = wceVar.o0();
                    if (zJ4 || objO4 == pk5Var) {
                        objO4 = new tsb(cVar, vzfVar, z7bVar3);
                        wceVar.R0(objO4);
                    }
                    Function2 function2 = (Function2) objO4;
                    boolean zJ5 = wceVar.j(vzfVar) | wceVar.j(cVar) | wceVar.h(z7bVar3);
                    Object objO5 = wceVar.o0();
                    if (zJ5 || objO5 == pk5Var) {
                        objO5 = new tsb(vzfVar, cVar, z7bVar3);
                        wceVar.R0(objO5);
                    }
                    Function2 function3 = (Function2) objO5;
                    boolean zJ6 = wceVar.j(vzfVar) | wceVar.j(cVar) | wceVar.h(z7bVar3);
                    Object objO6 = wceVar.o0();
                    if (zJ6 || objO6 == pk5Var) {
                        objO6 = new pk(vzfVar, cVar, z7bVar3, (byte) 19);
                        wceVar.R0(objO6);
                    }
                    y3e y3eVar = (y3e) objO6;
                    boolean zJ7 = wceVar.j(vzfVar);
                    Object objO7 = wceVar.o0();
                    if (zJ7 || objO7 == pk5Var) {
                        objO7 = new oq9((Object) vzfVar, (byte) 18);
                        wceVar.R0(objO7);
                    }
                    Function1 function1 = (Function1) objO7;
                    boolean zJ8 = wceVar.j(vzfVar) | wceVar.h(z7bVar3);
                    Object objO8 = wceVar.o0();
                    if (zJ8 || objO8 == pk5Var) {
                        objO8 = new b6a((Object) vzfVar, (Object) z7bVar3, (byte) 15);
                        wceVar.R0(objO8);
                    }
                    szi.m(g6vVar, z7bVar, z7bVar2, function0, function2, function3, y3eVar, function1, (Function1) objO8, (Function0) dfhVar, szr.K(2034228324, wceVar, new usb(cVar, q3cVar, q5zVar, acbVar, vi7Var, z7bVar3)), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                pce pceVar2 = (pce) obj13;
                j8z j8zVar = (j8z) obj12;
                dol dolVar = (dol) obj11;
                Function1 function4 = (Function1) obj10;
                u7e u7eVar = (u7e) obj9;
                Function1 function5 = (Function1) obj8;
                Function1 function6 = (Function1) obj7;
                Function1 function7 = (Function1) obj6;
                Function1 function8 = (Function1) obj5;
                uhl uhlVar = (uhl) obj4;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    Boolean bool = (Boolean) uhlVar.getValue();
                    bool.getClass();
                    boolean zH2 = wceVar2.h(pceVar2) | wceVar2.j(dolVar) | wceVar2.h(function4) | wceVar2.j(u7eVar) | wceVar2.h(function5);
                    Object objO9 = wceVar2.o0();
                    if (zH2 || objO9 == pk5Var) {
                        pceVar = pceVar2;
                        gk gkVar = new gk(pceVar, dolVar, function4, u7eVar, function5, (byte) 6);
                        wceVar2.R0(gkVar);
                        objO9 = gkVar;
                    } else {
                        pceVar = pceVar2;
                    }
                    keh.n(pceVar, j8zVar, bool, (Function1) objO9, function6, function7, function8, function4, null, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                g6v g6vVar2 = (g6v) obj13;
                Function0 function9 = (Function0) obj12;
                Function2 function10 = (Function2) obj11;
                final y3e y3eVar2 = (y3e) obj10;
                Function1 function11 = (Function1) obj7;
                Function2 function12 = (Function2) obj6;
                Function1 function13 = (Function1) obj5;
                Function0 function14 = (Function0) obj4;
                z7b z7bVar4 = (z7b) obj9;
                z7b z7bVar5 = (z7b) obj8;
                aso asoVar = (aso) obj;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                asoVar.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((wce) rk5Var3).h(asoVar) ? 4 : 2;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    o7l o7lVarD = phw.d(l7l.b, 1.0f);
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarE0 = ut3.E0(yg8.n(o7lVarD, py8.d.d(wceVar3), bb20.k), asoVar);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar3.T);
                    q2q q2qVarP = wceVar3.p();
                    o7l o7lVarF = e78.F(wceVar3, o7lVarE0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, mokVarC, ik5.g);
                    h7z.f(wceVar3, q2qVarP, ik5.f);
                    h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar3, ik5.k);
                    h7z.f(wceVar3, o7lVarF, ik5.d);
                    if (g6vVar2 != null) {
                        if (g6vVar2 instanceof c6v) {
                            wceVar3.F0(-1161569899);
                            wceVar3.w(false);
                        } else {
                            if (g6vVar2 instanceof d6v) {
                                bti.j(yjx.h(-1161567214, R.string.shared_search_no_results_title, wceVar3), new bpy(R.string.no_results_back_on_track), null, wceVar3, 0, 4);
                                wceVar3.w(false);
                            } else {
                                if (g6vVar2 instanceof f6v) {
                                    wceVar3.F0(-1161558308);
                                    f6v f6vVar = (f6v) g6vVar2;
                                    tfg tfgVarC0 = f6vVar.a;
                                    boolean z3 = f6vVar.b;
                                    tfgVarC0.getClass();
                                    List list2 = tfgVarC0.b;
                                    Object objFirstOrNull = CollectionsKt.firstOrNull(tfgVarC0);
                                    j7v j7vVar2 = objFirstOrNull instanceof j7v ? (j7v) objFirstOrNull : null;
                                    y3v y3vVar2 = j7vVar2 != null ? j7vVar2.a : null;
                                    s3v s3vVar = y3vVar2 instanceof s3v ? (s3v) y3vVar2 : null;
                                    if (!z3 && s3vVar != null && (size = (list = s3vVar.i).size()) != 0) {
                                        if (size != 1) {
                                            ArrayList arrayListL = iz4.l(CollectionsKt.U(tfgVarC0));
                                            arrayListL.add(new e7v(list, s3vVar.g));
                                            List listSubList = list2.subList(1, list2.size());
                                            ArrayList arrayList = new ArrayList();
                                            for (Object obj14 : listSubList) {
                                                l7v l7vVar = (l7v) obj14;
                                                List list3 = list;
                                                if ((list3 instanceof Collection) && list3.isEmpty()) {
                                                    arrayList.add(obj14);
                                                }
                                                Iterator it = list3.iterator();
                                                do {
                                                    if (!it.hasNext()) {
                                                        arrayList.add(obj14);
                                                    }
                                                    bVar2 = (yob.b) it.next();
                                                    j7v j7vVar3 = l7vVar instanceof j7v ? (j7v) l7vVar : null;
                                                    y3v y3vVar3 = j7vVar3 != null ? j7vVar3.a : null;
                                                    p3vVar = y3vVar3 instanceof p3v ? (p3v) y3vVar3 : null;
                                                    break;
                                                } while (!Intrinsics.f((p3vVar == null || (bVar3 = p3vVar.d) == null) ? null : bVar3.b, bVar2.b));
                                                break;
                                            }
                                            arrayListL.addAll(arrayList);
                                            tfgVarC0 = isg.c0(arrayListL);
                                        } else {
                                            yob.b bVar4 = (yob.b) CollectionsKt.firstOrNull(list);
                                            if (bVar4 != null) {
                                                String str = bVar4.d;
                                                String str2 = str == null ? "" : str;
                                                String str3 = str == null ? "" : str;
                                                String objectId = bVar4.getObjectId();
                                                c = 0;
                                                j7vVar = new j7v(new p3v(str2, str3, objectId == null ? "" : objectId, bVar4, y9a.b), false, null);
                                            } else {
                                                c = 0;
                                                j7vVar = null;
                                            }
                                            l7v[] l7vVarArr = new l7v[1];
                                            l7vVarArr[c] = CollectionsKt.U(tfgVarC0);
                                            ArrayList arrayListL2 = iz4.l(l7vVarArr);
                                            if (j7vVar != null) {
                                                arrayListL2.add(j7vVar);
                                            }
                                            List listSubList2 = list2.subList(1, list2.size());
                                            ArrayList arrayList2 = new ArrayList();
                                            for (Object obj15 : listSubList2) {
                                                l7v l7vVar2 = (l7v) obj15;
                                                j7v j7vVar4 = l7vVar2 instanceof j7v ? (j7v) l7vVar2 : null;
                                                y3v y3vVar4 = j7vVar4 != null ? j7vVar4.a : null;
                                                p3v p3vVar2 = y3vVar4 instanceof p3v ? (p3v) y3vVar4 : null;
                                                if (!Intrinsics.f((p3vVar2 == null || (bVar = p3vVar2.d) == null) ? null : bVar.b, bVar4 != null ? bVar4.b : null)) {
                                                    arrayList2.add(obj15);
                                                }
                                            }
                                            arrayListL2.addAll(arrayList2);
                                            tfgVarC0 = isg.c0(arrayListL2);
                                        }
                                    }
                                    List list4 = tfgVarC0.b;
                                    Object objFirstOrNull2 = CollectionsKt.firstOrNull(tfgVarC0);
                                    j7v j7vVar5 = objFirstOrNull2 instanceof j7v ? (j7v) objFirstOrNull2 : null;
                                    y3v y3vVar5 = j7vVar5 != null ? j7vVar5.a : null;
                                    if (y3vVar5 == null) {
                                        pair = null;
                                    } else if (y3vVar5 instanceof s3v) {
                                        s3v s3vVar2 = (s3v) y3vVar5;
                                        pair = new Pair(s3vVar2.a, s3vVar2.j);
                                    } else if (y3vVar5 instanceof t3v) {
                                        t3v t3vVar = (t3v) y3vVar5;
                                        pair = new Pair(t3vVar.a, t3vVar.k);
                                    } else {
                                        pair = null;
                                    }
                                    if (pair != null) {
                                        if (((Collection) pair.c).isEmpty()) {
                                            pair = null;
                                        }
                                        if (pair != null) {
                                            String str4 = (String) pair.b;
                                            List list5 = (List) pair.c;
                                            ArrayList arrayList3 = new ArrayList();
                                            for (Object obj16 : list5) {
                                                if (obj16 instanceof yob.c) {
                                                    arrayList3.add(obj16);
                                                }
                                            }
                                            ArrayList<yob.a> arrayList4 = new ArrayList();
                                            for (Object obj17 : list5) {
                                                if (obj17 instanceof yob.a) {
                                                    arrayList4.add(obj17);
                                                }
                                            }
                                            ArrayList arrayList5 = new ArrayList();
                                            arrayList5.add(CollectionsKt.U(tfgVarC0));
                                            if (arrayList3.size() >= 2) {
                                                arrayList5.add(new f7v(str4, arrayList3));
                                            } else if (arrayList3.size() == 1) {
                                                yob.c cVar2 = (yob.c) CollectionsKt.U(arrayList3);
                                                String str5 = cVar2.d;
                                                String str6 = str5 == null ? "" : str5;
                                                if (str5 == null) {
                                                    str5 = "";
                                                }
                                                String objectId2 = cVar2.getObjectId();
                                                if (objectId2 == null) {
                                                    objectId2 = "";
                                                }
                                                arrayList5.add(new j7v(new w3v(str6, str5, objectId2, cVar2), false, null));
                                            }
                                            for (yob.a aVar2 : arrayList4) {
                                                String str7 = aVar2.d;
                                                String str8 = str7 == null ? "" : str7;
                                                if (str7 == null) {
                                                    str7 = "";
                                                }
                                                String objectId3 = aVar2.getObjectId();
                                                if (objectId3 == null) {
                                                    objectId3 = "";
                                                }
                                                arrayList5.add(new j7v(new n3v(str8, str7, objectId3, aVar2), false, null));
                                            }
                                            List listSubList3 = list4.subList(1, list4.size());
                                            ArrayList arrayList6 = new ArrayList();
                                            for (Object obj18 : listSubList3) {
                                                l7v l7vVar3 = (l7v) obj18;
                                                if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                                                    Iterator it2 = list5.iterator();
                                                    do {
                                                        if (it2.hasNext()) {
                                                            fpbVar = (fpb) it2.next();
                                                            j7v j7vVar6 = l7vVar3 instanceof j7v ? (j7v) l7vVar3 : null;
                                                            if (j7vVar6 == null || (y3vVar = j7vVar6.a) == null) {
                                                                l = null;
                                                            } else if (y3vVar instanceof w3v) {
                                                                yob.c cVar3 = ((w3v) y3vVar).d;
                                                                if (cVar3 != null) {
                                                                    l = cVar3.b;
                                                                } else {
                                                                    l = null;
                                                                }
                                                            } else if (!(y3vVar instanceof n3v) || (aVar = ((n3v) y3vVar).d) == null) {
                                                                l = null;
                                                            } else {
                                                                l = aVar.b;
                                                            }
                                                        }
                                                    } while (!Intrinsics.f(l, fpbVar.getB()));
                                                }
                                                arrayList6.add(obj18);
                                            }
                                            arrayList5.addAll(arrayList6);
                                            tfgVarC0 = isg.c0(arrayList5);
                                        }
                                    }
                                    tfg tfgVar = tfgVarC0;
                                    boolean zH3 = wceVar3.h(function9);
                                    Object objO10 = wceVar3.o0();
                                    if (zH3 || objO10 == pk5Var) {
                                        objO10 = new zyp(function9, (byte) 26);
                                        wceVar3.R0(objO10);
                                    }
                                    Function0 function15 = (Function0) objO10;
                                    boolean zH4 = wceVar3.h(function10);
                                    Object objO11 = wceVar3.o0();
                                    if (zH4 || objO11 == pk5Var) {
                                        objO11 = new vx(function10, (byte) 6);
                                        wceVar3.R0(objO11);
                                    }
                                    Function2 function16 = (Function2) objO11;
                                    boolean zH5 = wceVar3.h(y3eVar2);
                                    Object objO12 = wceVar3.o0();
                                    if (zH5 || objO12 == pk5Var) {
                                        objO12 = new b9f() { // from class: l5v
                                            @Override // defpackage.y3e
                                            public final Object invoke(Object obj19, Object obj20, Object obj21) {
                                                g9f g9fVar = (g9f) obj19;
                                                Integer num = (Integer) obj20;
                                                num.intValue();
                                                Integer num2 = (Integer) obj21;
                                                num2.intValue();
                                                g9fVar.getClass();
                                                y3eVar2.invoke(g9fVar, num, num2);
                                                return Unit.a;
                                            }
                                        };
                                        wceVar3.R0(objO12);
                                    }
                                    r2j.p(tfgVar, true, function15, function16, (b9f) objO12, function11, function12, function13, function14, true, wceVar3, 805306416, 0);
                                    wceVar3.w(false);
                                } else if (g6vVar2 instanceof e6v) {
                                    wceVar3.F0(-1647384110);
                                    c4i c4iVar = ((e6v) g6vVar2).a;
                                    boolean zH6 = wceVar3.h(z7bVar4);
                                    Object objO13 = wceVar3.o0();
                                    if (zH6 || objO13 == pk5Var) {
                                        objO13 = new lju(z7bVar4, (byte) 14);
                                        wceVar3.R0(objO13);
                                    }
                                    Function0 function17 = (Function0) objO13;
                                    boolean zH7 = wceVar3.h(z7bVar5);
                                    Object objO14 = wceVar3.o0();
                                    if (zH7 || objO14 == pk5Var) {
                                        objO14 = new lju(z7bVar5, (byte) 15);
                                        wceVar3.R0(objO14);
                                    }
                                    oy2.r(c4iVar, function17, (Function0) objO14, null, wceVar3, 0);
                                    wceVar3.w(false);
                                } else {
                                    z = false;
                                }
                                z2 = true;
                            }
                            wceVar3.w(z2);
                        }
                        z2 = true;
                        wceVar3.w(z2);
                    } else {
                        z = false;
                    }
                    throw yjx.p(wceVar3, -1161570348, z);
                }
                wceVar3.w0();
                return Unit.a;
            default:
                i1r i1rVar = (i1r) obj13;
                ujx ujxVar = (ujx) obj12;
                Function1 function18 = (Function1) obj11;
                List list6 = (List) obj10;
                vhi vhiVar = (vhi) obj9;
                List list7 = (List) obj8;
                Set set = (Set) obj7;
                Set set2 = (Set) obj6;
                List list8 = (List) obj5;
                Function1 function19 = (Function1) obj4;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    boolean zH8 = wceVar4.h(function18);
                    Object objO15 = wceVar4.o0();
                    if (zH8 || objO15 == pk5Var) {
                        objO15 = new chy(function18, b2);
                        wceVar4.R0(objO15);
                    }
                    Function1 function20 = (Function1) objO15;
                    boolean zH9 = wceVar4.h(function18);
                    Object objO16 = wceVar4.o0();
                    if (zH9 || objO16 == pk5Var) {
                        objO16 = new do10(function18, (byte) 0);
                        wceVar4.R0(objO16);
                    }
                    go10.g(i1rVar, ujxVar, function20, (Function0) objO16, wceVar4, 0);
                    go10.b(list6, vhiVar, wceVar4, 0);
                    go10.d(list7, set, set2, function18, wceVar4, 0);
                    go10.h(list8, function18, wceVar4, 0);
                    ujxVar.getClass();
                    go10.e(ujxVar instanceof sjx, function19, function18, wceVar4, 0);
                    go10.a(function18, wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ rsb(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
        this.h = obj6;
        this.i = obj7;
        this.j = obj8;
        this.k = obj9;
        this.l = obj10;
    }
}
