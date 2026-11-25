package io.ktor.client.plugins.sse;

import ch.qos.logback.classic.Level;
import defpackage.add;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.tos;
import defpackage.vo6;
import defpackage.y3e;
import defpackage.ycd;
import defpackage.yk6;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.sse.ServerSentEvent;
import io.ktor.sse.TypedServerSentEvent;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "<destruct>"}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.client.plugins.sse.SSEKt$SSE$2$2", f = "SSE.kt", l = {149}, m = "invokeSuspend")
public final class SSEKt$SSE$2$2 extends lwx implements y3e {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public SSEKt$SSE$2$2(Continuation<? super SSEKt$SSE$2$2> continuation) {
        super(3, continuation);
    }

    @Override // defpackage.y3e
    public final Object invoke(PipelineContext<HttpResponseContainer, HttpClientCall> pipelineContext, HttpResponseContainer httpResponseContainer, Continuation<? super Unit> continuation) {
        SSEKt$SSE$2$2 sSEKt$SSE$2$2 = new SSEKt$SSE$2$2(continuation);
        sSEKt$SSE$2$2.L$0 = pipelineContext;
        sSEKt$SSE$2$2.L$1 = httpResponseContainer;
        return sSEKt$SSE$2$2.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            hzg.W(obj);
            PipelineContext pipelineContext = (PipelineContext) this.L$0;
            HttpResponseContainer httpResponseContainer = (HttpResponseContainer) this.L$1;
            TypeInfo expectedType = httpResponseContainer.getExpectedType();
            final Object response = httpResponseContainer.getResponse();
            HttpResponse response2 = ((HttpClientCall) pipelineContext.getContext()).getResponse();
            if (!Intrinsics.f(HttpResponseKt.getRequest(response2).getAttributes().getOrNull(BuildersKt.getSseRequestAttr()), Boolean.TRUE)) {
                Logger logger = SSEKt.getLOGGER();
                if (LoggerJvmKt.isTraceEnabled(logger)) {
                    logger.trace("Skipping non SSE response from " + HttpResponseKt.getRequest(response2).getUrl());
                }
                return Unit.a;
            }
            SSEKt.checkResponse(response2);
            if (!(response instanceof SSESession)) {
                throw new SSEClientException(response2, null, "Expected " + tos.a.b(SSESession.class).A() + " content but was " + response, 2, null);
            }
            Logger logger2 = SSEKt.getLOGGER();
            if (LoggerJvmKt.isTraceEnabled(logger2)) {
                logger2.trace("Receive SSE session from " + HttpResponseKt.getRequest(response2).getUrl() + ": " + response);
            }
            final Function2 function2 = (Function2) HttpResponseKt.getRequest(response2).getAttributes().getOrNull(BuildersKt.getDeserializerAttr());
            HttpResponseContainer httpResponseContainer2 = new HttpResponseContainer(expectedType, function2 != null ? new ClientSSESessionWithDeserialization((HttpClientCall) pipelineContext.getContext(), new SSESessionWithDeserialization(response, function2) { // from class: io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1
                private final CoroutineContext coroutineContext;
                private final Function2<TypeInfo, String, Object> deserializer;
                private final ycd incoming;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    SSESession sSESession = (SSESession) response;
                    final ycd incoming = sSESession.getIncoming();
                    this.incoming = new ycd() { // from class: io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1$special$$inlined$map$1

                        /* JADX INFO: renamed from: io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1$special$$inlined$map$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        public static final class AnonymousClass2<T> implements add {
                            final /* synthetic */ add $this_unsafeFlow;

                            /* JADX INFO: renamed from: io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1$special$$inlined$map$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            @pf8(c = "io.ktor.client.plugins.sse.SSEKt$SSE$2$2$clientSSESession$1$1$special$$inlined$map$1$2", f = "SSE.kt", l = {50}, m = "emit")
                            public static final class AnonymousClass1 extends yk6 {
                                Object L$0;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // defpackage.x23
                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Level.ALL_INT;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(add addVar) {
                                this.$this_unsafeFlow = addVar;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                            @Override // defpackage.add
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    int i = anonymousClass1.label;
                                    if ((i & Level.ALL_INT) != 0) {
                                        anonymousClass1.label = i - Level.ALL_INT;
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                } else {
                                    anonymousClass1 = new AnonymousClass1(continuation);
                                }
                                Object obj2 = anonymousClass1.result;
                                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                                int i2 = anonymousClass1.label;
                                if (i2 == 0) {
                                    hzg.W(obj2);
                                    add addVar = this.$this_unsafeFlow;
                                    ServerSentEvent serverSentEvent = (ServerSentEvent) obj;
                                    TypedServerSentEvent typedServerSentEvent = new TypedServerSentEvent(serverSentEvent.getData(), serverSentEvent.getEvent(), serverSentEvent.getId(), serverSentEvent.getRetry(), serverSentEvent.getComments());
                                    anonymousClass1.label = 1;
                                    if (addVar.emit(typedServerSentEvent, anonymousClass1) == vo6Var) {
                                        return vo6Var;
                                    }
                                } else {
                                    if (i2 != 1) {
                                        k530.f("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    hzg.W(obj2);
                                }
                                return Unit.a;
                            }
                        }

                        @Override // defpackage.ycd
                        public Object collect(add addVar, Continuation continuation) {
                            Object objCollect = incoming.collect(new AnonymousClass2(addVar), continuation);
                            return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
                        }
                    };
                    this.deserializer = function2;
                    this.coroutineContext = sSESession.getCoroutineContext();
                }

                @Override // io.ktor.client.plugins.sse.SSESessionWithDeserialization, defpackage.to6
                public CoroutineContext getCoroutineContext() {
                    return this.coroutineContext;
                }

                @Override // io.ktor.client.plugins.sse.SSESessionWithDeserialization
                public Function2<TypeInfo, String, Object> getDeserializer() {
                    return this.deserializer;
                }

                @Override // io.ktor.client.plugins.sse.SSESessionWithDeserialization
                public ycd getIncoming() {
                    return this.incoming;
                }
            }) : new ClientSSESession((HttpClientCall) pipelineContext.getContext(), (SSESession) response));
            this.L$0 = null;
            this.label = 1;
            if (pipelineContext.proceedWith(httpResponseContainer2, this) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }
}
