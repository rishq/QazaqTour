package io.ktor.server.routing;

import io.ktor.http.HttpStatusCode;
import io.ktor.server.response.ApplicationSendPipeline;
import io.ktor.server.response.PipelineResponse;
import io.ktor.server.response.ResponseCookies;
import io.ktor.server.response.ResponseHeaders;
import io.ktor.server.response.ResponsePushBuilder;
import io.ktor.server.response.UseHttp2Push;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0097\u0001¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020$8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020$8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b'\u0010&¨\u0006("}, d2 = {"Lio/ktor/server/routing/RoutingPipelineResponse;", "Lio/ktor/server/response/PipelineResponse;", "Lio/ktor/server/routing/RoutingPipelineCall;", "call", "Lio/ktor/server/response/ApplicationSendPipeline;", "pipeline", "engineResponse", "<init>", "(Lio/ktor/server/routing/RoutingPipelineCall;Lio/ktor/server/response/ApplicationSendPipeline;Lio/ktor/server/response/PipelineResponse;)V", "Lio/ktor/server/response/ResponsePushBuilder;", "builder", "", "push", "(Lio/ktor/server/response/ResponsePushBuilder;)V", "Lio/ktor/http/HttpStatusCode;", "status", "()Lio/ktor/http/HttpStatusCode;", "value", "(Lio/ktor/http/HttpStatusCode;)V", "Lio/ktor/server/routing/RoutingPipelineCall;", "getCall", "()Lio/ktor/server/routing/RoutingPipelineCall;", "Lio/ktor/server/response/ApplicationSendPipeline;", "getPipeline", "()Lio/ktor/server/response/ApplicationSendPipeline;", "Lio/ktor/server/response/PipelineResponse;", "getEngineResponse", "()Lio/ktor/server/response/PipelineResponse;", "Lio/ktor/server/response/ResponseCookies;", "getCookies", "()Lio/ktor/server/response/ResponseCookies;", "cookies", "Lio/ktor/server/response/ResponseHeaders;", "getHeaders", "()Lio/ktor/server/response/ResponseHeaders;", "headers", "", "isCommitted", "()Z", "isSent", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RoutingPipelineResponse implements PipelineResponse {
    private final RoutingPipelineCall call;
    private final PipelineResponse engineResponse;
    private final ApplicationSendPipeline pipeline;

    public RoutingPipelineResponse(RoutingPipelineCall routingPipelineCall, ApplicationSendPipeline applicationSendPipeline, PipelineResponse pipelineResponse) {
        routingPipelineCall.getClass();
        applicationSendPipeline.getClass();
        pipelineResponse.getClass();
        this.call = routingPipelineCall;
        this.pipeline = applicationSendPipeline;
        this.engineResponse = pipelineResponse;
    }

    @Override // io.ktor.server.response.ApplicationResponse
    public ResponseCookies getCookies() {
        return this.engineResponse.getCookies();
    }

    public final PipelineResponse getEngineResponse() {
        return this.engineResponse;
    }

    @Override // io.ktor.server.response.ApplicationResponse
    public ResponseHeaders getHeaders() {
        return this.engineResponse.getHeaders();
    }

    @Override // io.ktor.server.response.PipelineResponse
    public ApplicationSendPipeline getPipeline() {
        return this.pipeline;
    }

    @Override // io.ktor.server.response.ApplicationResponse
    /* JADX INFO: renamed from: isCommitted */
    public boolean getResponded() {
        return this.engineResponse.getResponded();
    }

    @Override // io.ktor.server.response.ApplicationResponse
    /* JADX INFO: renamed from: isSent */
    public boolean getIsSent() {
        return this.engineResponse.getIsSent();
    }

    @Override // io.ktor.server.response.ApplicationResponse
    @UseHttp2Push
    public void push(ResponsePushBuilder builder) {
        builder.getClass();
        this.engineResponse.push(builder);
    }

    @Override // io.ktor.server.response.ApplicationResponse
    public void status(HttpStatusCode value) {
        value.getClass();
        this.engineResponse.status(value);
    }

    @Override // io.ktor.server.response.PipelineResponse, io.ktor.server.response.ApplicationResponse
    public RoutingPipelineCall getCall() {
        return this.call;
    }

    @Override // io.ktor.server.response.ApplicationResponse
    /* JADX INFO: renamed from: status */
    public HttpStatusCode getStatus() {
        return this.engineResponse.getStatus();
    }
}
