package io.ktor.server.routing;

import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.y3e;
import io.ktor.server.application.PipelineCall;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/server/application/PipelineCall;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.server.routing.RoutingRoot$Plugin$install$1", f = "RoutingRoot.kt", l = {154}, m = "invokeSuspend")
public final class RoutingRoot$Plugin$install$1 extends lwx implements y3e {
    final /* synthetic */ RoutingRoot $routingRoot;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoutingRoot$Plugin$install$1(RoutingRoot routingRoot, Continuation<? super RoutingRoot$Plugin$install$1> continuation) {
        super(3, continuation);
        this.$routingRoot = routingRoot;
    }

    @Override // defpackage.y3e
    public final Object invoke(PipelineContext<Unit, PipelineCall> pipelineContext, Unit unit, Continuation<? super Unit> continuation) {
        RoutingRoot$Plugin$install$1 routingRoot$Plugin$install$1 = new RoutingRoot$Plugin$install$1(this.$routingRoot, continuation);
        routingRoot$Plugin$install$1.L$0 = pipelineContext;
        return routingRoot$Plugin$install$1.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            hzg.W(obj);
            PipelineContext<Unit, PipelineCall> pipelineContext = (PipelineContext) this.L$0;
            RoutingRoot routingRoot = this.$routingRoot;
            this.label = 1;
            if (routingRoot.interceptor(pipelineContext, this) == vo6Var) {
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
