package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iru extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ jru j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iru(jru jruVar, long j, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.j = jruVar;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        switch (this.h) {
            case 0:
                return new iru(this.j, this.k, continuation, (byte) 0);
            case 1:
                return new iru(this.j, this.k, continuation, (byte) 1);
            case 2:
                return new iru(this.j, this.k, continuation, (byte) 2);
            default:
                return new iru(this.j, this.k, continuation, (byte) 3);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((iru) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        long j = this.k;
        jru jruVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ybp ybpVar = jruVar.d;
                    this.i = true;
                    if (ybpVar.a(j, this) == vo6Var) {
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
                    vhi vhiVar = jruVar.f;
                    this.i = true;
                    if (vhiVar.a(j, this) == vo6Var2) {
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
                    zt9 zt9Var = jruVar.e;
                    this.i = true;
                    if (zt9Var.A(j, this) == vo6Var3) {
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
            default:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    vhi vhiVar2 = jruVar.f;
                    this.i = true;
                    Object objK0 = ln1.K0((io6) vhiVar2.f, new a22(vhiVar2, this.k, null, (byte) 2), this);
                    if (objK0 != obj2) {
                        objK0 = Unit.a;
                    }
                    if (objK0 == obj2) {
                        return obj2;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
