package io.ktor.server.engine;

import defpackage.hzg;
import defpackage.i1f;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.tos;
import defpackage.vo6;
import defpackage.y3e;
import io.ktor.http.content.OutgoingContent;
import io.ktor.server.application.PipelineCall;
import io.ktor.server.application.PipelineCallKt;
import io.ktor.server.response.PipelineResponse;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/server/application/PipelineCall;", "body"}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.server.engine.BaseApplicationResponse$Companion$setupSendPipeline$1", f = "BaseApplicationResponse.kt", l = {341}, m = "invokeSuspend")
public final class BaseApplicationResponse$Companion$setupSendPipeline$1 extends lwx implements y3e {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public BaseApplicationResponse$Companion$setupSendPipeline$1(Continuation<? super BaseApplicationResponse$Companion$setupSendPipeline$1> continuation) {
        super(3, continuation);
    }

    @Override // defpackage.y3e
    public final Object invoke(PipelineContext<Object, PipelineCall> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
        BaseApplicationResponse$Companion$setupSendPipeline$1 baseApplicationResponse$Companion$setupSendPipeline$1 = new BaseApplicationResponse$Companion$setupSendPipeline$1(continuation);
        baseApplicationResponse$Companion$setupSendPipeline$1.L$0 = pipelineContext;
        baseApplicationResponse$Companion$setupSendPipeline$1.L$1 = obj;
        return baseApplicationResponse$Companion$setupSendPipeline$1.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            hzg.W(obj);
            PipelineContext pipelineContext = (PipelineContext) this.L$0;
            Object obj2 = this.L$1;
            if (PipelineCallKt.isHandled((PipelineCall) pipelineContext.getContext())) {
                return Unit.a;
            }
            if (!(obj2 instanceof OutgoingContent)) {
                i1f.j("Response pipeline couldn't transform '", tos.a.b(obj2.getClass()), "' to the OutgoingContent");
                return null;
            }
            PipelineResponse response = ((PipelineCall) pipelineContext.getContext()).getResponse();
            BaseApplicationResponse baseApplicationResponse = response instanceof BaseApplicationResponse ? (BaseApplicationResponse) response : null;
            if (baseApplicationResponse == null) {
                baseApplicationResponse = (BaseApplicationResponse) ((PipelineCall) pipelineContext.getContext()).getAttributes().get(BaseApplicationResponse.INSTANCE.getEngineResponseAttributeKey());
            }
            this.L$0 = null;
            this.label = 1;
            if (baseApplicationResponse.respondOutgoingContent((OutgoingContent) obj2, this) == vo6Var) {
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
