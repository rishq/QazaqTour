package io.ktor.server.routing;

import defpackage.ceh;
import defpackage.fgh;
import defpackage.k530;
import defpackage.tos;
import io.ktor.http.ContentType;
import io.ktor.http.HttpStatusCode;
import io.ktor.server.application.Application;
import io.ktor.server.application.ApplicationPluginKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.InternalAPI;
import io.ktor.utils.io.KtorDsl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a,\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\"&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u0012\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e\"\u001e\u0010\u0013\u001a\u00060\u0011j\u0002`\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0015\u0010\u001a\u001a\u00020\u0000*\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lio/ktor/server/application/Application;", "Lkotlin/Function1;", "Lio/ktor/server/routing/Routing;", "", "Lr5c;", "configuration", "Lio/ktor/server/routing/RoutingRoot;", "routing", "(Lio/ktor/server/application/Application;Lkotlin/jvm/functions/Function1;)Lio/ktor/server/routing/RoutingRoot;", "Lio/ktor/util/AttributeKey;", "Lio/ktor/http/HttpStatusCode;", "RoutingFailureStatusCode", "Lio/ktor/util/AttributeKey;", "getRoutingFailureStatusCode", "()Lio/ktor/util/AttributeKey;", "getRoutingFailureStatusCode$annotations", "()V", "Lorg/slf4j/Logger;", "Lio/ktor/util/logging/Logger;", "LOGGER", "Lorg/slf4j/Logger;", "getLOGGER", "()Lorg/slf4j/Logger;", "Lio/ktor/server/routing/Route;", "getApplication", "(Lio/ktor/server/routing/Route;)Lio/ktor/server/application/Application;", ContentType.Application.TYPE, "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RoutingRootKt {
    private static final Logger LOGGER;
    private static final AttributeKey<HttpStatusCode> RoutingFailureStatusCode;

    static {
        fgh fghVarB;
        ceh cehVarB = tos.a.b(HttpStatusCode.class);
        try {
            fghVarB = tos.b(HttpStatusCode.class);
        } catch (Throwable unused) {
            fghVarB = null;
        }
        RoutingFailureStatusCode = new AttributeKey<>("RoutingFailureStatusCode", new TypeInfo(cehVarB, fghVarB));
        LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.server.routing.Routing");
    }

    public static final Application getApplication(Route route) {
        Application application;
        route.getClass();
        if (route instanceof RoutingRoot) {
            return ((RoutingRoot) route).getApplication();
        }
        Route parent = route.getParent();
        if (parent != null && (application = getApplication(parent)) != null) {
            return application;
        }
        k530.o("Cannot retrieve application from unattached routing entry");
        return null;
    }

    public static final Logger getLOGGER() {
        return LOGGER;
    }

    public static final AttributeKey<HttpStatusCode> getRoutingFailureStatusCode() {
        return RoutingFailureStatusCode;
    }

    @KtorDsl
    public static final RoutingRoot routing(Application application, Function1<? super Routing, Unit> function1) {
        application.getClass();
        function1.getClass();
        RoutingRoot.Companion companion = RoutingRoot.INSTANCE;
        RoutingRoot routingRoot = (RoutingRoot) ApplicationPluginKt.pluginOrNull(application, companion);
        if (routingRoot == null) {
            return (RoutingRoot) ApplicationPluginKt.install(application, companion, function1);
        }
        function1.invoke(routingRoot);
        return routingRoot;
    }

    @InternalAPI
    public static /* synthetic */ void getRoutingFailureStatusCode$annotations() {
    }
}
