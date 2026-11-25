package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bw10 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ jx10 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bw10(byte b, jx10 jx10Var, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = jx10Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        jx10 jx10Var = this.j;
        switch (b) {
            case 0:
                return new bw10((byte) 0, jx10Var, continuation);
            case 1:
                return new bw10((byte) 1, jx10Var, continuation);
            case 2:
                return new bw10((byte) 2, jx10Var, continuation);
            case 3:
                bw10 bw10Var = new bw10((byte) 3, jx10Var, continuation);
                bw10Var.i = ((Boolean) obj).booleanValue();
                return bw10Var;
            default:
                return new bw10((byte) 4, jx10Var, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((bw10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((bw10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((bw10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((bw10) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((bw10) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objO;
        ycd gv6Var;
        byte b = this.h;
        byte b2 = 2;
        jx10 jx10Var = this.j;
        Continuation continuation = null;
        byte b3 = 1;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    if (jx10Var.F6()) {
                        ba20 ba20Var = jx10Var.e;
                        ehn ehnVarC0 = ba20Var.c0(ba20Var.u.k.p());
                        this.i = true;
                        objO = p45.o(ehnVarC0, k6l.FIRST, this);
                        if (objO == vo6Var) {
                            return vo6Var;
                        }
                    }
                    return Unit.a;
                }
                if (!z) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                objO = obj;
                if (((wq10) objO).isMarkedForSync()) {
                    y.a("UserDetailsViewModel", "Updating user privacy policy as the user is marked for sync.");
                    k8r k8rVar = jx10Var.i;
                    k8rVar.getClass();
                    new zd5(new rew(new ve(k8rVar, (byte) 10), b3), new wco(new egn((Object) k8rVar, (byte) 27), (byte) 8), b2).d();
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    if (jx10Var.F6()) {
                        ov9 ov9Var = jx10Var.p;
                        ov9Var.getClass();
                        byte b4 = 12;
                        gv6Var = p45.G(new xdd(new a9(new rj4(c0s.a(((vyx) ov9Var.d).z), ov9Var, System.currentTimeMillis(), (byte) 0), ov9Var, b4), new v8(ov9Var, continuation, b4), (byte) 1), (io6) ov9Var.c);
                    } else {
                        gv6Var = new gv6(Boolean.TRUE, (byte) 2);
                    }
                    w8b w8bVar = new w8b(gv6Var, (byte) 1);
                    rd10 rd10Var = new rd10(jx10Var, b2);
                    this.i = true;
                    if (w8bVar.collect(rd10Var, this) == vo6Var2) {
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
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    zct zctVar = jx10Var.F;
                    this.i = true;
                    if (zctVar.invoke(ko0.Unknown, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                boolean z4 = this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = jx10Var.K;
                lx10 lx10Var = jx10Var.c;
                kx10 kx10VarD6 = jx10Var.D6();
                lx10Var.getClass();
                kx10VarD6.getClass();
                kx10 kx10VarA = kx10.a(kx10VarD6, 0L, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, z4, false, false, null, null, null, null, 0, 0, false, null, false, null, 1073610751);
                e6xVar.getClass();
                e6xVar.m(null, kx10VarA);
                return Unit.a;
            default:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    tuc tucVar = jx10Var.B;
                    this.i = true;
                    Object objS = ((jnn) ((dsn) tucVar.b)).s(this);
                    if (objS != vo6Var5) {
                        objS = Unit.a;
                    }
                    if (objS == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
