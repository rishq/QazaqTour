package io.ktor.server.application;

import defpackage.hct;
import defpackage.le5;
import defpackage.m7h;
import defpackage.to6;
import defpackage.u7h;
import defpackage.yrx;
import io.ktor.events.Events;
import io.ktor.server.engine.ApplicationEngine;
import io.ktor.utils.io.KtorDsl;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@KtorDsl
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B?\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010\u001fR\u0011\u0010(\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lio/ktor/server/application/Application;", "Lio/ktor/server/application/ApplicationCallPipeline;", "Lto6;", "Lio/ktor/server/application/ApplicationEnvironment;", "environment", "", "developmentMode", "", "rootPath", "Lio/ktor/events/Events;", "monitor", "Lkotlin/coroutines/CoroutineContext;", "parentCoroutineContext", "Lkotlin/Function0;", "Lio/ktor/server/engine/ApplicationEngine;", "engineProvider", "<init>", "(Lio/ktor/server/application/ApplicationEnvironment;ZLjava/lang/String;Lio/ktor/events/Events;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function0;)V", "", "dispose", "()V", "Ljava/lang/String;", "getRootPath", "()Ljava/lang/String;", "setRootPath", "(Ljava/lang/String;)V", "Lio/ktor/events/Events;", "getMonitor", "()Lio/ktor/events/Events;", "Lkotlin/coroutines/CoroutineContext;", "getParentCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Lkotlin/jvm/functions/Function0;", "Lle5;", "applicationJob", "Lle5;", "coroutineContext", "getCoroutineContext", "getEngine", "()Lio/ktor/server/engine/ApplicationEngine;", "engine", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Application extends ApplicationCallPipeline implements to6 {
    private final le5 applicationJob;
    private final CoroutineContext coroutineContext;
    private final Function0<ApplicationEngine> engineProvider;
    private final Events monitor;
    private final CoroutineContext parentCoroutineContext;
    private String rootPath;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Application(ApplicationEnvironment applicationEnvironment, boolean z, String str, Events events, CoroutineContext coroutineContext, Function0<? extends ApplicationEngine> function0) {
        super(z, applicationEnvironment);
        applicationEnvironment.getClass();
        str.getClass();
        events.getClass();
        coroutineContext.getClass();
        function0.getClass();
        this.rootPath = str;
        this.monitor = events;
        this.parentCoroutineContext = coroutineContext;
        this.engineProvider = function0;
        yrx yrxVar = new yrx((m7h) coroutineContext.get(hct.j));
        this.applicationJob = yrxVar;
        this.coroutineContext = coroutineContext.plus(yrxVar);
    }

    public final void dispose() {
        ((u7h) this.applicationJob).a(null);
        ApplicationPluginKt.uninstallAllPlugins(this);
    }

    @Override // defpackage.to6
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    public final ApplicationEngine getEngine() {
        return (ApplicationEngine) this.engineProvider.invoke();
    }

    public final Events getMonitor() {
        return this.monitor;
    }

    public final CoroutineContext getParentCoroutineContext() {
        return this.parentCoroutineContext;
    }

    public final String getRootPath() {
        return this.rootPath;
    }

    public final void setRootPath(String str) {
        str.getClass();
        this.rootPath = str;
    }
}
