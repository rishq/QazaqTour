package io.ktor.server.routing;

import defpackage.fmt;
import defpackage.k530;
import io.ktor.server.application.ApplicationCallPipeline;
import io.ktor.server.application.ApplicationEnvironment;
import io.ktor.server.application.Plugin;
import io.ktor.util.Attributes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J<\u0010\t\u001a\u00020\u00052+\u0010\b\u001a'\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u0002`\u0006¢\u0006\u0002\b\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0011\u001a\u00028\u0000\"\b\b\u0000\u0010\u000f*\u00020\u00012\u0014\u0010\u0011\u001a\u0010\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012JX\u0010\u0017\u001a\u00028\u0001\"\b\b\u0000\u0010\u0013*\u00020\u0001\"\b\b\u0001\u0010\u000f*\u00020\u00012\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00102\u0019\b\u0002\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0015¢\u0006\u0002\b\u0007H&¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lio/ktor/server/routing/Route;", "", "Lkotlin/Function2;", "Lio/ktor/server/routing/RoutingContext;", "Lkotlin/coroutines/Continuation;", "", "Lio/ktor/server/routing/RoutingHandler;", "Lr5c;", "body", "handle", "(Lkotlin/jvm/functions/Function2;)V", "Lio/ktor/server/routing/RouteSelector;", "selector", "createChild", "(Lio/ktor/server/routing/RouteSelector;)Lio/ktor/server/routing/Route;", "F", "Lio/ktor/server/application/Plugin;", "plugin", "(Lio/ktor/server/application/Plugin;)Ljava/lang/Object;", "B", "Lio/ktor/server/application/ApplicationCallPipeline;", "Lkotlin/Function1;", "configure", "install", "(Lio/ktor/server/application/Plugin;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lio/ktor/server/application/ApplicationEnvironment;", "getEnvironment", "()Lio/ktor/server/application/ApplicationEnvironment;", "environment", "Lio/ktor/util/Attributes;", "getAttributes", "()Lio/ktor/util/Attributes;", "attributes", "getParent", "()Lio/ktor/server/routing/Route;", "parent", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Route {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object install$default(Route route, Plugin plugin, Function1 function1, int i, Object obj) {
            if (obj != null) {
                k530.o("Super calls with default arguments not supported in this target, function: install");
                return null;
            }
            if ((i & 2) != 0) {
                function1 = new fmt((byte) 7);
            }
            return route.install(plugin, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Unit install$lambda$0(Object obj) {
            obj.getClass();
            return Unit.a;
        }
    }

    Route createChild(RouteSelector selector);

    Attributes getAttributes();

    ApplicationEnvironment getEnvironment();

    Route getParent();

    void handle(Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> body);

    <B, F> F install(Plugin<? super ApplicationCallPipeline, ? extends B, F> plugin, Function1<? super B, Unit> configure);

    <F> F plugin(Plugin<?, ?, F> plugin);
}
