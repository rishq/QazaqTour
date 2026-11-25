package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c4t extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public boolean i;
    public long j;
    public final /* synthetic */ long k;
    public Object l;
    public Object m;
    public /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4t(b9y b9yVar, long j, long j2, Function0 function0, Function0 function1, Continuation continuation) {
        super(2, continuation);
        this.l = b9yVar;
        this.j = j;
        this.k = j2;
        this.m = function0;
        this.n = function1;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        long j = this.k;
        switch (b) {
            case 0:
                c4t c4tVar = new c4t((k4t) this.m, j, continuation);
                c4tVar.n = obj;
                return c4tVar;
            case 1:
                return new c4t((b9y) this.l, this.j, this.k, (Function0) this.m, (Function0) this.n, continuation);
            case 2:
                return new c4t((ky10) this.n, j, continuation);
            default:
                c4t c4tVar2 = new c4t((p320) this.m, this.j, this.k, continuation);
                c4tVar2.n = obj;
                return c4tVar2;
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
            case 2:
                break;
        }
        return ((c4t) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object fctVar;
        Object objC;
        k4t k4tVar;
        long j;
        Object objA;
        Object value;
        Object value2;
        ky10 ky10Var;
        oil oilVar;
        Object fctVar2;
        Object objK0;
        m020 m020Var;
        byte b = this.h;
        long j2 = this.k;
        switch (b) {
            case 0:
                k4t k4tVar2 = (k4t) this.m;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                long j3 = this.k;
                try {
                    if (!z) {
                        hzg.W(obj);
                        ect ectVar = gct.c;
                        yza yzaVar = k4tVar2.k;
                        ii1 ii1Var = new ii1(k4tVar2, j3, null, (byte) 25);
                        this.n = null;
                        this.l = k4tVar2;
                        this.j = j3;
                        this.i = true;
                        objC = yzaVar.c(ii1Var, this);
                        if (objC == vo6Var) {
                            return vo6Var;
                        }
                        k4tVar = k4tVar2;
                        j = j3;
                    } else {
                        if (!z) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        long j4 = this.j;
                        k4tVar = (k4t) this.l;
                        hzg.W(obj);
                        objC = ((gct) obj).b;
                        j = j4;
                    }
                    hzg.W(objC);
                    rd8 rd8Var = k4tVar.e;
                    spa spaVar = spa.UserGroundReport;
                    rd8Var.getClass();
                    spaVar.getClass();
                    fctVar = new Integer(((Number) khg.x0(rd8Var.a, false, true, new bz0(rd8Var, spaVar, j, (byte) 4))).intValue());
                    ect ectVar2 = gct.c;
                    break;
                } catch (Throwable th) {
                    ect ectVar3 = gct.c;
                    fctVar = new fct(th);
                }
                Throwable thB = gct.b(fctVar);
                if (thB != null && (thB instanceof CancellationException)) {
                    throw thB;
                }
                Throwable thB2 = gct.b(fctVar);
                if (thB2 != null) {
                    tfj.k(k4tVar2.c.a(), "ReportConditionsRepository", d6e.i(j3, "Failed to delete condition report "), thB2, null, null, 24);
                }
                return new gct(fctVar);
            case 1:
                b9y b9yVar = (b9y) this.l;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    u8y u8yVar = b9yVar.h;
                    long j5 = this.j;
                    this.i = true;
                    objA = u8yVar.a(j5, this.k, this);
                    if (objA == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objA = ((gct) obj).b;
                }
                Function0 function0 = (Function0) this.m;
                long j6 = this.j;
                Function0 function1 = (Function0) this.n;
                Throwable thB3 = gct.b(objA);
                if (thB3 == null) {
                    w7y w7yVar = (w7y) objA;
                    e6x e6xVar = b9yVar.o;
                    tnt tntVar = b9yVar.e;
                    do {
                        value = e6xVar.getValue();
                    } while (!e6xVar.k(value, tntVar.x(w7yVar, (i8y) value)));
                    e6x e6xVar2 = b9yVar.q;
                    do {
                        value2 = e6xVar2.getValue();
                    } while (!e6xVar2.k(value2, tntVar.t(w7yVar, (b7y) value2)));
                    function0.invoke();
                } else {
                    tfj tfjVarA = b9yVar.f.a();
                    StringBuilder sbP = fbu.p(j6, "Error untagging tagalong for map ", " user ");
                    sbP.append(j2);
                    sbP.append(", ");
                    sbP.append(thB3);
                    tfj.h(tfjVarA, "TagalongViewModel", sbP.toString(), null, null, null, 28);
                    b9yVar.F6();
                    function1.invoke();
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    ky10 ky10Var2 = (ky10) this.n;
                    oil oilVar2 = ky10Var2.c;
                    this.l = oilVar2;
                    this.m = ky10Var2;
                    this.j = j2;
                    this.i = true;
                    if (oilVar2.a(this) == vo6Var3) {
                        return vo6Var3;
                    }
                    ky10Var = ky10Var2;
                    oilVar = oilVar2;
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j2 = this.j;
                    ky10Var = (ky10) this.m;
                    oilVar = (oil) this.l;
                    hzg.W(obj);
                }
                try {
                    ky10Var.b = new j220(j2);
                    Unit unit = Unit.a;
                    return Unit.a;
                } finally {
                    oilVar.c(null);
                }
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                try {
                    if (!z4) {
                        hzg.W(obj);
                        p320 p320Var = (p320) this.m;
                        long j7 = this.j;
                        ect ectVar4 = gct.c;
                        m020 m020VarA = p320Var.d.a(j7, j2);
                        if (m020VarA == null) {
                            throw new IllegalStateException("problem getting user list with items");
                        }
                        o120 o120Var = p320Var.b;
                        this.n = null;
                        this.l = m020VarA;
                        this.i = true;
                        objK0 = ln1.K0(o120Var.c, new b22(o120Var, m020VarA.a, null, (byte) 12), this);
                        if (objK0 == vo6Var4) {
                            return vo6Var4;
                        }
                        m020Var = m020VarA;
                    } else {
                        if (!z4) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        m020Var = (m020) this.l;
                        hzg.W(obj);
                        objK0 = obj;
                    }
                    fctVar2 = m020Var.b((List) objK0);
                    ect ectVar5 = gct.c;
                } catch (Throwable th2) {
                    ect ectVar6 = gct.c;
                    fctVar2 = new fct(th2);
                }
                return new gct(fctVar2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4t(k4t k4tVar, long j, Continuation continuation) {
        super(2, continuation);
        this.m = k4tVar;
        this.k = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4t(ky10 ky10Var, long j, Continuation continuation) {
        super(2, continuation);
        this.n = ky10Var;
        this.k = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4t(p320 p320Var, long j, long j2, Continuation continuation) {
        super(2, continuation);
        this.m = p320Var;
        this.j = j;
        this.k = j2;
    }
}
