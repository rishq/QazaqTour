package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nez extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ sez j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nez(sez sezVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = sezVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        sez sezVar = this.j;
        switch (b) {
            case 0:
                return new nez(sezVar, continuation, (byte) 0);
            case 1:
                return new nez(sezVar, continuation, (byte) 1);
            default:
                return new nez(sezVar, continuation, (byte) 2);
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
        return ((nez) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        sez sezVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ycd ycdVarY = sezVar.r.y();
                    mez mezVar = new mez(sezVar, (byte) 0);
                    this.i = true;
                    if (ycdVarY.collect(mezVar, this) == vo6Var) {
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
                    ycd ycdVarJ = sezVar.r.J();
                    mez mezVar2 = new mez(sezVar, (byte) 1);
                    this.i = true;
                    if (ycdVarJ.collect(mezVar2, this) == vo6Var2) {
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
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    atu atuVar = new atu((ycd) ((v2y) sezVar.o.f).getValue(), (byte) 5);
                    xhw xhwVar = new xhw((byte) 22);
                    ebu ebuVar = j740.f;
                    p310.e(2, xhwVar);
                    dk9 dk9VarW = j740.w(atuVar, ebuVar, xhwVar);
                    mez mezVar3 = new mez(sezVar, (byte) 2);
                    this.i = true;
                    if (dk9VarW.collect(mezVar3, this) == vo6Var3) {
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
        }
    }
}
