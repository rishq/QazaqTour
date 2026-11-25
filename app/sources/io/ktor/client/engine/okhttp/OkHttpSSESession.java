package io.ktor.client.engine.okhttp;

import defpackage.al6;
import defpackage.au6;
import defpackage.ch4;
import defpackage.cn3;
import defpackage.egn;
import defpackage.fe5;
import defpackage.ge5;
import defpackage.j740;
import defpackage.kbt;
import defpackage.m6t;
import defpackage.n1s;
import defpackage.n6t;
import defpackage.o2o;
import defpackage.o6s;
import defpackage.oo6;
import defpackage.pxa;
import defpackage.qya;
import defpackage.rh4;
import defpackage.rya;
import defpackage.sh4;
import defpackage.sm3;
import defpackage.t2o;
import defpackage.ua20;
import defpackage.unm;
import defpackage.ut3;
import defpackage.vkf;
import defpackage.xdd;
import defpackage.xv3;
import defpackage.ycd;
import io.ktor.client.plugins.sse.SSEClientException;
import io.ktor.client.plugins.sse.SSESession;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.LinkHeader;
import io.ktor.sse.ServerSentEvent;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB!\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010!\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010\"J+\u0010$\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010#\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b&\u0010'R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R \u0010.\u001a\b\u0012\u0004\u0012\u00020\u00140-8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000203028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R \u00107\u001a\b\u0012\u0004\u0012\u000203068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lio/ktor/client/engine/okhttp/OkHttpSSESession;", "Lio/ktor/client/plugins/sse/SSESession;", "Lo2o;", "Lqya;", "factory", "Ln6t;", "engineRequest", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Lqya;Ln6t;Lkotlin/coroutines/CoroutineContext;)V", "Lokhttp3/OkHttpClient;", "engine", "callContext", "(Lokhttp3/OkHttpClient;Ln6t;Lkotlin/coroutines/CoroutineContext;)V", "", "cause", "", "close", "(Ljava/lang/Throwable;)V", "Lkbt;", "response", "Lio/ktor/client/plugins/sse/SSEClientException;", "mapException", "(Lkbt;)Lio/ktor/client/plugins/sse/SSEClientException;", "Lrya;", "eventSource", "onOpen", "(Lrya;Lkbt;)V", "", "id", LinkHeader.Parameters.Type, "data", "onEvent", "(Lrya;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "t", "onFailure", "(Lrya;Ljava/lang/Throwable;Lkbt;)V", "onClosed", "(Lrya;)V", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "serverSentEventsSource", "Lrya;", "Lfe5;", "originResponse", "Lfe5;", "getOriginResponse$ktor_client_okhttp", "()Lfe5;", "Lch4;", "Lio/ktor/sse/ServerSentEvent;", "_incoming", "Lch4;", "Lycd;", "incoming", "Lycd;", "getIncoming", "()Lycd;", "ktor-client-okhttp"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OkHttpSSESession extends o2o implements SSESession {
    private final ch4 _incoming;
    private final CoroutineContext coroutineContext;
    private final ycd incoming;
    private final fe5 originResponse;
    private final rya serverSentEventsSource;

    private OkHttpSSESession(qya qyaVar, n6t n6tVar, CoroutineContext coroutineContext) {
        this.coroutineContext = coroutineContext;
        OkHttpClient okHttpClient = (OkHttpClient) ((au6) qyaVar).c;
        n6tVar.getClass();
        if (n6tVar.c.f("Accept") == null) {
            m6t m6tVarB = n6tVar.b();
            m6tVarB.a("Accept", "text/event-stream");
            n6tVar = m6tVarB.b();
        }
        unm unmVar = new unm(n6tVar, this);
        t2o t2oVarNewBuilder = okHttpClient.newBuilder();
        pxa pxaVar = pxa.NONE;
        t2oVarNewBuilder.getClass();
        pxaVar.getClass();
        byte[] bArr = ua20.a;
        t2oVarNewBuilder.e = new o6s(pxaVar, (byte) 17);
        xv3 xv3VarNewCall = t2oVarNewBuilder.b().newCall(n6tVar);
        xv3VarNewCall.getClass();
        n1s n1sVar = (n1s) xv3VarNewCall;
        unmVar.d = n1sVar;
        n1sVar.c(unmVar);
        this.serverSentEventsSource = unmVar;
        this.originResponse = cn3.d();
        sm3 sm3VarI = ut3.I(8, null, null, 6);
        this._incoming = sm3VarI;
        this.incoming = new xdd(j740.t(sm3VarI), new OkHttpSSESession$incoming$1(this, null), (byte) 0);
        cn3.U(getCoroutineContext()).m(new egn((Object) this, (byte) 7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(OkHttpSSESession okHttpSSESession, Throwable th) {
        okHttpSSESession.close(null);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void close(Throwable cause) {
        this._incoming.close(cause);
        n1s n1sVar = (n1s) ((unm) this.serverSentEventsSource).d;
        if (n1sVar == null) {
            Intrinsics.l("call");
            throw null;
        }
        n1sVar.cancel();
        cn3.y(getCoroutineContext(), null);
    }

    private final SSEClientException mapException(kbt response) {
        ContentType contentType;
        if (response == null) {
            return mapException$unexpectedError();
        }
        vkf vkfVar = response.g;
        int i = response.e;
        HttpStatusCode.Companion companion = HttpStatusCode.INSTANCE;
        if (i != companion.getOK().getValue()) {
            return new SSEClientException(null, null, "Expected status code " + companion.getOK().getValue() + " but was " + i, 3, null);
        }
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        String strF = vkfVar.f(httpHeaders.getContentType());
        ContentType contentTypeWithoutParameters = (strF == null || (contentType = ContentType.INSTANCE.parse(strF)) == null) ? null : contentType.withoutParameters();
        ContentType.Text text = ContentType.Text.INSTANCE;
        if (Intrinsics.f(contentTypeWithoutParameters, text.getEventStream())) {
            return mapException$unexpectedError();
        }
        return new SSEClientException(null, null, "Content type must be " + text.getEventStream() + " but was " + vkfVar.f(httpHeaders.getContentType()), 3, null);
    }

    private static final SSEClientException mapException$unexpectedError() {
        return new SSEClientException(null, null, "Unexpected error occurred in OkHttpSSESession", 3, null);
    }

    @Override // io.ktor.client.plugins.sse.SSESession, defpackage.to6
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.client.plugins.sse.SSESession
    /* JADX INFO: renamed from: getIncoming, reason: from getter */
    public ycd get_incoming() {
        return this.incoming;
    }

    /* JADX INFO: renamed from: getOriginResponse$ktor_client_okhttp, reason: from getter */
    public final fe5 getOriginResponse() {
        return this.originResponse;
    }

    public void onClosed(rya eventSource) {
        eventSource.getClass();
        close(null);
    }

    public void onEvent(rya eventSource, String id, String type, String data) throws Throwable {
        eventSource.getClass();
        data.getClass();
        Object objX0 = al6.X0(this._incoming, new ServerSentEvent(data, type, id, null, null, 24, null));
        if (objX0 instanceof rh4) {
            Throwable thA = sh4.a(objX0);
            if (thA instanceof CancellationException) {
                throw thA;
            }
        }
    }

    public void onFailure(rya eventSource, Throwable t, kbt response) {
        SSEClientException sSEClientExceptionMapException;
        eventSource.getClass();
        Integer numValueOf = response != null ? Integer.valueOf(response.e) : null;
        String strF = response != null ? response.g.f(HttpHeaders.INSTANCE.getContentType()) : null;
        if (response != null) {
            int value = HttpStatusCode.INSTANCE.getOK().getValue();
            if (numValueOf == null || numValueOf.intValue() != value || !Intrinsics.f(strF, ContentType.Text.INSTANCE.getEventStream().toString())) {
                ((ge5) this.originResponse).S(response);
                close(null);
                return;
            }
        }
        if (t != null) {
            sSEClientExceptionMapException = new SSEClientException(null, t, "Exception during OkHttpSSESession: " + t.getMessage(), 1, null);
        } else {
            sSEClientExceptionMapException = mapException(response);
        }
        ((ge5) this.originResponse).f0(sSEClientExceptionMapException);
        close(sSEClientExceptionMapException);
    }

    public void onOpen(rya eventSource, kbt response) {
        eventSource.getClass();
        response.getClass();
        ((ge5) this.originResponse).S(response);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OkHttpSSESession(OkHttpClient okHttpClient, n6t n6tVar, CoroutineContext coroutineContext) {
        this(new au6(okHttpClient, (byte) 18), n6tVar, coroutineContext.plus(cn3.h()).plus(new oo6("OkHttpSSESession")));
        okHttpClient.getClass();
        n6tVar.getClass();
        coroutineContext.getClass();
    }
}
