package io.ktor.server.routing;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import defpackage.hzg;
import defpackage.k530;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.yk6;
import io.ktor.http.Parameters;
import io.ktor.http.ParametersKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0001HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0001HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J$\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001e\u0010\u0011¨\u0006\u001f"}, d2 = {"Lio/ktor/server/routing/AndRouteSelector;", "Lio/ktor/server/routing/RouteSelector;", "first", "second", "<init>", "(Lio/ktor/server/routing/RouteSelector;Lio/ktor/server/routing/RouteSelector;)V", "Lio/ktor/server/routing/RoutingResolveContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "segmentIndex", "Lio/ktor/server/routing/RouteSelectorEvaluation;", "evaluate", "(Lio/ktor/server/routing/RoutingResolveContext;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "component1", "()Lio/ktor/server/routing/RouteSelector;", "component2", "copy", "(Lio/ktor/server/routing/RouteSelector;Lio/ktor/server/routing/RouteSelector;)Lio/ktor/server/routing/AndRouteSelector;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lio/ktor/server/routing/RouteSelector;", "getFirst", "getSecond", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AndRouteSelector extends RouteSelector {
    private final RouteSelector first;
    private final RouteSelector second;

    /* JADX INFO: renamed from: io.ktor.server.routing.AndRouteSelector$evaluate$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.routing.AndRouteSelector", f = "RouteSelector.kt", l = {572, 576}, m = "evaluate")
    public static final class AnonymousClass1 extends yk6 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return AndRouteSelector.this.evaluate(null, 0, this);
        }
    }

    public AndRouteSelector(RouteSelector routeSelector, RouteSelector routeSelector2) {
        routeSelector.getClass();
        routeSelector2.getClass();
        this.first = routeSelector;
        this.second = routeSelector2;
    }

    public static /* synthetic */ AndRouteSelector copy$default(AndRouteSelector andRouteSelector, RouteSelector routeSelector, RouteSelector routeSelector2, int i, Object obj) {
        if ((i & 1) != 0) {
            routeSelector = andRouteSelector.first;
        }
        if ((i & 2) != 0) {
            routeSelector2 = andRouteSelector.second;
        }
        return andRouteSelector.copy(routeSelector, routeSelector2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RouteSelector getFirst() {
        return this.first;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RouteSelector getSecond() {
        return this.second;
    }

    public final AndRouteSelector copy(RouteSelector first, RouteSelector second) {
        first.getClass();
        second.getClass();
        return new AndRouteSelector(first, second);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndRouteSelector)) {
            return false;
        }
        AndRouteSelector andRouteSelector = (AndRouteSelector) other;
        return Intrinsics.f(this.first, andRouteSelector.first) && Intrinsics.f(this.second, andRouteSelector.second);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.server.routing.RouteSelector
    public Object evaluate(RoutingResolveContext routingResolveContext, int i, Continuation<? super RouteSelectorEvaluation> continuation) {
        AnonymousClass1 anonymousClass1;
        RouteSelectorEvaluation routeSelectorEvaluation;
        RouteSelectorEvaluation routeSelectorEvaluation2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Level.ALL_INT) != 0) {
                anonymousClass1.label = i2 - Level.ALL_INT;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objEvaluate = anonymousClass1.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            hzg.W(objEvaluate);
            RouteSelector routeSelector = this.first;
            anonymousClass1.L$0 = routingResolveContext;
            anonymousClass1.I$0 = i;
            anonymousClass1.label = 1;
            objEvaluate = routeSelector.evaluate(routingResolveContext, i, anonymousClass1);
            if (objEvaluate != vo6Var) {
            }
            return vo6Var;
        }
        if (i3 == 1) {
            i = anonymousClass1.I$0;
            routingResolveContext = (RoutingResolveContext) anonymousClass1.L$0;
            hzg.W(objEvaluate);
        } else {
            if (i3 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            routeSelectorEvaluation = (RouteSelectorEvaluation) anonymousClass1.L$0;
            hzg.W(objEvaluate);
        }
        routeSelectorEvaluation2 = (RouteSelectorEvaluation) objEvaluate;
        if (!(routeSelectorEvaluation2 instanceof RouteSelectorEvaluation.Success)) {
            return routeSelectorEvaluation2;
        }
        RouteSelectorEvaluation.Success success = (RouteSelectorEvaluation.Success) routeSelectorEvaluation;
        RouteSelectorEvaluation.Success success2 = (RouteSelectorEvaluation.Success) routeSelectorEvaluation2;
        Parameters parametersPlus = ParametersKt.plus(success.getParameters(), success2.getParameters());
        return new RouteSelectorEvaluation.Success(success2.getQuality() * success.getQuality(), parametersPlus, success2.getSegmentIncrement() + success.getSegmentIncrement());
        RouteSelectorEvaluation routeSelectorEvaluation3 = (RouteSelectorEvaluation) objEvaluate;
        if (!(routeSelectorEvaluation3 instanceof RouteSelectorEvaluation.Success)) {
            return routeSelectorEvaluation3;
        }
        RouteSelector routeSelector2 = this.second;
        int segmentIncrement = ((RouteSelectorEvaluation.Success) routeSelectorEvaluation3).getSegmentIncrement() + i;
        anonymousClass1.L$0 = routeSelectorEvaluation3;
        anonymousClass1.label = 2;
        Object objEvaluate2 = routeSelector2.evaluate(routingResolveContext, segmentIncrement, anonymousClass1);
        if (objEvaluate2 != vo6Var) {
            objEvaluate = objEvaluate2;
            routeSelectorEvaluation = routeSelectorEvaluation3;
            routeSelectorEvaluation2 = (RouteSelectorEvaluation) objEvaluate;
            if (!(routeSelectorEvaluation2 instanceof RouteSelectorEvaluation.Success)) {
                return routeSelectorEvaluation2;
            }
            RouteSelectorEvaluation.Success success3 = (RouteSelectorEvaluation.Success) routeSelectorEvaluation;
            RouteSelectorEvaluation.Success success4 = (RouteSelectorEvaluation.Success) routeSelectorEvaluation2;
            Parameters parametersPlus2 = ParametersKt.plus(success3.getParameters(), success4.getParameters());
            return new RouteSelectorEvaluation.Success(success4.getQuality() * success3.getQuality(), parametersPlus2, success4.getSegmentIncrement() + success3.getSegmentIncrement());
        }
        return vo6Var;
    }

    public final RouteSelector getFirst() {
        return this.first;
    }

    public final RouteSelector getSecond() {
        return this.second;
    }

    public int hashCode() {
        return this.second.hashCode() + (this.first.hashCode() * 31);
    }

    public String toString() {
        return "{" + this.first + " & " + this.second + CoreConstants.CURLY_RIGHT;
    }
}
