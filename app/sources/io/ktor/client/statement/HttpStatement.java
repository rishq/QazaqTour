package io.ktor.client.statement;

import ch.qos.logback.classic.Level;
import defpackage.hct;
import defpackage.hzg;
import defpackage.k530;
import defpackage.le5;
import defpackage.n7h;
import defpackage.pf8;
import defpackage.u7h;
import defpackage.vo6;
import defpackage.yk6;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedCallKt;
import io.ktor.client.plugins.DoubleReceivePluginKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import io.ktor.utils.io.ByteReadChannelKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J:\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\r\u001a\u00020\nH\u0086@¢\u0006\u0004\b\r\u0010\u000fJ\u0018\u0010\u0010\u001a\u00028\u0000\"\u0006\b\u0000\u0010\b\u0018\u0001H\u0086H¢\u0006\u0004\b\u0010\u0010\u000fJD\u0010\u0010\u001a\u00028\u0001\"\u0006\b\u0000\u0010\b\u0018\u0001\"\u0004\b\u0001\u0010\u00112$\b\u0004\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tH\u0086H¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\nH\u0081@¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\nH\u0081@¢\u0006\u0004\b\u0013\u0010\u000fJ\u0014\u0010\u0015\u001a\u00020\u0014*\u00020\nH\u0081@¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR \u0010\u0005\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lio/ktor/client/statement/HttpStatement;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "builder", "Lio/ktor/client/HttpClient;", "client", "<init>", "(Lio/ktor/client/request/HttpRequestBuilder;Lio/ktor/client/HttpClient;)V", "T", "Lkotlin/Function2;", "Lio/ktor/client/statement/HttpResponse;", "Lkotlin/coroutines/Continuation;", "block", "execute", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "body", "R", "fetchStreamingResponse", "fetchResponse", "", "cleanup", "(Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "Lio/ktor/client/request/HttpRequestBuilder;", "Lio/ktor/client/HttpClient;", "getClient", "()Lio/ktor/client/HttpClient;", "getClient$annotations", "()V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpStatement {
    private final HttpRequestBuilder builder;
    private final HttpClient client;

    /* JADX INFO: renamed from: io.ktor.client.statement.HttpStatement$cleanup$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.statement.HttpStatement", f = "HttpStatement.kt", l = {182}, m = "cleanup")
    public static final class AnonymousClass1 extends yk6 {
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
            return HttpStatement.this.cleanup(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.statement.HttpStatement$execute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.statement.HttpStatement", f = "HttpStatement.kt", l = {54, 57, 59, 59}, m = "execute")
    public static final class C03741<T> extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03741(Continuation<? super C03741> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return HttpStatement.this.execute(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.statement.HttpStatement$fetchResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.statement.HttpStatement", f = "HttpStatement.kt", l = {161, 162, 163}, m = "fetchResponse")
    public static final class C03751 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03751(Continuation<? super C03751> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return HttpStatement.this.fetchResponse(this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.statement.HttpStatement$fetchStreamingResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.statement.HttpStatement", f = "HttpStatement.kt", l = {150}, m = "fetchStreamingResponse")
    public static final class C03761 extends yk6 {
        int label;
        /* synthetic */ Object result;

        public C03761(Continuation<? super C03761> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return HttpStatement.this.fetchStreamingResponse(this);
        }
    }

    public HttpStatement(HttpRequestBuilder httpRequestBuilder, HttpClient httpClient) {
        httpRequestBuilder.getClass();
        httpClient.getClass();
        this.builder = httpRequestBuilder;
        this.client = httpClient;
    }

    public final <T> Object body(Continuation<? super T> continuation) throws Throwable {
        try {
            HttpResponse httpResponse = (HttpResponse) fetchStreamingResponse(null);
            try {
                httpResponse.getCall();
                Intrinsics.k();
                throw null;
            } catch (Throwable th) {
                HttpResponseKt.complete(httpResponse);
                throw th;
            }
        } catch (CancellationException e) {
            throw ExceptionUtilsJvmKt.unwrapCancellationException(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object cleanup(HttpResponse httpResponse, Continuation<? super Unit> continuation) {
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
        Object obj = anonymousClass1.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            hzg.W(obj);
            CoroutineContext.Element element = httpResponse.getCoroutineContext().get(hct.j);
            element.getClass();
            CoroutineContext.Element element2 = (le5) element;
            ((n7h) element2).f0();
            try {
                ByteReadChannelKt.cancel(httpResponse.getRawContent());
            } catch (Throwable unused) {
            }
            anonymousClass1.L$0 = element2;
            anonymousClass1.label = 1;
            if (((u7h) element2).w(anonymousClass1) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x007e  */
    /* JADX WARN: Code duplicated, block: B:42:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final <T> Object execute(Function2<? super HttpResponse, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) throws Throwable {
        C03741 c03741;
        HttpResponse httpResponse;
        HttpResponse httpResponse2;
        if (continuation instanceof C03741) {
            c03741 = (C03741) continuation;
            int i = c03741.label;
            if ((i & Level.ALL_INT) != 0) {
                c03741.label = i - Level.ALL_INT;
            } else {
                c03741 = new C03741(continuation);
            }
        } else {
            c03741 = new C03741(continuation);
        }
        Object objFetchStreamingResponse = c03741.result;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = c03741.label;
        try {
            try {
                if (i2 == 0) {
                    hzg.W(objFetchStreamingResponse);
                    c03741.L$0 = function2;
                    c03741.label = 1;
                    objFetchStreamingResponse = fetchStreamingResponse(c03741);
                    if (objFetchStreamingResponse == obj) {
                    }
                    return obj;
                }
                if (i2 == 1) {
                    function2 = (Function2) c03741.L$0;
                    hzg.W(objFetchStreamingResponse);
                } else {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            Object obj2 = c03741.L$0;
                            hzg.W(objFetchStreamingResponse);
                            return obj2;
                        }
                        if (i2 != 4) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th = (Throwable) c03741.L$0;
                        hzg.W(objFetchStreamingResponse);
                        throw th;
                    }
                    httpResponse2 = (HttpResponse) c03741.L$0;
                    try {
                        hzg.W(objFetchStreamingResponse);
                        c03741.L$0 = objFetchStreamingResponse;
                        c03741.label = 3;
                        if (cleanup(httpResponse2, c03741) != obj) {
                            return obj;
                        }
                        return objFetchStreamingResponse;
                    } catch (Throwable th2) {
                        httpResponse = httpResponse2;
                        th = th2;
                        c03741.L$0 = th;
                        c03741.label = 4;
                        if (cleanup(httpResponse, c03741) != obj) {
                            throw th;
                        }
                    }
                }
                c03741.L$0 = httpResponse;
                c03741.label = 2;
                Object objInvoke = function2.invoke(httpResponse, c03741);
                if (objInvoke != obj) {
                    objFetchStreamingResponse = objInvoke;
                    httpResponse2 = httpResponse;
                    c03741.L$0 = objFetchStreamingResponse;
                    c03741.label = 3;
                    if (cleanup(httpResponse2, c03741) != obj) {
                        return objFetchStreamingResponse;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                c03741.L$0 = th;
                c03741.label = 4;
                if (cleanup(httpResponse, c03741) != obj) {
                    throw th;
                }
            }
            httpResponse = (HttpResponse) objFetchStreamingResponse;
            return obj;
        } catch (CancellationException e) {
            throw ExceptionUtilsJvmKt.unwrapCancellationException(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0080 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchResponse(Continuation<? super HttpResponse> continuation) throws Throwable {
        C03751 c03751;
        HttpClientCall httpClientCall;
        HttpResponse response;
        HttpResponse response2;
        if (continuation instanceof C03751) {
            c03751 = (C03751) continuation;
            int i = c03751.label;
            if ((i & Level.ALL_INT) != 0) {
                c03751.label = i - Level.ALL_INT;
            } else {
                c03751 = new C03751(continuation);
            }
        } else {
            c03751 = new C03751(continuation);
        }
        Object objExecute$ktor_client_core = c03751.result;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = c03751.label;
        try {
            if (i2 == 0) {
                hzg.W(objExecute$ktor_client_core);
                HttpRequestBuilder httpRequestBuilderTakeFromWithExecutionContext = new HttpRequestBuilder().takeFromWithExecutionContext(this.builder);
                HttpClient httpClient = this.client;
                c03751.label = 1;
                objExecute$ktor_client_core = httpClient.execute$ktor_client_core(httpRequestBuilderTakeFromWithExecutionContext, c03751);
                if (objExecute$ktor_client_core == obj) {
                }
                return obj;
            }
            if (i2 == 1) {
                hzg.W(objExecute$ktor_client_core);
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    HttpResponse httpResponse = (HttpResponse) c03751.L$0;
                    hzg.W(objExecute$ktor_client_core);
                    return httpResponse;
                }
                httpClientCall = (HttpClientCall) c03751.L$0;
                hzg.W(objExecute$ktor_client_core);
            }
            response = ((HttpClientCall) objExecute$ktor_client_core).getResponse();
            response2 = httpClientCall.getResponse();
            c03751.L$0 = response;
            c03751.label = 3;
            if (cleanup(response2, c03751) != obj) {
                return obj;
            }
            return response;
            httpClientCall = (HttpClientCall) objExecute$ktor_client_core;
            c03751.L$0 = httpClientCall;
            c03751.label = 2;
            objExecute$ktor_client_core = SavedCallKt.save(httpClientCall, c03751);
            if (objExecute$ktor_client_core != obj) {
                response = ((HttpClientCall) objExecute$ktor_client_core).getResponse();
                response2 = httpClientCall.getResponse();
                c03751.L$0 = response;
                c03751.label = 3;
                if (cleanup(response2, c03751) != obj) {
                    return response;
                }
            }
            return obj;
        } catch (CancellationException e) {
            throw ExceptionUtilsJvmKt.unwrapCancellationException(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchStreamingResponse(Continuation<? super HttpResponse> continuation) {
        C03761 c03761;
        if (continuation instanceof C03761) {
            c03761 = (C03761) continuation;
            int i = c03761.label;
            if ((i & Level.ALL_INT) != 0) {
                c03761.label = i - Level.ALL_INT;
            } else {
                c03761 = new C03761(continuation);
            }
        } else {
            c03761 = new C03761(continuation);
        }
        Object objExecute$ktor_client_core = c03761.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c03761.label;
        try {
            if (i2 == 0) {
                hzg.W(objExecute$ktor_client_core);
                HttpRequestBuilder httpRequestBuilderTakeFromWithExecutionContext = new HttpRequestBuilder().takeFromWithExecutionContext(this.builder);
                DoubleReceivePluginKt.skipSavingBody(httpRequestBuilderTakeFromWithExecutionContext);
                HttpClient httpClient = this.client;
                c03761.label = 1;
                objExecute$ktor_client_core = httpClient.execute$ktor_client_core(httpRequestBuilderTakeFromWithExecutionContext, c03761);
                if (objExecute$ktor_client_core == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objExecute$ktor_client_core);
            }
            return ((HttpClientCall) objExecute$ktor_client_core).getResponse();
        } catch (CancellationException e) {
            throw ExceptionUtilsJvmKt.unwrapCancellationException(e);
        }
    }

    public final HttpClient getClient() {
        return this.client;
    }

    public String toString() {
        return "HttpStatement[" + this.builder.getUrl() + ']';
    }

    public static /* synthetic */ void getClient$annotations() {
    }

    public final <T, R> Object body(Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) throws Throwable {
        try {
            HttpResponse httpResponse = (HttpResponse) fetchStreamingResponse(null);
            try {
                httpResponse.getCall();
                Intrinsics.k();
                throw null;
            } catch (Throwable th) {
                cleanup(httpResponse, null);
                throw th;
            }
        } catch (CancellationException e) {
            throw ExceptionUtilsJvmKt.unwrapCancellationException(e);
        }
    }

    public final Object execute(Continuation<? super HttpResponse> continuation) {
        return fetchResponse(continuation);
    }
}
