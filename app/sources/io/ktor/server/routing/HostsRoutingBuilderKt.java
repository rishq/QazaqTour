package io.ktor.server.routing;

import defpackage.k530;
import defpackage.w52;
import defpackage.y9a;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0002\u001a<\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\u0004\b\u0002\u0010\t\u001a<\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\u0004\b\u0002\u0010\f\u001aH\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\u0004\b\u0002\u0010\u0010\u001aV\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\u0004\b\u0002\u0010\u0012\u001a6\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\n\u0010\u000f\u001a\u00020\u0013\"\u00020\u00032\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\u0004\b\u0004\u0010\u0014¨\u0006\u0015"}, d2 = {"Lio/ktor/server/routing/Route;", "", "host", "", RtspHeaders.Values.PORT, "Lkotlin/Function1;", "", "Lr5c;", "build", "(Lio/ktor/server/routing/Route;Ljava/lang/String;ILkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "Lkotlin/text/Regex;", "hostPattern", "(Lio/ktor/server/routing/Route;Lkotlin/text/Regex;ILkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "", "hosts", "ports", "(Lio/ktor/server/routing/Route;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "hostPatterns", "(Lio/ktor/server/routing/Route;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "", "(Lio/ktor/server/routing/Route;[ILkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/Route;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HostsRoutingBuilderKt {
    public static final Route host(Route route, String str, int i, Function1<? super Route, Unit> function1) {
        route.getClass();
        str.getClass();
        function1.getClass();
        List listC = a.c(str);
        y9a y9aVar = y9a.b;
        return host(route, listC, y9aVar, i > 0 ? a.c(Integer.valueOf(i)) : y9aVar, function1);
    }

    public static Route host$default(Route route, List list, List list2, List list3, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            list3 = y9a.b;
        }
        return host(route, list, list2, list3, function1);
    }

    public static final Route port(Route route, int[] iArr, Function1<? super Route, Unit> function1) {
        route.getClass();
        iArr.getClass();
        function1.getClass();
        if (iArr.length == 0) {
            k530.l("At least one port need to be specified");
            return null;
        }
        y9a y9aVar = y9a.b;
        Route routeCreateChild = route.createChild(new HostRouteSelector(y9aVar, y9aVar, w52.V(iArr)));
        function1.invoke(routeCreateChild);
        return routeCreateChild;
    }

    public static /* synthetic */ Route host$default(Route route, Regex regex, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return host(route, regex, i, (Function1<? super Route, Unit>) function1);
    }

    public static /* synthetic */ Route host$default(Route route, String str, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return host(route, str, i, (Function1<? super Route, Unit>) function1);
    }

    public static Route host$default(Route route, List list, List list2, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = y9a.b;
        }
        return host(route, (List<String>) list, (List<Integer>) list2, (Function1<? super Route, Unit>) function1);
    }

    public static final Route host(Route route, List<String> list, List<Integer> list2, Function1<? super Route, Unit> function1) {
        route.getClass();
        list.getClass();
        list2.getClass();
        function1.getClass();
        return host(route, list, y9a.b, list2, function1);
    }

    public static final Route host(Route route, Regex regex, int i, Function1<? super Route, Unit> function1) {
        route.getClass();
        regex.getClass();
        function1.getClass();
        y9a y9aVar = y9a.b;
        return host(route, y9aVar, a.c(regex), i > 0 ? a.c(Integer.valueOf(i)) : y9aVar, function1);
    }

    public static final Route host(Route route, List<String> list, List<Regex> list2, List<Integer> list3, Function1<? super Route, Unit> function1) {
        route.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        function1.getClass();
        Route routeCreateChild = route.createChild(new HostRouteSelector(list, list2, list3));
        function1.invoke(routeCreateChild);
        return routeCreateChild;
    }
}
