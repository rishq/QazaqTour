package io.ktor.client.plugins.websocket;

import defpackage.bb20;
import defpackage.cv9;
import defpackage.vu9;
import defpackage.wu9;
import io.ktor.websocket.WebSocketExtensionsConfig;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0007\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\"\u0018\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\b\u0010\t\".\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00008Æ\u0002@Æ\u0002X\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lwu9;", "pingInterval", "", "maxFrameSize", "Lio/ktor/client/plugins/websocket/WebSockets;", "WebSockets-dnQKTGw", "(Lwu9;J)Lio/ktor/client/plugins/websocket/WebSockets;", "WebSockets", "getPingInterval", "(Lio/ktor/client/plugins/websocket/WebSockets;)Lwu9;", "Lio/ktor/client/plugins/websocket/WebSockets$Config;", "new", "(Lio/ktor/client/plugins/websocket/WebSockets$Config;)Lwu9;", "setPingInterval-6Au4x4Y", "(Lio/ktor/client/plugins/websocket/WebSockets$Config;Lwu9;)V", "ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DurationsKt {
    /* JADX INFO: renamed from: WebSockets-dnQKTGw, reason: not valid java name */
    public static final WebSockets m479WebSocketsdnQKTGw(wu9 wu9Var, long j) {
        return new WebSockets(wu9Var != null ? wu9.f(wu9Var.b) : 0L, j, new WebSocketExtensionsConfig(), null, 8, null);
    }

    /* JADX INFO: renamed from: WebSockets-dnQKTGw$default, reason: not valid java name */
    public static /* synthetic */ WebSockets m480WebSocketsdnQKTGw$default(wu9 wu9Var, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 2147483647L;
        }
        return m479WebSocketsdnQKTGw(wu9Var, j);
    }

    public static final wu9 getPingInterval(WebSockets webSockets) {
        webSockets.getClass();
        Long lValueOf = Long.valueOf(webSockets.getPingIntervalMillis());
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            return null;
        }
        vu9 vu9Var = wu9.c;
        return new wu9(bb20.H0(lValueOf.longValue(), cv9.MILLISECONDS));
    }

    /* JADX INFO: renamed from: setPingInterval-6Au4x4Y, reason: not valid java name */
    public static final void m481setPingInterval6Au4x4Y(WebSockets.Config config, wu9 wu9Var) {
        config.getClass();
        config.setPingIntervalMillis(wu9Var != null ? wu9.f(wu9Var.b) : 0L);
    }

    public static final wu9 getPingInterval(WebSockets.Config config) {
        config.getClass();
        Long lValueOf = Long.valueOf(config.getPingIntervalMillis());
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            return null;
        }
        vu9 vu9Var = wu9.c;
        return new wu9(bb20.H0(lValueOf.longValue(), cv9.MILLISECONDS));
    }
}
