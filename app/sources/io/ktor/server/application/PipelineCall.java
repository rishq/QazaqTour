package io.ktor.server.application;

import ch.qos.logback.classic.Level;
import defpackage.fgh;
import defpackage.hzg;
import defpackage.k530;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.yk6;
import io.ktor.http.ContentType;
import io.ktor.http.content.NullBody;
import io.ktor.server.plugins.CannotTransformContentToTypeException;
import io.ktor.server.request.ApplicationReceiveFunctionsKt;
import io.ktor.server.request.ApplicationReceivePipeline;
import io.ktor.server.request.DoubleReceivePreventionToken;
import io.ktor.server.request.PipelineRequest;
import io.ktor.server.request.RequestAlreadyConsumedException;
import io.ktor.server.response.ApplicationSendPipeline;
import io.ktor.server.response.PipelineResponse;
import io.ktor.server.response.ResponseTypeKt;
import io.ktor.util.reflect.TypeInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J \u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lio/ktor/server/application/PipelineCall;", "Lio/ktor/server/application/ApplicationCall;", "T", "Lio/ktor/util/reflect/TypeInfo;", "typeInfo", "receiveNullable", "(Lio/ktor/util/reflect/TypeInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", ContentType.Message.TYPE, "", "respond", "(Ljava/lang/Object;Lio/ktor/util/reflect/TypeInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/server/request/PipelineRequest;", "getRequest", "()Lio/ktor/server/request/PipelineRequest;", "request", "Lio/ktor/server/response/PipelineResponse;", "getResponse", "()Lio/ktor/server/response/PipelineResponse;", "response", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PipelineCall extends ApplicationCall {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public static <T> Object receiveNullable(PipelineCall pipelineCall, TypeInfo typeInfo, Continuation<? super T> continuation) throws CannotTransformContentToTypeException {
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
            Object objExecute = anonymousClass1.result;
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i2 = anonymousClass1.label;
            if (i2 == 0) {
                hzg.W(objExecute);
                Object objReceiveChannel = (DoubleReceivePreventionToken) pipelineCall.getAttributes().getOrNull(ApplicationReceiveFunctionsKt.getDoubleReceivePreventionTokenKey());
                if (objReceiveChannel == null) {
                    pipelineCall.getAttributes().put(ApplicationReceiveFunctionsKt.getDoubleReceivePreventionTokenKey(), DoubleReceivePreventionToken.INSTANCE);
                }
                PipelineCallKt.setReceiveType(pipelineCall, typeInfo);
                if (objReceiveChannel == null) {
                    objReceiveChannel = pipelineCall.getRequest().receiveChannel();
                }
                ApplicationReceivePipeline pipeline = pipelineCall.getRequest().getPipeline();
                anonymousClass1.L$0 = typeInfo;
                anonymousClass1.label = 1;
                objExecute = pipeline.execute(pipelineCall, objReceiveChannel, anonymousClass1);
                if (objExecute == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                typeInfo = (TypeInfo) anonymousClass1.L$0;
                hzg.W(objExecute);
            }
            if (Intrinsics.f(objExecute, NullBody.INSTANCE)) {
                return null;
            }
            if (objExecute == DoubleReceivePreventionToken.INSTANCE) {
                throw new RequestAlreadyConsumedException();
            }
            if (typeInfo.getType().q(objExecute)) {
                return objExecute;
            }
            fgh kotlinType = typeInfo.getKotlinType();
            kotlinType.getClass();
            throw new CannotTransformContentToTypeException(kotlinType);
        }

        public static Object respond(PipelineCall pipelineCall, Object obj, TypeInfo typeInfo, Continuation<? super Unit> continuation) {
            ResponseTypeKt.setResponseType(pipelineCall.getResponse(), typeInfo);
            ApplicationSendPipeline pipeline = pipelineCall.getResponse().getPipeline();
            if (obj == null) {
                obj = NullBody.INSTANCE;
            }
            Object objExecute = pipeline.execute(pipelineCall, obj, continuation);
            return objExecute == vo6.COROUTINE_SUSPENDED ? objExecute : Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.application.PipelineCall$receiveNullable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.application.PipelineCall$DefaultImpls", f = "PipelineCall.kt", l = {118}, m = "receiveNullable")
    public static final class AnonymousClass1<T> extends yk6 {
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
            return DefaultImpls.receiveNullable(null, null, this);
        }
    }

    @Override // io.ktor.server.application.ApplicationCall, defpackage.to6
    /* synthetic */ CoroutineContext getCoroutineContext();

    @Override // io.ktor.server.application.ApplicationCall
    PipelineRequest getRequest();

    @Override // io.ktor.server.application.ApplicationCall
    PipelineResponse getResponse();

    @Override // io.ktor.server.application.ApplicationCall
    <T> Object receiveNullable(TypeInfo typeInfo, Continuation<? super T> continuation);

    @Override // io.ktor.server.application.ApplicationCall
    Object respond(Object obj, TypeInfo typeInfo, Continuation<? super Unit> continuation);
}
