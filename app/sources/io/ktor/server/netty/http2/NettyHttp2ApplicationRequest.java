package io.ktor.server.netty.http2;

import ch.qos.logback.core.CoreConstants;
import defpackage.ml6;
import defpackage.myh;
import defpackage.pi9;
import defpackage.tck;
import defpackage.xvh;
import defpackage.yiv;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.server.application.PipelineCall;
import io.ktor.server.netty.NettyApplicationRequest;
import io.ktor.server.netty.NettyApplicationRequestCookies;
import io.ktor.server.request.RequestCookies;
import io.ktor.utils.io.ByteChannel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http2.Http2Headers;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R#\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010#\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010(\u001a\u00020'8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lio/ktor/server/netty/http2/NettyHttp2ApplicationRequest;", "Lio/ktor/server/netty/NettyApplicationRequest;", "Lio/ktor/server/application/PipelineCall;", "call", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/netty/channel/ChannelHandlerContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lio/netty/handler/codec/http2/Http2Headers;", "nettyHeaders", "Lio/ktor/utils/io/ByteChannel;", "contentByteChannel", "<init>", "(Lio/ktor/server/application/PipelineCall;Lkotlin/coroutines/CoroutineContext;Lio/netty/channel/ChannelHandlerContext;Lio/netty/handler/codec/http2/Http2Headers;Lio/ktor/utils/io/ByteChannel;)V", "Lio/netty/handler/codec/http2/Http2Headers;", "getNettyHeaders", "()Lio/netty/handler/codec/http2/Http2Headers;", "Lio/ktor/utils/io/ByteChannel;", "getContentByteChannel", "()Lio/ktor/utils/io/ByteChannel;", "Lio/ktor/http/Headers;", "engineHeaders$delegate", "Lxvh;", "getEngineHeaders", "()Lio/ktor/http/Headers;", "engineHeaders", "Lyiv;", "Lio/netty/handler/codec/http2/Http2DataFrame;", "contentActor", "Lyiv;", "getContentActor", "()Lyiv;", "getContentActor$annotations", "()V", "Lio/ktor/server/netty/http2/Http2LocalConnectionPoint;", "local", "Lio/ktor/server/netty/http2/Http2LocalConnectionPoint;", "getLocal", "()Lio/ktor/server/netty/http2/Http2LocalConnectionPoint;", "Lio/ktor/server/request/RequestCookies;", "cookies", "Lio/ktor/server/request/RequestCookies;", "getCookies", "()Lio/ktor/server/request/RequestCookies;", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NettyHttp2ApplicationRequest extends NettyApplicationRequest {
    private final yiv contentActor;
    private final ByteChannel contentByteChannel;
    private final RequestCookies cookies;

    /* JADX INFO: renamed from: engineHeaders$delegate, reason: from kotlin metadata */
    private final xvh engineHeaders;
    private final Http2LocalConnectionPoint local;
    private final Http2Headers nettyHeaders;

    /* JADX WARN: Illegal instructions before constructor call */
    public NettyHttp2ApplicationRequest(PipelineCall pipelineCall, CoroutineContext coroutineContext, ChannelHandlerContext channelHandlerContext, Http2Headers http2Headers, ByteChannel byteChannel) {
        String string;
        pipelineCall.getClass();
        coroutineContext.getClass();
        channelHandlerContext.getClass();
        http2Headers.getClass();
        byteChannel.getClass();
        CharSequence charSequence = http2Headers.get(":path");
        super(pipelineCall, coroutineContext, channelHandlerContext, byteChannel, (charSequence == null || (string = charSequence.toString()) == null) ? "/" : string, true);
        this.nettyHeaders = http2Headers;
        this.contentByteChannel = byteChannel;
        this.engineHeaders = myh.b(new tck(this, (byte) 21));
        this.contentActor = ml6.r(this, pi9.c, new NettyHttp2ApplicationRequest$contentActor$1(this, null), 12);
        SocketAddress socketAddressLocalAddress = channelHandlerContext.channel().localAddress();
        InetSocketAddress inetSocketAddress = socketAddressLocalAddress instanceof InetSocketAddress ? (InetSocketAddress) socketAddressLocalAddress : null;
        SocketAddress socketAddressRemoteAddress = channelHandlerContext.channel().remoteAddress();
        this.local = new Http2LocalConnectionPoint(http2Headers, inetSocketAddress, socketAddressRemoteAddress instanceof InetSocketAddress ? (InetSocketAddress) socketAddressRemoteAddress : null);
        this.cookies = new NettyApplicationRequestCookies(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Headers engineHeaders_delegate$lambda$2(NettyHttp2ApplicationRequest nettyHttp2ApplicationRequest) {
        Headers.Companion companion = Headers.INSTANCE;
        HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, null);
        for (Map.Entry entry : nettyHttp2ApplicationRequest.nettyHeaders) {
            entry.getClass();
            CharSequence charSequence = (CharSequence) entry.getKey();
            CharSequence charSequence2 = (CharSequence) entry.getValue();
            charSequence.getClass();
            if (charSequence.length() > 0 && charSequence.charAt(0) != ':') {
                headersBuilder.append(charSequence.toString(), charSequence2.toString());
            }
        }
        return headersBuilder.build();
    }

    public final yiv getContentActor() {
        return this.contentActor;
    }

    public final ByteChannel getContentByteChannel() {
        return this.contentByteChannel;
    }

    @Override // io.ktor.server.netty.NettyApplicationRequest, io.ktor.server.request.ApplicationRequest
    public RequestCookies getCookies() {
        return this.cookies;
    }

    @Override // io.ktor.server.engine.BaseApplicationRequest
    public Headers getEngineHeaders() {
        return (Headers) this.engineHeaders.getValue();
    }

    public final Http2Headers getNettyHeaders() {
        return this.nettyHeaders;
    }

    @Override // io.ktor.server.request.ApplicationRequest
    public Http2LocalConnectionPoint getLocal() {
        return this.local;
    }

    public static /* synthetic */ void getContentActor$annotations() {
    }

    public /* synthetic */ NettyHttp2ApplicationRequest(PipelineCall pipelineCall, CoroutineContext coroutineContext, ChannelHandlerContext channelHandlerContext, Http2Headers http2Headers, ByteChannel byteChannel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(pipelineCall, coroutineContext, channelHandlerContext, http2Headers, (i & 16) != 0 ? new ByteChannel(false, 1, null) : byteChannel);
    }
}
