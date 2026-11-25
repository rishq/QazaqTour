package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tdd extends lwx implements Function1 {
    public final /* synthetic */ long h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tdd(long j, Continuation continuation) {
        super(1, continuation);
        this.h = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new tdd(this.h, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((tdd) create((Continuation) obj)).invokeSuspend(Unit.a);
        throw null;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        throw new TimeoutCancellationException("Timed out waiting for " + ((Object) wu9.r(this.h)), null);
    }
}
