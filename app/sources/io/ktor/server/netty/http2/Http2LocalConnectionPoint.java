package io.ktor.server.netty.http2;

import ch.qos.logback.core.CoreConstants;
import defpackage.v39;
import io.ktor.http.HttpMethod;
import io.ktor.http.RequestConnectionPoint;
import io.ktor.http.URLProtocol;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http2.Http2Headers;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.net.InetSocketAddress;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0017\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000bR\u001a\u0010\u001c\u001a\u00020\t8VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0019\u0010\u000bR\u001a\u0010!\u001a\u00020\u001d8VX\u0097\u0004¢\u0006\f\u0012\u0004\b \u0010\u001b\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u000bR\u0014\u0010%\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u000bR\u0014\u0010'\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u000bR\u0014\u0010)\u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u001fR\u0014\u0010+\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u001fR\u0014\u0010-\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u001fR\u0014\u0010/\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u000bR\u0014\u00101\u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u001fR\u0014\u00103\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u000b¨\u00064"}, d2 = {"Lio/ktor/server/netty/http2/Http2LocalConnectionPoint;", "Lio/ktor/http/RequestConnectionPoint;", "Lio/netty/handler/codec/http2/Http2Headers;", "nettyHeaders", "Ljava/net/InetSocketAddress;", "localNetworkAddress", "remoteNetworkAddress", "<init>", "(Lio/netty/handler/codec/http2/Http2Headers;Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;)V", "", "toString", "()Ljava/lang/String;", "Lio/netty/handler/codec/http2/Http2Headers;", "Ljava/net/InetSocketAddress;", "Lio/ktor/http/HttpMethod;", "method", "Lio/ktor/http/HttpMethod;", "getMethod", "()Lio/ktor/http/HttpMethod;", "getScheme", "scheme", "getVersion", "version", "getUri", "uri", "getHost", "getHost$annotations", "()V", "host", "", "getPort", "()I", "getPort$annotations", RtspHeaders.Values.PORT, "getLocalHost", "localHost", "getServerHost", "serverHost", "getLocalAddress", "localAddress", "getDefaultPort", "defaultPort", "getLocalPort", "localPort", "getServerPort", "serverPort", "getRemoteHost", "remoteHost", "getRemotePort", "remotePort", "getRemoteAddress", "remoteAddress", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Http2LocalConnectionPoint implements RequestConnectionPoint {
    private final InetSocketAddress localNetworkAddress;
    private final HttpMethod method;
    private final Http2Headers nettyHeaders;
    private final InetSocketAddress remoteNetworkAddress;

    public Http2LocalConnectionPoint(Http2Headers http2Headers, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2) {
        HttpMethod httpMethod;
        http2Headers.getClass();
        this.nettyHeaders = http2Headers;
        this.localNetworkAddress = inetSocketAddress;
        this.remoteNetworkAddress = inetSocketAddress2;
        CharSequence charSequenceMethod = http2Headers.method();
        this.method = (charSequenceMethod == null || (httpMethod = HttpMethod.INSTANCE.parse(charSequenceMethod.toString())) == null) ? HttpMethod.INSTANCE.getGet() : httpMethod;
    }

    private final int getDefaultPort() {
        return URLProtocol.INSTANCE.createOrDefault(getScheme()).getDefaultPort();
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public String getHost() {
        String string;
        CharSequence charSequenceAuthority = this.nettyHeaders.authority();
        return (charSequenceAuthority == null || (string = charSequenceAuthority.toString()) == null) ? "localhost" : StringsKt.n0(string, ServerSentEventKt.COLON);
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public String getLocalAddress() {
        String hostString;
        InetSocketAddress inetSocketAddress = this.localNetworkAddress;
        return (inetSocketAddress == null || (hostString = inetSocketAddress.getHostString()) == null) ? "localhost" : hostString;
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public String getLocalHost() {
        InetSocketAddress inetSocketAddress = this.localNetworkAddress;
        if (inetSocketAddress == null) {
            return "localhost";
        }
        String hostName = inetSocketAddress.getHostName();
        if (hostName == null) {
            hostName = inetSocketAddress.getHostString();
        }
        return hostName == null ? "localhost" : hostName;
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public int getLocalPort() {
        InetSocketAddress inetSocketAddress = this.localNetworkAddress;
        return inetSocketAddress != null ? inetSocketAddress.getPort() : getDefaultPort();
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public HttpMethod getMethod() {
        return this.method;
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public int getPort() {
        String string;
        CharSequence charSequenceAuthority = this.nettyHeaders.authority();
        if (charSequenceAuthority != null && (string = charSequenceAuthority.toString()) != null) {
            String strJ0 = StringsKt.j0(string, ServerSentEventKt.COLON, "");
            if (strJ0.length() <= 0) {
                strJ0 = null;
            }
            if (strJ0 != null) {
                return Integer.parseInt(strJ0);
            }
        }
        InetSocketAddress inetSocketAddress = this.localNetworkAddress;
        if (inetSocketAddress != null) {
            return inetSocketAddress.getPort();
        }
        return 80;
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public String getRemoteAddress() {
        String hostString;
        InetSocketAddress inetSocketAddress = this.remoteNetworkAddress;
        return (inetSocketAddress == null || (hostString = inetSocketAddress.getHostString()) == null) ? "unknown" : hostString;
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public String getRemoteHost() {
        InetSocketAddress inetSocketAddress = this.remoteNetworkAddress;
        if (inetSocketAddress == null) {
            return "unknown";
        }
        String hostName = inetSocketAddress.getHostName();
        if (hostName == null) {
            hostName = inetSocketAddress.getAddress().getHostAddress();
        }
        return hostName != null ? hostName : "unknown";
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public int getRemotePort() {
        InetSocketAddress inetSocketAddress = this.remoteNetworkAddress;
        if (inetSocketAddress != null) {
            return inetSocketAddress.getPort();
        }
        return 0;
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public String getScheme() {
        String string;
        CharSequence charSequenceScheme = this.nettyHeaders.scheme();
        return (charSequenceScheme == null || (string = charSequenceScheme.toString()) == null) ? "http" : string;
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public String getServerHost() {
        String string;
        CharSequence charSequenceAuthority = this.nettyHeaders.authority();
        return (charSequenceAuthority == null || (string = charSequenceAuthority.toString()) == null) ? getLocalHost() : StringsKt.n0(string, ServerSentEventKt.COLON);
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public int getServerPort() {
        String string;
        CharSequence charSequenceAuthority = this.nettyHeaders.authority();
        return (charSequenceAuthority == null || (string = charSequenceAuthority.toString()) == null) ? getLocalPort() : Integer.parseInt(StringsKt.j0(string, ServerSentEventKt.COLON, String.valueOf(getDefaultPort())));
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public String getUri() {
        String string;
        CharSequence charSequencePath = this.nettyHeaders.path();
        return (charSequencePath == null || (string = charSequencePath.toString()) == null) ? "/" : string;
    }

    @Override // io.ktor.http.RequestConnectionPoint
    public String getVersion() {
        return "HTTP/2";
    }

    public String toString() {
        return "Http2LocalConnectionPoint(uri=" + getUri() + ", method=" + getMethod() + ", version=" + getVersion() + ", localAddress=" + getLocalAddress() + ", localPort=" + getLocalPort() + ", remoteAddress=" + getRemoteAddress() + ", remotePort=" + getRemotePort() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @v39
    public static /* synthetic */ void getHost$annotations() {
    }

    @v39
    public static /* synthetic */ void getPort$annotations() {
    }
}
