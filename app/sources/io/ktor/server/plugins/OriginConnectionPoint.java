package io.ktor.server.plugins;

import ch.qos.logback.core.CoreConstants;
import defpackage.v39;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMethod;
import io.ktor.http.RequestConnectionPoint;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.request.ApplicationRequestPropertiesKt;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u000f\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000bR\u001a\u0010\u0017\u001a\u00020\u00128VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0014R\u0014\u0010\u001b\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0014R\u001a\u0010\u001e\u001a\u00020\u00038VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001c\u0010\u000bR\u0014\u0010 \u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000bR\u0014\u0010\"\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u000bR\u0014\u0010$\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u000bR\u0014\u0010&\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u000bR\u0014\u0010*\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u000bR\u0014\u0010.\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u0014R\u0014\u00100\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u000b¨\u00061"}, d2 = {"Lio/ktor/server/plugins/OriginConnectionPoint;", "Lio/ktor/http/RequestConnectionPoint;", "local", "", "hostHeaderValue", "<init>", "(Lio/ktor/http/RequestConnectionPoint;Ljava/lang/String;)V", "Lio/ktor/server/application/ApplicationCall;", "call", "(Lio/ktor/server/application/ApplicationCall;)V", "toString", "()Ljava/lang/String;", "Lio/ktor/http/RequestConnectionPoint;", "Ljava/lang/String;", "getScheme", "scheme", "getVersion", "version", "", "getPort", "()I", "getPort$annotations", "()V", RtspHeaders.Values.PORT, "getLocalPort", "localPort", "getServerPort", "serverPort", "getHost", "getHost$annotations", "host", "getLocalHost", "localHost", "getServerHost", "serverHost", "getLocalAddress", "localAddress", "getUri", "uri", "Lio/ktor/http/HttpMethod;", "getMethod", "()Lio/ktor/http/HttpMethod;", "method", "getRemoteHost", "remoteHost", "getRemotePort", "remotePort", "getRemoteAddress", "remoteAddress", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OriginConnectionPoint implements RequestConnectionPoint {
    private final String hostHeaderValue;
    private final RequestConnectionPoint local;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OriginConnectionPoint(ApplicationCall applicationCall) {
        this(applicationCall.getRequest().getLocal(), ApplicationRequestPropertiesKt.header(applicationCall.getRequest(), HttpHeaders.INSTANCE.getHost()));
        applicationCall.getClass();
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public String getHost() {
        String str = this.hostHeaderValue;
        return str != null ? StringsKt.n0(str, ServerSentEventKt.COLON) : this.local.getHost();
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public String getLocalAddress() {
        return this.local.getLocalAddress();
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public String getLocalHost() {
        return this.local.getLocalHost();
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public int getLocalPort() {
        return this.local.getLocalPort();
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public HttpMethod getMethod() {
        return this.local.getMethod();
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public int getPort() {
        Integer intOrNull;
        String str = this.hostHeaderValue;
        return (str == null || (intOrNull = StringsKt.toIntOrNull(StringsKt.j0(str, ServerSentEventKt.COLON, "80"))) == null) ? this.local.getPort() : intOrNull.intValue();
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public String getRemoteAddress() {
        return this.local.getRemoteAddress();
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public String getRemoteHost() {
        return this.local.getRemoteHost();
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public int getRemotePort() {
        return this.local.getRemotePort();
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public String getScheme() {
        return this.local.getScheme();
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public String getServerHost() {
        return this.local.getServerHost();
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public int getServerPort() {
        return this.local.getServerPort();
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public String getUri() {
        return this.local.getUri();
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public String getVersion() {
        return this.local.getVersion();
    }

    public String toString() {
        return "OriginConnectionPoint(uri=" + getUri() + ", method=" + getMethod() + ", version=" + getVersion() + ", localAddress=" + getLocalAddress() + ", localPort=" + getLocalPort() + ", remoteAddress=" + getRemoteAddress() + ", remotePort=" + getRemotePort() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @v39
    public static /* synthetic */ void getHost$annotations() {
    }

    @v39
    public static /* synthetic */ void getPort$annotations() {
    }

    public OriginConnectionPoint(RequestConnectionPoint requestConnectionPoint, String str) {
        requestConnectionPoint.getClass();
        this.local = requestConnectionPoint;
        this.hostHeaderValue = str;
    }
}
