package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g0p extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ h0p i;
    public final /* synthetic */ int j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0p(h0p h0pVar, int i, Continuation continuation) {
        super(2, continuation);
        this.i = h0pVar;
        this.j = i;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0p(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((g0p) create((xyu) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        h0p h0pVar = this.i;
        if (!z) {
            hzg.W(obj);
            this.h = true;
            if (h0pVar.i(this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        h0pVar.u(0.0f, h0pVar.j(this.j), true);
        return Unit.a;
    }
}
