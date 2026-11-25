package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dc9 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ double l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dc9(Object obj, Object obj2, double d, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = d;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        Object obj3 = this.j;
        switch (b) {
            case 0:
                return new dc9((fc9) obj3, (jc9) obj2, this.l, continuation, (byte) 0);
            case 1:
                return new dc9((fc9) obj3, (jc9) obj2, this.l, continuation, (byte) 1);
            default:
                return new dc9((dw1) obj3, (vie) obj2, this.l, continuation, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((dc9) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0158  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objZ0;
        Iterable iterableB0;
        Object fctVar;
        byte b = this.h;
        double d = this.l;
        Object obj2 = this.j;
        Object obj3 = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    if (((fc9) obj2).i((jc9) obj3, d) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    if (((fc9) obj2).i((jc9) obj3, d) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vie vieVar = (vie) obj3;
                dw1 dw1Var = (dw1) obj2;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    rie rieVarD = dw1Var.b.d(vieVar, d);
                    dc8 dc8Var = dw1Var.a;
                    vie vieVar2 = rieVarD.a;
                    double d2 = vieVar2.b;
                    double d3 = vieVar2.c;
                    vie vieVar3 = rieVarD.d;
                    double d4 = vieVar3.b;
                    double d5 = vieVar3.c;
                    this.i = true;
                    objZ0 = khg.z0(dc8Var.a, true, false, new wb8(d2, d4, d5, d3, (byte) 0), this);
                    if (objZ0 == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objZ0 = obj;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : (Iterable) objZ0) {
                    if (((dra) obj4).g.c != null) {
                        arrayList.add(obj4);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj5 : arrayList) {
                    String str = ((dra) obj5).e;
                    Object arrayList2 = linkedHashMap.get(str);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(str, arrayList2);
                    }
                    ((List) arrayList2).add(obj5);
                }
                ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    kqq kqqVar = lqq.Companion;
                    String str2 = (String) entry.getKey();
                    kqqVar.getClass();
                    arrayList3.add(new Pair(kqq.a(str2), entry.getValue()));
                }
                Map mapL = sjk.l(arrayList3);
                lqq lqqVar = lqq.Trail;
                List listF0 = CollectionsKt.F0(5, dw1Var.d(vieVar, (List) mapL.get(lqqVar)));
                List listF1 = CollectionsKt.F0(5, dw1.c(dw1.a((List) mapL.get(lqqVar), listF0)));
                lqq lqqVar2 = lqq.Peak;
                List listF2 = CollectionsKt.F0(25, dw1.c((List) mapL.get(lqqVar2)));
                List listA = dw1.a((List) mapL.get(lqqVar2), listF2);
                if (listA != null) {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj6 : listA) {
                        if (((dra) obj6).g.c != null) {
                            arrayList4.add(obj6);
                        }
                    }
                    iterableB0 = CollectionsKt.B0(arrayList4, new gp6((byte) 16));
                    if (iterableB0 == null) {
                        iterableB0 = y9a.b;
                    }
                } else {
                    iterableB0 = y9a.b;
                }
                List listF3 = CollectionsKt.F0(10, iterableB0);
                List listF4 = CollectionsKt.F0(5, dw1.c((List) mapL.get(lqq.Waterfall)));
                List listF5 = CollectionsKt.F0(5, dw1.c((List) mapL.get(lqq.Lake)));
                ArrayList<dra> arrayListS0 = CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0(listF0, listF1), listF2), listF3), listF4), listF5), CollectionsKt.F0(3, dw1Var.d(vieVar, (List) mapL.get(lqq.PhotoSpot)))), CollectionsKt.F0(1, dw1Var.d(vieVar, (List) mapL.get(lqq.Bathroom))));
                ArrayList arrayList5 = new ArrayList();
                for (dra draVar : arrayListS0) {
                    draVar.getClass();
                    try {
                        ect ectVar = gct.c;
                        long j = draVar.b;
                        smq smqVar = draVar.g;
                        double d6 = smqVar.a;
                        double d7 = smqVar.b;
                        Double d8 = smqVar.c;
                        if (d8 == null) {
                            throw new IllegalStateException("altitude is required!");
                        }
                        vie vieVar4 = new vie(d6, d7, new n3l(d8.doubleValue()));
                        String str3 = draVar.c;
                        Double d9 = draVar.h;
                        double dDoubleValue = d9 != null ? d9.doubleValue() : 0.0d;
                        String str4 = draVar.e;
                        lqq.Companion.getClass();
                        fctVar = new dz1(j, vieVar4, str3, dDoubleValue, kqq.a(str4), draVar.k, draVar.f);
                    } catch (Throwable th) {
                        ect ectVar2 = gct.c;
                        fctVar = new fct(th);
                    }
                    dz1 dz1Var = gct.b(fctVar) == null ? (dz1) fctVar : null;
                    if (dz1Var != null) {
                        arrayList5.add(dz1Var);
                    }
                }
                return CollectionsKt.Q0(arrayList5);
        }
    }
}
