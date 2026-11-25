package io.ktor.server.routing;

import defpackage.fmt;
import defpackage.k530;
import defpackage.xwt;
import io.ktor.server.application.PipelineCall;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001cJ\u001b\u0010 \u001a\u00020\u000b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0004¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010+\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R \u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u00040/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010%¨\u00061"}, d2 = {"Lio/ktor/server/routing/RoutingResolveTrace;", "", "Lio/ktor/server/application/PipelineCall;", "call", "", "", "segments", "<init>", "(Lio/ktor/server/application/PipelineCall;Ljava/util/List;)V", "Lio/ktor/server/routing/RoutingResolveTraceEntry;", "entry", "", "register", "(Lio/ktor/server/routing/RoutingResolveTraceEntry;)V", "Lio/ktor/server/routing/RoutingNode;", xwt.TYPE, "", "segmentIndex", "begin", "(Lio/ktor/server/routing/RoutingNode;I)V", "Lio/ktor/server/routing/RoutingResolveResult;", "result", "finish", "(Lio/ktor/server/routing/RoutingNode;ILio/ktor/server/routing/RoutingResolveResult;)V", "skip", "registerFinalResult", "(Lio/ktor/server/routing/RoutingResolveResult;)V", "toString", "()Ljava/lang/String;", "buildText", "Lio/ktor/server/routing/RoutingResolveResult$Success;", "trait", "addCandidate", "(Ljava/util/List;)V", "Lio/ktor/server/application/PipelineCall;", "getCall", "()Lio/ktor/server/application/PipelineCall;", "Ljava/util/List;", "getSegments", "()Ljava/util/List;", "Lio/ktor/server/routing/Stack;", "stack", "Lio/ktor/server/routing/Stack;", "routing", "Lio/ktor/server/routing/RoutingResolveTraceEntry;", "finalResult", "Lio/ktor/server/routing/RoutingResolveResult;", "", "resolveCandidates", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RoutingResolveTrace {
    private final PipelineCall call;
    private RoutingResolveResult finalResult;
    private final List<List<RoutingResolveResult.Success>> resolveCandidates;
    private RoutingResolveTraceEntry routing;
    private final List<String> segments;
    private final Stack<RoutingResolveTraceEntry> stack;

    public RoutingResolveTrace(PipelineCall pipelineCall, List<String> list) {
        pipelineCall.getClass();
        list.getClass();
        this.call = pipelineCall;
        this.segments = list;
        this.stack = new Stack<>();
        this.resolveCandidates = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildText$lambda$4$lambda$3(List list) {
        list.getClass();
        return CollectionsKt.b0(list, " -> ", "  ", null, new fmt((byte) 11), 28);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence buildText$lambda$4$lambda$3$lambda$2(RoutingResolveResult.Success success) {
        success.getClass();
        return "\"" + success.getRoute().getSelector() + '\"';
    }

    private final void register(RoutingResolveTraceEntry entry) {
        if (this.stack.empty()) {
            this.routing = entry;
        } else {
            this.stack.peek().append(entry);
        }
    }

    public final void addCandidate(List<RoutingResolveResult.Success> trait) {
        trait.getClass();
        int size = trait.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(trait.get(i));
        }
        this.resolveCandidates.add(arrayList);
    }

    public final void begin(RoutingNode route, int segmentIndex) {
        route.getClass();
        this.stack.push(new RoutingResolveTraceEntry(route, segmentIndex, null, 4, null));
    }

    public final String buildText() {
        StringBuilder sb = new StringBuilder();
        sb.append(toString());
        sb.append('\n');
        RoutingResolveTraceEntry routingResolveTraceEntry = this.routing;
        if (routingResolveTraceEntry != null) {
            routingResolveTraceEntry.buildText(sb, 0);
        }
        if (this.finalResult != null) {
            sb.append("Matched routes:");
            sb.append('\n');
            if (this.resolveCandidates.isEmpty()) {
                sb.append("  No results");
                sb.append('\n');
            } else {
                sb.append(CollectionsKt.b0(this.resolveCandidates, "\n", null, null, new fmt((byte) 12), 30));
                sb.append('\n');
            }
            sb.append("Routing resolve result:");
            sb.append('\n');
            StringBuilder sb2 = new StringBuilder("  ");
            RoutingResolveResult routingResolveResult = this.finalResult;
            if (routingResolveResult == null) {
                Intrinsics.l("finalResult");
                throw null;
            }
            sb2.append(routingResolveResult);
            sb.append(sb2.toString());
        }
        return sb.toString();
    }

    public final void finish(RoutingNode route, int segmentIndex, RoutingResolveResult result) {
        route.getClass();
        result.getClass();
        RoutingResolveTraceEntry routingResolveTraceEntryPop = this.stack.pop();
        if (!Intrinsics.f(routingResolveTraceEntryPop.getRoute(), route)) {
            k530.l("end should be called for the same route as begin");
        } else if (routingResolveTraceEntryPop.getSegmentIndex() != segmentIndex) {
            k530.l("end should be called for the same segmentIndex as begin");
        } else {
            routingResolveTraceEntryPop.setResult(result);
            register(routingResolveTraceEntryPop);
        }
    }

    public final PipelineCall getCall() {
        return this.call;
    }

    public final List<String> getSegments() {
        return this.segments;
    }

    public final void registerFinalResult(RoutingResolveResult result) {
        result.getClass();
        this.finalResult = result;
    }

    public final void skip(RoutingNode route, int segmentIndex, RoutingResolveResult result) {
        route.getClass();
        result.getClass();
        register(new RoutingResolveTraceEntry(route, segmentIndex, result));
    }

    public String toString() {
        return "Trace for " + this.segments;
    }
}
