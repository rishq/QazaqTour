package io.ktor.server.engine;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import defpackage.ceh;
import defpackage.fgh;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.tos;
import defpackage.vo6;
import defpackage.y3e;
import defpackage.yk6;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.server.application.Application;
import io.ktor.server.application.ApplicationCallPipeline;
import io.ktor.server.application.PipelineCall;
import io.ktor.server.application.PipelineCallKt;
import io.ktor.server.http.content.HttpStatusCodeContent;
import io.ktor.server.response.ApplicationSendPipeline;
import io.ktor.server.routing.RoutingRootKt;
import io.ktor.util.pipeline.InvalidPhaseException;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.pipeline.PipelinePhase;
import io.ktor.util.reflect.TypeInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a \u0010\u0003\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0082@¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0006\u001a\u00020\u0001*\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0001*\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/server/application/PipelineCall;", "verifyHostHeader", "(Lio/ktor/util/pipeline/PipelineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/server/application/Application;", "installDefaultInterceptors", "(Lio/ktor/server/application/Application;)V", "installDefaultTransformationChecker", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BaseApplicationEngineKt {

    /* JADX INFO: renamed from: io.ktor.server.engine.BaseApplicationEngineKt$installDefaultInterceptors$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/server/application/PipelineCall;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.engine.BaseApplicationEngineKt$installDefaultInterceptors$1", f = "BaseApplicationEngine.kt", l = {138}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements y3e {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        @Override // defpackage.y3e
        public final Object invoke(PipelineContext<Unit, PipelineCall> pipelineContext, Unit unit, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = pipelineContext;
            return anonymousClass1.invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            fgh fghVarB = null;
            if (i == 0) {
                hzg.W(obj);
                PipelineContext pipelineContext = (PipelineContext) this.L$0;
                if (PipelineCallKt.isHandled((PipelineCall) pipelineContext.getContext())) {
                    return Unit.a;
                }
                HttpStatusCode status = ((PipelineCall) pipelineContext.getContext()).getResponse().getStatus();
                if (status == null && (status = (HttpStatusCode) ((PipelineCall) pipelineContext.getContext()).getAttributes().getOrNull(RoutingRootKt.getRoutingFailureStatusCode())) == null) {
                    status = HttpStatusCode.INSTANCE.getNotFound();
                }
                PipelineCall pipelineCall = (PipelineCall) pipelineContext.getContext();
                ceh cehVarB = tos.a.b(HttpStatusCode.class);
                try {
                    fghVarB = tos.b(HttpStatusCode.class);
                } catch (Throwable unused) {
                }
                TypeInfo typeInfo = new TypeInfo(cehVarB, fghVarB);
                this.label = 1;
                if (pipelineCall.respond(status, typeInfo, this) == vo6Var) {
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

    /* JADX INFO: renamed from: io.ktor.server.engine.BaseApplicationEngineKt$installDefaultInterceptors$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/server/application/PipelineCall;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.engine.BaseApplicationEngineKt$installDefaultInterceptors$2", f = "BaseApplicationEngine.kt", l = {111}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends lwx implements y3e {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override // defpackage.y3e
        public final Object invoke(PipelineContext<Unit, PipelineCall> pipelineContext, Unit unit, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = pipelineContext;
            return anonymousClass2.invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                PipelineContext pipelineContext = (PipelineContext) this.L$0;
                this.label = 1;
                if (BaseApplicationEngineKt.verifyHostHeader(pipelineContext, this) == vo6Var) {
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

    /* JADX INFO: renamed from: io.ktor.server.engine.BaseApplicationEngineKt$installDefaultTransformationChecker$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/server/application/PipelineCall;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.engine.BaseApplicationEngineKt$installDefaultTransformationChecker$1", f = "BaseApplicationEngine.kt", l = {119, 135}, m = "invokeSuspend")
    public static final class C04051 extends lwx implements y3e {
        private /* synthetic */ Object L$0;
        int label;

        public C04051(Continuation<? super C04051> continuation) {
            super(3, continuation);
        }

        @Override // defpackage.y3e
        public final Object invoke(PipelineContext<Unit, PipelineCall> pipelineContext, Unit unit, Continuation<? super Unit> continuation) {
            C04051 c04051 = new C04051(continuation);
            c04051.L$0 = pipelineContext;
            return c04051.invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
        
            if (r7 == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
        
            if (r8.respond(r1, r6, r7) == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
        
            return r0;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [io.ktor.util.pipeline.PipelineContext] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /* JADX WARN: Type inference failed for: r7v0, types: [io.ktor.server.engine.BaseApplicationEngineKt$installDefaultTransformationChecker$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r7v1, types: [io.ktor.server.engine.BaseApplicationEngineKt$installDefaultTransformationChecker$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r7v5 */
        /* JADX WARN: Type inference failed for: r7v6 */
        /* JADX WARN: Type inference failed for: r7v7 */
        /* JADX WARN: Type inference failed for: r8v2, types: [io.ktor.server.application.ApplicationCall, io.ktor.server.application.PipelineCall] */
        @Override // defpackage.x23
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
                int r1 = r7.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1f
                if (r1 == r4) goto L17
                if (r1 != r3) goto L11
                defpackage.hzg.W(r8)
                goto L5c
            L11:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.k530.f(r7)
                return r2
            L17:
                java.lang.Object r1 = r7.L$0
                io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
                defpackage.hzg.W(r8)     // Catch: io.ktor.server.plugins.CannotTransformContentToTypeException -> L32
                goto L5c
            L1f:
                defpackage.hzg.W(r8)
                java.lang.Object r8 = r7.L$0
                r1 = r8
                io.ktor.util.pipeline.PipelineContext r1 = (io.ktor.util.pipeline.PipelineContext) r1
                r7.L$0 = r1     // Catch: io.ktor.server.plugins.CannotTransformContentToTypeException -> L32
                r7.label = r4     // Catch: io.ktor.server.plugins.CannotTransformContentToTypeException -> L32
                java.lang.Object r7 = r1.proceed(r7)     // Catch: io.ktor.server.plugins.CannotTransformContentToTypeException -> L32
                if (r7 != r0) goto L5c
                goto L5b
            L32:
                java.lang.Object r8 = r1.getContext()
                io.ktor.server.application.PipelineCall r8 = (io.ktor.server.application.PipelineCall) r8
                io.ktor.http.HttpStatusCode$Companion r1 = io.ktor.http.HttpStatusCode.INSTANCE
                io.ktor.http.HttpStatusCode r1 = r1.getUnsupportedMediaType()
                uos r4 = defpackage.tos.a
                java.lang.Class<io.ktor.http.HttpStatusCode> r5 = io.ktor.http.HttpStatusCode.class
                ceh r4 = r4.b(r5)
                fgh r5 = defpackage.tos.b(r5)     // Catch: java.lang.Throwable -> L4b
                goto L4c
            L4b:
                r5 = r2
            L4c:
                io.ktor.util.reflect.TypeInfo r6 = new io.ktor.util.reflect.TypeInfo
                r6.<init>(r4, r5)
                r7.L$0 = r2
                r7.label = r3
                java.lang.Object r7 = r8.respond(r1, r6, r7)
                if (r7 != r0) goto L5c
            L5b:
                return r0
            L5c:
                kotlin.Unit r7 = kotlin.Unit.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.engine.BaseApplicationEngineKt.C04051.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.engine.BaseApplicationEngineKt$installDefaultTransformationChecker$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/server/application/PipelineCall;", "subject"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.engine.BaseApplicationEngineKt$installDefaultTransformationChecker$2", f = "BaseApplicationEngine.kt", l = {129}, m = "invokeSuspend")
    public static final class C04062 extends lwx implements y3e {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C04062(Continuation<? super C04062> continuation) {
            super(3, continuation);
        }

        @Override // defpackage.y3e
        public final Object invoke(PipelineContext<Object, PipelineCall> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            C04062 c04062 = new C04062(continuation);
            c04062.L$0 = pipelineContext;
            c04062.L$1 = obj;
            return c04062.invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                PipelineContext pipelineContext = (PipelineContext) this.L$0;
                if (!(this.L$1 instanceof OutgoingContent)) {
                    HttpStatusCodeContent httpStatusCodeContent = new HttpStatusCodeContent(HttpStatusCode.INSTANCE.getNotAcceptable());
                    this.L$0 = null;
                    this.label = 1;
                    if (pipelineContext.proceedWith(httpStatusCodeContent, this) == vo6Var) {
                        return vo6Var;
                    }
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

    /* JADX INFO: renamed from: io.ktor.server.engine.BaseApplicationEngineKt$verifyHostHeader$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.engine.BaseApplicationEngineKt", f = "BaseApplicationEngine.kt", l = {SyslogConstants.LOG_LOCAL1}, m = "verifyHostHeader")
    public static final class C04071 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04071(Continuation<? super C04071> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return BaseApplicationEngineKt.verifyHostHeader(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void installDefaultInterceptors(Application application) {
        ApplicationCallPipeline.Companion companion = ApplicationCallPipeline.INSTANCE;
        application.intercept(companion.getFallback(), new AnonymousClass1(null));
        application.intercept(companion.getCall(), new AnonymousClass2(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void installDefaultTransformationChecker(Application application) throws InvalidPhaseException {
        application.intercept(ApplicationCallPipeline.INSTANCE.getPlugins(), new C04051(null));
        PipelinePhase pipelinePhase = new PipelinePhase("BodyTransformationCheckPostRender");
        application.getSendPipeline().insertPhaseAfter(ApplicationSendPipeline.INSTANCE.getRender(), pipelinePhase);
        application.getSendPipeline().intercept(pipelinePhase, new C04062(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object verifyHostHeader(PipelineContext<Unit, PipelineCall> pipelineContext, Continuation<? super Unit> continuation) {
        C04071 c04071;
        if (continuation instanceof C04071) {
            c04071 = (C04071) continuation;
            int i = c04071.label;
            if ((i & Level.ALL_INT) != 0) {
                c04071.label = i - Level.ALL_INT;
            } else {
                c04071 = new C04071(continuation);
            }
        } else {
            c04071 = new C04071(continuation);
        }
        Object obj = c04071.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04071.label;
        fgh fghVarB = null;
        if (i2 == 0) {
            hzg.W(obj);
            List<String> all = pipelineContext.getContext().getRequest().getHeaders().getAll(HttpHeaders.INSTANCE.getHost());
            if (all == null) {
                return Unit.a;
            }
            if (all.size() > 1) {
                PipelineCall context = pipelineContext.getContext();
                HttpStatusCode badRequest = HttpStatusCode.INSTANCE.getBadRequest();
                ceh cehVarB = tos.a.b(HttpStatusCode.class);
                try {
                    fghVarB = tos.b(HttpStatusCode.class);
                } catch (Throwable unused) {
                }
                TypeInfo typeInfo = new TypeInfo(cehVarB, fghVarB);
                c04071.L$0 = pipelineContext;
                c04071.label = 1;
                if (context.respond(badRequest, typeInfo, c04071) == vo6Var) {
                    return vo6Var;
                }
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        pipelineContext = (PipelineContext) c04071.L$0;
        hzg.W(obj);
        pipelineContext.finish();
        return Unit.a;
    }
}
