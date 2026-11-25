package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dy5 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ fy5 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dy5(fy5 fy5Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = fy5Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        fy5 fy5Var = this.j;
        switch (b) {
            case 0:
                return new dy5(fy5Var, continuation, (byte) 0);
            case 1:
                return new dy5(fy5Var, continuation, (byte) 1);
            default:
                return new dy5(fy5Var, continuation, (byte) 2);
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
        return ((dy5) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objF;
        byte b = this.h;
        byte b2 = 9;
        fy5 fy5Var = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    o16 o16Var = fy5Var.j;
                    long jP = fy5Var.k.k.p();
                    this.i = true;
                    objF = o16Var.f(jP, this);
                    if (objF == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objF = ((gct) obj).b;
                }
                ect ectVar = gct.c;
                if (!(objF instanceof fct)) {
                    y.a("ConnectSuggestionsViewModel", "Synced contacts removed");
                }
                Throwable thB = gct.b(objF);
                if (thB != null) {
                    y.i("ConnectSuggestionsViewModel", "Problem removing synced contacts", thB);
                }
                return Unit.a;
            case 1:
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    o16 o16Var2 = fy5Var.j;
                    o16Var2.getClass();
                    Object objQ = uq50.q(new w8b(new k0(p45.G(a930.p(new ia(o16Var2, continuation, b2)), o16Var2.e), (byte) 16), (byte) 1), this);
                    if (objQ != obj2) {
                        objQ = Unit.a;
                    }
                    if (objQ == obj2) {
                        return obj2;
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
                Object obj3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    this.i = true;
                    o16 o16Var3 = fy5Var.j;
                    o16Var3.getClass();
                    Object objQ2 = uq50.q(new w8b(new k0(p45.G(a930.p(new ia(o16Var3, continuation, b2)), o16Var3.e), (byte) 16), (byte) 1), this);
                    if (objQ2 != obj3) {
                        objQ2 = Unit.a;
                    }
                    if (objQ2 == obj3) {
                        return obj3;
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
