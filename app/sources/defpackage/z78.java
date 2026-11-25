package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z78 extends lwx implements Function1 {
    public boolean h;

    public z78() {
        super(1, null);
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new z78(1, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((z78) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            this.h = true;
            throw null;
        }
        if (z) {
            hzg.W(obj);
            return Unit.a;
        }
        k530.f("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
