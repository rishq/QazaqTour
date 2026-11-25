package io.ktor.server.engine;

import defpackage.suu;
import io.ktor.server.application.Application;
import io.ktor.server.application.DefaultApplicationEventsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\u00020\u0002*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/server/engine/EmbeddedServer;", "Lkotlin/Function0;", "", "stop", "addShutdownHook", "(Lio/ktor/server/engine/EmbeddedServer;Lkotlin/jvm/functions/Function0;)V", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ShutdownHookKt {
    public static final void addShutdownHook(EmbeddedServer<?, ?> embeddedServer, Function0<Unit> function0) {
        embeddedServer.getClass();
        function0.getClass();
        if (ShutdownHookJvmKt.getSHUTDOWN_HOOK_ENABLED()) {
            embeddedServer.getMonitor().subscribe(DefaultApplicationEventsKt.getApplicationStarting(), new suu((Object) embeddedServer, (Object) function0, (byte) 29));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addShutdownHook$lambda$0(EmbeddedServer embeddedServer, Function0 function0, Application application) {
        application.getClass();
        ShutdownHookJvmKt.platformAddShutdownHook(embeddedServer, function0);
        return Unit.a;
    }
}
