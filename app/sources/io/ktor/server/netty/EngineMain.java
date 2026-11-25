package io.ktor.server.netty;

import defpackage.oq9;
import io.ktor.server.config.ApplicationConfig;
import io.ktor.server.config.ApplicationConfigValue;
import io.ktor.server.engine.CommandLineConfig;
import io.ktor.server.engine.CommandLineKt;
import io.ktor.server.engine.EmbeddedServer;
import java.io.IOException;
import java.security.KeyStoreException;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0013\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lio/ktor/server/netty/EngineMain;", "", "<init>", "()V", "", "", "args", "", "main", "([Ljava/lang/String;)V", "Lio/ktor/server/engine/EmbeddedServer;", "Lio/ktor/server/netty/NettyApplicationEngine;", "Lio/ktor/server/netty/NettyApplicationEngine$Configuration;", "createServer", "([Ljava/lang/String;)Lio/ktor/server/engine/EmbeddedServer;", "Lio/ktor/server/config/ApplicationConfig;", "config", "loadConfiguration$ktor_server_netty", "(Lio/ktor/server/netty/NettyApplicationEngine$Configuration;Lio/ktor/server/config/ApplicationConfig;)V", "loadConfiguration", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EngineMain {
    public static final EngineMain INSTANCE = new EngineMain();

    private EngineMain() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createServer$lambda$0(CommandLineConfig commandLineConfig, NettyApplicationEngine.Configuration configuration) {
        configuration.getClass();
        configuration.takeFrom(commandLineConfig.getEngineConfig());
        INSTANCE.loadConfiguration$ktor_server_netty(configuration, commandLineConfig.getRootConfig().getEnvironment().getConfig());
        return Unit.a;
    }

    public static final void main(String[] args) {
        args.getClass();
        INSTANCE.createServer(args).start(true);
    }

    public final EmbeddedServer<NettyApplicationEngine, NettyApplicationEngine.Configuration> createServer(String[] args) throws IOException, KeyStoreException {
        args.getClass();
        CommandLineConfig CommandLineConfig = CommandLineKt.CommandLineConfig(args);
        return new EmbeddedServer<>(CommandLineConfig.getRootConfig(), Netty.INSTANCE, new oq9((Object) CommandLineConfig, (byte) 11));
    }

    public final void loadConfiguration$ktor_server_netty(NettyApplicationEngine.Configuration configuration, ApplicationConfig applicationConfig) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        configuration.getClass();
        applicationConfig.getClass();
        ApplicationConfig applicationConfigConfig = applicationConfig.config("ktor.deployment");
        CommandLineKt.loadCommonConfiguration(configuration, applicationConfigConfig);
        ApplicationConfigValue applicationConfigValuePropertyOrNull = applicationConfigConfig.propertyOrNull("runningLimit");
        if (applicationConfigValuePropertyOrNull != null && (string8 = applicationConfigValuePropertyOrNull.getString()) != null) {
            configuration.setRunningLimit(Integer.parseInt(string8));
        }
        ApplicationConfigValue applicationConfigValuePropertyOrNull2 = applicationConfigConfig.propertyOrNull("shareWorkGroup");
        if (applicationConfigValuePropertyOrNull2 != null && (string7 = applicationConfigValuePropertyOrNull2.getString()) != null) {
            configuration.setShareWorkGroup(Boolean.parseBoolean(string7));
        }
        ApplicationConfigValue applicationConfigValuePropertyOrNull3 = applicationConfigConfig.propertyOrNull("responseWriteTimeoutSeconds");
        if (applicationConfigValuePropertyOrNull3 != null && (string6 = applicationConfigValuePropertyOrNull3.getString()) != null) {
            configuration.setResponseWriteTimeoutSeconds(Integer.parseInt(string6));
        }
        ApplicationConfigValue applicationConfigValuePropertyOrNull4 = applicationConfigConfig.propertyOrNull("requestReadTimeoutSeconds");
        if (applicationConfigValuePropertyOrNull4 != null && (string5 = applicationConfigValuePropertyOrNull4.getString()) != null) {
            configuration.setRequestReadTimeoutSeconds(Integer.parseInt(string5));
        }
        ApplicationConfigValue applicationConfigValuePropertyOrNull5 = applicationConfigConfig.propertyOrNull("tcpKeepAlive");
        if (applicationConfigValuePropertyOrNull5 != null && (string4 = applicationConfigValuePropertyOrNull5.getString()) != null) {
            configuration.setTcpKeepAlive(Boolean.parseBoolean(string4));
        }
        ApplicationConfigValue applicationConfigValuePropertyOrNull6 = applicationConfigConfig.propertyOrNull("maxInitialLineLength");
        if (applicationConfigValuePropertyOrNull6 != null && (string3 = applicationConfigValuePropertyOrNull6.getString()) != null) {
            configuration.setMaxInitialLineLength(Integer.parseInt(string3));
        }
        ApplicationConfigValue applicationConfigValuePropertyOrNull7 = applicationConfigConfig.propertyOrNull("maxHeaderSize");
        if (applicationConfigValuePropertyOrNull7 != null && (string2 = applicationConfigValuePropertyOrNull7.getString()) != null) {
            configuration.setMaxHeaderSize(Integer.parseInt(string2));
        }
        ApplicationConfigValue applicationConfigValuePropertyOrNull8 = applicationConfigConfig.propertyOrNull("maxChunkSize");
        if (applicationConfigValuePropertyOrNull8 == null || (string = applicationConfigValuePropertyOrNull8.getString()) == null) {
            return;
        }
        configuration.setMaxChunkSize(Integer.parseInt(string));
    }
}
