package io.ktor.server.application;

import io.ktor.util.PlatformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001BX\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001d\u0010\t\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b0\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R1\u0010\t\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b0\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lio/ktor/server/application/ServerConfig;", "", "Lio/ktor/server/application/ApplicationEnvironment;", "environment", "", "Lkotlin/Function1;", "Lio/ktor/server/application/Application;", "", "Lr5c;", "modules", "", "watchPaths", "rootPath", "", "developmentMode", "Lkotlin/coroutines/CoroutineContext;", "parentCoroutineContext", "<init>", "(Lio/ktor/server/application/ApplicationEnvironment;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLkotlin/coroutines/CoroutineContext;)V", "Lio/ktor/server/application/ApplicationEnvironment;", "getEnvironment", "()Lio/ktor/server/application/ApplicationEnvironment;", "Ljava/util/List;", "getModules$ktor_server_core", "()Ljava/util/List;", "getWatchPaths$ktor_server_core", "Ljava/lang/String;", "getRootPath", "()Ljava/lang/String;", "Z", "getDevelopmentMode", "()Z", "Lio/ktor/server/application/ApplicationRootConfigBridge;", "bridge", "Lio/ktor/server/application/ApplicationRootConfigBridge;", "Lkotlin/coroutines/CoroutineContext;", "getParentCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ServerConfig {
    private final ApplicationRootConfigBridge bridge;
    private final boolean developmentMode;
    private final ApplicationEnvironment environment;
    private final List<Function1<Application, Unit>> modules;
    private final CoroutineContext parentCoroutineContext;
    private final String rootPath;
    private final List<String> watchPaths;

    /* JADX WARN: Multi-variable type inference failed */
    public ServerConfig(ApplicationEnvironment applicationEnvironment, List<? extends Function1<? super Application, Unit>> list, List<String> list2, String str, boolean z, CoroutineContext coroutineContext) {
        applicationEnvironment.getClass();
        list.getClass();
        list2.getClass();
        str.getClass();
        coroutineContext.getClass();
        this.environment = applicationEnvironment;
        this.modules = list;
        this.watchPaths = list2;
        this.rootPath = str;
        this.developmentMode = z;
        ApplicationRootConfigBridge applicationRootConfigBridge = new ApplicationRootConfigBridge(this, coroutineContext);
        this.bridge = applicationRootConfigBridge;
        this.parentCoroutineContext = applicationRootConfigBridge.getParentCoroutineContext();
    }

    public final boolean getDevelopmentMode() {
        return this.developmentMode;
    }

    public final ApplicationEnvironment getEnvironment() {
        return this.environment;
    }

    public final List<Function1<Application, Unit>> getModules$ktor_server_core() {
        return this.modules;
    }

    public final CoroutineContext getParentCoroutineContext() {
        return this.parentCoroutineContext;
    }

    public final String getRootPath() {
        return this.rootPath;
    }

    public final List<String> getWatchPaths$ktor_server_core() {
        return this.watchPaths;
    }

    public /* synthetic */ ServerConfig(ApplicationEnvironment applicationEnvironment, List list, List list2, String str, boolean z, CoroutineContext coroutineContext, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(applicationEnvironment, list, list2, str, (i & 16) != 0 ? PlatformUtils.INSTANCE.getIS_DEVELOPMENT_MODE() : z, coroutineContext);
    }
}
