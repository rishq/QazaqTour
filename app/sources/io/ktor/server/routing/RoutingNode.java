package io.ktor.server.routing;

import com.mapbox.maps.MapboxMap;
import defpackage.d6e;
import defpackage.iz4;
import io.ktor.server.application.ApplicationCallPipeline;
import io.ktor.server.application.ApplicationEnvironment;
import io.ktor.server.application.ApplicationPluginKt;
import io.ktor.server.application.Plugin;
import io.ktor.utils.io.KtorDsl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@KtorDsl
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0014\u001a\u00020\f2\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0002\b\u0012H\u0086\u0002¢\u0006\u0004\b\u0014\u0010\u0015J<\u0010\u001b\u001a\u00020\f2+\u0010\u0013\u001a'\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0016j\u0002`\u001a¢\u0006\u0002\b\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010\u001f\u001a\u00028\u0000\"\b\b\u0000\u0010\u001d*\u00020\u00192\u0014\u0010\u001f\u001a\u0010\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 JV\u0010#\u001a\u00028\u0001\"\b\b\u0000\u0010!*\u00020\u0019\"\b\b\u0001\u0010\u001d*\u00020\u00192\u0018\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001e2\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u0011¢\u0006\u0002\b\u0012H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010\u000eJ\u000f\u0010(\u001a\u00020\u0001H\u0000¢\u0006\u0004\b&\u0010'J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b0\u00101R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0000028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00105\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106RE\u00107\u001a-\u0012)\u0012'\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0016j\u0002`\u001a¢\u0006\u0002\b\u0012028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u00104\u001a\u0004\b8\u00109R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00000:8F¢\u0006\u0006\u001a\u0004\b;\u00109¨\u0006="}, d2 = {"Lio/ktor/server/routing/RoutingNode;", "Lio/ktor/server/application/ApplicationCallPipeline;", "Lio/ktor/server/routing/Route;", "parent", "Lio/ktor/server/routing/RouteSelector;", "selector", "", "developmentMode", "Lio/ktor/server/application/ApplicationEnvironment;", "environment", "<init>", "(Lio/ktor/server/routing/RoutingNode;Lio/ktor/server/routing/RouteSelector;ZLio/ktor/server/application/ApplicationEnvironment;)V", "", "invalidateCachesRecursively", "()V", "createChild", "(Lio/ktor/server/routing/RouteSelector;)Lio/ktor/server/routing/RoutingNode;", "Lkotlin/Function1;", "Lr5c;", "body", "invoke", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "Lio/ktor/server/routing/RoutingContext;", "Lkotlin/coroutines/Continuation;", "", "Lio/ktor/server/routing/RoutingHandler;", "handle", "(Lkotlin/jvm/functions/Function2;)V", "F", "Lio/ktor/server/application/Plugin;", "plugin", "(Lio/ktor/server/application/Plugin;)Ljava/lang/Object;", "B", "configure", "install", "(Lio/ktor/server/application/Plugin;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "afterIntercepted", "buildPipeline$ktor_server_core", "()Lio/ktor/server/application/ApplicationCallPipeline;", "buildPipeline", "", "toString", "()Ljava/lang/String;", "Lio/ktor/server/routing/RoutingNode;", "getParent", "()Lio/ktor/server/routing/RoutingNode;", "Lio/ktor/server/routing/RouteSelector;", "getSelector", "()Lio/ktor/server/routing/RouteSelector;", "", "childList", "Ljava/util/List;", "cachedPipeline", "Lio/ktor/server/application/ApplicationCallPipeline;", "handlers", "getHandlers$ktor_server_core", "()Ljava/util/List;", "", "getChildren", MapboxMap.QFE_CHILDREN, "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class RoutingNode extends ApplicationCallPipeline implements Route {
    private ApplicationCallPipeline cachedPipeline;
    private final List<RoutingNode> childList;
    private final List<Function2<RoutingContext, Continuation<? super Unit>, Object>> handlers;
    private final RoutingNode parent;
    private final RouteSelector selector;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoutingNode(RoutingNode routingNode, RouteSelector routeSelector, boolean z, ApplicationEnvironment applicationEnvironment) {
        super(z, applicationEnvironment);
        routeSelector.getClass();
        applicationEnvironment.getClass();
        this.parent = routingNode;
        this.selector = routeSelector;
        this.childList = new ArrayList();
        this.handlers = new ArrayList();
    }

    private final void invalidateCachesRecursively() {
        this.cachedPipeline = null;
        Iterator<T> it = this.childList.iterator();
        while (it.hasNext()) {
            ((RoutingNode) it.next()).invalidateCachesRecursively();
        }
    }

    @Override // io.ktor.util.pipeline.Pipeline
    public void afterIntercepted() {
        invalidateCachesRecursively();
    }

    public final ApplicationCallPipeline buildPipeline$ktor_server_core() {
        ApplicationCallPipeline applicationCallPipeline = this.cachedPipeline;
        if (applicationCallPipeline == null) {
            applicationCallPipeline = new ApplicationCallPipeline(getDevelopmentMode(), RoutingRootKt.getApplication(this).getEnvironment());
            ArrayList arrayList = new ArrayList();
            for (RoutingNode parent = this; parent != null; parent = parent.getParent()) {
                arrayList.add(parent);
            }
            int size = arrayList.size();
            while (true) {
                size--;
                if (-1 >= size) {
                    break;
                }
                ApplicationCallPipeline applicationCallPipeline2 = (ApplicationCallPipeline) arrayList.get(size);
                applicationCallPipeline.merge(applicationCallPipeline2);
                applicationCallPipeline.getReceivePipeline().merge(applicationCallPipeline2.getReceivePipeline());
                applicationCallPipeline.getSendPipeline().merge(applicationCallPipeline2.getSendPipeline());
            }
            List<Function2<RoutingContext, Continuation<? super Unit>, Object>> list = this.handlers;
            int i = iz4.i(list);
            if (i >= 0) {
                int i2 = 0;
                while (true) {
                    applicationCallPipeline.intercept(ApplicationCallPipeline.INSTANCE.getCall(), new RoutingNode$buildPipeline$1$1(list, i2, null));
                    if (i2 == i) {
                        break;
                    }
                    i2++;
                }
            }
            this.cachedPipeline = applicationCallPipeline;
        }
        return applicationCallPipeline;
    }

    @Override // io.ktor.server.routing.Route
    public RoutingNode createChild(RouteSelector selector) {
        Object next;
        selector.getClass();
        Iterator<T> it = this.childList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(((RoutingNode) next).selector, selector));
        RoutingNode routingNode = (RoutingNode) next;
        if (routingNode != null) {
            return routingNode;
        }
        RoutingNode routingNode2 = new RoutingNode(this, selector, getDevelopmentMode(), getEnvironment());
        this.childList.add(routingNode2);
        return routingNode2;
    }

    public final List<RoutingNode> getChildren() {
        return this.childList;
    }

    public final List<Function2<RoutingContext, Continuation<? super Unit>, Object>> getHandlers$ktor_server_core() {
        return this.handlers;
    }

    public final RouteSelector getSelector() {
        return this.selector;
    }

    @Override // io.ktor.server.routing.Route
    public void handle(Function2<? super RoutingContext, ? super Continuation<? super Unit>, ? extends Object> body) {
        body.getClass();
        this.handlers.add(body);
        this.cachedPipeline = null;
    }

    @Override // io.ktor.server.routing.Route
    public <B, F> F install(Plugin<? super ApplicationCallPipeline, ? extends B, F> plugin, Function1<? super B, Unit> configure) {
        plugin.getClass();
        configure.getClass();
        return (F) ApplicationPluginKt.install(this, (Plugin<? super RoutingNode, ? extends B, F>) plugin, (Function1) configure);
    }

    public final void invoke(Function1<? super RoutingNode, Unit> body) {
        body.getClass();
        body.invoke(this);
    }

    @Override // io.ktor.server.routing.Route
    public <F> F plugin(Plugin<?, ?, F> plugin) {
        plugin.getClass();
        return (F) ApplicationPluginKt.plugin(this, plugin);
    }

    @Override // io.ktor.util.pipeline.Pipeline
    public String toString() {
        RoutingNode parent = getParent();
        String string = parent != null ? parent.toString() : null;
        RouteSelector routeSelector = this.selector;
        if (string == null) {
            if (routeSelector instanceof TrailingSlashRouteSelector) {
                return "/";
            }
            return "/" + this.selector;
        }
        if (routeSelector instanceof TrailingSlashRouteSelector) {
            return StringsKt.N(string, '/') ? string : string.concat("/");
        }
        if (StringsKt.N(string, '/')) {
            return string + this.selector;
        }
        StringBuilder sbT = d6e.t(string, '/');
        sbT.append(this.selector);
        return sbT.toString();
    }

    @Override // io.ktor.server.routing.Route
    public RoutingNode getParent() {
        return this.parent;
    }

    public /* synthetic */ RoutingNode(RoutingNode routingNode, RouteSelector routeSelector, boolean z, ApplicationEnvironment applicationEnvironment, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(routingNode, routeSelector, (i & 4) != 0 ? false : z, applicationEnvironment);
    }
}
