package io.ktor.server.routing;

import ch.qos.logback.core.CoreConstants;
import defpackage.iz4;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/ktor/server/routing/TrailingSlashRouteSelector;", "Lio/ktor/server/routing/RouteSelector;", "<init>", "()V", "Lio/ktor/server/routing/RoutingResolveContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "segmentIndex", "Lio/ktor/server/routing/RouteSelectorEvaluation;", "evaluate", "(Lio/ktor/server/routing/RoutingResolveContext;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TrailingSlashRouteSelector extends RouteSelector {
    public static final TrailingSlashRouteSelector INSTANCE = new TrailingSlashRouteSelector();

    private TrailingSlashRouteSelector() {
    }

    @Override // io.ktor.server.routing.RouteSelector
    public Object evaluate(RoutingResolveContext routingResolveContext, int i, Continuation<? super RouteSelectorEvaluation> continuation) {
        if (IgnoreTrailingSlashKt.getIgnoreTrailingSlash(routingResolveContext.getCall())) {
            return RouteSelectorEvaluation.INSTANCE.getTransparent();
        }
        if (routingResolveContext.getSegments().isEmpty()) {
            return RouteSelectorEvaluation.INSTANCE.getConstant();
        }
        if (i < iz4.i(routingResolveContext.getSegments())) {
            return RouteSelectorEvaluation.INSTANCE.getTransparent();
        }
        if (i > iz4.i(routingResolveContext.getSegments())) {
            return RouteSelectorEvaluation.INSTANCE.getFailedPath();
        }
        if (routingResolveContext.getSegments().get(i).length() > 0) {
            return RouteSelectorEvaluation.INSTANCE.getTransparent();
        }
        return routingResolveContext.getHasTrailingSlash() ? RouteSelectorEvaluation.INSTANCE.getConstantPath() : RouteSelectorEvaluation.INSTANCE.getFailedPath();
    }

    public String toString() {
        return "<slash>";
    }
}
