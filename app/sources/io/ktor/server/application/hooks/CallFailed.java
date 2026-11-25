package io.ktor.server.application.hooks;

import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.to6;
import defpackage.vo6;
import defpackage.y3e;
import io.ktor.server.application.ApplicationCallPipeline;
import io.ktor.server.application.Hook;
import io.ktor.server.application.PipelineCall;
import io.ktor.util.pipeline.InvalidPhaseException;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.pipeline.PipelinePhase;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002*\u0012&\u0012$\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJA\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2(\u0010\f\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lio/ktor/server/application/hooks/CallFailed;", "Lio/ktor/server/application/Hook;", "Lkotlin/Function3;", "Lio/ktor/server/application/ApplicationCall;", "", "Lkotlin/coroutines/Continuation;", "", "", "<init>", "()V", "Lio/ktor/server/application/ApplicationCallPipeline;", "pipeline", "handler", "install", "(Lio/ktor/server/application/ApplicationCallPipeline;Ly3e;)V", "Lio/ktor/util/pipeline/PipelinePhase;", "phase", "Lio/ktor/util/pipeline/PipelinePhase;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CallFailed implements Hook<y3e> {
    public static final CallFailed INSTANCE = new CallFailed();
    private static final PipelinePhase phase = new PipelinePhase("BeforeSetup");

    /* JADX INFO: renamed from: io.ktor.server.application.hooks.CallFailed$install$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/server/application/PipelineCall;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.application.hooks.CallFailed$install$1", f = "CommonHooks.kt", l = {48, 52}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements y3e {
        final /* synthetic */ y3e $handler;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: io.ktor.server.application.hooks.CallFailed$install$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
        @pf8(c = "io.ktor.server.application.hooks.CallFailed$install$1$1", f = "CommonHooks.kt", l = {49}, m = "invokeSuspend")
        public static final class C00501 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
            final /* synthetic */ PipelineContext<Unit, PipelineCall> $$this$intercept;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00501(PipelineContext<Unit, PipelineCall> pipelineContext, Continuation<? super C00501> continuation) {
                super(2, continuation);
                this.$$this$intercept = pipelineContext;
            }

            @Override // defpackage.x23
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00501(this.$$this$intercept, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
                return ((C00501) create(to6Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // defpackage.x23
            public final Object invokeSuspend(Object obj) {
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    hzg.W(obj);
                    PipelineContext<Unit, PipelineCall> pipelineContext = this.$$this$intercept;
                    this.label = 1;
                    if (pipelineContext.proceed(this) == vo6Var) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(y3e y3eVar, Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
            this.$handler = y3eVar;
        }

        @Override // defpackage.y3e
        public final Object invoke(PipelineContext<Unit, PipelineCall> pipelineContext, Unit unit, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$handler, continuation);
            anonymousClass1.L$0 = pipelineContext;
            return anonymousClass1.invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0059  */
        /* JADX WARN: Code duplicated, block: B:27:0x006e  */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
        
            if (defpackage.al6.a0(r1, r6) == r0) goto L21;
         */
        @Override // defpackage.x23
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
                int r1 = r6.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2c
                if (r1 == r4) goto L1f
                if (r1 != r3) goto L19
                java.lang.Object r0 = r6.L$1
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                java.lang.Object r6 = r6.L$0
                io.ktor.util.pipeline.PipelineContext r6 = (io.ktor.util.pipeline.PipelineContext) r6
                defpackage.hzg.W(r7)
                goto L5b
            L19:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.k530.f(r6)
                return r2
            L1f:
                java.lang.Object r1 = r6.L$0
                io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
                defpackage.hzg.W(r7)     // Catch: java.lang.Throwable -> L27
                goto L6b
            L27:
                r7 = move-exception
                r5 = r1
                r1 = r7
                r7 = r5
                goto L44
            L2c:
                defpackage.hzg.W(r7)
                java.lang.Object r7 = r6.L$0
                io.ktor.util.pipeline.PipelineContext r7 = (io.ktor.util.pipeline.PipelineContext) r7
                io.ktor.server.application.hooks.CallFailed$install$1$1 r1 = new io.ktor.server.application.hooks.CallFailed$install$1$1     // Catch: java.lang.Throwable -> L43
                r1.<init>(r7, r2)     // Catch: java.lang.Throwable -> L43
                r6.L$0 = r7     // Catch: java.lang.Throwable -> L43
                r6.label = r4     // Catch: java.lang.Throwable -> L43
                java.lang.Object r6 = defpackage.al6.a0(r1, r6)     // Catch: java.lang.Throwable -> L43
                if (r6 != r0) goto L6b
                goto L58
            L43:
                r1 = move-exception
            L44:
                y3e r2 = r6.$handler
                java.lang.Object r4 = r7.getContext()
                io.ktor.server.application.PipelineCall r4 = (io.ktor.server.application.PipelineCall) r4
                r6.L$0 = r7
                r6.L$1 = r1
                r6.label = r3
                java.lang.Object r6 = r2.invoke(r4, r1, r6)
                if (r6 != r0) goto L59
            L58:
                return r0
            L59:
                r6 = r7
                r0 = r1
            L5b:
                java.lang.Object r6 = r6.getContext()
                io.ktor.server.application.PipelineCall r6 = (io.ktor.server.application.PipelineCall) r6
                io.ktor.server.response.PipelineResponse r6 = r6.getResponse()
                boolean r6 = r6.getIsSent()
                if (r6 == 0) goto L6e
            L6b:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            L6e:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.application.hooks.CallFailed.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private CallFailed() {
    }

    @Override // io.ktor.server.application.Hook
    public void install(ApplicationCallPipeline pipeline, y3e handler) throws InvalidPhaseException {
        pipeline.getClass();
        handler.getClass();
        PipelinePhase setup = ApplicationCallPipeline.INSTANCE.getSetup();
        PipelinePhase pipelinePhase = phase;
        pipeline.insertPhaseBefore(setup, pipelinePhase);
        pipeline.intercept(pipelinePhase, new AnonymousClass1(handler, null));
    }
}
