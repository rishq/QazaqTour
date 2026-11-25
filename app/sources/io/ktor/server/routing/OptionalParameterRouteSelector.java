package io.ktor.server.routing;

import ch.qos.logback.core.CoreConstants;
import defpackage.u;
import io.ktor.http.ParametersKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000e¨\u0006\u001b"}, d2 = {"Lio/ktor/server/routing/OptionalParameterRouteSelector;", "Lio/ktor/server/routing/RouteSelector;", "", "name", "<init>", "(Ljava/lang/String;)V", "Lio/ktor/server/routing/RoutingResolveContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "segmentIndex", "Lio/ktor/server/routing/RouteSelectorEvaluation;", "evaluate", "(Lio/ktor/server/routing/RoutingResolveContext;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toString", "()Ljava/lang/String;", "component1", "copy", "(Ljava/lang/String;)Lio/ktor/server/routing/OptionalParameterRouteSelector;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Ljava/lang/String;", "getName", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OptionalParameterRouteSelector extends RouteSelector {
    private final String name;

    public OptionalParameterRouteSelector(String str) {
        str.getClass();
        this.name = str;
    }

    public static /* synthetic */ OptionalParameterRouteSelector copy$default(OptionalParameterRouteSelector optionalParameterRouteSelector, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = optionalParameterRouteSelector.name;
        }
        return optionalParameterRouteSelector.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final OptionalParameterRouteSelector copy(String name) {
        name.getClass();
        return new OptionalParameterRouteSelector(name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OptionalParameterRouteSelector) && Intrinsics.f(this.name, ((OptionalParameterRouteSelector) other).name);
    }

    @Override // io.ktor.server.routing.RouteSelector
    public Object evaluate(RoutingResolveContext routingResolveContext, int i, Continuation<? super RouteSelectorEvaluation> continuation) {
        List<String> all = routingResolveContext.getCall().getParameters().getAll(this.name);
        return all != null ? new RouteSelectorEvaluation.Success(1.0d, ParametersKt.parametersOf(this.name, all), 0, 4, null) : RouteSelectorEvaluation.INSTANCE.getMissing();
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    public String toString() {
        return u.p(new StringBuilder("["), this.name, "?]");
    }
}
