package io.ktor.server.application;

import defpackage.wd1;
import io.ktor.server.engine.ApplicationEnvironmentBuilder;
import io.ktor.server.engine.ApplicationEnvironmentBuilderKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a2\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0019\b\u0002\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\b\u0010\t\"\u0019\u0010\u000f\u001a\u00060\u000bj\u0002`\f*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lio/ktor/server/application/ApplicationEnvironment;", "environment", "Lkotlin/Function1;", "Lio/ktor/server/application/ServerConfigBuilder;", "", "Lr5c;", "block", "Lio/ktor/server/application/ServerConfig;", "serverConfig", "(Lio/ktor/server/application/ApplicationEnvironment;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/application/ServerConfig;", "Lio/ktor/server/application/Application;", "Lorg/slf4j/Logger;", "Lio/ktor/util/logging/Logger;", "getLog", "(Lio/ktor/server/application/Application;)Lorg/slf4j/Logger;", "log", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ApplicationKt {
    public static final Logger getLog(Application application) {
        application.getClass();
        return application.getEnvironment().getLog();
    }

    public static final ServerConfig serverConfig(ApplicationEnvironment applicationEnvironment, Function1<? super ServerConfigBuilder, Unit> function1) {
        applicationEnvironment.getClass();
        function1.getClass();
        ServerConfigBuilder serverConfigBuilder = new ServerConfigBuilder(applicationEnvironment);
        function1.invoke(serverConfigBuilder);
        return serverConfigBuilder.build$ktor_server_core();
    }

    public static /* synthetic */ ServerConfig serverConfig$default(ApplicationEnvironment applicationEnvironment, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            applicationEnvironment = ApplicationEnvironmentBuilderKt.applicationEnvironment(new wd1((byte) 7));
        }
        if ((i & 2) != 0) {
            function1 = new wd1((byte) 8);
        }
        return serverConfig(applicationEnvironment, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serverConfig$lambda$0(ApplicationEnvironmentBuilder applicationEnvironmentBuilder) {
        applicationEnvironmentBuilder.getClass();
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit serverConfig$lambda$1(ServerConfigBuilder serverConfigBuilder) {
        serverConfigBuilder.getClass();
        return Unit.a;
    }
}
