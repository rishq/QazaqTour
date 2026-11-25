package com.mapbox.common.module.okhttp;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.common.HttpRequestError;
import com.mapbox.common.HttpRequestErrorType;
import com.mapbox.common.MapboxCommonLogger;
import com.mapbox.common.ResponseReadStream;
import com.mapbox.common.ResultCallback;
import com.mapbox.common.experimental.wss_backend.RequestObserver;
import com.mapbox.common.experimental.wss_backend.ResponseData;
import com.mapbox.common.experimental.wss_backend.WsOpCode;
import defpackage.a130;
import defpackage.c130;
import defpackage.cs3;
import defpackage.fm3;
import defpackage.kbt;
import defpackage.vkf;
import io.ktor.http.ContentType;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000 ;2\u00020\u0001:\u0001;B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ3\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r`\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u001bJ)\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010#\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\rH\u0016¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0017\u00100\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/mapbox/common/module/okhttp/WebsocketObserverWrapper;", "Lc130;", "Lcom/mapbox/common/experimental/wss_backend/RequestObserver;", "requestObserver", "", "id", "", "verbose", "<init>", "(Lcom/mapbox/common/experimental/wss_backend/RequestObserver;JZ)V", "Lkbt;", "response", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "generateOutputHeaders", "(Lkbt;)Ljava/util/HashMap;", "La130;", "webSocket", "", "onOpen", "(La130;Lkbt;)V", "Lcs3;", "bytes", "onMessage", "(La130;Lcs3;)V", ContentType.Text.TYPE, "(La130;Ljava/lang/String;)V", "", "t", "onFailure", "(La130;Ljava/lang/Throwable;Lkbt;)V", "", "code", "reason", "onClosed", "(La130;ILjava/lang/String;)V", "Lcom/mapbox/common/experimental/wss_backend/RequestObserver;", "getRequestObserver", "()Lcom/mapbox/common/experimental/wss_backend/RequestObserver;", "J", "Z", "La130;", "getWebSocket", "()La130;", "setWebSocket", "(La130;)V", "Lfm3;", "buffer", "Lfm3;", "getBuffer", "()Lfm3;", "Lcom/mapbox/common/ResultCallback;", "onClosedCallback", "Lcom/mapbox/common/ResultCallback;", "getOnClosedCallback", "()Lcom/mapbox/common/ResultCallback;", "setOnClosedCallback", "(Lcom/mapbox/common/ResultCallback;)V", "Companion", "common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class WebsocketObserverWrapper extends c130 {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int websocketClosedNormalCode = 1000;
    private final fm3 buffer;
    private final long id;
    public ResultCallback onClosedCallback;
    private final RequestObserver requestObserver;
    private final boolean verbose;
    public a130 webSocket;

    public WebsocketObserverWrapper(RequestObserver requestObserver, long j, boolean z) {
        requestObserver.getClass();
        this.requestObserver = requestObserver;
        this.id = j;
        this.verbose = z;
        this.buffer = new fm3();
    }

    private final HashMap<String, String> generateOutputHeaders(kbt response) {
        HashMap<String, String> map = new HashMap<>();
        vkf vkfVar = response.g;
        int size = vkfVar.size();
        for (int i = 0; i < size; i++) {
            String lowerCase = vkfVar.k(i).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            map.put(lowerCase, vkfVar.p(i));
        }
        return map;
    }

    public final fm3 getBuffer() {
        return this.buffer;
    }

    public final ResultCallback getOnClosedCallback() {
        ResultCallback resultCallback = this.onClosedCallback;
        if (resultCallback != null) {
            return resultCallback;
        }
        Intrinsics.l("onClosedCallback");
        throw null;
    }

    public final RequestObserver getRequestObserver() {
        return this.requestObserver;
    }

    public final a130 getWebSocket() {
        a130 a130Var = this.webSocket;
        if (a130Var != null) {
            return a130Var;
        }
        Intrinsics.l("webSocket");
        throw null;
    }

    @Override // defpackage.c130
    public void onClosed(a130 webSocket, int code, String reason) {
        webSocket.getClass();
        reason.getClass();
        try {
            if (this.verbose) {
                MapboxCommonLogger.INSTANCE.logD$common_release(WssBackend.TAG, "Websocket onClosed code: " + code + ", reason: " + reason);
            }
            if (this.onClosedCallback != null) {
                if (code == websocketClosedNormalCode) {
                    getOnClosedCallback().run(true);
                    return;
                } else {
                    getOnClosedCallback().run(false);
                    return;
                }
            }
            this.requestObserver.onFailed(this.id, new HttpRequestError(HttpRequestErrorType.OTHER_ERROR, "Unexpected socket closure: " + code + ' ' + reason), null);
        } catch (Throwable unused) {
            if (this.verbose) {
                MapboxCommonLogger.INSTANCE.logD$common_release(WssBackend.TAG, "Websocket onClosed exception, probably callback is null or crashed");
            }
        }
    }

    @Override // defpackage.c130
    public void onFailure(a130 webSocket, Throwable t, kbt response) {
        String message;
        webSocket.getClass();
        t.getClass();
        if (this.verbose) {
            MapboxCommonLogger.INSTANCE.logD$common_release(WssBackend.TAG, "Websocket onFailure: " + response + ", " + t);
        }
        HttpRequestErrorType httpRequestErrorType = HttpRequestErrorType.OTHER_ERROR;
        if ((response == null || (message = response.d) == null) && (message = t.getMessage()) == null) {
            message = "Unknown error";
        }
        this.requestObserver.onFailed(this.id, new HttpRequestError(httpRequestErrorType, message), response != null ? Integer.valueOf(response.e) : null);
    }

    @Override // defpackage.c130
    public void onMessage(a130 webSocket, String text) {
        webSocket.getClass();
        text.getClass();
        if (this.verbose) {
            MapboxCommonLogger.INSTANCE.logD$common_release(WssBackend.TAG, "Websocket onMessage (text): ".concat(text));
        }
        fm3 fm3Var = this.buffer;
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        bytes.getClass();
        fm3Var.getClass();
        fm3Var.m417write(bytes, 0, bytes.length);
        this.requestObserver.onData(this.id, WsOpCode.TEXT, true);
    }

    @Override // defpackage.c130
    public void onOpen(a130 webSocket, kbt response) {
        webSocket.getClass();
        response.getClass();
        int i = response.e;
        if (i == 101) {
            if (this.verbose) {
                MapboxCommonLogger.INSTANCE.logD$common_release(WssBackend.TAG, "Websocket opened with code 101, switching protocols");
            }
            this.requestObserver.onSwitchingProtocols(this.id);
        }
        ResponseData responseData = new ResponseData(generateOutputHeaders(response), i, new ResponseReadStream(this.buffer));
        if (this.verbose) {
            MapboxCommonLogger.INSTANCE.logD$common_release(WssBackend.TAG, "Calling onResponse with code " + i + CoreConstants.CURLY_RIGHT);
        }
        this.requestObserver.onResponse(this.id, responseData);
    }

    public final void setOnClosedCallback(ResultCallback resultCallback) {
        resultCallback.getClass();
        this.onClosedCallback = resultCallback;
    }

    public final void setWebSocket(a130 a130Var) {
        a130Var.getClass();
        this.webSocket = a130Var;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/common/module/okhttp/WebsocketObserverWrapper$Companion;", "", "()V", "websocketClosedNormalCode", "", "getWebsocketClosedNormalCode", "()I", "common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getWebsocketClosedNormalCode() {
            return WebsocketObserverWrapper.websocketClosedNormalCode;
        }

        private Companion() {
        }
    }

    public /* synthetic */ WebsocketObserverWrapper(RequestObserver requestObserver, long j, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(requestObserver, j, (i & 4) != 0 ? false : z);
    }

    @Override // defpackage.c130
    public void onMessage(a130 webSocket, cs3 bytes) {
        webSocket.getClass();
        bytes.getClass();
        if (this.verbose) {
            MapboxCommonLogger.INSTANCE.logD$common_release(WssBackend.TAG, "Websocket onMessage (binary): " + bytes);
        }
        this.buffer.G(bytes);
        this.requestObserver.onData(this.id, WsOpCode.BINARY, true);
    }
}
