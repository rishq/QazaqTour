package defpackage;

import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.websocketx.WebSocketClientHandshakeException;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshakeException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sh20 implements f7c {
    public final /* synthetic */ byte b;

    public /* synthetic */ sh20(byte b) {
        this.b = b;
    }

    public static /* synthetic */ void o(Object obj, HttpRequest httpRequest) {
        throw new WebSocketServerHandshakeException("Invalid WebSocket handshake method: " + obj, httpRequest);
    }

    public static /* synthetic */ void p(Object obj, HttpResponse httpResponse) {
        throw new WebSocketClientHandshakeException("Invalid handshake response connection: " + obj, httpResponse);
    }

    public static /* synthetic */ void q(String str, Object obj, HttpResponse httpResponse) {
        throw new WebSocketClientHandshakeException(str + obj, httpResponse);
    }

    @Override // defpackage.f7c
    public c7c[] c() {
        return new c7c[]{new wq20()};
    }
}
