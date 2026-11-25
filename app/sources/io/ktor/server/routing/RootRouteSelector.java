package io.ktor.server.routing;

import ch.qos.logback.core.CoreConstants;
import defpackage.jz4;
import defpackage.k530;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lio/ktor/server/routing/RootRouteSelector;", "Lio/ktor/server/routing/RouteSelector;", "", "rootPath", "<init>", "(Ljava/lang/String;)V", "Lio/ktor/server/routing/RoutingResolveContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "segmentIndex", "Lio/ktor/server/routing/RouteSelectorEvaluation;", "evaluate", "(Lio/ktor/server/routing/RoutingResolveContext;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toString", "()Ljava/lang/String;", "", "parts", "Ljava/util/List;", "Lio/ktor/server/routing/RouteSelectorEvaluation$Success;", "successEvaluationResult", "Lio/ktor/server/routing/RouteSelectorEvaluation$Success;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootRouteSelector extends RouteSelector {
    private final List<String> parts;
    private final RouteSelectorEvaluation.Success successEvaluationResult;

    public RootRouteSelector(String str) {
        str.getClass();
        List<RoutingPathSegment> parts = RoutingPath.INSTANCE.parse(str).getParts();
        ArrayList arrayList = new ArrayList(jz4.q(10, parts));
        for (RoutingPathSegment routingPathSegment : parts) {
            if (routingPathSegment.getKind() != RoutingPathSegmentKind.Constant) {
                k530.l("rootPath should be constant, no wildcards supported.");
                throw null;
            }
            arrayList.add(routingPathSegment.getValue());
        }
        this.parts = arrayList;
        this.successEvaluationResult = new RouteSelectorEvaluation.Success(1.0d, null, arrayList.size(), 2, null);
    }

    @Override // io.ktor.server.routing.RouteSelector
    public Object evaluate(RoutingResolveContext routingResolveContext, int i, Continuation<? super RouteSelectorEvaluation> continuation) {
        if (i != 0) {
            k530.f("Root selector should be evaluated first.");
            return null;
        }
        if (this.parts.isEmpty()) {
            return RouteSelectorEvaluation.INSTANCE.getConstant();
        }
        List<String> list = this.parts;
        List<String> segments = routingResolveContext.getSegments();
        if (segments.size() < list.size()) {
            return RouteSelectorEvaluation.INSTANCE.getFailedPath();
        }
        int size = list.size() + i;
        while (i < size) {
            if (!Intrinsics.f(segments.get(i), list.get(i))) {
                return RouteSelectorEvaluation.INSTANCE.getFailedPath();
            }
            i++;
        }
        return this.successEvaluationResult;
    }

    public String toString() {
        return CollectionsKt.b0(this.parts, "/", null, null, null, 62);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RootRouteSelector() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ RootRouteSelector(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str);
    }
}
