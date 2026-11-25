package io.ktor.server.routing;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import defpackage.ceh;
import defpackage.fgh;
import defpackage.fmt;
import defpackage.hzg;
import defpackage.k530;
import defpackage.pf8;
import defpackage.tos;
import defpackage.vo6;
import defpackage.xwt;
import defpackage.yk6;
import io.ktor.events.EventDefinition;
import io.ktor.http.ContentType;
import io.ktor.http.Parameters;
import io.ktor.server.application.Application;
import io.ktor.server.application.ApplicationCallPipeline;
import io.ktor.server.application.BaseApplicationPlugin;
import io.ktor.server.application.PipelineCall;
import io.ktor.server.request.ApplicationReceivePipeline;
import io.ktor.server.response.ApplicationSendPipeline;
import io.ktor.util.AttributeKey;
import io.ktor.util.debug.ContextUtilsKt;
import io.ktor.util.pipeline.Pipeline;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.KtorDsl;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@KtorDsl
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0004\b\u0007\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0001*B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u0012\u001a\u00020\u00072\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u000fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J4\u0010\u0017\u001a\u00020\u00072\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018JX\u0010\"\u001a\u00028\u0002\"\b\b\u0000\u0010\u001a*\u00020\u0019\"\b\b\u0001\u0010\u001b*\u00020\u0019\"\u0014\b\u0002\u0010\u001d*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001c2\u0006\u0010\u001e\u001a\u00028\u00022\u0006\u0010\u001f\u001a\u00028\u00022\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00020 H\u0082\b¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010&R&\u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\n0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lio/ktor/server/routing/RoutingRoot;", "Lio/ktor/server/routing/RoutingNode;", "Lio/ktor/server/routing/Routing;", "Lio/ktor/server/application/Application;", ContentType.Application.TYPE, "<init>", "(Lio/ktor/server/application/Application;)V", "", "addDefaultTracing", "()V", "Lkotlin/Function1;", "Lio/ktor/server/routing/RoutingResolveTrace;", "block", "trace", "(Lkotlin/jvm/functions/Function1;)V", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/server/application/PipelineCall;", CoreConstants.CONTEXT_SCOPE_VALUE, "interceptor", "(Lio/ktor/util/pipeline/PipelineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", xwt.TYPE, "Lio/ktor/http/Parameters;", "parameters", "executeResult", "(Lio/ktor/util/pipeline/PipelineContext;Lio/ktor/server/routing/RoutingNode;Lio/ktor/http/Parameters;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Subject", "Context", "Lio/ktor/util/pipeline/Pipeline;", "P", "first", "second", "Lkotlin/Function0;", "build", "merge", "(Lio/ktor/util/pipeline/Pipeline;Lio/ktor/util/pipeline/Pipeline;Lkotlin/jvm/functions/Function0;)Lio/ktor/util/pipeline/Pipeline;", "Lio/ktor/server/application/Application;", "getApplication", "()Lio/ktor/server/application/Application;", "", "tracers", "Ljava/util/List;", "Plugin", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RoutingRoot extends RoutingNode implements Routing {
    private static final AttributeKey<RoutingRoot> key;
    private final Application application;
    private final List<Function1<RoutingResolveTrace, Unit>> tracers;

    /* JADX INFO: renamed from: Plugin, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0 == true ? 1 : 0);
    private static final EventDefinition<RoutingCall> RoutingCallStarted = new EventDefinition<>();
    private static final EventDefinition<RoutingCall> RoutingCallFinished = new EventDefinition<>();

    /* JADX INFO: renamed from: io.ktor.server.routing.RoutingRoot$executeResult$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.routing.RoutingRoot", f = "RoutingRoot.kt", l = {206}, m = "executeResult")
    public static final class AnonymousClass1 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return RoutingRoot.this.executeResult(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.routing.RoutingRoot$interceptor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.routing.RoutingRoot", f = "RoutingRoot.kt", l = {69, 71}, m = "interceptor")
    public static final class C04441 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04441(Continuation<? super C04441> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return RoutingRoot.this.interceptor(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        fgh fghVarB = null;
        ceh cehVarB = tos.a.b(RoutingRoot.class);
        try {
            fghVarB = tos.b(RoutingRoot.class);
        } catch (Throwable unused) {
        }
        key = new AttributeKey<>("Routing", new TypeInfo(cehVarB, fghVarB));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoutingRoot(Application application) {
        super(null, new RootRouteSelector(application.getRootPath()), application.getDevelopmentMode(), application.getEnvironment());
        application.getClass();
        this.application = application;
        this.tracers = new ArrayList();
        addDefaultTracing();
    }

    private final void addDefaultTracing() {
        this.tracers.add(new fmt(HttpConstants.CR));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addDefaultTracing$lambda$0(RoutingResolveTrace routingResolveTrace) {
        routingResolveTrace.getClass();
        if (RoutingRootKt.getLOGGER().isTraceEnabled()) {
            RoutingRootKt.getLOGGER().trace(routingResolveTrace.buildText());
        }
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object executeResult(PipelineContext<Unit, PipelineCall> pipelineContext, RoutingNode routingNode, Parameters parameters, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ApplicationReceivePipeline applicationReceivePipeline;
        ApplicationSendPipeline applicationSendPipeline;
        RoutingCall routingCall;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Level.ALL_INT) != 0) {
                anonymousClass1.label = i - Level.ALL_INT;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            routingCall = (RoutingCall) anonymousClass1.L$0;
            try {
                hzg.W(obj);
                this.application.getMonitor().raise(RoutingCallFinished, routingCall);
                return Unit.a;
            } catch (Throwable th) {
                th = th;
                this.application.getMonitor().raise(RoutingCallFinished, routingCall);
                throw th;
            }
        }
        hzg.W(obj);
        ApplicationCallPipeline applicationCallPipelineBuildPipeline$ktor_server_core = routingNode.buildPipeline$ktor_server_core();
        ApplicationReceivePipeline pipeline = pipelineContext.getContext().getRequest().getPipeline();
        ApplicationReceivePipeline receivePipeline = applicationCallPipelineBuildPipeline$ktor_server_core.getReceivePipeline();
        if (pipeline.isEmpty()) {
            applicationReceivePipeline = receivePipeline;
        } else if (receivePipeline.isEmpty()) {
            applicationReceivePipeline = pipeline;
        } else {
            ApplicationReceivePipeline applicationReceivePipeline2 = new ApplicationReceivePipeline(getDevelopmentMode());
            applicationReceivePipeline2.merge(pipeline);
            applicationReceivePipeline2.merge(receivePipeline);
            applicationReceivePipeline = applicationReceivePipeline2;
        }
        ApplicationSendPipeline pipeline2 = pipelineContext.getContext().getResponse().getPipeline();
        ApplicationSendPipeline sendPipeline = applicationCallPipelineBuildPipeline$ktor_server_core.getSendPipeline();
        if (pipeline2.isEmpty()) {
            applicationSendPipeline = sendPipeline;
        } else if (sendPipeline.isEmpty()) {
            applicationSendPipeline = pipeline2;
        } else {
            ApplicationSendPipeline applicationSendPipeline2 = new ApplicationSendPipeline(getDevelopmentMode());
            applicationSendPipeline2.merge(pipeline2);
            applicationSendPipeline2.merge(sendPipeline);
            applicationSendPipeline = applicationSendPipeline2;
        }
        RoutingPipelineCall routingPipelineCall = new RoutingPipelineCall(pipelineContext.getContext(), routingNode, pipelineContext.getCoroutineContext(), applicationReceivePipeline, applicationSendPipeline, parameters);
        RoutingCall routingCall2 = new RoutingCall(routingPipelineCall);
        this.application.getMonitor().raise(RoutingCallStarted, routingCall2);
        try {
            RoutingRoot$executeResult$$inlined$execute$1 routingRoot$executeResult$$inlined$execute$1 = new RoutingRoot$executeResult$$inlined$execute$1(applicationCallPipelineBuildPipeline$ktor_server_core, routingPipelineCall, null);
            anonymousClass1.L$0 = routingCall2;
            anonymousClass1.label = 1;
            if (ContextUtilsKt.initContextInDebugMode(routingRoot$executeResult$$inlined$execute$1, anonymousClass1) == vo6Var) {
                return vo6Var;
            }
            routingCall = routingCall2;
            this.application.getMonitor().raise(RoutingCallFinished, routingCall);
            return Unit.a;
        } catch (Throwable th2) {
            th = th2;
            routingCall = routingCall2;
            this.application.getMonitor().raise(RoutingCallFinished, routingCall);
            throw th;
        }
    }

    private final <Subject, Context, P extends Pipeline<Subject, Context>> P merge(P first, P second, Function0<? extends P> build) {
        if (first.isEmpty()) {
            return second;
        }
        if (second.isEmpty()) {
            return first;
        }
        P p = (P) build.invoke();
        p.merge(first);
        p.merge(second);
        return p;
    }

    public final Application getApplication() {
        return this.application;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006c, code lost:
    
        if (executeResult(r8, r2, r9, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object interceptor(io.ktor.util.pipeline.PipelineContext<kotlin.Unit, io.ktor.server.application.PipelineCall> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof io.ktor.server.routing.RoutingRoot.C04441
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.server.routing.RoutingRoot$interceptor$1 r0 = (io.ktor.server.routing.RoutingRoot.C04441) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.server.routing.RoutingRoot$interceptor$1 r0 = new io.ktor.server.routing.RoutingRoot$interceptor$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L39
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r9)
            goto L6f
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r3
        L31:
            java.lang.Object r8 = r0.L$0
            io.ktor.util.pipeline.PipelineContext r8 = (io.ktor.util.pipeline.PipelineContext) r8
            defpackage.hzg.W(r9)
            goto L54
        L39:
            defpackage.hzg.W(r9)
            io.ktor.server.routing.RoutingResolveContext r9 = new io.ktor.server.routing.RoutingResolveContext
            java.lang.Object r2 = r8.getContext()
            io.ktor.server.application.PipelineCall r2 = (io.ktor.server.application.PipelineCall) r2
            java.util.List<kotlin.jvm.functions.Function1<io.ktor.server.routing.RoutingResolveTrace, kotlin.Unit>> r6 = r7.tracers
            r9.<init>(r7, r2, r6)
            r0.L$0 = r8
            r0.label = r5
            java.lang.Object r9 = r9.resolve(r0)
            if (r9 != r1) goto L54
            goto L6e
        L54:
            io.ktor.server.routing.RoutingResolveResult r9 = (io.ktor.server.routing.RoutingResolveResult) r9
            boolean r2 = r9 instanceof io.ktor.server.routing.RoutingResolveResult.Success
            if (r2 == 0) goto L72
            io.ktor.server.routing.RoutingNode r2 = r9.getRoute()
            io.ktor.server.routing.RoutingResolveResult$Success r9 = (io.ktor.server.routing.RoutingResolveResult.Success) r9
            io.ktor.http.Parameters r9 = r9.getParameters()
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r7 = r7.executeResult(r8, r2, r9, r0)
            if (r7 != r1) goto L6f
        L6e:
            return r1
        L6f:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L72:
            boolean r7 = r9 instanceof io.ktor.server.routing.RoutingResolveResult.Failure
            if (r7 == 0) goto L90
            java.lang.Object r7 = r8.getContext()
            io.ktor.server.application.PipelineCall r7 = (io.ktor.server.application.PipelineCall) r7
            io.ktor.util.Attributes r7 = r7.getAttributes()
            io.ktor.util.AttributeKey r8 = io.ktor.server.routing.RoutingRootKt.getRoutingFailureStatusCode()
            io.ktor.server.routing.RoutingResolveResult$Failure r9 = (io.ktor.server.routing.RoutingResolveResult.Failure) r9
            io.ktor.http.HttpStatusCode r9 = r9.getErrorStatusCode()
            r7.put(r8, r9)
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L90:
            defpackage.k530.a()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.routing.RoutingRoot.interceptor(io.ktor.util.pipeline.PipelineContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // io.ktor.server.routing.Routing
    public void trace(Function1<? super RoutingResolveTrace, Unit> block) {
        block.getClass();
        this.tracers.add(block);
    }

    /* JADX INFO: renamed from: io.ktor.server.routing.RoutingRoot$Plugin, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J0\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lio/ktor/server/routing/RoutingRoot$Plugin;", "Lio/ktor/server/application/BaseApplicationPlugin;", "Lio/ktor/server/application/Application;", "Lio/ktor/server/routing/Routing;", "Lio/ktor/server/routing/RoutingRoot;", "<init>", "()V", "pipeline", "Lkotlin/Function1;", "", "Lr5c;", "configure", "install", "(Lio/ktor/server/application/Application;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/RoutingRoot;", "Lio/ktor/events/EventDefinition;", "Lio/ktor/server/routing/RoutingCall;", "RoutingCallStarted", "Lio/ktor/events/EventDefinition;", "getRoutingCallStarted", "()Lio/ktor/events/EventDefinition;", "RoutingCallFinished", "getRoutingCallFinished", "Lio/ktor/util/AttributeKey;", Action.KEY_ATTRIBUTE, "Lio/ktor/util/AttributeKey;", "getKey", "()Lio/ktor/util/AttributeKey;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements BaseApplicationPlugin<Application, Routing, RoutingRoot> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // io.ktor.server.application.Plugin
        public AttributeKey<RoutingRoot> getKey() {
            return RoutingRoot.key;
        }

        public final EventDefinition<RoutingCall> getRoutingCallFinished() {
            return RoutingRoot.RoutingCallFinished;
        }

        public final EventDefinition<RoutingCall> getRoutingCallStarted() {
            return RoutingRoot.RoutingCallStarted;
        }

        public RoutingRoot install(Application pipeline, Function1<? super Routing, Unit> configure) {
            pipeline.getClass();
            configure.getClass();
            RoutingRoot routingRoot = new RoutingRoot(pipeline);
            configure.invoke(routingRoot);
            pipeline.intercept(ApplicationCallPipeline.INSTANCE.getCall(), new RoutingRoot$Plugin$install$1(routingRoot, null));
            return routingRoot;
        }

        private Companion() {
        }

        @Override // io.ktor.server.application.Plugin
        public /* bridge */ /* synthetic */ Object install(Pipeline pipeline, Function1 function1) {
            return install((Application) pipeline, (Function1<? super Routing, Unit>) function1);
        }
    }
}
