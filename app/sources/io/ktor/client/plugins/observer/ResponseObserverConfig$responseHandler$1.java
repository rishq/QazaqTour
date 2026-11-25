package io.ktor.client.plugins.observer;

import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.vo6;
import io.ktor.client.statement.HttpResponse;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lio/ktor/client/statement/HttpResponse;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.client.plugins.observer.ResponseObserverConfig$responseHandler$1", f = "ResponseObserver.kt", l = {}, m = "invokeSuspend")
public final class ResponseObserverConfig$responseHandler$1 extends lwx implements Function2<HttpResponse, Continuation<? super Unit>, Object> {
    int label;

    public ResponseObserverConfig$responseHandler$1(Continuation<? super ResponseObserverConfig$responseHandler$1> continuation) {
        super(2, continuation);
    }

    @Override // defpackage.x23
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ResponseObserverConfig$responseHandler$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(HttpResponse httpResponse, Continuation<? super Unit> continuation) {
        return ((ResponseObserverConfig$responseHandler$1) create(httpResponse, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            hzg.W(obj);
            return Unit.a;
        }
        k530.f("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
