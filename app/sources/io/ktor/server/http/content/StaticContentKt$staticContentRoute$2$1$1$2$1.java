package io.ktor.server.http.content;

import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.vo6;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.routing.RoutingCall;
import io.ktor.server.routing.RoutingContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/routing/RoutingContext;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.server.http.content.StaticContentKt$staticContentRoute$2$1$1$2$1", f = "StaticContent.kt", l = {625}, m = "invokeSuspend")
public final class StaticContentKt$staticContentRoute$2$1$1$2$1 extends lwx implements Function2<RoutingContext, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<ApplicationCall, Continuation<? super Unit>, Object> $handler;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public StaticContentKt$staticContentRoute$2$1$1$2$1(Function2<? super ApplicationCall, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super StaticContentKt$staticContentRoute$2$1$1$2$1> continuation) {
        super(2, continuation);
        this.$handler = function2;
    }

    @Override // defpackage.x23
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        StaticContentKt$staticContentRoute$2$1$1$2$1 staticContentKt$staticContentRoute$2$1$1$2$1 = new StaticContentKt$staticContentRoute$2$1$1$2$1(this.$handler, continuation);
        staticContentKt$staticContentRoute$2$1$1$2$1.L$0 = obj;
        return staticContentKt$staticContentRoute$2$1$1$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(RoutingContext routingContext, Continuation<? super Unit> continuation) {
        return ((StaticContentKt$staticContentRoute$2$1$1$2$1) create(routingContext, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            hzg.W(obj);
            RoutingContext routingContext = (RoutingContext) this.L$0;
            Function2<ApplicationCall, Continuation<? super Unit>, Object> function2 = this.$handler;
            RoutingCall call = routingContext.getCall();
            this.label = 1;
            if (function2.invoke(call, this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }
}
