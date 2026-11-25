package io.ktor.server.application.hooks;

import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.y3e;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.application.ApplicationCallPipeline;
import io.ktor.server.application.Hook;
import io.ktor.server.application.PipelineCall;
import io.ktor.server.response.ApplicationSendPipeline;
import io.ktor.util.pipeline.PipelineContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lio/ktor/server/application/hooks/ResponseSent;", "Lio/ktor/server/application/Hook;", "Lkotlin/Function1;", "Lio/ktor/server/application/ApplicationCall;", "", "<init>", "()V", "Lio/ktor/server/application/ApplicationCallPipeline;", "pipeline", "handler", "install", "(Lio/ktor/server/application/ApplicationCallPipeline;Lkotlin/jvm/functions/Function1;)V", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResponseSent implements Hook<Function1<? super ApplicationCall, ? extends Unit>> {
    public static final ResponseSent INSTANCE = new ResponseSent();

    /* JADX INFO: renamed from: io.ktor.server.application.hooks.ResponseSent$install$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/server/application/PipelineCall;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.application.hooks.ResponseSent$install$1", f = "CommonHooks.kt", l = {128}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements y3e {
        final /* synthetic */ Function1<ApplicationCall, Unit> $handler;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super ApplicationCall, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$handler = function1;
        }

        @Override // defpackage.y3e
        public final Object invoke(PipelineContext<Object, PipelineCall> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$handler, continuation);
            anonymousClass1.L$0 = pipelineContext;
            return anonymousClass1.invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            PipelineContext pipelineContext;
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                PipelineContext pipelineContext2 = (PipelineContext) this.L$0;
                this.L$0 = pipelineContext2;
                this.label = 1;
                if (pipelineContext2.proceed(this) == vo6Var) {
                    return vo6Var;
                }
                pipelineContext = pipelineContext2;
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                pipelineContext = (PipelineContext) this.L$0;
                hzg.W(obj);
            }
            this.$handler.invoke((PipelineCall) pipelineContext.getContext());
            return Unit.a;
        }
    }

    private ResponseSent() {
    }

    /* JADX INFO: renamed from: install, reason: avoid collision after fix types in other method */
    public void install2(ApplicationCallPipeline pipeline, Function1<? super ApplicationCall, Unit> handler) {
        pipeline.getClass();
        handler.getClass();
        pipeline.getSendPipeline().intercept(ApplicationSendPipeline.INSTANCE.getEngine(), new AnonymousClass1(handler, null));
    }

    @Override // io.ktor.server.application.Hook
    public /* bridge */ /* synthetic */ void install(ApplicationCallPipeline applicationCallPipeline, Function1<? super ApplicationCall, ? extends Unit> function1) {
        install2(applicationCallPipeline, (Function1<? super ApplicationCall, Unit>) function1);
    }
}
