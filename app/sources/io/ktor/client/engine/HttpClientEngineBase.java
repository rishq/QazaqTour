package io.ktor.client.engine;

import defpackage.hct;
import defpackage.io6;
import defpackage.le5;
import defpackage.myh;
import defpackage.n7h;
import defpackage.oo6;
import defpackage.u;
import defpackage.xvh;
import io.ktor.client.HttpClient;
import io.ktor.client.engine.HttpClientEngineBase;
import io.ktor.util.CoroutinesUtilsKt;
import io.ktor.utils.io.InternalAPI;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u00108VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lio/ktor/client/engine/HttpClientEngineBase;", "Lio/ktor/client/engine/HttpClientEngine;", "", "engineName", "<init>", "(Ljava/lang/String;)V", "", "close", "()V", "Ljava/lang/String;", "Lio6;", "dispatcher$delegate", "Lxvh;", "getDispatcher", "()Lio6;", "dispatcher", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext$delegate", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class HttpClientEngineBase implements HttpClientEngine {
    private static final /* synthetic */ AtomicIntegerFieldUpdater closed$FU = AtomicIntegerFieldUpdater.newUpdater(HttpClientEngineBase.class, "closed");
    private volatile /* synthetic */ int closed;

    /* JADX INFO: renamed from: coroutineContext$delegate, reason: from kotlin metadata */
    private final xvh coroutineContext;

    /* JADX INFO: renamed from: dispatcher$delegate, reason: from kotlin metadata */
    private final xvh dispatcher;
    private final String engineName;

    public HttpClientEngineBase(String str) {
        str.getClass();
        this.engineName = str;
        final byte b = 0;
        this.closed = 0;
        this.dispatcher = myh.b(new Function0(this) { // from class: j4g
            public final /* synthetic */ HttpClientEngineBase c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                HttpClientEngineBase httpClientEngineBase = this.c;
                switch (b2) {
                    case 0:
                        return HttpClientEngineBase.dispatcher_delegate$lambda$0(httpClientEngineBase);
                    default:
                        return HttpClientEngineBase.coroutineContext_delegate$lambda$1(httpClientEngineBase);
                }
            }
        });
        final byte b2 = 1;
        this.coroutineContext = myh.b(new Function0(this) { // from class: j4g
            public final /* synthetic */ HttpClientEngineBase c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                HttpClientEngineBase httpClientEngineBase = this.c;
                switch (b3) {
                    case 0:
                        return HttpClientEngineBase.dispatcher_delegate$lambda$0(httpClientEngineBase);
                    default:
                        return HttpClientEngineBase.coroutineContext_delegate$lambda$1(httpClientEngineBase);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineContext coroutineContext_delegate$lambda$1(HttpClientEngineBase httpClientEngineBase) {
        return CoroutinesUtilsKt.SilentSupervisor$default(null, 1, null).plus(httpClientEngineBase.getDispatcher()).plus(new oo6(u.p(new StringBuilder(), httpClientEngineBase.engineName, "-context")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final io6 dispatcher_delegate$lambda$0(HttpClientEngineBase httpClientEngineBase) {
        io6 dispatcher = httpClientEngineBase.getConfig().getDispatcher();
        return dispatcher == null ? HttpClientEngineBase_jvmKt.ioDispatcher() : dispatcher;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (closed$FU.compareAndSet(this, 0, 1)) {
            CoroutineContext.Element element = getCoroutineContext().get(hct.j);
            le5 le5Var = element instanceof le5 ? (le5) element : null;
            if (le5Var == null) {
                return;
            }
            ((n7h) le5Var).f0();
        }
    }

    @Override // io.ktor.client.engine.HttpClientEngine, defpackage.to6
    public CoroutineContext getCoroutineContext() {
        return (CoroutineContext) this.coroutineContext.getValue();
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    public io6 getDispatcher() {
        return (io6) this.dispatcher.getValue();
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    public Set<HttpClientEngineCapability<?>> getSupportedCapabilities() {
        return HttpClientEngine.DefaultImpls.getSupportedCapabilities(this);
    }

    @Override // io.ktor.client.engine.HttpClientEngine
    @InternalAPI
    public void install(HttpClient httpClient) {
        HttpClientEngine.DefaultImpls.install(this, httpClient);
    }
}
