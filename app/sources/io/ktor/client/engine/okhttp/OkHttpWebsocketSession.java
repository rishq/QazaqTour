package io.ktor.client.engine.okhttp;

import ch.qos.logback.core.CoreConstants;
import defpackage.a130;
import defpackage.al6;
import defpackage.c130;
import defpackage.ch4;
import defpackage.cn3;
import defpackage.coi;
import defpackage.cs3;
import defpackage.d3s;
import defpackage.dt8;
import defpackage.fe5;
import defpackage.ge5;
import defpackage.k530;
import defpackage.kbt;
import defpackage.ml6;
import defpackage.n6t;
import defpackage.ut3;
import defpackage.v39;
import defpackage.y9a;
import defpackage.yiv;
import defpackage.z030;
import io.ktor.client.plugins.websocket.WebSocketException;
import io.ktor.http.ContentType;
import io.ktor.http.HttpStatusCode;
import io.ktor.websocket.CloseReason;
import io.ktor.websocket.DefaultWebSocketSession;
import io.ktor.websocket.Frame;
import io.ktor.websocket.WebSocketExtension;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.text.Charsets;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00102\u0010\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001b\u0010\u001fJ'\u0010#\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u001dH\u0016¢\u0006\u0004\b#\u0010$J'\u0010%\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u001dH\u0016¢\u0006\u0004\b%\u0010$J)\u0010(\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b*\u0010+J\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010,J\u000f\u0010-\u001a\u00020\u0010H\u0017¢\u0006\u0004\b-\u0010,R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010.R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010/R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b1\u00102R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u0000038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R \u00106\u001a\b\u0012\u0004\u0012\u00020\u0015038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u00105\u001a\u0004\b7\u00108R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020:098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001c\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010=038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00105R&\u0010@\u001a\b\u0012\u0004\u0012\u00020:0?8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b@\u0010A\u0012\u0004\bD\u0010,\u001a\u0004\bB\u0010CR$\u0010K\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010N\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bL\u0010H\"\u0004\bM\u0010JR$\u0010T\u001a\u00020O2\u0006\u0010F\u001a\u00020O8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR$\u0010W\u001a\u00020E2\u0006\u0010F\u001a\u00020E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bU\u0010H\"\u0004\bV\u0010JR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020:0X8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u001c\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010=0\\8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b]\u0010^R\u001e\u0010b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b`\u0010a¨\u0006c"}, d2 = {"Lio/ktor/client/engine/okhttp/OkHttpWebsocketSession;", "Lio/ktor/websocket/DefaultWebSocketSession;", "Lc130;", "Lokhttp3/OkHttpClient;", "engine", "Lz030;", "webSocketFactory", "Ln6t;", "engineRequest", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Lokhttp3/OkHttpClient;Lz030;Ln6t;Lkotlin/coroutines/CoroutineContext;)V", "", "Lio/ktor/websocket/WebSocketExtension;", "negotiatedExtensions", "", "start", "(Ljava/util/List;)V", "La130;", "webSocket", "Lkbt;", "response", "onOpen", "(La130;Lkbt;)V", "Lcs3;", "bytes", "onMessage", "(La130;Lcs3;)V", "", ContentType.Text.TYPE, "(La130;Ljava/lang/String;)V", "", "code", "reason", "onClosed", "(La130;ILjava/lang/String;)V", "onClosing", "", "t", "onFailure", "(La130;Ljava/lang/Throwable;Lkbt;)V", "flush", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "()V", "terminate", "Lokhttp3/OkHttpClient;", "Lz030;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Lfe5;", "self", "Lfe5;", "originResponse", "getOriginResponse$ktor_client_okhttp", "()Lfe5;", "Lch4;", "Lio/ktor/websocket/Frame;", "_incoming", "Lch4;", "Lio/ktor/websocket/CloseReason;", "_closeReason", "Lyiv;", "outgoing", "Lyiv;", "getOutgoing", "()Lyiv;", "getOutgoing$annotations", "", "_", "getPingIntervalMillis", "()J", "setPingIntervalMillis", "(J)V", "pingIntervalMillis", "getTimeoutMillis", "setTimeoutMillis", "timeoutMillis", "", "getMasking", "()Z", "setMasking", "(Z)V", "masking", "getMaxFrameSize", "setMaxFrameSize", "maxFrameSize", "Ld3s;", "getIncoming", "()Ld3s;", "incoming", "Ldt8;", "getCloseReason", "()Ldt8;", "closeReason", "getExtensions", "()Ljava/util/List;", "extensions", "ktor-client-okhttp"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OkHttpWebsocketSession extends c130 implements DefaultWebSocketSession {
    private final fe5 _closeReason;
    private final ch4 _incoming;
    private final CoroutineContext coroutineContext;
    private final OkHttpClient engine;
    private final fe5 originResponse;
    private final yiv outgoing;
    private final fe5 self;
    private final z030 webSocketFactory;

    public OkHttpWebsocketSession(OkHttpClient okHttpClient, z030 z030Var, n6t n6tVar, CoroutineContext coroutineContext) {
        okHttpClient.getClass();
        z030Var.getClass();
        n6tVar.getClass();
        coroutineContext.getClass();
        this.engine = okHttpClient;
        this.webSocketFactory = z030Var;
        this.coroutineContext = coroutineContext;
        this.self = cn3.d();
        this.originResponse = cn3.d();
        this._incoming = ut3.I(0, null, null, 7);
        this._closeReason = cn3.d();
        this.outgoing = ml6.r(this, null, new OkHttpWebsocketSession$outgoing$1(this, n6tVar, null), 15);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public Object flush(Continuation<? super Unit> continuation) {
        return Unit.a;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public dt8 getCloseReason() {
        return this._closeReason;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession, io.ktor.websocket.WebSocketSession, defpackage.to6
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public List<WebSocketExtension<?>> getExtensions() {
        return y9a.b;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public d3s getIncoming() {
        return this._incoming;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public boolean getMasking() {
        return true;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public long getMaxFrameSize() {
        return Long.MAX_VALUE;
    }

    /* JADX INFO: renamed from: getOriginResponse$ktor_client_okhttp, reason: from getter */
    public final fe5 getOriginResponse() {
        return this.originResponse;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public yiv getOutgoing() {
        return this.outgoing;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public long getPingIntervalMillis() {
        return this.engine.pingIntervalMillis();
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public long getTimeoutMillis() {
        return this.engine.readTimeoutMillis();
    }

    @Override // defpackage.c130
    public void onClosed(a130 webSocket, int code, String reason) {
        Object objValueOf;
        webSocket.getClass();
        reason.getClass();
        short s = (short) code;
        ((ge5) this._closeReason).S(new CloseReason(s, reason));
        this._incoming.close(null);
        yiv outgoing = getOutgoing();
        StringBuilder sb = new StringBuilder("WebSocket session closed with code ");
        CloseReason.Codes codesByCode = CloseReason.Codes.INSTANCE.byCode(s);
        if (codesByCode == null || (objValueOf = codesByCode.toString()) == null) {
            objValueOf = Integer.valueOf(code);
        }
        outgoing.close(new CancellationException(coi.k(sb, objValueOf, CoreConstants.DOT)));
    }

    @Override // defpackage.c130
    public void onClosing(a130 webSocket, int code, String reason) {
        webSocket.getClass();
        reason.getClass();
        super.onClosing(webSocket, code, reason);
        short s = (short) code;
        ((ge5) this._closeReason).S(new CloseReason(s, reason));
        try {
            al6.X0(getOutgoing(), new Frame.Close(new CloseReason(s, reason)));
        } catch (Throwable unused) {
        }
        this._incoming.close(null);
    }

    @Override // defpackage.c130
    public void onFailure(a130 webSocket, Throwable t, kbt response) {
        webSocket.getClass();
        t.getClass();
        Integer numValueOf = response != null ? Integer.valueOf(response.e) : null;
        int value = HttpStatusCode.INSTANCE.getUnauthorized().getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            ((ge5) this.originResponse).S(response);
            this._incoming.close(null);
            getOutgoing().close(null);
        } else {
            ((ge5) this.originResponse).f0(t);
            ((ge5) this._closeReason).f0(t);
            this._incoming.close(t);
            getOutgoing().close(t);
        }
    }

    @Override // defpackage.c130
    public void onMessage(a130 webSocket, String text) {
        webSocket.getClass();
        text.getClass();
        webSocket.getClass();
        text.getClass();
        ch4 ch4Var = this._incoming;
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        bytes.getClass();
        al6.X0(ch4Var, new Frame.Text(true, bytes));
    }

    @Override // defpackage.c130
    public void onOpen(a130 webSocket, kbt response) {
        webSocket.getClass();
        response.getClass();
        webSocket.getClass();
        response.getClass();
        ((ge5) this.originResponse).S(response);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public Object send(Frame frame, Continuation<? super Unit> continuation) {
        return DefaultWebSocketSession.DefaultImpls.send(this, frame, continuation);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMasking(boolean z) {
        throw new WebSocketException("Masking switch is not supported in OkHttp engine.");
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMaxFrameSize(long j) {
        throw new WebSocketException("Max frame size switch is not supported in OkHttp engine.");
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void setPingIntervalMillis(long j) {
        throw new WebSocketException("OkHttp doesn't support dynamic ping interval. You could switch it in the engine configuration.");
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void setTimeoutMillis(long j) {
        throw new WebSocketException("Websocket timeout should be configured in OkHttp engine.");
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void start(List<? extends WebSocketExtension<?>> negotiatedExtensions) {
        negotiatedExtensions.getClass();
        if (negotiatedExtensions.isEmpty()) {
            return;
        }
        k530.l("Extensions are not supported.");
    }

    @Override // io.ktor.websocket.WebSocketSession
    @v39
    public void terminate() {
        cn3.y(getCoroutineContext(), null);
    }

    public final void start() {
        ((ge5) this.self).S(this);
    }

    public static /* synthetic */ void getOutgoing$annotations() {
    }

    @Override // defpackage.c130
    public void onMessage(a130 webSocket, cs3 bytes) {
        webSocket.getClass();
        bytes.getClass();
        al6.X0(this._incoming, new Frame.Binary(true, bytes.q()));
    }
}
