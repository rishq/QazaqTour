package io.ktor.server.routing;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.y3e;
import io.ktor.server.application.PipelineCall;
import io.ktor.server.application.PipelineCallKt;
import io.ktor.util.pipeline.PipelineContext;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/server/application/PipelineCall;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.server.routing.RoutingNode$buildPipeline$1$1", f = "RoutingNode.kt", l = {ModuleDescriptor.MODULE_VERSION}, m = "invokeSuspend")
public final class RoutingNode$buildPipeline$1$1 extends lwx implements y3e {
    final /* synthetic */ List<Function2<RoutingContext, Continuation<? super Unit>, Object>> $handlers;
    final /* synthetic */ int $index;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoutingNode$buildPipeline$1$1(List<Function2<RoutingContext, Continuation<? super Unit>, Object>> list, int i, Continuation<? super RoutingNode$buildPipeline$1$1> continuation) {
        super(3, continuation);
        this.$handlers = list;
        this.$index = i;
    }

    @Override // defpackage.y3e
    public final Object invoke(PipelineContext<Unit, PipelineCall> pipelineContext, Unit unit, Continuation<? super Unit> continuation) {
        RoutingNode$buildPipeline$1$1 routingNode$buildPipeline$1$1 = new RoutingNode$buildPipeline$1$1(this.$handlers, this.$index, continuation);
        routingNode$buildPipeline$1$1.L$0 = pipelineContext;
        return routingNode$buildPipeline$1$1.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            hzg.W(obj);
            PipelineCall pipelineCall = (PipelineCall) ((PipelineContext) this.L$0).getContext();
            pipelineCall.getClass();
            RoutingPipelineCall routingPipelineCall = (RoutingPipelineCall) pipelineCall;
            RoutingContext routingContext = new RoutingContext(new RoutingCall(routingPipelineCall));
            if (PipelineCallKt.isHandled(routingPipelineCall)) {
                return Unit.a;
            }
            Function2<RoutingContext, Continuation<? super Unit>, Object> function2 = this.$handlers.get(this.$index);
            this.label = 1;
            if (function2.invoke(routingContext, this) == vo6Var) {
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
