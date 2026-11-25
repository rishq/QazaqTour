package io.ktor.server.engine;

import io.ktor.server.application.Application;
import io.ktor.server.application.DefaultApplicationEventsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a)\u0010\u0004\u001a\u00020\u0002*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lio/ktor/server/engine/EmbeddedServer;", "Lkotlin/Function0;", "", "stop", "platformAddShutdownHook", "(Lio/ktor/server/engine/EmbeddedServer;Lkotlin/jvm/functions/Function0;)V", "", "SHUTDOWN_HOOK_ENABLED", "Z", "getSHUTDOWN_HOOK_ENABLED", "()Z", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ShutdownHookJvmKt {
    private static final boolean SHUTDOWN_HOOK_ENABLED = Intrinsics.f(System.getProperty("io.ktor.server.engine.ShutdownHook", "true"), "true");

    public static final boolean getSHUTDOWN_HOOK_ENABLED() {
        return SHUTDOWN_HOOK_ENABLED;
    }

    public static final void platformAddShutdownHook(EmbeddedServer<?, ?> embeddedServer, Function0<Unit> function0) {
        embeddedServer.getClass();
        function0.getClass();
        final ShutdownHook shutdownHook = new ShutdownHook(function0);
        embeddedServer.getMonitor().subscribe(DefaultApplicationEventsKt.getApplicationStopping(), new Function1() { // from class: io.ktor.server.engine.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShutdownHookJvmKt.platformAddShutdownHook$lambda$0(shutdownHook, (Application) obj);
            }
        });
        Runtime.getRuntime().addShutdownHook(shutdownHook);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit platformAddShutdownHook$lambda$0(ShutdownHook shutdownHook, Application application) {
        application.getClass();
        try {
            Runtime.getRuntime().removeShutdownHook(shutdownHook);
        } catch (IllegalStateException unused) {
        }
        return Unit.a;
    }
}
