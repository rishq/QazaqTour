package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l6b extends lwx implements c4e {
    public final /* synthetic */ byte h;
    public /* synthetic */ boolean i;
    public /* synthetic */ Object j;
    public /* synthetic */ Object k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l6b(Object obj, Continuation continuation, byte b) {
        super(5, continuation);
        this.h = b;
        this.m = obj;
    }

    @Override // defpackage.c4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        byte b = this.h;
        Object obj6 = this.m;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                l6b l6bVar = new l6b((vhi) obj6, (Continuation) obj5, (byte) 0);
                l6bVar.j = (tz00) obj;
                l6bVar.k = (String) obj2;
                l6bVar.i = zBooleanValue;
                l6bVar.l = (e1d) obj4;
                return l6bVar.invokeSuspend(Unit.a);
            default:
                boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
                l6b l6bVar2 = new l6b((a4e) obj6, (Continuation) obj5, (byte) 1);
                l6bVar2.j = (Map) obj;
                l6bVar2.k = (k9p) obj2;
                l6bVar2.l = (List) obj3;
                l6bVar2.i = zBooleanValue2;
                return l6bVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean z2;
        Map map;
        Iterator it;
        switch (this.h) {
            case 0:
                tz00 tz00Var = (tz00) this.j;
                String str = (String) this.k;
                boolean z3 = this.i;
                e1d e1dVar = (e1d) this.l;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                List list = (List) tz00Var.b;
                Map map2 = (Map) tz00Var.c;
                Map map3 = (Map) tz00Var.d;
                List list2 = list;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    t5b t5bVarA = (t5b) it2.next();
                    jsp jspVar = (jsp) map2.get(t5bVarA.a.b);
                    List list3 = (List) map3.get(t5bVarA.a.b);
                    if (list3 == null) {
                        list3 = y9a.b;
                    }
                    boolean z4 = t5bVarA.h;
                    String str2 = t5bVarA.g;
                    if (z4) {
                        s5b s5bVar = t5bVarA.e;
                        s5bVar.getClass();
                        x3b x3bVar = ((q5b) s5bVar).a;
                        x3bVar.getClass();
                        isp ispVar = (isp) x3bVar;
                        List list4 = t5bVarA.d;
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj2 : list4) {
                            Map map4 = map3;
                            Iterator it3 = it2;
                            if (Intrinsics.f(((p5b) obj2).a, "Remote")) {
                                arrayList2.add(obj2);
                            } else {
                                arrayList3.add(obj2);
                            }
                            map3 = map4;
                            it2 = it3;
                        }
                        map = map3;
                        it = it2;
                        osp.a.getClass();
                        ArrayList arrayListA = ksp.a(ispVar, list3, str2);
                        if ((jspVar != null ? jspVar.a : null) != null) {
                            ArrayList arrayListS0 = CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(ksp.b(ispVar, jspVar.a.g, str2), arrayList3), arrayListA), arrayList2);
                            HashSet hashSet = new HashSet();
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj3 : arrayListS0) {
                                if (hashSet.add(((p5b) obj3).a)) {
                                    arrayList4.add(obj3);
                                }
                            }
                            t5bVarA = t5b.a(t5bVarA, arrayList4, jspVar.b);
                        } else {
                            ArrayList arrayListS1 = CollectionsKt.s0(CollectionsKt.s0(arrayList3, arrayListA), arrayList2);
                            HashSet hashSet2 = new HashSet();
                            ArrayList arrayList5 = new ArrayList();
                            for (Object obj4 : arrayListS1) {
                                if (hashSet2.add(((p5b) obj4).a)) {
                                    arrayList5.add(obj4);
                                }
                            }
                            t5bVarA = t5b.a(t5bVarA, arrayList5, jspVar != null && jspVar.b);
                        }
                    } else {
                        map = map3;
                        it = it2;
                    }
                    arrayList.add(t5bVarA);
                    map3 = map;
                    it2 = it;
                }
                ArrayList arrayList6 = new ArrayList();
                for (Object obj5 : arrayList) {
                    t5b t5bVar = (t5b) obj5;
                    List list5 = e1dVar.a;
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj6 : list5) {
                        if (((d1d) obj6).b()) {
                            arrayList7.add(obj6);
                        }
                    }
                    ArrayList arrayList8 = new ArrayList();
                    for (Object obj7 : arrayList7) {
                        if (((d1d) obj7).a()) {
                            arrayList8.add(obj7);
                        }
                    }
                    ArrayList arrayList9 = new ArrayList();
                    for (Object obj8 : arrayList7) {
                        if (!((d1d) obj8).a()) {
                            arrayList9.add(obj8);
                        }
                    }
                    if (arrayList8.isEmpty()) {
                        if (!arrayList7.isEmpty()) {
                            Iterator it4 = arrayList7.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    if (vhi.h((d1d) it4.next(), t5bVar)) {
                                        z = true;
                                    }
                                }
                            }
                        }
                        z = false;
                    } else {
                        if (!arrayList8.isEmpty()) {
                            Iterator it5 = arrayList8.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    if (vhi.h((d1d) it5.next(), t5bVar)) {
                                        if (!arrayList9.isEmpty()) {
                                            Iterator it6 = arrayList9.iterator();
                                            while (true) {
                                                if (it6.hasNext()) {
                                                    if (vhi.h((d1d) it6.next(), t5bVar)) {
                                                        z = true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        z = false;
                    }
                    List listJ = iz4.j(t5bVar.c, t5bVar.a.b);
                    if ((listJ instanceof Collection) && listJ.isEmpty()) {
                        z2 = false;
                    } else {
                        Iterator it7 = listJ.iterator();
                        while (true) {
                            if (!it7.hasNext()) {
                                z2 = false;
                            } else if (StringsKt.L((String) it7.next(), str, true)) {
                                z2 = true;
                            }
                        }
                    }
                    if (z && z2) {
                        arrayList6.add(obj5);
                    }
                }
                return new c7b(CollectionsKt.B0(arrayList6, new ms7((byte) 11)), str, z3, e1dVar);
            default:
                Map map5 = (Map) this.j;
                k9p k9pVar = (k9p) this.k;
                List list6 = (List) this.l;
                boolean z5 = this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return ((a4e) this.m).invoke(map5, k9pVar, list6, Boolean.valueOf(z5));
        }
    }
}
