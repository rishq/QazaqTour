package io.ktor.server.routing;

import ch.qos.logback.core.CoreConstants;
import defpackage.f2i;
import defpackage.myh;
import defpackage.to6;
import defpackage.w8r;
import defpackage.xvh;
import defpackage.xwt;
import io.ktor.http.ContentType;
import io.ktor.http.Parameters;
import io.ktor.http.ParametersBuilder;
import io.ktor.http.ParametersKt;
import io.ktor.server.application.Application;
import io.ktor.server.application.PipelineCall;
import io.ktor.server.request.ApplicationReceivePipeline;
import io.ktor.server.response.ApplicationSendPipeline;
import io.ktor.util.Attributes;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010 \u001a\u00020\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010%\u001a\u00020$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010,\u001a\u00020\f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u001eR\u0014\u00100\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00065"}, d2 = {"Lio/ktor/server/routing/RoutingPipelineCall;", "Lio/ktor/server/application/PipelineCall;", "Lto6;", "engineCall", "Lio/ktor/server/routing/RoutingNode;", xwt.TYPE, "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/ktor/server/request/ApplicationReceivePipeline;", "receivePipeline", "Lio/ktor/server/response/ApplicationSendPipeline;", "responsePipeline", "Lio/ktor/http/Parameters;", "pathParameters", "<init>", "(Lio/ktor/server/application/PipelineCall;Lio/ktor/server/routing/RoutingNode;Lkotlin/coroutines/CoroutineContext;Lio/ktor/server/request/ApplicationReceivePipeline;Lio/ktor/server/response/ApplicationSendPipeline;Lio/ktor/http/Parameters;)V", "", "toString", "()Ljava/lang/String;", "Lio/ktor/server/application/PipelineCall;", "getEngineCall", "()Lio/ktor/server/application/PipelineCall;", "Lio/ktor/server/routing/RoutingNode;", "getRoute", "()Lio/ktor/server/routing/RoutingNode;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Lio/ktor/http/Parameters;", "getPathParameters", "()Lio/ktor/http/Parameters;", "Lio/ktor/server/routing/RoutingPipelineRequest;", "request", "Lio/ktor/server/routing/RoutingPipelineRequest;", "getRequest", "()Lio/ktor/server/routing/RoutingPipelineRequest;", "Lio/ktor/server/routing/RoutingPipelineResponse;", "response", "Lio/ktor/server/routing/RoutingPipelineResponse;", "getResponse", "()Lio/ktor/server/routing/RoutingPipelineResponse;", "parameters$delegate", "Lxvh;", "getParameters", "parameters", "Lio/ktor/server/application/Application;", "getApplication", "()Lio/ktor/server/application/Application;", ContentType.Application.TYPE, "Lio/ktor/util/Attributes;", "getAttributes", "()Lio/ktor/util/Attributes;", "attributes", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RoutingPipelineCall implements PipelineCall, to6 {
    private final CoroutineContext coroutineContext;
    private final PipelineCall engineCall;

    /* JADX INFO: renamed from: parameters$delegate, reason: from kotlin metadata */
    private final xvh parameters;
    private final Parameters pathParameters;
    private final RoutingPipelineRequest request;
    private final RoutingPipelineResponse response;
    private final RoutingNode route;

    public RoutingPipelineCall(PipelineCall pipelineCall, RoutingNode routingNode, CoroutineContext coroutineContext, ApplicationReceivePipeline applicationReceivePipeline, ApplicationSendPipeline applicationSendPipeline, Parameters parameters) {
        pipelineCall.getClass();
        routingNode.getClass();
        coroutineContext.getClass();
        applicationReceivePipeline.getClass();
        applicationSendPipeline.getClass();
        parameters.getClass();
        this.engineCall = pipelineCall;
        this.route = routingNode;
        this.coroutineContext = coroutineContext;
        this.pathParameters = parameters;
        this.request = new RoutingPipelineRequest(this, applicationReceivePipeline, pipelineCall.getRequest());
        this.response = new RoutingPipelineResponse(this, applicationSendPipeline, pipelineCall.getResponse());
        this.parameters = myh.a(f2i.NONE, new w8r(this, (byte) 27));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Parameters parameters_delegate$lambda$1(RoutingPipelineCall routingPipelineCall) {
        Parameters.Companion companion = Parameters.INSTANCE;
        ParametersBuilder parametersBuilderParametersBuilder$default = ParametersKt.ParametersBuilder$default(0, 1, null);
        parametersBuilderParametersBuilder$default.appendAll(routingPipelineCall.engineCall.getParameters());
        parametersBuilderParametersBuilder$default.appendMissing(routingPipelineCall.pathParameters);
        return parametersBuilderParametersBuilder$default.build();
    }

    @Override // io.ktor.server.application.ApplicationCall
    public Application getApplication() {
        return this.engineCall.getApplication();
    }

    @Override // io.ktor.server.application.ApplicationCall
    public Attributes getAttributes() {
        return this.engineCall.getAttributes();
    }

    @Override // io.ktor.server.application.PipelineCall, io.ktor.server.application.ApplicationCall, defpackage.to6
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    public final PipelineCall getEngineCall() {
        return this.engineCall;
    }

    @Override // io.ktor.server.application.ApplicationCall
    public Parameters getParameters() {
        return (Parameters) this.parameters.getValue();
    }

    public final Parameters getPathParameters() {
        return this.pathParameters;
    }

    public final RoutingNode getRoute() {
        return this.route;
    }

    @Override // io.ktor.server.application.PipelineCall, io.ktor.server.application.ApplicationCall
    public <T> Object receiveNullable(TypeInfo typeInfo, Continuation<? super T> continuation) {
        return PipelineCall.DefaultImpls.receiveNullable(this, typeInfo, continuation);
    }

    @Override // io.ktor.server.application.PipelineCall, io.ktor.server.application.ApplicationCall
    public Object respond(Object obj, TypeInfo typeInfo, Continuation<? super Unit> continuation) {
        return PipelineCall.DefaultImpls.respond(this, obj, typeInfo, continuation);
    }

    public String toString() {
        return "RoutingApplicationCall(route=" + this.route + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // io.ktor.server.application.PipelineCall, io.ktor.server.application.ApplicationCall
    public RoutingPipelineRequest getRequest() {
        return this.request;
    }

    @Override // io.ktor.server.application.PipelineCall, io.ktor.server.application.ApplicationCall
    public RoutingPipelineResponse getResponse() {
        return this.response;
    }
}
