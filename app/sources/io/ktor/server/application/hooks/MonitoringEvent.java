package io.ktor.server.application.hooks;

import defpackage.k5a;
import defpackage.lr6;
import io.ktor.events.EventDefinition;
import io.ktor.server.application.Application;
import io.ktor.server.application.ApplicationCallPipeline;
import io.ktor.server.application.Hook;
import io.ktor.server.routing.Route;
import io.ktor.server.routing.RoutingRootKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u00060\u0005B\u000f\u0012\u0006\u0010\b\u001a\u00028\u0001¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\b\u001a\u00028\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0010¨\u0006\u0011"}, d2 = {"Lio/ktor/server/application/hooks/MonitoringEvent;", "", "Param", "Lio/ktor/events/EventDefinition;", "Event", "Lio/ktor/server/application/Hook;", "Lkotlin/Function1;", "", "event", "<init>", "(Lio/ktor/events/EventDefinition;)V", "Lio/ktor/server/application/ApplicationCallPipeline;", "pipeline", "handler", "install", "(Lio/ktor/server/application/ApplicationCallPipeline;Lkotlin/jvm/functions/Function1;)V", "Lio/ktor/events/EventDefinition;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MonitoringEvent<Param, Event extends EventDefinition<Param>> implements Hook<Function1<? super Param, ? extends Unit>> {
    private final Event event;

    public MonitoringEvent(Event event) {
        event.getClass();
        this.event = event;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit install$lambda$0(Function1 function1, Object obj) {
        obj.getClass();
        function1.invoke(obj);
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.server.application.Hook
    public void install(ApplicationCallPipeline pipeline, Function1<? super Param, Unit> handler) {
        Application application;
        pipeline.getClass();
        handler.getClass();
        if (pipeline instanceof Application) {
            application = (Application) pipeline;
        } else {
            if (!(pipeline instanceof Route)) {
                lr6.i(pipeline, "Unsupported pipeline: ");
                return;
            }
            application = RoutingRootKt.getApplication((Route) pipeline);
        }
        application.getMonitor().subscribe(this.event, new k5a(handler, (byte) 25));
    }
}
