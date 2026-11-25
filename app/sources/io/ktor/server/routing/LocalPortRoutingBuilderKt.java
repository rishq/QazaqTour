package io.ktor.server.routing;

import defpackage.d6e;
import defpackage.wg3;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a2\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/ktor/server/routing/Route;", "", RtspHeaders.Values.PORT, "Lkotlin/Function1;", "", "Lr5c;", "build", "localPort", "(Lio/ktor/server/routing/Route;ILkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LocalPortRoutingBuilderKt {
    public static final Route localPort(Route route, int i, Function1<? super Route, Unit> function1) {
        route.getClass();
        function1.getClass();
        if (1 > i || i >= 65536) {
            wg3.l(d6e.h(i, "Port ", " must be a positive number between 1 and 65,535"));
            return null;
        }
        Route routeCreateChild = route.createChild(new LocalPortRouteSelector(i));
        function1.invoke(routeCreateChild);
        return routeCreateChild;
    }
}
