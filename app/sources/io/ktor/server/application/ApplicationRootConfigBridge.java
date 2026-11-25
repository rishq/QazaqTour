package io.ktor.server.application;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lio/ktor/server/application/ApplicationRootConfigBridge;", "", "Lio/ktor/server/application/ServerConfig;", "rootConfig", "Lkotlin/coroutines/CoroutineContext;", "parentCoroutineContext", "<init>", "(Lio/ktor/server/application/ServerConfig;Lkotlin/coroutines/CoroutineContext;)V", "Lkotlin/coroutines/CoroutineContext;", "getParentCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ApplicationRootConfigBridge {
    private final CoroutineContext parentCoroutineContext;

    public ApplicationRootConfigBridge(ServerConfig serverConfig, CoroutineContext coroutineContext) {
        serverConfig.getClass();
        coroutineContext.getClass();
        if (serverConfig.getDevelopmentMode() && !serverConfig.getWatchPaths$ktor_server_core().isEmpty()) {
            coroutineContext = coroutineContext.plus(ClassLoaderAwareContinuationInterceptor.INSTANCE);
        }
        this.parentCoroutineContext = coroutineContext;
    }

    public final CoroutineContext getParentCoroutineContext() {
        return this.parentCoroutineContext;
    }
}
