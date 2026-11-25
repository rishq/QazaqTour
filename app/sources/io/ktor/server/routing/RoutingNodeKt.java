package io.ktor.server.routing;

import defpackage.v39;
import defpackage.y3e;
import io.ktor.util.pipeline.InvalidPhaseException;
import io.ktor.util.pipeline.PipelinePhase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a!\u0010\u0002\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004H\u0002¢\u0006\u0004\b\u0002\u0010\u0007\u001aV\u0010\u0012\u001a\u00020\u0006*\u00020\b2\u0006\u0010\n\u001a\u00020\t29\u0010\u0011\u001a5\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\f\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000b¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0015\u001a\u00020\u0006*\u00020\b2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u0017\u001a\u00020\u0006*\u00020\b2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0017\u0010\u0016*L\u0010\u001a\"#\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0018¢\u0006\u0002\b\u00102#\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0018¢\u0006\u0002\b\u0010¨\u0006\u001b"}, d2 = {"Lio/ktor/server/routing/RoutingNode;", "", "getAllRoutes", "(Lio/ktor/server/routing/RoutingNode;)Ljava/util/List;", "", "endpoints", "", "(Lio/ktor/server/routing/RoutingNode;Ljava/util/List;)V", "Lio/ktor/server/routing/Route;", "Lio/ktor/util/pipeline/PipelinePhase;", "phase", "Lkotlin/Function3;", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/server/application/PipelineCall;", "Lkotlin/coroutines/Continuation;", "", "Lr5c;", "block", "intercept", "(Lio/ktor/server/routing/Route;Lio/ktor/util/pipeline/PipelinePhase;Ly3e;)V", "reference", "insertPhaseAfter", "(Lio/ktor/server/routing/Route;Lio/ktor/util/pipeline/PipelinePhase;Lio/ktor/util/pipeline/PipelinePhase;)V", "insertPhaseBefore", "Lkotlin/Function2;", "Lio/ktor/server/routing/RoutingContext;", "RoutingHandler", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RoutingNodeKt {
    private static final void getAllRoutes(RoutingNode routingNode, List<RoutingNode> list) {
        if (!routingNode.getHandlers$ktor_server_core().isEmpty()) {
            list.add(routingNode);
        }
        Iterator<T> it = routingNode.getChildren().iterator();
        while (it.hasNext()) {
            getAllRoutes((RoutingNode) it.next(), list);
        }
    }

    @v39
    public static final void insertPhaseAfter(Route route, PipelinePhase pipelinePhase, PipelinePhase pipelinePhase2) throws InvalidPhaseException {
        route.getClass();
        pipelinePhase.getClass();
        pipelinePhase2.getClass();
        ((RoutingNode) route).insertPhaseAfter(pipelinePhase, pipelinePhase2);
    }

    @v39
    public static final void insertPhaseBefore(Route route, PipelinePhase pipelinePhase, PipelinePhase pipelinePhase2) throws InvalidPhaseException {
        route.getClass();
        pipelinePhase.getClass();
        pipelinePhase2.getClass();
        ((RoutingNode) route).insertPhaseBefore(pipelinePhase, pipelinePhase2);
    }

    @v39
    public static final void intercept(Route route, PipelinePhase pipelinePhase, y3e y3eVar) {
        route.getClass();
        pipelinePhase.getClass();
        y3eVar.getClass();
        ((RoutingNode) route).intercept(pipelinePhase, y3eVar);
    }

    public static final List<RoutingNode> getAllRoutes(RoutingNode routingNode) {
        routingNode.getClass();
        ArrayList arrayList = new ArrayList();
        getAllRoutes(routingNode, arrayList);
        return arrayList;
    }
}
