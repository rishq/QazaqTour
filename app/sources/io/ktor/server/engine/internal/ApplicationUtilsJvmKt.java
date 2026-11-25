package io.ktor.server.engine.internal;

import defpackage.io6;
import defpackage.pi9;
import defpackage.uk;
import defpackage.yn8;
import io.ktor.http.ContentType;
import io.ktor.server.application.ApplicationPluginKt;
import io.ktor.server.application.DuplicatePluginException;
import io.ktor.server.config.ApplicationConfig;
import io.ktor.server.config.ApplicationConfigValue;
import io.ktor.server.engine.EnginePipeline;
import io.ktor.server.engine.ShutDownUrl;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\"\u0018\u0010\u0012\u001a\u00020\u000f*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"", "availableProcessorsBridge", "()I", "", ContentType.Message.TYPE, "", "printError", "(Ljava/lang/Object;)V", "Lio/ktor/server/config/ApplicationConfig;", "config", "Lio/ktor/server/engine/EnginePipeline;", "pipeline", "configureShutdownUrl", "(Lio/ktor/server/config/ApplicationConfig;Lio/ktor/server/engine/EnginePipeline;)V", "Lpi9;", "Lio6;", "getIOBridge", "(Lpi9;)Lio6;", "IOBridge", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ApplicationUtilsJvmKt {
    public static final int availableProcessorsBridge() {
        return Runtime.getRuntime().availableProcessors();
    }

    public static final void configureShutdownUrl(ApplicationConfig applicationConfig, EnginePipeline enginePipeline) throws DuplicatePluginException {
        String string;
        applicationConfig.getClass();
        enginePipeline.getClass();
        ApplicationConfigValue applicationConfigValuePropertyOrNull = applicationConfig.propertyOrNull("ktor.deployment.shutdown.url");
        if (applicationConfigValuePropertyOrNull == null || (string = applicationConfigValuePropertyOrNull.getString()) == null) {
            return;
        }
        ApplicationPluginKt.install(enginePipeline, ShutDownUrl.EnginePlugin.INSTANCE, new uk(string, (byte) 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureShutdownUrl$lambda$0(String str, ShutDownUrl.Config config) {
        config.getClass();
        config.setShutDownUrl(str);
        return Unit.a;
    }

    public static final io6 getIOBridge(pi9 pi9Var) {
        pi9Var.getClass();
        return yn8.b;
    }

    public static final void printError(Object obj) {
        System.err.print(obj);
    }
}
