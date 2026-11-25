package io.ktor.client.engine.okhttp;

import defpackage.i4g;
import defpackage.j0b;
import defpackage.nvg;
import defpackage.t2o;
import defpackage.v2o;
import defpackage.z030;
import io.ktor.client.engine.HttpClientEngineConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\u00020\u00062\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eR3\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\nR$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010#\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lio/ktor/client/engine/okhttp/OkHttpConfig;", "Lio/ktor/client/engine/HttpClientEngineConfig;", "<init>", "()V", "Lkotlin/Function1;", "Lt2o;", "", "Lr5c;", "block", "config", "(Lkotlin/jvm/functions/Function1;)V", "Lnvg;", "interceptor", "addInterceptor", "(Lnvg;)V", "addNetworkInterceptor", "Lkotlin/jvm/functions/Function1;", "getConfig$ktor_client_okhttp", "()Lkotlin/jvm/functions/Function1;", "setConfig$ktor_client_okhttp", "Lokhttp3/OkHttpClient;", "preconfigured", "Lokhttp3/OkHttpClient;", "getPreconfigured", "()Lokhttp3/OkHttpClient;", "setPreconfigured", "(Lokhttp3/OkHttpClient;)V", "", "clientCacheSize", "I", "getClientCacheSize", "()I", "setClientCacheSize", "(I)V", "Lz030;", "webSocketFactory", "Lz030;", "getWebSocketFactory", "()Lz030;", "setWebSocketFactory", "(Lz030;)V", "ktor-client-okhttp"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OkHttpConfig extends HttpClientEngineConfig {
    private OkHttpClient preconfigured;
    private z030 webSocketFactory;
    private Function1<? super t2o, Unit> config = new j0b(23);
    private int clientCacheSize = 10;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addInterceptor$lambda$2(nvg nvgVar, t2o t2oVar) {
        t2oVar.getClass();
        t2oVar.a(nvgVar);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addNetworkInterceptor$lambda$3(nvg nvgVar, t2o t2oVar) {
        t2oVar.getClass();
        nvgVar.getClass();
        t2oVar.d.add(nvgVar);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit config$lambda$0(t2o t2oVar) {
        t2oVar.getClass();
        t2oVar.h = false;
        t2oVar.i = false;
        t2oVar.f = true;
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit config$lambda$1(Function1 function1, Function1 function2, t2o t2oVar) {
        t2oVar.getClass();
        function1.invoke(t2oVar);
        function2.invoke(t2oVar);
        return Unit.a;
    }

    public final void addInterceptor(nvg interceptor) {
        interceptor.getClass();
        config(new v2o(interceptor, (byte) 1));
    }

    public final void addNetworkInterceptor(nvg interceptor) {
        interceptor.getClass();
        config(new v2o(interceptor, (byte) 0));
    }

    public final void config(Function1<? super t2o, Unit> block) {
        block.getClass();
        this.config = new i4g(this.config, block, (byte) 3);
    }

    public final int getClientCacheSize() {
        return this.clientCacheSize;
    }

    public final Function1<t2o, Unit> getConfig$ktor_client_okhttp() {
        return this.config;
    }

    public final OkHttpClient getPreconfigured() {
        return this.preconfigured;
    }

    public final z030 getWebSocketFactory() {
        return this.webSocketFactory;
    }

    public final void setClientCacheSize(int i) {
        this.clientCacheSize = i;
    }

    public final void setConfig$ktor_client_okhttp(Function1<? super t2o, Unit> function1) {
        function1.getClass();
        this.config = function1;
    }

    public final void setPreconfigured(OkHttpClient okHttpClient) {
        this.preconfigured = okHttpClient;
    }

    public final void setWebSocketFactory(z030 z030Var) {
        this.webSocketFactory = z030Var;
    }
}
