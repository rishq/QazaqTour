package io.ktor.server.engine;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.joran.action.Action;
import defpackage.ceh;
import defpackage.cn3;
import defpackage.ct10;
import defpackage.fe5;
import defpackage.fgh;
import defpackage.ge5;
import defpackage.hzg;
import defpackage.k530;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.qhv;
import defpackage.to6;
import defpackage.tos;
import defpackage.u7h;
import defpackage.vo6;
import defpackage.yk6;
import io.ktor.http.HttpStatusCode;
import io.ktor.server.application.Application;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.application.ApplicationEnvironment;
import io.ktor.server.application.ApplicationKt;
import io.ktor.server.application.BaseApplicationPlugin;
import io.ktor.server.application.CreatePluginUtilsKt;
import io.ktor.server.application.DefaultApplicationEventsKt;
import io.ktor.server.application.PluginBuilder;
import io.ktor.server.application.PluginInstance;
import io.ktor.util.AttributeKey;
import io.ktor.util.pipeline.Pipeline;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.KtorDsl;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u0000 \u00152\u00020\u0001:\u0003\u0016\u0017\u0015B(\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R(\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lio/ktor/server/engine/ShutDownUrl;", "", "", RtspHeaders.Values.URL, "Lkotlin/Function1;", "Lio/ktor/server/application/ApplicationCall;", "", "Lr5c;", "exitCode", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "call", "", "doShutdown", "(Lio/ktor/server/application/ApplicationCall;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;", "getExitCode", "()Lkotlin/jvm/functions/Function1;", "Companion", "EnginePlugin", "Config", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShutDownUrl {
    private final Function1<ApplicationCall, Integer> exitCode;
    private final String url;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final BaseApplicationPlugin<Application, Config, PluginInstance> ApplicationCallPlugin = CreatePluginUtilsKt.createApplicationPlugin("shutdown.url", ShutDownUrl$Companion$ApplicationCallPlugin$1.INSTANCE, new qhv(23));

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @KtorDsl
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR3\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lio/ktor/server/engine/ShutDownUrl$Config;", "", "<init>", "()V", "", "shutDownUrl", "Ljava/lang/String;", "getShutDownUrl", "()Ljava/lang/String;", "setShutDownUrl", "(Ljava/lang/String;)V", "Lkotlin/Function1;", "Lio/ktor/server/application/ApplicationCall;", "", "Lr5c;", "exitCodeSupplier", "Lkotlin/jvm/functions/Function1;", "getExitCodeSupplier", "()Lkotlin/jvm/functions/Function1;", "setExitCodeSupplier", "(Lkotlin/jvm/functions/Function1;)V", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Config {
        private String shutDownUrl = "/ktor/application/shutdown";
        private Function1<? super ApplicationCall, Integer> exitCodeSupplier = new qhv(24);

        /* JADX INFO: Access modifiers changed from: private */
        public static final int exitCodeSupplier$lambda$0(ApplicationCall applicationCall) {
            applicationCall.getClass();
            return 0;
        }

        public final Function1<ApplicationCall, Integer> getExitCodeSupplier() {
            return this.exitCodeSupplier;
        }

        public final String getShutDownUrl() {
            return this.shutDownUrl;
        }

        public final void setExitCodeSupplier(Function1<? super ApplicationCall, Integer> function1) {
            function1.getClass();
            this.exitCodeSupplier = function1;
        }

        public final void setShutDownUrl(String str) {
            str.getClass();
            this.shutDownUrl = str;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.engine.ShutDownUrl$doShutdown$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.engine.ShutDownUrl", f = "ShutDownUrl.kt", l = {122}, m = "doShutdown")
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
            return ShutDownUrl.this.doShutdown(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.engine.ShutDownUrl$doShutdown$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.server.engine.ShutDownUrl$doShutdown$2", f = "ShutDownUrl.kt", l = {ct10.PHONENUMBER_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        final /* synthetic */ Application $application;
        final /* synthetic */ ApplicationEnvironment $environment;
        final /* synthetic */ int $exitCode;
        final /* synthetic */ fe5 $latch;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(fe5 fe5Var, Application application, ApplicationEnvironment applicationEnvironment, int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$latch = fe5Var;
            this.$application = application;
            this.$environment = applicationEnvironment;
            this.$exitCode = i;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$latch, this.$application, this.$environment, this.$exitCode, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                CoroutineContext.Element element = this.$latch;
                this.label = 1;
                if (((u7h) element).w(this) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            this.$application.getMonitor().raise(DefaultApplicationEventsKt.getApplicationStopPreparing(), this.$environment);
            this.$application.dispose();
            System.exit(this.$exitCode);
            k530.m("System.exit returned normally, while it was supposed to halt JVM.");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShutDownUrl(String str, Function1<? super ApplicationCall, Integer> function1) {
        str.getClass();
        function1.getClass();
        this.url = str;
        this.exitCode = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ApplicationCallPlugin$lambda$0(PluginBuilder pluginBuilder) {
        pluginBuilder.getClass();
        pluginBuilder.onCall(new ShutDownUrl$Companion$ApplicationCallPlugin$2$1(new ShutDownUrl(((Config) pluginBuilder.getPluginConfig()).getShutDownUrl(), ((Config) pluginBuilder.getPluginConfig()).getExitCodeSupplier()), null));
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object doShutdown(ApplicationCall applicationCall, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Throwable th;
        CoroutineContext.Element element;
        fgh fghVarB;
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
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            element = (fe5) anonymousClass1.L$0;
            try {
                hzg.W(obj);
                ((u7h) element).a(null);
                return Unit.a;
            } catch (Throwable th2) {
                th = th2;
                ((u7h) element).a(null);
                throw th;
            }
        }
        hzg.W(obj);
        ApplicationKt.getLog(applicationCall.getApplication()).warn("Shutdown URL was called: server is going down");
        Application application = applicationCall.getApplication();
        ApplicationEnvironment environment = application.getEnvironment();
        int iIntValue = ((Number) this.exitCode.invoke(applicationCall)).intValue();
        ge5 ge5VarD = cn3.d();
        ln1.f0(applicationCall.getApplication(), null, null, new AnonymousClass2(ge5VarD, application, environment, iIntValue, null), 3);
        try {
            Object gone = HttpStatusCode.INSTANCE.getGone();
            try {
                ceh cehVarB = tos.a.b(HttpStatusCode.class);
                try {
                    fghVarB = tos.b(HttpStatusCode.class);
                } catch (Throwable unused) {
                    fghVarB = null;
                }
                TypeInfo typeInfo = new TypeInfo(cehVarB, fghVarB);
                anonymousClass1.L$0 = ge5VarD;
                anonymousClass1.label = 1;
                if (applicationCall.respond(gone, typeInfo, anonymousClass1) == obj2) {
                    return obj2;
                }
                element = ge5VarD;
                ((u7h) element).a(null);
                return Unit.a;
            } catch (Throwable th3) {
                th = th3;
                element = ge5VarD;
                ((u7h) element).a(null);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final Function1<ApplicationCall, Integer> getExitCode() {
        return this.exitCode;
    }

    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lio/ktor/server/engine/ShutDownUrl$Companion;", "", "<init>", "()V", "Lio/ktor/server/application/BaseApplicationPlugin;", "Lio/ktor/server/application/Application;", "Lio/ktor/server/engine/ShutDownUrl$Config;", "Lio/ktor/server/application/PluginInstance;", "ApplicationCallPlugin", "Lio/ktor/server/application/BaseApplicationPlugin;", "getApplicationCallPlugin", "()Lio/ktor/server/application/BaseApplicationPlugin;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BaseApplicationPlugin<Application, Config, PluginInstance> getApplicationCallPlugin() {
            return ShutDownUrl.ApplicationCallPlugin;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J0\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0016¢\u0006\u0004\b\f\u0010\rR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lio/ktor/server/engine/ShutDownUrl$EnginePlugin;", "Lio/ktor/server/application/BaseApplicationPlugin;", "Lio/ktor/server/engine/EnginePipeline;", "Lio/ktor/server/engine/ShutDownUrl$Config;", "Lio/ktor/server/engine/ShutDownUrl;", "<init>", "()V", "pipeline", "Lkotlin/Function1;", "", "Lr5c;", "configure", "install", "(Lio/ktor/server/engine/EnginePipeline;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/engine/ShutDownUrl;", "Lio/ktor/util/AttributeKey;", Action.KEY_ATTRIBUTE, "Lio/ktor/util/AttributeKey;", "getKey", "()Lio/ktor/util/AttributeKey;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class EnginePlugin implements BaseApplicationPlugin<EnginePipeline, Config, ShutDownUrl> {
        public static final EnginePlugin INSTANCE = new EnginePlugin();
        private static final AttributeKey<ShutDownUrl> key;

        static {
            fgh fghVarB;
            ceh cehVarB = tos.a.b(ShutDownUrl.class);
            try {
                fghVarB = tos.b(ShutDownUrl.class);
            } catch (Throwable unused) {
                fghVarB = null;
            }
            key = new AttributeKey<>("shutdown.url", new TypeInfo(cehVarB, fghVarB));
        }

        private EnginePlugin() {
        }

        @Override // io.ktor.server.application.Plugin
        public AttributeKey<ShutDownUrl> getKey() {
            return key;
        }

        public ShutDownUrl install(EnginePipeline pipeline, Function1<? super Config, Unit> configure) {
            pipeline.getClass();
            configure.getClass();
            Config config = new Config();
            configure.invoke(config);
            ShutDownUrl shutDownUrl = new ShutDownUrl(config.getShutDownUrl(), config.getExitCodeSupplier());
            pipeline.intercept(EnginePipeline.INSTANCE.getBefore(), new ShutDownUrl$EnginePlugin$install$1(shutDownUrl, null));
            return shutDownUrl;
        }

        @Override // io.ktor.server.application.Plugin
        public /* bridge */ /* synthetic */ Object install(Pipeline pipeline, Function1 function1) {
            return install((EnginePipeline) pipeline, (Function1<? super Config, Unit>) function1);
        }
    }
}
