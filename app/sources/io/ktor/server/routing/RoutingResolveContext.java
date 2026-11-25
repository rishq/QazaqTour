package io.ktor.server.routing;

import ch.qos.logback.classic.Level;
import defpackage.hzg;
import defpackage.iz4;
import defpackage.k530;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.y9a;
import defpackage.yk6;
import io.ktor.http.CodecsKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.ParametersBuilder;
import io.ktor.http.ParametersKt;
import io.ktor.http.URLDecodeException;
import io.ktor.server.application.PipelineCall;
import io.ktor.server.plugins.BadRequestException;
import io.ktor.server.request.ApplicationRequestPropertiesKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0018\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J@\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\u00020\"2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00180\u0006H\u0002¢\u0006\u0004\b#\u0010$J/\u0010&\u001a\u00020\t2\u0006\u0010!\u001a\u00020%2\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u0019H\u0002¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010-R&\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010.R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0006¢\u0006\f\n\u0004\b/\u0010.\u001a\u0004\b0\u00101R\u0017\u00102\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0016\u00106\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R$\u00108\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010:\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010<\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006>"}, d2 = {"Lio/ktor/server/routing/RoutingResolveContext;", "", "Lio/ktor/server/routing/RoutingNode;", "routing", "Lio/ktor/server/application/PipelineCall;", "call", "", "Lkotlin/Function1;", "Lio/ktor/server/routing/RoutingResolveTrace;", "", "tracers", "<init>", "(Lio/ktor/server/routing/RoutingNode;Lio/ktor/server/application/PipelineCall;Ljava/util/List;)V", "", "path", "parse", "(Ljava/lang/String;)Ljava/util/List;", "Lio/ktor/server/routing/RoutingResolveResult;", "resolve", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entry", "", "segmentIndex", "Ljava/util/ArrayList;", "Lio/ktor/server/routing/RoutingResolveResult$Success;", "Lkotlin/collections/ArrayList;", "trait", "", "matchedQuality", "handleRoute", "(Lio/ktor/server/routing/RoutingNode;ILjava/util/ArrayList;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findBestRoute", "()Lio/ktor/server/routing/RoutingResolveResult;", "new", "", "isBetterResolve", "(Ljava/util/List;)Z", "Lio/ktor/server/routing/RouteSelectorEvaluation$Failure;", "updateFailedEvaluation", "(Lio/ktor/server/routing/RouteSelectorEvaluation$Failure;Ljava/util/ArrayList;)V", "Lio/ktor/server/routing/RoutingNode;", "getRouting", "()Lio/ktor/server/routing/RoutingNode;", "Lio/ktor/server/application/PipelineCall;", "getCall", "()Lio/ktor/server/application/PipelineCall;", "Ljava/util/List;", "segments", "getSegments", "()Ljava/util/List;", "hasTrailingSlash", "Z", "getHasTrailingSlash", "()Z", "trace", "Lio/ktor/server/routing/RoutingResolveTrace;", "resolveResult", "Ljava/util/ArrayList;", "failedEvaluation", "Lio/ktor/server/routing/RouteSelectorEvaluation$Failure;", "failedEvaluationDepth", "I", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RoutingResolveContext {
    private final PipelineCall call;
    private RouteSelectorEvaluation.Failure failedEvaluation;
    private int failedEvaluationDepth;
    private final boolean hasTrailingSlash;
    private final ArrayList<RoutingResolveResult.Success> resolveResult;
    private final RoutingNode routing;
    private final List<String> segments;
    private final RoutingResolveTrace trace;
    private final List<Function1<RoutingResolveTrace, Unit>> tracers;

    /* JADX INFO: renamed from: io.ktor.server.routing.RoutingResolveContext$handleRoute$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.routing.RoutingResolveContext", f = "RoutingResolveContext.kt", l = {107, 167}, m = "handleRoute")
    public static final class AnonymousClass1 extends yk6 {
        double D$0;
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return RoutingResolveContext.this.handleRoute(null, 0, null, 0.0d, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.routing.RoutingResolveContext$resolve$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.routing.RoutingResolveContext", f = "RoutingResolveContext.kt", l = {92}, m = "resolve")
    public static final class C04431 extends yk6 {
        int label;
        /* synthetic */ Object result;

        public C04431(Continuation<? super C04431> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return RoutingResolveContext.this.resolve(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RoutingResolveContext(RoutingNode routingNode, PipelineCall pipelineCall, List<? extends Function1<? super RoutingResolveTrace, Unit>> list) throws BadRequestException {
        routingNode.getClass();
        pipelineCall.getClass();
        list.getClass();
        this.routing = routingNode;
        this.call = pipelineCall;
        this.tracers = list;
        this.hasTrailingSlash = StringsKt.N(ApplicationRequestPropertiesKt.path(pipelineCall.getRequest()), '/');
        this.resolveResult = new ArrayList<>(16);
        this.failedEvaluation = RouteSelectorEvaluation.INSTANCE.getFailedPath();
        try {
            List<String> list2 = parse(ApplicationRequestPropertiesKt.path(pipelineCall.getRequest()));
            this.segments = list2;
            this.trace = list.isEmpty() ? null : new RoutingResolveTrace(pipelineCall, list2);
        } catch (URLDecodeException e) {
            throw new BadRequestException("Url decode failed for " + ApplicationRequestPropertiesKt.getUri(this.call.getRequest()), e);
        }
    }

    private final RoutingResolveResult findBestRoute() {
        HttpStatusCode notFound;
        ArrayList<RoutingResolveResult.Success> arrayList = this.resolveResult;
        if (arrayList.isEmpty()) {
            RoutingNode routingNode = this.routing;
            RouteSelectorEvaluation.Failure failure = this.failedEvaluation;
            if (failure == null || (notFound = failure.getFailureStatusCode()) == null) {
                notFound = HttpStatusCode.INSTANCE.getNotFound();
            }
            return new RoutingResolveResult.Failure(routingNode, "No matched subtrees found", notFound);
        }
        int i = 0;
        ParametersBuilder parametersBuilderParametersBuilder$default = ParametersKt.ParametersBuilder$default(0, 1, null);
        int size = arrayList.size() - 1;
        double dMin = Double.MAX_VALUE;
        if (size >= 0) {
            while (true) {
                RoutingResolveResult.Success success = arrayList.get(i);
                success.getClass();
                RoutingResolveResult.Success success2 = success;
                parametersBuilderParametersBuilder$default.appendAll(success2.getParameters());
                dMin = Math.min(dMin, success2.getQuality() == -1.0d ? 1.0d : success2.getQuality());
                if (i == size) {
                    break;
                }
                i++;
            }
        }
        return new RoutingResolveResult.Success(((RoutingResolveResult.Success) CollectionsKt.d0(arrayList)).getRoute(), parametersBuilderParametersBuilder$default.build(), dMin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:74:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x01b5 -> B:75:0x01be). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object handleRoute(io.ktor.server.routing.RoutingNode r25, int r26, java.util.ArrayList<io.ktor.server.routing.RoutingResolveResult.Success> r27, double r28, kotlin.coroutines.Continuation<? super java.lang.Double> r30) {
        /*
            Method dump skipped, instruction units count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.routing.RoutingResolveContext.handleRoute(io.ktor.server.routing.RoutingNode, int, java.util.ArrayList, double, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final boolean isBetterResolve(List<RoutingResolveResult.Success> list) {
        int i;
        int i2;
        ArrayList<RoutingResolveResult.Success> arrayList = this.resolveResult;
        int i3 = 0;
        int i4 = 0;
        while (i3 < arrayList.size() && i4 < list.size()) {
            double quality = arrayList.get(i3).getQuality();
            double quality2 = list.get(i4).getQuality();
            if (quality == -1.0d) {
                i3++;
            } else {
                if (quality2 != -1.0d) {
                    if (quality != quality2) {
                        return quality2 > quality;
                    }
                    i3++;
                }
                i4++;
            }
        }
        if (arrayList.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = arrayList.iterator();
            i = 0;
            while (it.hasNext()) {
                if (!(((RoutingResolveResult.Success) it.next()).getQuality() == -1.0d) && (i = i + 1) < 0) {
                    iz4.o();
                    throw null;
                }
            }
        }
        List<RoutingResolveResult.Success> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            i2 = 0;
        } else {
            Iterator<T> it2 = list2.iterator();
            i2 = 0;
            while (it2.hasNext()) {
                if (!(((RoutingResolveResult.Success) it2.next()).getQuality() == -1.0d) && (i2 = i2 + 1) < 0) {
                    iz4.o();
                    throw null;
                }
            }
        }
        return i2 > i;
    }

    private final List<String> parse(String path) {
        if (path.length() == 0 || path.equals("/")) {
            return y9a.b;
        }
        int length = path.length();
        int i = 0;
        for (int i2 = 0; i2 < path.length(); i2++) {
            if (path.charAt(i2) == '/') {
                i++;
            }
        }
        ArrayList arrayList = new ArrayList(i);
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int iQ = StringsKt.Q(path, '/', i4, 4);
            int i5 = iQ == -1 ? length : iQ;
            if (i5 == i4) {
                i4 = i5 + 1;
            } else {
                String str = path;
                arrayList.add(CodecsKt.decodeURLPart$default(str, i4, i5, null, 4, null));
                i4 = i5 + 1;
                path = str;
            }
            i3 = i5;
        }
        String str2 = path;
        if (!IgnoreTrailingSlashKt.getIgnoreTrailingSlash(this.call) && c.m(str2, "/", false)) {
            arrayList.add("");
        }
        return arrayList;
    }

    private final void updateFailedEvaluation(RouteSelectorEvaluation.Failure failure, ArrayList<RoutingResolveResult.Success> trait) {
        RouteSelectorEvaluation.Failure failure2 = this.failedEvaluation;
        if (failure2 == null) {
            return;
        }
        if (failure2.getQuality() < failure.getQuality() || this.failedEvaluationDepth < trait.size()) {
            if (trait == null || !trait.isEmpty()) {
                for (RoutingResolveResult.Success success : trait) {
                    if (success.getQuality() != -1.0d && success.getQuality() != 1.0d) {
                        return;
                    }
                }
            }
            this.failedEvaluation = failure;
            this.failedEvaluationDepth = trait.size();
        }
    }

    public final PipelineCall getCall() {
        return this.call;
    }

    public final boolean getHasTrailingSlash() {
        return this.hasTrailingSlash;
    }

    public final RoutingNode getRouting() {
        return this.routing;
    }

    public final List<String> getSegments() {
        return this.segments;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object resolve(Continuation<? super RoutingResolveResult> continuation) {
        C04431 c04431;
        RoutingResolveContext routingResolveContext;
        if (continuation instanceof C04431) {
            c04431 = (C04431) continuation;
            int i = c04431.label;
            if ((i & Level.ALL_INT) != 0) {
                c04431.label = i - Level.ALL_INT;
            } else {
                c04431 = new C04431(continuation);
            }
        } else {
            c04431 = new C04431(continuation);
        }
        C04431 c04432 = c04431;
        Object obj = c04432.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04432.label;
        if (i2 == 0) {
            hzg.W(obj);
            RoutingNode routingNode = this.routing;
            ArrayList<RoutingResolveResult.Success> arrayList = new ArrayList<>();
            c04432.label = 1;
            routingResolveContext = this;
            if (routingResolveContext.handleRoute(routingNode, 0, arrayList, -1.7976931348623157E308d, c04432) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            routingResolveContext = this;
        }
        RoutingResolveResult routingResolveResultFindBestRoute = routingResolveContext.findBestRoute();
        RoutingResolveTrace routingResolveTrace = routingResolveContext.trace;
        if (routingResolveTrace != null) {
            routingResolveTrace.registerFinalResult(routingResolveResultFindBestRoute);
        }
        RoutingResolveTrace routingResolveTrace2 = routingResolveContext.trace;
        if (routingResolveTrace2 != null) {
            Iterator<T> it = routingResolveContext.tracers.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(routingResolveTrace2);
            }
        }
        return routingResolveResultFindBestRoute;
    }
}
