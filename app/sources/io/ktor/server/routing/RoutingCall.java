package io.ktor.server.routing;

import defpackage.myh;
import defpackage.vo6;
import defpackage.xvh;
import defpackage.xwt;
import io.ktor.http.ContentType;
import io.ktor.http.Parameters;
import io.ktor.server.application.Application;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.routing.RoutingCall;
import io.ktor.util.Attributes;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\t\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010$\u001a\u00020#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010)\u001a\u00020(8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010-\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,R\u0017\u0010/\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,R\u0017\u00102\u001a\u0002018\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0014\u00109\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006:"}, d2 = {"Lio/ktor/server/routing/RoutingCall;", "Lio/ktor/server/application/ApplicationCall;", "Lio/ktor/server/routing/RoutingPipelineCall;", "pipelineCall", "<init>", "(Lio/ktor/server/routing/RoutingPipelineCall;)V", "T", "Lio/ktor/util/reflect/TypeInfo;", "typeInfo", "receiveNullable", "(Lio/ktor/util/reflect/TypeInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", ContentType.Message.TYPE, "", "respond", "(Ljava/lang/Object;Lio/ktor/util/reflect/TypeInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/server/routing/RoutingPipelineCall;", "getPipelineCall", "()Lio/ktor/server/routing/RoutingPipelineCall;", "Lio/ktor/server/routing/RoutingRequest;", "request$delegate", "Lxvh;", "getRequest", "()Lio/ktor/server/routing/RoutingRequest;", "request", "Lio/ktor/server/routing/RoutingResponse;", "response$delegate", "getResponse", "()Lio/ktor/server/routing/RoutingResponse;", "response", "Lio/ktor/util/Attributes;", "attributes", "Lio/ktor/util/Attributes;", "getAttributes", "()Lio/ktor/util/Attributes;", "Lio/ktor/server/application/Application;", ContentType.Application.TYPE, "Lio/ktor/server/application/Application;", "getApplication", "()Lio/ktor/server/application/Application;", "Lio/ktor/http/Parameters;", "parameters", "Lio/ktor/http/Parameters;", "getParameters", "()Lio/ktor/http/Parameters;", "pathParameters", "getPathParameters", "queryParameters", "getQueryParameters", "Lio/ktor/server/routing/RoutingNode;", xwt.TYPE, "Lio/ktor/server/routing/RoutingNode;", "getRoute", "()Lio/ktor/server/routing/RoutingNode;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RoutingCall implements ApplicationCall {
    private final Application application;
    private final Attributes attributes;
    private final Parameters parameters;
    private final Parameters pathParameters;
    private final RoutingPipelineCall pipelineCall;
    private final Parameters queryParameters;

    /* JADX INFO: renamed from: request$delegate, reason: from kotlin metadata */
    private final xvh request;

    /* JADX INFO: renamed from: response$delegate, reason: from kotlin metadata */
    private final xvh response;
    private final RoutingNode route;

    public RoutingCall(RoutingPipelineCall routingPipelineCall) {
        routingPipelineCall.getClass();
        this.pipelineCall = routingPipelineCall;
        final byte b = 0;
        this.request = myh.b(new Function0(this) { // from class: c8u
            public final /* synthetic */ RoutingCall c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                RoutingCall routingCall = this.c;
                switch (b2) {
                    case 0:
                        return RoutingCall.request_delegate$lambda$0(routingCall);
                    default:
                        return RoutingCall.response_delegate$lambda$1(routingCall);
                }
            }
        });
        final byte b2 = 1;
        this.response = myh.b(new Function0(this) { // from class: c8u
            public final /* synthetic */ RoutingCall c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                RoutingCall routingCall = this.c;
                switch (b3) {
                    case 0:
                        return RoutingCall.request_delegate$lambda$0(routingCall);
                    default:
                        return RoutingCall.response_delegate$lambda$1(routingCall);
                }
            }
        });
        this.attributes = routingPipelineCall.getAttributes();
        this.application = routingPipelineCall.getApplication();
        this.parameters = routingPipelineCall.getParameters();
        this.pathParameters = routingPipelineCall.getPathParameters();
        this.queryParameters = routingPipelineCall.getEngineCall().getParameters();
        this.route = routingPipelineCall.getRoute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RoutingRequest request_delegate$lambda$0(RoutingCall routingCall) {
        return new RoutingRequest(routingCall.pipelineCall.getPathParameters(), routingCall.pipelineCall.getRequest(), routingCall);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RoutingResponse response_delegate$lambda$1(RoutingCall routingCall) {
        return new RoutingResponse(routingCall, routingCall.pipelineCall.getResponse());
    }

    @Override // io.ktor.server.application.ApplicationCall
    public Application getApplication() {
        return this.application;
    }

    @Override // io.ktor.server.application.ApplicationCall
    public Attributes getAttributes() {
        return this.attributes;
    }

    @Override // io.ktor.server.application.ApplicationCall, defpackage.to6
    public CoroutineContext getCoroutineContext() {
        return this.pipelineCall.getCoroutineContext();
    }

    @Override // io.ktor.server.application.ApplicationCall
    public Parameters getParameters() {
        return this.parameters;
    }

    public final Parameters getPathParameters() {
        return this.pathParameters;
    }

    public final RoutingPipelineCall getPipelineCall() {
        return this.pipelineCall;
    }

    public final Parameters getQueryParameters() {
        return this.queryParameters;
    }

    @Override // io.ktor.server.application.ApplicationCall
    public RoutingRequest getRequest() {
        return (RoutingRequest) this.request.getValue();
    }

    @Override // io.ktor.server.application.ApplicationCall
    public RoutingResponse getResponse() {
        return (RoutingResponse) this.response.getValue();
    }

    public final RoutingNode getRoute() {
        return this.route;
    }

    @Override // io.ktor.server.application.ApplicationCall
    public <T> Object receiveNullable(TypeInfo typeInfo, Continuation<? super T> continuation) {
        return this.pipelineCall.receiveNullable(typeInfo, continuation);
    }

    @Override // io.ktor.server.application.ApplicationCall
    public Object respond(Object obj, TypeInfo typeInfo, Continuation<? super Unit> continuation) {
        Object objRespond = this.pipelineCall.respond(obj, typeInfo, continuation);
        return objRespond == vo6.COROUTINE_SUSPENDED ? objRespond : Unit.a;
    }
}
