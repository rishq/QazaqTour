package io.ktor.server.engine;

import defpackage.cn3;
import defpackage.fe5;
import defpackage.ge5;
import defpackage.vo6;
import io.ktor.events.Events;
import io.ktor.server.application.Application;
import io.ktor.server.application.ApplicationEnvironment;
import io.ktor.server.application.DefaultApplicationEventsKt;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.pipeline.InvalidPhaseException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001:\u0001\u001eB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R&\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u00198\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lio/ktor/server/engine/BaseApplicationEngine;", "Lio/ktor/server/engine/ApplicationEngine;", "Lio/ktor/server/application/ApplicationEnvironment;", "environment", "Lio/ktor/events/Events;", "monitor", "", "developmentMode", "Lio/ktor/server/engine/EnginePipeline;", "pipeline", "<init>", "(Lio/ktor/server/application/ApplicationEnvironment;Lio/ktor/events/Events;ZLio/ktor/server/engine/EnginePipeline;)V", "", "Lio/ktor/server/engine/EngineConnectorConfig;", "resolvedConnectors", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/server/application/ApplicationEnvironment;", "getEnvironment", "()Lio/ktor/server/application/ApplicationEnvironment;", "Lio/ktor/events/Events;", "getMonitor", "()Lio/ktor/events/Events;", "Lio/ktor/server/engine/EnginePipeline;", "getPipeline", "()Lio/ktor/server/engine/EnginePipeline;", "Lfe5;", "resolvedConnectorsDeferred", "Lfe5;", "getResolvedConnectorsDeferred", "()Lfe5;", "Configuration", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseApplicationEngine implements ApplicationEngine {
    private final ApplicationEnvironment environment;
    private final Events monitor;
    private final EnginePipeline pipeline;
    private final fe5 resolvedConnectorsDeferred;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/server/engine/BaseApplicationEngine$Configuration;", "Lio/ktor/server/engine/ApplicationEngine$Configuration;", "<init>", "()V", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class Configuration extends ApplicationEngine.Configuration {
    }

    public BaseApplicationEngine(final ApplicationEnvironment applicationEnvironment, Events events, boolean z, final EnginePipeline enginePipeline) {
        applicationEnvironment.getClass();
        events.getClass();
        enginePipeline.getClass();
        this.environment = applicationEnvironment;
        this.monitor = events;
        this.pipeline = enginePipeline;
        this.resolvedConnectorsDeferred = cn3.d();
        final StartupInfo startupInfo = new StartupInfo();
        BaseApplicationResponse.Companion companion = BaseApplicationResponse.INSTANCE;
        companion.setupSendPipeline(enginePipeline.getSendPipeline());
        companion.setupFallbackResponse$ktor_server_core(enginePipeline, applicationEnvironment.getLog());
        final byte b = 0;
        events.subscribe(DefaultApplicationEventsKt.getApplicationStarting(), new Function1() { // from class: io.ktor.server.engine.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b2 = b;
                Object obj2 = enginePipeline;
                StartupInfo startupInfo2 = startupInfo;
                switch (b2) {
                    case 0:
                        return BaseApplicationEngine._init_$lambda$0(startupInfo2, (EnginePipeline) obj2, (Application) obj);
                    default:
                        return BaseApplicationEngine._init_$lambda$1(startupInfo2, (ApplicationEnvironment) obj2, (Application) obj);
                }
            }
        });
        final byte b2 = 1;
        events.subscribe(DefaultApplicationEventsKt.getApplicationStarted(), new Function1() { // from class: io.ktor.server.engine.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b3 = b2;
                Object obj2 = applicationEnvironment;
                StartupInfo startupInfo2 = startupInfo;
                switch (b3) {
                    case 0:
                        return BaseApplicationEngine._init_$lambda$0(startupInfo2, (EnginePipeline) obj2, (Application) obj);
                    default:
                        return BaseApplicationEngine._init_$lambda$1(startupInfo2, (ApplicationEnvironment) obj2, (Application) obj);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(StartupInfo startupInfo, EnginePipeline enginePipeline, Application application) throws InvalidPhaseException {
        application.getClass();
        if (!startupInfo.getIsFirstLoading()) {
            startupInfo.setInitializedStartAt(DateJvmKt.getTimeMillis());
        }
        application.getReceivePipeline().merge(enginePipeline.getReceivePipeline());
        application.getSendPipeline().merge(enginePipeline.getSendPipeline());
        DefaultTransformKt.installDefaultTransformations(application.getReceivePipeline());
        DefaultTransformKt.installDefaultTransformations(application.getSendPipeline());
        BaseApplicationEngineKt.installDefaultInterceptors(application);
        BaseApplicationEngineKt.installDefaultTransformationChecker(application);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(StartupInfo startupInfo, ApplicationEnvironment applicationEnvironment, Application application) {
        application.getClass();
        double timeMillis = (DateJvmKt.getTimeMillis() - startupInfo.getInitializedStartAt()) / 1000.0d;
        if (startupInfo.getIsFirstLoading()) {
            applicationEnvironment.getLog().info("Application started in " + timeMillis + " seconds.");
            startupInfo.setFirstLoading(false);
        } else {
            applicationEnvironment.getLog().info("Application auto-reloaded in " + timeMillis + " seconds.");
        }
        return Unit.a;
    }

    public static Object resolvedConnectors$suspendImpl(BaseApplicationEngine baseApplicationEngine, Continuation<? super List<? extends EngineConnectorConfig>> continuation) throws Throwable {
        Object objS = ((ge5) baseApplicationEngine.resolvedConnectorsDeferred).s(continuation);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objS;
    }

    @Override // io.ktor.server.engine.ApplicationEngine
    public final ApplicationEnvironment getEnvironment() {
        return this.environment;
    }

    public final Events getMonitor() {
        return this.monitor;
    }

    public final EnginePipeline getPipeline() {
        return this.pipeline;
    }

    public final fe5 getResolvedConnectorsDeferred() {
        return this.resolvedConnectorsDeferred;
    }

    @Override // io.ktor.server.engine.ApplicationEngine
    public Object resolvedConnectors(Continuation<? super List<? extends EngineConnectorConfig>> continuation) {
        return resolvedConnectors$suspendImpl(this, continuation);
    }

    @Override // io.ktor.server.engine.ApplicationEngine
    public Object startSuspend(boolean z, Continuation<? super ApplicationEngine> continuation) {
        return ApplicationEngine.DefaultImpls.startSuspend(this, z, continuation);
    }

    @Override // io.ktor.server.engine.ApplicationEngine
    public Object stopSuspend(long j, long j2, Continuation<? super Unit> continuation) {
        return ApplicationEngine.DefaultImpls.stopSuspend(this, j, j2, continuation);
    }

    public /* synthetic */ BaseApplicationEngine(ApplicationEnvironment applicationEnvironment, Events events, boolean z, EnginePipeline enginePipeline, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(applicationEnvironment, events, z, (i & 8) != 0 ? DefaultEnginePipelineKt.defaultEnginePipeline(applicationEnvironment.getConfig(), z) : enginePipeline);
    }
}
