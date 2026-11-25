package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d8i extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ l8i j;
    public final /* synthetic */ ycd k;
    public final /* synthetic */ Function2 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d8i(l8i l8iVar, ycd ycdVar, Function2 function2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = l8iVar;
        this.k = ycdVar;
        this.l = function2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new d8i(this.j, this.k, this.l, continuation, (byte) 0);
            default:
                return new d8i(this.j, this.k, this.l, continuation, (byte) 1);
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
        return ((d8i) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    k7i k7iVar = k7i.STARTED;
                    c8i c8iVar = new c8i(this.k, this.l, null, (byte) 0);
                    this.i = true;
                    if (e78.Q(this.j, k7iVar, c8iVar, this) == vo6Var) {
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
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    k7i k7iVar2 = k7i.STARTED;
                    c8i c8iVar2 = new c8i(this.k, this.l, null, (byte) 1);
                    this.i = true;
                    if (e78.Q(this.j, k7iVar2, c8iVar2, this) == vo6Var2) {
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
}
