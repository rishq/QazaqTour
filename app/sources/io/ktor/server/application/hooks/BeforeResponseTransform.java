package io.ktor.server.application.hooks;

import defpackage.ceh;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.y3e;
import io.ktor.server.application.ApplicationCallPipeline;
import io.ktor.server.application.Hook;
import io.ktor.server.application.PipelineCall;
import io.ktor.server.response.ApplicationSendPipeline;
import io.ktor.util.pipeline.InvalidPhaseException;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.pipeline.PipelinePhase;
import io.ktor.util.reflect.TypeInfoJvmKt;
import io.ktor.utils.io.InternalAPI;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@InternalAPI
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012*\u0012&\u0012$\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00040\u0003B\u0015\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJA\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2(\u0010\r\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0011¨\u0006\u0012"}, d2 = {"Lio/ktor/server/application/hooks/BeforeResponseTransform;", "", "T", "Lio/ktor/server/application/Hook;", "Lkotlin/Function3;", "Lio/ktor/server/application/ApplicationCall;", "Lkotlin/coroutines/Continuation;", "Lceh;", "clazz", "<init>", "(Lceh;)V", "Lio/ktor/server/application/ApplicationCallPipeline;", "pipeline", "handler", "", "install", "(Lio/ktor/server/application/ApplicationCallPipeline;Ly3e;)V", "Lceh;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BeforeResponseTransform<T> implements Hook<y3e> {
    private final ceh clazz;

    /* JADX INFO: renamed from: io.ktor.server.application.hooks.BeforeResponseTransform$install$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/server/application/PipelineCall;", "body"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.application.hooks.BeforeResponseTransform$install$1", f = "CommonHooks.kt", l = {170}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements y3e {
        final /* synthetic */ y3e $handler;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;
        final /* synthetic */ BeforeResponseTransform<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BeforeResponseTransform<T> beforeResponseTransform, y3e y3eVar, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.this$0 = beforeResponseTransform;
            this.$handler = y3eVar;
        }

        @Override // defpackage.y3e
        public final Object invoke(PipelineContext<Object, PipelineCall> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$handler, continuation);
            anonymousClass1.L$0 = pipelineContext;
            anonymousClass1.L$1 = obj;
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
                Object obj2 = this.L$1;
                if (TypeInfoJvmKt.instanceOf(obj2, ((BeforeResponseTransform) this.this$0).clazz)) {
                    y3e y3eVar = this.$handler;
                    PipelineCall pipelineCall = (PipelineCall) pipelineContext2.getContext();
                    obj2.getClass();
                    this.L$0 = pipelineContext2;
                    this.label = 1;
                    Object objInvoke = y3eVar.invoke(pipelineCall, obj2, this);
                    if (objInvoke == vo6Var) {
                        return vo6Var;
                    }
                    obj = objInvoke;
                    pipelineContext = pipelineContext2;
                }
                return Unit.a;
            }
            if (i != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            pipelineContext = (PipelineContext) this.L$0;
            hzg.W(obj);
            pipelineContext.setSubject(obj);
            return Unit.a;
        }
    }

    public BeforeResponseTransform(ceh cehVar) {
        cehVar.getClass();
        this.clazz = cehVar;
    }

    @Override // io.ktor.server.application.Hook
    public void install(ApplicationCallPipeline pipeline, y3e handler) throws InvalidPhaseException {
        pipeline.getClass();
        handler.getClass();
        PipelinePhase pipelinePhase = new PipelinePhase("BeforeTransform");
        pipeline.getSendPipeline().insertPhaseBefore(ApplicationSendPipeline.INSTANCE.getTransform(), pipelinePhase);
        pipeline.getSendPipeline().intercept(pipelinePhase, new AnonymousClass1(this, handler, null));
    }
}
