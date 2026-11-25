package defpackage;

import com.qazaqtour.navigator.ui.changeroute.ChangeRouteFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hg4 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ChangeRouteFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hg4(ChangeRouteFragment changeRouteFragment, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = changeRouteFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ChangeRouteFragment changeRouteFragment = this.j;
        switch (b) {
            case 0:
                return new hg4(changeRouteFragment, continuation, (byte) 0);
            default:
                return new hg4(changeRouteFragment, continuation, (byte) 1);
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
        return ((hg4) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        ChangeRouteFragment changeRouteFragment = this.j;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    e1s e1sVar = changeRouteFragment.T().i;
                    w8 w8Var = new w8(changeRouteFragment, (byte) 18);
                    this.i = true;
                    if (e1sVar.b.collect(w8Var, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    l8i viewLifecycleOwner = changeRouteFragment.getViewLifecycleOwner();
                    viewLifecycleOwner.getClass();
                    k7i k7iVar = k7i.STARTED;
                    hg4 hg4Var = new hg4(changeRouteFragment, continuation, (byte) 0);
                    this.i = true;
                    if (e78.Q(viewLifecycleOwner, k7iVar, hg4Var, this) == vo6Var2) {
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
