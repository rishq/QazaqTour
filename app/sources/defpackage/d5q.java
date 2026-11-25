package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d5q extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public r4q i;
    public boolean j;
    public final /* synthetic */ g5q k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d5q(g5q g5qVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = g5qVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new d5q(this.k, continuation, (byte) 0);
            default:
                return new d5q(this.k, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((d5q) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objL;
        r4q r4qVar;
        Object value;
        Object objA;
        Object value2;
        ArrayList arrayList;
        Object value3;
        ArrayList arrayList2;
        Object objA2;
        r4q r4qVar2;
        Object value4;
        Object objA3;
        Object value5;
        ArrayList arrayList3;
        Object value6;
        ArrayList arrayList4;
        byte b = this.h;
        g5q g5qVar = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.j;
                if (!z) {
                    hzg.W(obj);
                    Object value7 = g5qVar.k.getValue();
                    r4q r4qVar3 = value7 instanceof r4q ? (r4q) value7 : null;
                    if (r4qVar3 == null) {
                        return Unit.a;
                    }
                    if (r4qVar3.e || r4qVar3.f) {
                        return Unit.a;
                    }
                    e6x e6xVar = g5qVar.o;
                    e6xVar.getClass();
                    e6xVar.m(null, n3q.a);
                    e6x e6xVar2 = g5qVar.k;
                    r4q r4qVarA = r4q.a(r4qVar3, null, null, false, true, 31);
                    e6xVar2.getClass();
                    e6xVar2.m(null, r4qVarA);
                    sb60 sb60Var = g5qVar.c;
                    long j = r4qVar3.a;
                    this.i = r4qVar3;
                    this.j = true;
                    objL = sb60Var.l(j, this);
                    if (objL == vo6Var) {
                        return vo6Var;
                    }
                    r4qVar = r4qVar3;
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    r4qVar = this.i;
                    hzg.W(obj);
                    objL = ((gct) obj).b;
                }
                ect ectVar = gct.c;
                if (!(objL instanceof fct)) {
                    long j2 = r4qVar.a;
                    e6x e6xVar3 = g5qVar.i;
                    do {
                        value2 = e6xVar3.getValue();
                        arrayList = new ArrayList();
                        for (Object obj2 : (List) value2) {
                            if (((o4q) obj2).a != j2) {
                                arrayList.add(obj2);
                            }
                        }
                    } while (!e6xVar3.k(value2, arrayList));
                    e6x e6xVar4 = g5qVar.j;
                    do {
                        value3 = e6xVar4.getValue();
                        arrayList2 = new ArrayList();
                        for (Object obj3 : (List) value3) {
                            if (((o4q) obj3).a != j2) {
                                arrayList2.add(obj3);
                            }
                        }
                    } while (!e6xVar4.k(value3, arrayList2));
                    if (g5qVar.F6(r4qVar.a)) {
                        e6x e6xVar5 = g5qVar.k;
                        u4q u4qVarH6 = g5qVar.H6();
                        e6xVar5.getClass();
                        e6xVar5.m(null, u4qVarH6);
                    }
                }
                Throwable thB = gct.b(objL);
                if (thB != null) {
                    if (g5qVar.F6(r4qVar.a)) {
                        e6x e6xVar6 = g5qVar.k;
                        do {
                            value = e6xVar6.getValue();
                            objA = (u4q) value;
                            r4q r4qVar4 = objA instanceof r4q ? (r4q) objA : null;
                            if (r4qVar4 != null) {
                                objA = r4q.a(r4qVar4, null, null, false, false, 31);
                            }
                        } while (!e6xVar6.k(value, objA));
                    }
                    g5qVar.G6("Error deleting pet profile, " + thB);
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.j;
                if (!z2) {
                    hzg.W(obj);
                    Object value8 = g5qVar.k.getValue();
                    r4q r4qVar5 = value8 instanceof r4q ? (r4q) value8 : null;
                    if (r4qVar5 == null) {
                        return Unit.a;
                    }
                    if (r4qVar5.e || r4qVar5.f) {
                        return Unit.a;
                    }
                    e6x e6xVar7 = g5qVar.k;
                    r4q r4qVarA2 = r4q.a(r4qVar5, null, null, true, false, 47);
                    e6xVar7.getClass();
                    e6xVar7.m(null, r4qVarA2);
                    sb60 sb60Var2 = g5qVar.c;
                    long j3 = r4qVar5.a;
                    String str = r4qVar5.b;
                    Uri uri = r4qVar5.d;
                    o0o o0oVar = uri != null ? new o0o(g5qVar, uri, (byte) 17) : null;
                    this.i = r4qVar5;
                    this.j = true;
                    objA2 = sb60Var2.A(j3, str, o0oVar, this);
                    if (objA2 == vo6Var2) {
                        return vo6Var2;
                    }
                    r4qVar2 = r4qVar5;
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    r4qVar2 = this.i;
                    hzg.W(obj);
                    objA2 = ((gct) obj).b;
                }
                ect ectVar2 = gct.c;
                if (!(objA2 instanceof fct)) {
                    o4q o4qVarJ6 = g5qVar.J6((a4q) objA2);
                    e6x e6xVar8 = g5qVar.i;
                    do {
                        value5 = e6xVar8.getValue();
                        List<o4q> list = (List) value5;
                        arrayList3 = new ArrayList(jz4.q(10, list));
                        for (o4q o4qVar : list) {
                            if (o4qVar.a == o4qVarJ6.a) {
                                o4qVar = o4qVarJ6;
                            }
                            arrayList3.add(o4qVar);
                        }
                    } while (!e6xVar8.k(value5, arrayList3));
                    e6x e6xVar9 = g5qVar.j;
                    do {
                        value6 = e6xVar9.getValue();
                        List<o4q> list2 = (List) value6;
                        arrayList4 = new ArrayList(jz4.q(10, list2));
                        for (o4q o4qVar2 : list2) {
                            long j4 = o4qVar2.a;
                            long j5 = o4qVarJ6.a;
                            if (j4 == j5) {
                                z3q z3qVar = o4qVar2.d;
                                String str2 = o4qVarJ6.b;
                                String str3 = o4qVarJ6.c;
                                str2.getClass();
                                o4qVar2 = new o4q(j5, str2, str3, z3qVar);
                            }
                            arrayList4.add(o4qVar2);
                        }
                    } while (!e6xVar9.k(value6, arrayList4));
                    if (g5qVar.F6(r4qVar2.a)) {
                        e6x e6xVar10 = g5qVar.k;
                        u4q u4qVarH7 = g5qVar.H6();
                        e6xVar10.getClass();
                        e6xVar10.m(null, u4qVarH7);
                    }
                }
                Throwable thB2 = gct.b(objA2);
                if (thB2 != null) {
                    if (g5qVar.F6(r4qVar2.a)) {
                        e6x e6xVar11 = g5qVar.k;
                        do {
                            value4 = e6xVar11.getValue();
                            objA3 = (u4q) value4;
                            r4q r4qVar6 = objA3 instanceof r4q ? (r4q) objA3 : null;
                            if (r4qVar6 != null) {
                                objA3 = r4q.a(r4qVar6, null, null, false, false, 47);
                            }
                        } while (!e6xVar11.k(value4, objA3));
                    }
                    g5qVar.G6("Error updating pet profile, " + thB2);
                }
                return Unit.a;
        }
    }
}
