package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t1 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ v1 j;
    public final /* synthetic */ c4r k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t1(v1 v1Var, c4r c4rVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = v1Var;
        this.k = c4rVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        c4r c4rVar = this.k;
        v1 v1Var = this.j;
        switch (b) {
            case 0:
                return new t1(v1Var, c4rVar, continuation, (byte) 0);
            case 1:
                return new t1(v1Var, c4rVar, continuation, (byte) 1);
            case 2:
                return new t1(v1Var, c4rVar, continuation, (byte) 2);
            default:
                return new t1(v1Var, c4rVar, continuation, (byte) 3);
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
        return ((t1) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        c4r c4rVar = this.k;
        v1 v1Var = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    lgl lglVar = v1Var.r;
                    if (lglVar != null) {
                        b4r b4rVar = new b4r(c4rVar);
                        this.i = true;
                        if (lglVar.a(b4rVar, this) == vo6Var) {
                            return vo6Var;
                        }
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
                    lgl lglVar2 = v1Var.r;
                    if (lglVar2 != null) {
                        b4r b4rVar2 = new b4r(c4rVar);
                        this.i = true;
                        if (lglVar2.a(b4rVar2, this) == vo6Var2) {
                            return vo6Var2;
                        }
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
                    lgl lglVar3 = v1Var.r;
                    if (lglVar3 != null) {
                        this.i = true;
                        if (lglVar3.a(c4rVar, this) == vo6Var3) {
                            return vo6Var3;
                        }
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
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    lgl lglVar4 = v1Var.r;
                    if (lglVar4 != null) {
                        d4r d4rVar = new d4r(c4rVar);
                        this.i = true;
                        if (lglVar4.a(d4rVar, this) == vo6Var4) {
                            return vo6Var4;
                        }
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
