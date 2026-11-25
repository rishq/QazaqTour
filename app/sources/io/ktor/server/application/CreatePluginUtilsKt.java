package io.ktor.server.application;

import defpackage.mo3;
import defpackage.nj5;
import defpackage.qk;
import io.ktor.http.ContentType;
import io.ktor.server.config.ApplicationConfig;
import io.ktor.server.config.MapApplicationConfig;
import io.ktor.server.routing.RoutingNode;
import io.ktor.util.AttributeKey;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a`\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u00052\u001d\u0010\u000b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0002\b\n¢\u0006\u0004\b\r\u0010\u000e\u001aR\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u001d\u0010\u000b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0002\b\n¢\u0006\u0004\b\r\u0010\u0010\u001aR\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u001d\u0010\u000b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0011\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0002\b\n¢\u0006\u0004\b\u0013\u0010\u0014\u001a`\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u00052\u001d\u0010\u000b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0011\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0002\b\n¢\u0006\u0004\b\u0013\u0010\u0015\u001a:\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\f2\u0006\u0010\u0003\u001a\u00020\u00022\u001d\u0010\u000b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0002\b\n¢\u0006\u0004\b\r\u0010\u0016\u001a:\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u001d\u0010\u000b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0011\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0002\b\n¢\u0006\u0004\b\u0013\u0010\u0017\u001a\u009a\u0001\u0010 \u001a\u00020\u001b\"\b\b\u0000\u0010\u0019*\u00020\u0018\"\b\b\u0001\u0010\u0001*\u00020\u0000*\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00182\u001d\u0010\u000b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0002\b\n2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0002\b\n2\u0017\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0002\b\nH\u0002¢\u0006\u0004\b \u0010!\u001a\u009a\u0001\u0010\"\u001a\u00020\u001b\"\b\b\u0000\u0010\u0019*\u00020\u0018\"\b\b\u0001\u0010\u0001*\u00020\u0000*\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00182\u001d\u0010\u000b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0011\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0002\b\n2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0002\b\n2\u0017\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0002\b\nH\u0002¢\u0006\u0004\b\"\u0010!\u001aF\u0010%\u001a\u00020\t\"\b\b\u0000\u0010#*\u00020\u0000\"\u000e\b\u0001\u0010$*\b\u0012\u0004\u0012\u00028\u00000\b*\u00028\u00012\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0002\b\nH\u0002¢\u0006\u0004\b%\u0010&\u001a>\u0010)\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\b\n\"\u0004\b\u0000\u0010'*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010(\u001a\u00020\u0002H\u0002¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"", "PluginConfigT", "", "name", "configurationPath", "Lkotlin/Function1;", "Lio/ktor/server/config/ApplicationConfig;", "createConfiguration", "Lio/ktor/server/application/PluginBuilder;", "", "Lr5c;", "body", "Lio/ktor/server/application/ApplicationPlugin;", "createApplicationPlugin", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/application/ApplicationPlugin;", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/application/ApplicationPlugin;", "Lio/ktor/server/application/RouteScopedPluginBuilder;", "Lio/ktor/server/application/RouteScopedPlugin;", "createRouteScopedPlugin", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/application/RouteScopedPlugin;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/application/RouteScopedPlugin;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/application/ApplicationPlugin;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/application/RouteScopedPlugin;", "Lio/ktor/server/application/ApplicationCallPipeline;", "PipelineT", "Lio/ktor/server/application/Plugin;", "Lio/ktor/server/application/PluginInstance;", "Lio/ktor/server/application/Application;", ContentType.Application.TYPE, "pipeline", "configure", "createPluginInstance", "(Lio/ktor/server/application/Plugin;Lio/ktor/server/application/Application;Lio/ktor/server/application/ApplicationCallPipeline;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/application/PluginInstance;", "createRouteScopedPluginInstance", "Configuration", "Builder", "setupPlugin", "(Lio/ktor/server/application/PluginBuilder;Lkotlin/jvm/functions/Function1;)V", "T", "path", "withConfig", "(Lkotlin/jvm/functions/Function1;Ljava/lang/String;)Lkotlin/jvm/functions/Function1;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CreatePluginUtilsKt {
    public static final <PluginConfigT> ApplicationPlugin<PluginConfigT> createApplicationPlugin(String str, String str2, Function1<? super ApplicationConfig, ? extends PluginConfigT> function1, Function1<? super PluginBuilder<PluginConfigT>, Unit> function2) {
        str.getClass();
        str2.getClass();
        function1.getClass();
        function2.getClass();
        return new ApplicationPluginImpl(str, withConfig(function1, str2), function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object createApplicationPlugin$lambda$0(Function0 function0, ApplicationCallPipeline applicationCallPipeline) {
        applicationCallPipeline.getClass();
        return function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <PipelineT extends ApplicationCallPipeline, PluginConfigT> PluginInstance createPluginInstance(Plugin<? super PipelineT, ? extends PluginConfigT, PluginInstance> plugin, final Application application, final ApplicationCallPipeline applicationCallPipeline, Function1<? super PluginBuilder<PluginConfigT>, Unit> function1, Function1<? super ApplicationCallPipeline, ? extends PluginConfigT> function2, Function1<? super PluginConfigT, Unit> function3) {
        final Object objInvoke = function2.invoke(applicationCallPipeline);
        function3.invoke(objInvoke);
        final AttributeKey<PluginInstance> key = plugin.getKey();
        PluginBuilder<PluginConfigT> pluginBuilder = new PluginBuilder<PluginConfigT>(application, applicationCallPipeline, objInvoke, key) { // from class: io.ktor.server.application.CreatePluginUtilsKt$createPluginInstance$pluginBuilder$1
            private final Application application;
            private final ApplicationCallPipeline pipeline;
            private final PluginConfigT pluginConfig;

            {
                super(key);
                this.application = application;
                this.pipeline = applicationCallPipeline;
                this.pluginConfig = objInvoke;
            }

            @Override // io.ktor.server.application.PluginBuilder
            public Application getApplication() {
                return this.application;
            }

            @Override // io.ktor.server.application.PluginBuilder
            /* JADX INFO: renamed from: getPipeline$ktor_server_core, reason: from getter */
            public ApplicationCallPipeline getPipeline() {
                return this.pipeline;
            }

            @Override // io.ktor.server.application.PluginBuilder
            public PluginConfigT getPluginConfig() {
                return this.pluginConfig;
            }
        };
        setupPlugin(pluginBuilder, function1);
        return new PluginInstance(pluginBuilder);
    }

    public static final <PluginConfigT> RouteScopedPlugin<PluginConfigT> createRouteScopedPlugin(String str, Function0<? extends PluginConfigT> function0, Function1<? super RouteScopedPluginBuilder<PluginConfigT>, Unit> function1) {
        str.getClass();
        function0.getClass();
        function1.getClass();
        return new RouteScopedPluginImpl(str, new qk(function0, (byte) 9), function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object createRouteScopedPlugin$lambda$1(Function0 function0, ApplicationCallPipeline applicationCallPipeline) {
        applicationCallPipeline.getClass();
        return function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <PipelineT extends ApplicationCallPipeline, PluginConfigT> PluginInstance createRouteScopedPluginInstance(Plugin<? super PipelineT, ? extends PluginConfigT, PluginInstance> plugin, final Application application, final ApplicationCallPipeline applicationCallPipeline, Function1<? super RouteScopedPluginBuilder<PluginConfigT>, Unit> function1, Function1<? super ApplicationCallPipeline, ? extends PluginConfigT> function2, Function1<? super PluginConfigT, Unit> function3) {
        final Object objInvoke = function2.invoke(applicationCallPipeline);
        function3.invoke(objInvoke);
        final AttributeKey<PluginInstance> key = plugin.getKey();
        RouteScopedPluginBuilder<PluginConfigT> routeScopedPluginBuilder = new RouteScopedPluginBuilder<PluginConfigT>(application, applicationCallPipeline, objInvoke, key) { // from class: io.ktor.server.application.CreatePluginUtilsKt$createRouteScopedPluginInstance$pluginBuilder$1
            private final Application application;
            private final ApplicationCallPipeline pipeline;
            private final PluginConfigT pluginConfig;
            private final RoutingNode route;

            {
                super(key);
                this.application = application;
                this.pipeline = applicationCallPipeline;
                this.pluginConfig = objInvoke;
                this.route = applicationCallPipeline instanceof RoutingNode ? (RoutingNode) applicationCallPipeline : null;
            }

            @Override // io.ktor.server.application.PluginBuilder
            public Application getApplication() {
                return this.application;
            }

            @Override // io.ktor.server.application.PluginBuilder
            /* JADX INFO: renamed from: getPipeline$ktor_server_core, reason: from getter */
            public ApplicationCallPipeline getPipeline() {
                return this.pipeline;
            }

            @Override // io.ktor.server.application.PluginBuilder
            public PluginConfigT getPluginConfig() {
                return this.pluginConfig;
            }

            @Override // io.ktor.server.application.RouteScopedPluginBuilder
            public RoutingNode getRoute() {
                return this.route;
            }
        };
        setupPlugin(routeScopedPluginBuilder, function1);
        return new PluginInstance(routeScopedPluginBuilder);
    }

    private static final <Configuration, Builder extends PluginBuilder<Configuration>> void setupPlugin(Builder builder, Function1<? super Builder, Unit> function1) {
        function1.invoke(builder);
        Iterator<T> it = builder.getCallInterceptions$ktor_server_core().iterator();
        while (it.hasNext()) {
            ((Interception) it.next()).getAction().invoke(builder.getPipeline());
        }
        Iterator<T> it2 = builder.getOnReceiveInterceptions$ktor_server_core().iterator();
        while (it2.hasNext()) {
            ((Interception) it2.next()).getAction().invoke(builder.getPipeline().getReceivePipeline());
        }
        Iterator<T> it3 = builder.getOnResponseInterceptions$ktor_server_core().iterator();
        while (it3.hasNext()) {
            ((Interception) it3.next()).getAction().invoke(builder.getPipeline().getSendPipeline());
        }
        Iterator<T> it4 = builder.getAfterResponseInterceptions$ktor_server_core().iterator();
        while (it4.hasNext()) {
            ((Interception) it4.next()).getAction().invoke(builder.getPipeline().getSendPipeline());
        }
        Iterator<T> it5 = builder.getHooks$ktor_server_core().iterator();
        while (it5.hasNext()) {
            ((HookHandler) it5.next()).install(builder.getPipeline());
        }
    }

    private static final <T> Function1<ApplicationCallPipeline, T> withConfig(Function1<? super ApplicationConfig, ? extends T> function1, String str) {
        return new mo3((byte) 7, str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object withConfig$lambda$9(String str, Function1 function1, ApplicationCallPipeline applicationCallPipeline) {
        ApplicationConfig mapApplicationConfig;
        applicationCallPipeline.getClass();
        try {
            mapApplicationConfig = applicationCallPipeline.getEnvironment().getConfig().config(str);
        } catch (Throwable unused) {
            mapApplicationConfig = new MapApplicationConfig();
        }
        return function1.invoke(mapApplicationConfig);
    }

    public static final <PluginConfigT> ApplicationPlugin<PluginConfigT> createApplicationPlugin(String str, Function0<? extends PluginConfigT> function0, Function1<? super PluginBuilder<PluginConfigT>, Unit> function1) {
        str.getClass();
        function0.getClass();
        function1.getClass();
        return new ApplicationPluginImpl(str, new qk(function0, (byte) 10), function1);
    }

    public static final <PluginConfigT> RouteScopedPlugin<PluginConfigT> createRouteScopedPlugin(String str, String str2, Function1<? super ApplicationConfig, ? extends PluginConfigT> function1, Function1<? super RouteScopedPluginBuilder<PluginConfigT>, Unit> function2) {
        str.getClass();
        str2.getClass();
        function1.getClass();
        function2.getClass();
        return new RouteScopedPluginImpl(str, withConfig(function1, str2), function2);
    }

    public static final ApplicationPlugin<Unit> createApplicationPlugin(String str, Function1<? super PluginBuilder<Unit>, Unit> function1) {
        str.getClass();
        function1.getClass();
        return createApplicationPlugin(str, new nj5((byte) 18), function1);
    }

    public static final RouteScopedPlugin<Unit> createRouteScopedPlugin(String str, Function1<? super RouteScopedPluginBuilder<Unit>, Unit> function1) {
        str.getClass();
        function1.getClass();
        return createRouteScopedPlugin(str, new nj5((byte) 20), function1);
    }
}
