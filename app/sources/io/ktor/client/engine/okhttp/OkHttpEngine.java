package io.ktor.client.engine.okhttp;

import ch.qos.logback.classic.Level;
import com.mapbox.maps.MapView;
import defpackage.a8j;
import defpackage.egn;
import defpackage.fe5;
import defpackage.ge5;
import defpackage.hct;
import defpackage.hzg;
import defpackage.j0b;
import defpackage.k530;
import defpackage.kbt;
import defpackage.le5;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.m7h;
import defpackage.mi9;
import defpackage.myh;
import defpackage.n6t;
import defpackage.n7h;
import defpackage.pbt;
import defpackage.pf8;
import defpackage.t2o;
import defpackage.to6;
import defpackage.vo6;
import defpackage.w52;
import defpackage.xvh;
import defpackage.yk6;
import defpackage.ym3;
import defpackage.yo6;
import defpackage.z030;
import defpackage.z0f;
import io.ktor.client.engine.HttpClientEngineBase;
import io.ktor.client.engine.HttpClientEngineCapability;
import io.ktor.client.engine.UtilsKt;
import io.ktor.client.plugins.HttpTimeoutCapability;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.sse.SSECapability;
import io.ktor.client.plugins.websocket.WebSocketCapability;
import io.ktor.client.request.HttpRequestData;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.HttpResponseData;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.CacheKt;
import io.ktor.util.CoroutinesUtilsKt;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import java.net.Proxy;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0004\u0018\u0000 72\u00020\u0001:\u00017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ(\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u000f\u0010\u000eJ0\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u0010H\u0096@¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010(R$\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030*0)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00101\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00100\u001a\u0004\b2\u00103R\"\u00105\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020\u0006048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106¨\u00068"}, d2 = {"Lio/ktor/client/engine/okhttp/OkHttpEngine;", "Lio/ktor/client/engine/HttpClientEngineBase;", "Lio/ktor/client/engine/okhttp/OkHttpConfig;", "config", "<init>", "(Lio/ktor/client/engine/okhttp/OkHttpConfig;)V", "Lokhttp3/OkHttpClient;", "engine", "Ln6t;", "engineRequest", "Lkotlin/coroutines/CoroutineContext;", "callContext", "Lio/ktor/client/request/HttpResponseData;", "executeWebSocketRequest", "(Lokhttp3/OkHttpClient;Ln6t;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeServerSendEventsRequest", "Lio/ktor/client/request/HttpRequestData;", "requestData", "executeHttpRequest", "(Lokhttp3/OkHttpClient;Ln6t;Lkotlin/coroutines/CoroutineContext;Lio/ktor/client/request/HttpRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkbt;", "response", "Lio/ktor/util/date/GMTDate;", "requestTime", "", "body", "buildResponseData", "(Lkbt;Lio/ktor/util/date/GMTDate;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)Lio/ktor/client/request/HttpResponseData;", "Lio/ktor/client/plugins/HttpTimeoutConfig;", "timeoutExtension", "createOkHttpClient", "(Lio/ktor/client/plugins/HttpTimeoutConfig;)Lokhttp3/OkHttpClient;", "data", "execute", "(Lio/ktor/client/request/HttpRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "close", "()V", "Lio/ktor/client/engine/okhttp/OkHttpConfig;", "getConfig", "()Lio/ktor/client/engine/okhttp/OkHttpConfig;", "", "Lio/ktor/client/engine/HttpClientEngineCapability;", "supportedCapabilities", "Ljava/util/Set;", "getSupportedCapabilities", "()Ljava/util/Set;", "requestsJob", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "", "clientCache", "Ljava/util/Map;", "Companion", "ktor-client-okhttp"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OkHttpEngine extends HttpClientEngineBase {
    private static final Companion Companion = new Companion(null);
    private static final xvh okHttpClientPrototype$delegate = myh.b(new a8j(4));
    private final Map<HttpTimeoutConfig, OkHttpClient> clientCache;
    private final OkHttpConfig config;
    private final CoroutineContext coroutineContext;
    private final CoroutineContext requestsJob;
    private final Set<HttpClientEngineCapability<?>> supportedCapabilities;

    /* JADX INFO: renamed from: io.ktor.client.engine.okhttp.OkHttpEngine$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.client.engine.okhttp.OkHttpEngine$1", f = "OkHttpEngine.kt", l = {49}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OkHttpEngine.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v9, types: [java.util.Iterator] */
        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            try {
                if (i == 0) {
                    hzg.W(obj);
                    CoroutineContext.Element element = OkHttpEngine.this.requestsJob.get(hct.j);
                    element.getClass();
                    this.label = 1;
                    if (((m7h) element).w(this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                this = OkHttpEngine.this.clientCache.entrySet().iterator();
                while (this.hasNext()) {
                    OkHttpClient okHttpClient = (OkHttpClient) ((Map.Entry) this.next()).getValue();
                    okHttpClient.connectionPool().a();
                    okHttpClient.dispatcher().a().shutdown();
                }
                return Unit.a;
            } catch (Throwable th) {
                Iterator it = OkHttpEngine.this.clientCache.entrySet().iterator();
                while (it.hasNext()) {
                    OkHttpClient okHttpClient2 = (OkHttpClient) ((Map.Entry) it.next()).getValue();
                    okHttpClient2.connectionPool().a();
                    okHttpClient2.dispatcher().a().shutdown();
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.engine.okhttp.OkHttpEngine$execute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.engine.okhttp.OkHttpEngine", f = "OkHttpEngine.kt", l = {MapView.DEFAULT_FPS, 67, 68, 69}, m = "execute")
    public static final class C03231 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03231(Continuation<? super C03231> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return OkHttpEngine.this.execute(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.engine.okhttp.OkHttpEngine$executeHttpRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.engine.okhttp.OkHttpEngine", f = "OkHttpEngine.kt", l = {118}, m = "executeHttpRequest")
    public static final class C03241 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C03241(Continuation<? super C03241> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return OkHttpEngine.this.executeHttpRequest(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.engine.okhttp.OkHttpEngine$executeServerSendEventsRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.engine.okhttp.OkHttpEngine", f = "OkHttpEngine.kt", l = {107}, m = "executeServerSendEventsRequest")
    public static final class C03251 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C03251(Continuation<? super C03251> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return OkHttpEngine.this.executeServerSendEventsRequest(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.engine.okhttp.OkHttpEngine$executeWebSocketRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.engine.okhttp.OkHttpEngine", f = "OkHttpEngine.kt", l = {91}, m = "executeWebSocketRequest")
    public static final class C03261 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C03261(Continuation<? super C03261> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return OkHttpEngine.this.executeWebSocketRequest(null, null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OkHttpEngine(OkHttpConfig okHttpConfig) {
        super("ktor-okhttp");
        okHttpConfig.getClass();
        this.config = okHttpConfig;
        this.supportedCapabilities = w52.a0(new HttpClientEngineCapability[]{HttpTimeoutCapability.INSTANCE, WebSocketCapability.INSTANCE, SSECapability.INSTANCE});
        this.clientCache = CacheKt.createLRUCache(new OkHttpEngine$clientCache$1(this), new j0b((byte) 24), getConfig().getClientCacheSize());
        CoroutineContext.Element element = super.getCoroutineContext().get(hct.j);
        element.getClass();
        CoroutineContext coroutineContextSilentSupervisor = CoroutinesUtilsKt.SilentSupervisor((m7h) element);
        this.requestsJob = coroutineContextSilentSupervisor;
        this.coroutineContext = super.getCoroutineContext().plus(coroutineContextSilentSupervisor);
        ln1.e0(z0f.b, super.getCoroutineContext(), yo6.ATOMIC, new AnonymousClass1(null));
    }

    private final HttpResponseData buildResponseData(kbt response, GMTDate requestTime, Object body, CoroutineContext callContext) {
        return new HttpResponseData(new HttpStatusCode(response.e, response.d), requestTime, OkUtilsKt.fromOkHttp(response.g), OkUtilsKt.fromOkHttp(response.c), body, callContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit clientCache$lambda$0(OkHttpClient okHttpClient) {
        okHttpClient.getClass();
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OkHttpClient createOkHttpClient(HttpTimeoutConfig timeoutExtension) {
        OkHttpClient preconfigured = getConfig().getPreconfigured();
        if (preconfigured == null) {
            preconfigured = Companion.getOkHttpClientPrototype();
        }
        t2o t2oVarNewBuilder = preconfigured.newBuilder();
        mi9 mi9Var = new mi9();
        t2oVarNewBuilder.getClass();
        t2oVarNewBuilder.a = mi9Var;
        getConfig().getConfig$ktor_client_okhttp().invoke(t2oVarNewBuilder);
        Proxy proxy = getConfig().getProxy();
        if (proxy != null) {
            if (!Intrinsics.f(proxy, t2oVarNewBuilder.m)) {
                t2oVarNewBuilder.D = null;
            }
            t2oVarNewBuilder.m = proxy;
        }
        if (timeoutExtension != null) {
            OkHttpEngineKt.setupTimeoutAttributes(t2oVarNewBuilder, timeoutExtension);
        }
        return t2oVarNewBuilder.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeHttpRequest(OkHttpClient okHttpClient, n6t n6tVar, CoroutineContext coroutineContext, HttpRequestData httpRequestData, Continuation<? super HttpResponseData> continuation) {
        C03241 c03241;
        GMTDate gMTDate;
        ByteReadChannel empty;
        ym3 ym3VarSource;
        if (continuation instanceof C03241) {
            c03241 = (C03241) continuation;
            int i = c03241.label;
            if ((i & Level.ALL_INT) != 0) {
                c03241.label = i - Level.ALL_INT;
            } else {
                c03241 = new C03241(continuation);
            }
        } else {
            c03241 = new C03241(continuation);
        }
        Object obj = c03241.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c03241.label;
        if (i2 == 0) {
            hzg.W(obj);
            GMTDate gMTDateGMTDate$default = DateJvmKt.GMTDate$default(null, 1, null);
            c03241.L$0 = coroutineContext;
            c03241.L$1 = httpRequestData;
            c03241.L$2 = gMTDateGMTDate$default;
            c03241.label = 1;
            Object objExecute = OkUtilsKt.execute(okHttpClient, n6tVar, httpRequestData, coroutineContext, c03241);
            if (objExecute == vo6Var) {
                return vo6Var;
            }
            obj = objExecute;
            gMTDate = gMTDateGMTDate$default;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            gMTDate = (GMTDate) c03241.L$2;
            httpRequestData = (HttpRequestData) c03241.L$1;
            coroutineContext = (CoroutineContext) c03241.L$0;
            hzg.W(obj);
        }
        kbt kbtVar = (kbt) obj;
        pbt pbtVar = kbtVar.h;
        CoroutineContext.Element element = coroutineContext.get(hct.j);
        element.getClass();
        ((m7h) element).m(new egn((Object) pbtVar, (byte) 6));
        if (pbtVar == null || (ym3VarSource = pbtVar.source()) == null || (empty = OkHttpEngineKt.toChannel(ym3VarSource, coroutineContext, httpRequestData)) == null) {
            empty = ByteReadChannel.INSTANCE.getEmpty();
        }
        return buildResponseData(kbtVar, gMTDate, empty, coroutineContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit executeHttpRequest$lambda$2(pbt pbtVar, Throwable th) {
        if (pbtVar != null) {
            pbtVar.close();
        }
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeServerSendEventsRequest(OkHttpClient okHttpClient, n6t n6tVar, CoroutineContext coroutineContext, Continuation<? super HttpResponseData> continuation) throws Throwable {
        C03251 c03251;
        GMTDate gMTDate;
        Object obj;
        if (continuation instanceof C03251) {
            c03251 = (C03251) continuation;
            int i = c03251.label;
            if ((i & Level.ALL_INT) != 0) {
                c03251.label = i - Level.ALL_INT;
            } else {
                c03251 = new C03251(continuation);
            }
        } else {
            c03251 = new C03251(continuation);
        }
        Object obj2 = c03251.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c03251.label;
        if (i2 == 0) {
            hzg.W(obj2);
            GMTDate gMTDateGMTDate$default = DateJvmKt.GMTDate$default(null, 1, null);
            OkHttpSSESession okHttpSSESession = new OkHttpSSESession(okHttpClient, n6tVar, coroutineContext);
            fe5 originResponse$ktor_client_okhttp = okHttpSSESession.getOriginResponse();
            c03251.L$0 = coroutineContext;
            c03251.L$1 = gMTDateGMTDate$default;
            c03251.L$2 = okHttpSSESession;
            c03251.label = 1;
            Object objS = ((ge5) originResponse$ktor_client_okhttp).s(c03251);
            if (objS == vo6Var) {
                return vo6Var;
            }
            gMTDate = gMTDateGMTDate$default;
            obj2 = objS;
            obj = okHttpSSESession;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = (OkHttpSSESession) c03251.L$2;
            gMTDate = (GMTDate) c03251.L$1;
            coroutineContext = (CoroutineContext) c03251.L$0;
            hzg.W(obj2);
        }
        return buildResponseData((kbt) obj2, gMTDate, obj, coroutineContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeWebSocketRequest(OkHttpClient okHttpClient, n6t n6tVar, CoroutineContext coroutineContext, Continuation<? super HttpResponseData> continuation) throws Throwable {
        C03261 c03261;
        GMTDate gMTDate;
        Object obj;
        if (continuation instanceof C03261) {
            c03261 = (C03261) continuation;
            int i = c03261.label;
            if ((i & Level.ALL_INT) != 0) {
                c03261.label = i - Level.ALL_INT;
            } else {
                c03261 = new C03261(continuation);
            }
        } else {
            c03261 = new C03261(continuation);
        }
        Object obj2 = c03261.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c03261.label;
        if (i2 == 0) {
            hzg.W(obj2);
            GMTDate gMTDateGMTDate$default = DateJvmKt.GMTDate$default(null, 1, null);
            z030 webSocketFactory = getConfig().getWebSocketFactory();
            if (webSocketFactory == null) {
                webSocketFactory = okHttpClient;
            }
            OkHttpWebsocketSession okHttpWebsocketSession = new OkHttpWebsocketSession(okHttpClient, webSocketFactory, n6tVar, coroutineContext);
            okHttpWebsocketSession.start();
            fe5 originResponse$ktor_client_okhttp = okHttpWebsocketSession.getOriginResponse();
            c03261.L$0 = coroutineContext;
            c03261.L$1 = gMTDateGMTDate$default;
            c03261.L$2 = okHttpWebsocketSession;
            c03261.label = 1;
            Object objS = ((ge5) originResponse$ktor_client_okhttp).s(c03261);
            if (objS == vo6Var) {
                return vo6Var;
            }
            gMTDate = gMTDateGMTDate$default;
            obj2 = objS;
            obj = okHttpWebsocketSession;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = (OkHttpWebsocketSession) c03261.L$2;
            gMTDate = (GMTDate) c03261.L$1;
            coroutineContext = (CoroutineContext) c03261.L$0;
            hzg.W(obj2);
        }
        return buildResponseData((kbt) obj2, gMTDate, obj, coroutineContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient okHttpClientPrototype_delegate$lambda$5() {
        return new t2o().b();
    }

    @Override // io.ktor.client.engine.HttpClientEngineBase, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        CoroutineContext.Element element = this.requestsJob.get(hct.j);
        element.getClass();
        ((n7h) ((le5) element)).f0();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // io.ktor.client.engine.HttpClientEngine
    public Object execute(HttpRequestData httpRequestData, Continuation<? super HttpResponseData> continuation) throws Throwable {
        C03231 c03231;
        if (continuation instanceof C03231) {
            c03231 = (C03231) continuation;
            int i = c03231.label;
            if ((i & Level.ALL_INT) != 0) {
                c03231.label = i - Level.ALL_INT;
            } else {
                c03231 = new C03231(continuation);
            }
        } else {
            c03231 = new C03231(continuation);
        }
        C03231 c03232 = c03231;
        Object objCallContext = c03232.result;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = c03232.label;
        if (i2 == 0) {
            hzg.W(objCallContext);
            c03232.L$0 = httpRequestData;
            c03232.label = 1;
            objCallContext = UtilsKt.callContext(c03232);
            if (objCallContext != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(objCallContext);
                return objCallContext;
            }
            if (i2 == 3) {
                hzg.W(objCallContext);
                return objCallContext;
            }
            if (i2 == 4) {
                hzg.W(objCallContext);
                return objCallContext;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        httpRequestData = (HttpRequestData) c03232.L$0;
        hzg.W(objCallContext);
        HttpRequestData httpRequestData2 = httpRequestData;
        CoroutineContext coroutineContext = (CoroutineContext) objCallContext;
        n6t n6tVarConvertToOkHttpRequest = OkHttpEngineKt.convertToOkHttpRequest(httpRequestData2, coroutineContext);
        OkHttpClient okHttpClient = this.clientCache.get(httpRequestData2.getCapabilityOrNull(HttpTimeoutCapability.INSTANCE));
        if (okHttpClient == null) {
            k530.f("OkHttpClient can't be constructed because HttpTimeout plugin is not installed");
            return null;
        }
        if (HttpRequestKt.isUpgradeRequest(httpRequestData2)) {
            c03232.L$0 = null;
            c03232.label = 2;
            Object objExecuteWebSocketRequest = executeWebSocketRequest(okHttpClient, n6tVarConvertToOkHttpRequest, coroutineContext, c03232);
            if (objExecuteWebSocketRequest != obj) {
                return objExecuteWebSocketRequest;
            }
        } else if (HttpRequestKt.isSseRequest(httpRequestData2)) {
            c03232.L$0 = null;
            c03232.label = 3;
            Object objExecuteServerSendEventsRequest = executeServerSendEventsRequest(okHttpClient, n6tVarConvertToOkHttpRequest, coroutineContext, c03232);
            if (objExecuteServerSendEventsRequest != obj) {
                return objExecuteServerSendEventsRequest;
            }
        } else {
            c03232.L$0 = null;
            c03232.label = 4;
            Object objExecuteHttpRequest = executeHttpRequest(okHttpClient, n6tVarConvertToOkHttpRequest, coroutineContext, httpRequestData2, c03232);
            if (objExecuteHttpRequest != obj) {
                return objExecuteHttpRequest;
            }
        }
        return obj;
    }

    @Override // io.ktor.client.engine.HttpClientEngineBase, io.ktor.client.engine.HttpClientEngine, defpackage.to6
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.client.engine.HttpClientEngineBase, io.ktor.client.engine.HttpClientEngine
    public Set<HttpClientEngineCapability<?>> getSupportedCapabilities() {
        return this.supportedCapabilities;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lio/ktor/client/engine/okhttp/OkHttpEngine$Companion;", "", "<init>", "()V", "Lokhttp3/OkHttpClient;", "okHttpClientPrototype$delegate", "Lxvh;", "getOkHttpClientPrototype", "()Lokhttp3/OkHttpClient;", "okHttpClientPrototype", "ktor-client-okhttp"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final OkHttpClient getOkHttpClientPrototype() {
            return (OkHttpClient) OkHttpEngine.okHttpClientPrototype$delegate.getValue();
        }

        private Companion() {
        }
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    public OkHttpConfig getConfig() {
        return this.config;
    }
}
