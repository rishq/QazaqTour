package io.ktor.server.routing;

import ch.qos.logback.core.CoreConstants;
import defpackage.fbu;
import defpackage.k530;
import defpackage.phd;
import io.ktor.http.Parameters;
import io.ktor.http.ParametersBuilder;
import io.ktor.http.ParametersKt;
import io.ktor.server.plugins.OriginConnectionPointKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J@\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\u0014R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b\"\u0010\u0014R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b#\u0010\u0014¨\u0006%"}, d2 = {"Lio/ktor/server/routing/HostRouteSelector;", "Lio/ktor/server/routing/RouteSelector;", "", "", "hostList", "Lkotlin/text/Regex;", "hostPatterns", "", "portsList", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "Lio/ktor/server/routing/RoutingResolveContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "segmentIndex", "Lio/ktor/server/routing/RouteSelectorEvaluation;", "evaluate", "(Lio/ktor/server/routing/RoutingResolveContext;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toString", "()Ljava/lang/String;", "component1", "()Ljava/util/List;", "component2", "component3", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lio/ktor/server/routing/HostRouteSelector;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Ljava/util/List;", "getHostList", "getHostPatterns", "getPortsList", "Companion", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HostRouteSelector extends RouteSelector {
    public static final String HostNameParameter = "$RequestHost";
    public static final String PortParameter = "$RequestPort";
    private final List<String> hostList;
    private final List<Regex> hostPatterns;
    private final List<Integer> portsList;

    public HostRouteSelector(List<String> list, List<Regex> list2, List<Integer> list3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.hostList = list;
        this.hostPatterns = list2;
        this.portsList = list3;
        if (list.isEmpty() && list2.isEmpty() && list3.isEmpty()) {
            k530.l("Failed requirement.");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HostRouteSelector copy$default(HostRouteSelector hostRouteSelector, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = hostRouteSelector.hostList;
        }
        if ((i & 2) != 0) {
            list2 = hostRouteSelector.hostPatterns;
        }
        if ((i & 4) != 0) {
            list3 = hostRouteSelector.portsList;
        }
        return hostRouteSelector.copy(list, list2, list3);
    }

    public final List<String> component1() {
        return this.hostList;
    }

    public final List<Regex> component2() {
        return this.hostPatterns;
    }

    public final List<Integer> component3() {
        return this.portsList;
    }

    public final HostRouteSelector copy(List<String> hostList, List<Regex> hostPatterns, List<Integer> portsList) {
        hostList.getClass();
        hostPatterns.getClass();
        portsList.getClass();
        return new HostRouteSelector(hostList, hostPatterns, portsList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HostRouteSelector)) {
            return false;
        }
        HostRouteSelector hostRouteSelector = (HostRouteSelector) other;
        return Intrinsics.f(this.hostList, hostRouteSelector.hostList) && Intrinsics.f(this.hostPatterns, hostRouteSelector.hostPatterns) && Intrinsics.f(this.portsList, hostRouteSelector.portsList);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x004f A[EDGE_INSN: B:12:0x004f->B:19:0x0068 BREAK  A[LOOP:0: B:14:0x0055->B:33:?]] */
    @Override // io.ktor.server.routing.RouteSelector
    public Object evaluate(RoutingResolveContext routingResolveContext, int i, Continuation<? super RouteSelectorEvaluation> continuation) {
        boolean z;
        String serverHost = OriginConnectionPointKt.getOrigin(routingResolveContext.getCall().getRequest()).getServerHost();
        int serverPort = OriginConnectionPointKt.getOrigin(routingResolveContext.getCall().getRequest()).getServerPort();
        if (!this.hostList.isEmpty() || !this.hostPatterns.isEmpty()) {
            boolean zContains = this.hostList.contains(serverHost);
            if (!zContains) {
                List<Regex> list = this.hostPatterns;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        if (((Regex) it.next()).f(serverHost)) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
            } else {
                z = false;
                break;
            }
            if (!zContains && !z) {
                return RouteSelectorEvaluation.INSTANCE.getFailed();
            }
        }
        if (!this.portsList.isEmpty() && !this.portsList.contains(new Integer(serverPort))) {
            return RouteSelectorEvaluation.INSTANCE.getFailed();
        }
        Parameters.Companion companion = Parameters.INSTANCE;
        ParametersBuilder parametersBuilderParametersBuilder$default = ParametersKt.ParametersBuilder$default(0, 1, null);
        parametersBuilderParametersBuilder$default.append(HostNameParameter, serverHost);
        parametersBuilderParametersBuilder$default.append(PortParameter, String.valueOf(serverPort));
        return new RouteSelectorEvaluation.Success(1.0d, parametersBuilderParametersBuilder$default.build(), 0, 4, null);
    }

    public final List<String> getHostList() {
        return this.hostList;
    }

    public final List<Regex> getHostPatterns() {
        return this.hostPatterns;
    }

    public final List<Integer> getPortsList() {
        return this.portsList;
    }

    public int hashCode() {
        return this.portsList.hashCode() + fbu.b(this.hostList.hashCode() * 31, 31, this.hostPatterns);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.hostList);
        sb.append(", ");
        sb.append(this.hostPatterns);
        sb.append(", ");
        return phd.c(CoreConstants.RIGHT_PARENTHESIS_CHAR, this.portsList, sb);
    }
}
