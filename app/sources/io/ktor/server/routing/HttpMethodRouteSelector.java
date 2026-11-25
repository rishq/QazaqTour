package io.ktor.server.routing;

import ch.qos.logback.core.CoreConstants;
import io.ktor.http.HttpMethod;
import io.ktor.server.request.ApplicationRequestPropertiesKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011¨\u0006\u001d"}, d2 = {"Lio/ktor/server/routing/HttpMethodRouteSelector;", "Lio/ktor/server/routing/RouteSelector;", "Lio/ktor/http/HttpMethod;", "method", "<init>", "(Lio/ktor/http/HttpMethod;)V", "Lio/ktor/server/routing/RoutingResolveContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "segmentIndex", "Lio/ktor/server/routing/RouteSelectorEvaluation;", "evaluate", "(Lio/ktor/server/routing/RoutingResolveContext;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "component1", "()Lio/ktor/http/HttpMethod;", "copy", "(Lio/ktor/http/HttpMethod;)Lio/ktor/server/routing/HttpMethodRouteSelector;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lio/ktor/http/HttpMethod;", "getMethod", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HttpMethodRouteSelector extends RouteSelector {
    private final HttpMethod method;

    public HttpMethodRouteSelector(HttpMethod httpMethod) {
        httpMethod.getClass();
        this.method = httpMethod;
    }

    public static /* synthetic */ HttpMethodRouteSelector copy$default(HttpMethodRouteSelector httpMethodRouteSelector, HttpMethod httpMethod, int i, Object obj) {
        if ((i & 1) != 0) {
            httpMethod = httpMethodRouteSelector.method;
        }
        return httpMethodRouteSelector.copy(httpMethod);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HttpMethod getMethod() {
        return this.method;
    }

    public final HttpMethodRouteSelector copy(HttpMethod method) {
        method.getClass();
        return new HttpMethodRouteSelector(method);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof HttpMethodRouteSelector) && Intrinsics.f(this.method, ((HttpMethodRouteSelector) other).method);
    }

    @Override // io.ktor.server.routing.RouteSelector
    public Object evaluate(RoutingResolveContext routingResolveContext, int i, Continuation<? super RouteSelectorEvaluation> continuation) {
        return Intrinsics.f(ApplicationRequestPropertiesKt.getHttpMethod(routingResolveContext.getCall().getRequest()), this.method) ? RouteSelectorEvaluation.INSTANCE.getConstant() : RouteSelectorEvaluation.INSTANCE.getFailedMethod();
    }

    public final HttpMethod getMethod() {
        return this.method;
    }

    public int hashCode() {
        return this.method.hashCode();
    }

    public String toString() {
        return "(method:" + this.method.getValue() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
