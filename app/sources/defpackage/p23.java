package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p23 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p23(un8 un8Var, k7i k7iVar, ycd ycdVar, Continuation continuation, Object obj, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = un8Var;
        this.k = k7iVar;
        this.l = ycdVar;
        this.m = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                return new p23((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 0);
            case 1:
                return new p23(this.j, this.k, obj3, obj2, continuation, (byte) 1);
            case 2:
                p23 p23Var = new p23((add) obj2, (els) obj3, continuation);
                p23Var.k = ((sh4) obj).a;
                return p23Var;
            case 3:
                p23 p23Var2 = new p23((ycd) this.k, (rhl) obj3, this.m, continuation, (byte) 3);
                p23Var2.j = obj;
                return p23Var2;
            case 4:
                return new p23((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 4);
            case 5:
                return new p23((List) this.k, (gxj) obj3, (b40) obj2, continuation, (byte) 5);
            case 6:
                return new p23((un8) this.j, (k7i) this.k, (ycd) obj3, continuation, obj2, (byte) 6);
            default:
                return new p23(this.j, this.k, obj3, obj2, continuation, (byte) 7);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((p23) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((p23) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                Object obj3 = ((sh4) obj).a;
                els elsVar = (els) this.l;
                p23 p23Var = new p23((add) this.m, elsVar, (Continuation) obj2);
                p23Var.k = obj3;
                return p23Var.invokeSuspend(Unit.a);
            case 3:
                return ((p23) create((h5w) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((p23) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((p23) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((p23) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((p23) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        els elsVar;
        els elsVar2;
        byte b = this.h;
        Object obj2 = this.l;
        Object obj3 = this.m;
        byte b2 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    l8i l8iVar = (l8i) ((un8) this.j).c;
                    k7i k7iVar = (k7i) this.k;
                    oa0 oa0Var = new oa0((ycd) obj2, continuation, obj3, (byte) 9);
                    this.i = true;
                    if (e78.Q(l8iVar, k7iVar, oa0Var, this) == vo6Var) {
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
                hvp hvpVar = (hvp) this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                try {
                    if (!z2) {
                        hzg.W(obj);
                        io6 io6Var = (io6) this.j;
                        wi1 wi1Var = new wi1((j4d) obj2, (k4d) obj3, continuation, b2);
                        this.i = true;
                        if (ln1.K0(io6Var, wi1Var, this) == vo6Var2) {
                            return vo6Var2;
                        }
                    } else {
                        if (!z2) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    break;
                } catch (Exception e) {
                    y.b("FirebaseRemoteConfigManager", "Error setting up Firebase Remote Config", e);
                } finally {
                    hvpVar.b("");
                }
                return Unit.a;
            case 2:
                Object obj4 = this.k;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    elsVar = (els) obj2;
                    boolean z4 = obj4 instanceof rh4;
                    if (!z4) {
                        elsVar.b = obj4;
                    }
                    add addVar = (add) obj3;
                    if (z4) {
                        Throwable thA = sh4.a(obj4);
                        if (thA != null) {
                            throw thA;
                        }
                        Object obj5 = elsVar.b;
                        if (obj5 != null) {
                            if (obj5 == o41.c) {
                                obj5 = null;
                            }
                            this.k = null;
                            this.j = elsVar;
                            this.i = true;
                            if (addVar.emit(obj5, this) == vo6Var3) {
                                return vo6Var3;
                            }
                            elsVar2 = elsVar;
                        }
                        elsVar.b = o41.e;
                    }
                    return Unit.a;
                }
                if (!z3) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                elsVar2 = (els) this.j;
                hzg.W(obj);
                elsVar = elsVar2;
                elsVar.b = o41.e;
                return Unit.a;
            case 3:
                rhl rhlVar = (rhl) obj2;
                h5w h5wVar = (h5w) this.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    int i = efd.a[h5wVar.ordinal()];
                    if (i == 1) {
                        ycd ycdVar = (ycd) this.k;
                        this.j = null;
                        this.i = true;
                        if (ycdVar.collect(rhlVar, this) == vo6Var4) {
                            return vo6Var4;
                        }
                    } else if (i != 2) {
                        if (i != 3) {
                            k530.a();
                            return null;
                        }
                        if (obj3 == cn1.i) {
                            rhlVar.c();
                        } else {
                            rhlVar.a(obj3);
                        }
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    l8i l8iVar2 = (l8i) ((un8) this.j).c;
                    k7i k7iVar2 = (k7i) this.k;
                    oa0 oa0Var2 = new oa0((ycd) obj2, continuation, obj3, (byte) 18);
                    this.i = true;
                    if (e78.Q(l8iVar2, k7iVar2, oa0Var2, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                gxj gxjVar = (gxj) obj2;
                CopyOnWriteArrayList copyOnWriteArrayList = gxjVar.C;
                List list = (List) this.k;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    y.a("MapDisplayFragmentViewModel", "addMapControllers: " + list);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj6 : list) {
                        wtj wtjVar = (wtj) obj6;
                        if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                            Iterator it = copyOnWriteArrayList.iterator();
                            do {
                                if (it.hasNext()) {
                                }
                            } while (it.next().getClass() != wtjVar.getClass());
                        }
                        arrayList.add(obj6);
                    }
                    y.a("MapDisplayFragmentViewModel", "newControllers: " + arrayList);
                    copyOnWriteArrayList.addAll(arrayList);
                    m4w m4wVar = gxjVar.L;
                    qxj qxjVar = new qxj(copyOnWriteArrayList, (b40) obj3);
                    this.j = gxjVar;
                    this.i = true;
                    if (m4wVar.emit(qxjVar, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gxjVar = (gxj) this.j;
                    hzg.W(obj);
                }
                dgh[] dghVarArr = gxj.M1;
                gxjVar.E6();
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z8 = this.i;
                if (!z8) {
                    hzg.W(obj);
                    l8i l8iVar3 = (l8i) ((un8) this.j).c;
                    k7i k7iVar3 = (k7i) this.k;
                    ocz oczVar = new ocz((oh4) obj2, (Continuation) null, (voi) obj3);
                    this.i = true;
                    if (e78.Q(l8iVar3, k7iVar3, oczVar, this) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z8) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                d630 d630Var = (d630) obj3;
                l8i l8iVar4 = (l8i) obj2;
                m6s m6sVar = (m6s) this.k;
                Object obj7 = vo6.COROUTINE_SUSPENDED;
                boolean z9 = this.i;
                try {
                    if (!z9) {
                        hzg.W(obj);
                        abl ablVar = (abl) ((els) this.j).b;
                        if (ablVar != null) {
                            ablVar.c = al6.J(m6sVar.x);
                        }
                        this.i = true;
                        Object objK0 = ln1.K0(m6sVar.a, new kn6(m6sVar, new l6s(m6sVar, null), isg.F(getContext()), null), this);
                        if (objK0 != obj7) {
                            objK0 = Unit.a;
                        }
                        if (objK0 != obj7) {
                            objK0 = Unit.a;
                        }
                        if (objK0 == obj7) {
                            return obj7;
                        }
                    } else {
                        if (!z9) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    l8iVar4.getLifecycle().c(d630Var);
                    return Unit.a;
                } catch (Throwable th) {
                    l8iVar4.getLifecycle().c(d630Var);
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p23(add addVar, els elsVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 2;
        this.l = elsVar;
        this.m = addVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p23(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
        this.m = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p23(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
    }
}
