package io.ktor.server.netty;

import io.ktor.events.Events;
import io.ktor.server.application.Application;
import io.ktor.server.application.ApplicationEnvironment;
import io.ktor.server.engine.ApplicationEngine;
import io.ktor.server.engine.ApplicationEngineFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\n\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ=\u0010\u0015\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u00032\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lio/ktor/server/netty/Netty;", "Lio/ktor/server/engine/ApplicationEngineFactory;", "Lio/ktor/server/netty/NettyApplicationEngine;", "Lio/ktor/server/netty/NettyApplicationEngine$Configuration;", "<init>", "()V", "Lkotlin/Function1;", "", "Lr5c;", "configure", "configuration", "(Lkotlin/jvm/functions/Function1;)Lio/ktor/server/netty/NettyApplicationEngine$Configuration;", "Lio/ktor/server/application/ApplicationEnvironment;", "environment", "Lio/ktor/events/Events;", "monitor", "", "developmentMode", "Lkotlin/Function0;", "Lio/ktor/server/application/Application;", "applicationProvider", "create", "(Lio/ktor/server/application/ApplicationEnvironment;Lio/ktor/events/Events;ZLio/ktor/server/netty/NettyApplicationEngine$Configuration;Lkotlin/jvm/functions/Function0;)Lio/ktor/server/netty/NettyApplicationEngine;", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Netty implements ApplicationEngineFactory<NettyApplicationEngine, NettyApplicationEngine.Configuration> {
    public static final Netty INSTANCE = new Netty();

    private Netty() {
    }

    @Override // io.ktor.server.engine.ApplicationEngineFactory
    public NettyApplicationEngine.Configuration configuration(Function1<? super NettyApplicationEngine.Configuration, Unit> configure) {
        configure.getClass();
        NettyApplicationEngine.Configuration configuration = new NettyApplicationEngine.Configuration();
        configure.invoke(configuration);
        return configuration;
    }

    public NettyApplicationEngine create(ApplicationEnvironment environment, Events monitor, boolean developmentMode, NettyApplicationEngine.Configuration configuration, Function0<Application> applicationProvider) {
        environment.getClass();
        monitor.getClass();
        configuration.getClass();
        applicationProvider.getClass();
        return new NettyApplicationEngine(environment, monitor, developmentMode, configuration, applicationProvider);
    }

    @Override // io.ktor.server.engine.ApplicationEngineFactory
    public /* bridge */ /* synthetic */ ApplicationEngine.Configuration configuration(Function1 function1) {
        return configuration((Function1<? super NettyApplicationEngine.Configuration, Unit>) function1);
    }

    @Override // io.ktor.server.engine.ApplicationEngineFactory
    public /* bridge */ /* synthetic */ ApplicationEngine create(ApplicationEnvironment applicationEnvironment, Events events, boolean z, ApplicationEngine.Configuration configuration, Function0 function0) {
        return create(applicationEnvironment, events, z, (NettyApplicationEngine.Configuration) configuration, (Function0<Application>) function0);
    }
}
