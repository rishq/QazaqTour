package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lh4 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ oh4 k;
    public final /* synthetic */ add l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh4(oh4 oh4Var, add addVar, Object obj, Continuation continuation) {
        super(2, continuation);
        this.k = oh4Var;
        this.l = addVar;
        this.j = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        add addVar = this.l;
        oh4 oh4Var = this.k;
        switch (b) {
            case 0:
                return new lh4(oh4Var, addVar, this.j, continuation);
            default:
                lh4 lh4Var = new lh4(oh4Var, addVar, continuation);
                lh4Var.j = obj;
                return lh4Var;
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
        return ((lh4) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        add addVar = this.l;
        oh4 oh4Var = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    y3e y3eVar = oh4Var.f;
                    Object obj2 = this.j;
                    this.i = true;
                    if (y3eVar.invoke(addVar, obj2, this) == vo6Var) {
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
            default:
                to6 to6Var = (to6) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    els elsVarC = d6e.c(obj);
                    ycd ycdVar = oh4Var.e;
                    nh4 nh4Var = new nh4(elsVarC, to6Var, oh4Var, addVar);
                    this.j = null;
                    this.i = true;
                    if (ycdVar.collect(nh4Var, this) == vo6Var2) {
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
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh4(oh4 oh4Var, add addVar, Continuation continuation) {
        super(2, continuation);
        this.k = oh4Var;
        this.l = addVar;
    }
}
