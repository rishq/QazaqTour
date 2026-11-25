package defpackage;

import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q7m extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ NavigatorComposeFragment i;
    public final /* synthetic */ uhl j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7m(uhl uhlVar, NavigatorComposeFragment navigatorComposeFragment, Continuation continuation) {
        super(2, continuation);
        this.j = uhlVar;
        this.i = navigatorComposeFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        uhl uhlVar = this.j;
        NavigatorComposeFragment navigatorComposeFragment = this.i;
        switch (b) {
            case 0:
                return new q7m(uhlVar, navigatorComposeFragment, continuation);
            default:
                return new q7m(navigatorComposeFragment, uhlVar, continuation);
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
        return ((q7m) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        byte b = this.h;
        uhl uhlVar = this.j;
        NavigatorComposeFragment navigatorComposeFragment = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                rie rieVar = (rie) uhlVar.getValue();
                if (rieVar != null) {
                    e6x e6xVar = navigatorComposeFragment.n0().m;
                    do {
                        value = e6xVar.getValue();
                    } while (!e6xVar.k(value, rieVar));
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                y6m y6mVar = (y6m) uhlVar.getValue();
                if (y6mVar instanceof w6m) {
                    navigatorComposeFragment.s0().T(((w6m) y6mVar).a);
                } else if (Intrinsics.f(y6mVar, x6m.a)) {
                    navigatorComposeFragment.o0().A(true);
                } else if (!Intrinsics.f(y6mVar, v6m.a)) {
                    k530.a();
                    return null;
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7m(NavigatorComposeFragment navigatorComposeFragment, uhl uhlVar, Continuation continuation) {
        super(2, continuation);
        this.i = navigatorComposeFragment;
        this.j = uhlVar;
    }
}
