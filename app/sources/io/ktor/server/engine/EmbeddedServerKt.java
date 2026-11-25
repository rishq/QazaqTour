package io.ktor.server.engine;

import defpackage.ai;
import defpackage.k5a;
import defpackage.oq9;
import defpackage.oz4;
import defpackage.to6;
import defpackage.y89;
import defpackage.z0f;
import io.ktor.server.application.Application;
import io.ktor.server.application.ApplicationEnvironment;
import io.ktor.server.application.ApplicationKt;
import io.ktor.server.application.ServerConfig;
import io.ktor.server.application.ServerConfigBuilder;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a~\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0011\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u008c\u0001\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0011\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002*\u00020\u00142\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0012\u0010\u0017\u001a\u008e\u0001\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0011\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002*\u00020\u00142\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0014\b\u0002\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190\u0018\"\u00020\u00192\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0012\u0010\u001b\u001a\u0081\u0001\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0011\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\u0019\b\u0002\u0010\u001e\u001a\u0013\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000f2\u0019\b\u0002\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0012\u0010\u001f\u001ad\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0011\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0006\u0010!\u001a\u00020 2\u0019\b\u0002\u0010\u001e\u001a\u0013\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0012\u0010\"¨\u0006#"}, d2 = {"Lio/ktor/server/engine/ApplicationEngine;", "TEngine", "Lio/ktor/server/engine/ApplicationEngine$Configuration;", "TConfiguration", "Lio/ktor/server/engine/ApplicationEngineFactory;", "factory", "", RtspHeaders.Values.PORT, "", "host", "", "watchPaths", "Lkotlin/Function1;", "Lio/ktor/server/application/Application;", "", "Lr5c;", "module", "Lio/ktor/server/engine/EmbeddedServer;", "embeddedServer", "(Lio/ktor/server/engine/ApplicationEngineFactory;ILjava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/engine/EmbeddedServer;", "Lto6;", "Lkotlin/coroutines/CoroutineContext;", "parentCoroutineContext", "(Lto6;Lio/ktor/server/engine/ApplicationEngineFactory;ILjava/lang/String;Ljava/util/List;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/engine/EmbeddedServer;", "", "Lio/ktor/server/engine/EngineConnectorConfig;", "connectors", "(Lto6;Lio/ktor/server/engine/ApplicationEngineFactory;[Lio/ktor/server/engine/EngineConnectorConfig;Ljava/util/List;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/engine/EmbeddedServer;", "Lio/ktor/server/application/ApplicationEnvironment;", "environment", "configure", "(Lio/ktor/server/engine/ApplicationEngineFactory;Lio/ktor/server/application/ApplicationEnvironment;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/engine/EmbeddedServer;", "Lio/ktor/server/application/ServerConfig;", "rootConfig", "(Lio/ktor/server/engine/ApplicationEngineFactory;Lio/ktor/server/application/ServerConfig;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/engine/EmbeddedServer;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EmbeddedServerKt {
    public static final <TEngine extends ApplicationEngine, TConfiguration extends ApplicationEngine.Configuration> EmbeddedServer<TEngine, TConfiguration> embeddedServer(to6 to6Var, ApplicationEngineFactory<? extends TEngine, TConfiguration> applicationEngineFactory, int i, String str, List<String> list, CoroutineContext coroutineContext, Function1<? super Application, Unit> function1) {
        to6Var.getClass();
        applicationEngineFactory.getClass();
        str.getClass();
        list.getClass();
        coroutineContext.getClass();
        function1.getClass();
        EngineConnectorBuilder engineConnectorBuilder = new EngineConnectorBuilder(null, 1, null);
        engineConnectorBuilder.setPort(i);
        engineConnectorBuilder.setHost(str);
        Unit unit = Unit.a;
        return embeddedServer(to6Var, applicationEngineFactory, (EngineConnectorConfig[]) Arrays.copyOf(new EngineConnectorConfig[]{engineConnectorBuilder}, 1), list, coroutineContext, function1);
    }

    public static /* synthetic */ EmbeddedServer embeddedServer$default(to6 to6Var, ApplicationEngineFactory applicationEngineFactory, int i, String str, List list, CoroutineContext coroutineContext, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 80;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str = "0.0.0.0";
        }
        String str2 = str;
        if ((i2 & 8) != 0) {
            list = kotlin.collections.a.c(ServerEngineUtilsKt.getWORKING_DIRECTORY_PATH());
        }
        List list2 = list;
        if ((i2 & 16) != 0) {
            coroutineContext = h.b;
        }
        return embeddedServer(to6Var, applicationEngineFactory, i3, str2, list2, coroutineContext, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit embeddedServer$lambda$1(ApplicationEnvironmentBuilder applicationEnvironmentBuilder) {
        applicationEnvironmentBuilder.getClass();
        applicationEnvironmentBuilder.setLog(KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.server.Application"));
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit embeddedServer$lambda$2(to6 to6Var, CoroutineContext coroutineContext, List list, Function1 function1, ServerConfigBuilder serverConfigBuilder) {
        serverConfigBuilder.getClass();
        serverConfigBuilder.setParentCoroutineContext(to6Var.getCoroutineContext().plus(coroutineContext));
        serverConfigBuilder.setWatchPaths(list);
        serverConfigBuilder.module(function1);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit embeddedServer$lambda$3(EngineConnectorConfig[] engineConnectorConfigArr, ApplicationEngine.Configuration configuration) {
        configuration.getClass();
        oz4.x(configuration.getConnectors(), engineConnectorConfigArr);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit embeddedServer$lambda$4(ApplicationEngine.Configuration configuration) {
        configuration.getClass();
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit embeddedServer$lambda$5(Application application) {
        application.getClass();
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit embeddedServer$lambda$6(Function1 function1, ServerConfigBuilder serverConfigBuilder) {
        serverConfigBuilder.getClass();
        serverConfigBuilder.module(function1);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit embeddedServer$lambda$7(ApplicationEngine.Configuration configuration) {
        configuration.getClass();
        return Unit.a;
    }

    public static /* synthetic */ EmbeddedServer embeddedServer$default(ApplicationEngineFactory applicationEngineFactory, int i, String str, List list, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 80;
        }
        if ((i2 & 4) != 0) {
            str = "0.0.0.0";
        }
        if ((i2 & 8) != 0) {
            list = kotlin.collections.a.c(ServerEngineUtilsKt.getWORKING_DIRECTORY_PATH());
        }
        return embeddedServer(applicationEngineFactory, i, str, list, function1);
    }

    public static /* synthetic */ EmbeddedServer embeddedServer$default(to6 to6Var, ApplicationEngineFactory applicationEngineFactory, EngineConnectorConfig[] engineConnectorConfigArr, List list, CoroutineContext coroutineContext, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            engineConnectorConfigArr = new EngineConnectorConfig[0];
        }
        EngineConnectorConfig[] engineConnectorConfigArr2 = engineConnectorConfigArr;
        if ((i & 4) != 0) {
            list = kotlin.collections.a.c(ServerEngineUtilsKt.getWORKING_DIRECTORY_PATH());
        }
        List list2 = list;
        if ((i & 8) != 0) {
            coroutineContext = h.b;
        }
        return embeddedServer(to6Var, applicationEngineFactory, engineConnectorConfigArr2, list2, coroutineContext, function1);
    }

    public static /* synthetic */ EmbeddedServer embeddedServer$default(ApplicationEngineFactory applicationEngineFactory, ApplicationEnvironment applicationEnvironment, Function1 function1, Function1 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            applicationEnvironment = ApplicationEnvironmentBuilderKt.applicationEnvironment$default(null, 1, null);
        }
        if ((i & 4) != 0) {
            function1 = new y89((byte) 28);
        }
        if ((i & 8) != 0) {
            function2 = new y89((byte) 29);
        }
        return embeddedServer(applicationEngineFactory, applicationEnvironment, function1, function2);
    }

    public static /* synthetic */ EmbeddedServer embeddedServer$default(ApplicationEngineFactory applicationEngineFactory, ServerConfig serverConfig, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new y89((byte) 27);
        }
        return embeddedServer(applicationEngineFactory, serverConfig, function1);
    }

    public static final <TEngine extends ApplicationEngine, TConfiguration extends ApplicationEngine.Configuration> EmbeddedServer<TEngine, TConfiguration> embeddedServer(ApplicationEngineFactory<? extends TEngine, TConfiguration> applicationEngineFactory, int i, String str, List<String> list, Function1<? super Application, Unit> function1) {
        applicationEngineFactory.getClass();
        str.getClass();
        list.getClass();
        function1.getClass();
        return embeddedServer$default(z0f.b, applicationEngineFactory, i, str, list, null, function1, 16, null);
    }

    public static final <TEngine extends ApplicationEngine, TConfiguration extends ApplicationEngine.Configuration> EmbeddedServer<TEngine, TConfiguration> embeddedServer(to6 to6Var, ApplicationEngineFactory<? extends TEngine, TConfiguration> applicationEngineFactory, EngineConnectorConfig[] engineConnectorConfigArr, List<String> list, CoroutineContext coroutineContext, Function1<? super Application, Unit> function1) {
        to6Var.getClass();
        applicationEngineFactory.getClass();
        engineConnectorConfigArr.getClass();
        list.getClass();
        coroutineContext.getClass();
        function1.getClass();
        return embeddedServer(applicationEngineFactory, ApplicationKt.serverConfig(ApplicationEnvironmentBuilderKt.applicationEnvironment(new y89((byte) 26)), new ai((Object) to6Var, (Object) coroutineContext, (Object) list, (Object) function1, (byte) 14)), new oq9((Object) engineConnectorConfigArr, (byte) 7));
    }

    public static final <TEngine extends ApplicationEngine, TConfiguration extends ApplicationEngine.Configuration> EmbeddedServer<TEngine, TConfiguration> embeddedServer(ApplicationEngineFactory<? extends TEngine, TConfiguration> applicationEngineFactory, ApplicationEnvironment applicationEnvironment, Function1<? super TConfiguration, Unit> function1, Function1<? super Application, Unit> function2) {
        applicationEngineFactory.getClass();
        applicationEnvironment.getClass();
        function1.getClass();
        function2.getClass();
        return embeddedServer(applicationEngineFactory, ApplicationKt.serverConfig(applicationEnvironment, new k5a(function2, (byte) 0)), function1);
    }

    public static final <TEngine extends ApplicationEngine, TConfiguration extends ApplicationEngine.Configuration> EmbeddedServer<TEngine, TConfiguration> embeddedServer(ApplicationEngineFactory<? extends TEngine, TConfiguration> applicationEngineFactory, ServerConfig serverConfig, Function1<? super TConfiguration, Unit> function1) {
        applicationEngineFactory.getClass();
        serverConfig.getClass();
        function1.getClass();
        return new EmbeddedServer<>(serverConfig, applicationEngineFactory, function1);
    }
}
