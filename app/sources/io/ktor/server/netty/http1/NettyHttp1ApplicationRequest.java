package io.ktor.server.netty.http1;

import ch.qos.logback.core.CoreConstants;
import io.ktor.http.Headers;
import io.ktor.server.application.PipelineCall;
import io.ktor.server.netty.NettyApplicationRequest;
import io.ktor.server.netty.NettyApplicationRequestHeaders;
import io.ktor.utils.io.ByteReadChannel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.HttpUtil;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\u00020\u00168\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lio/ktor/server/netty/http1/NettyHttp1ApplicationRequest;", "Lio/ktor/server/netty/NettyApplicationRequest;", "Lio/ktor/server/application/PipelineCall;", "call", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/netty/channel/ChannelHandlerContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lio/netty/handler/codec/http/HttpRequest;", "httpRequest", "Lio/ktor/utils/io/ByteReadChannel;", "requestBodyChannel", "<init>", "(Lio/ktor/server/application/PipelineCall;Lkotlin/coroutines/CoroutineContext;Lio/netty/channel/ChannelHandlerContext;Lio/netty/handler/codec/http/HttpRequest;Lio/ktor/utils/io/ByteReadChannel;)V", "Lio/netty/handler/codec/http/HttpRequest;", "getHttpRequest", "()Lio/netty/handler/codec/http/HttpRequest;", "Lio/ktor/server/netty/http1/NettyConnectionPoint;", "local", "Lio/ktor/server/netty/http1/NettyConnectionPoint;", "getLocal", "()Lio/ktor/server/netty/http1/NettyConnectionPoint;", "Lio/ktor/http/Headers;", "engineHeaders", "Lio/ktor/http/Headers;", "getEngineHeaders", "()Lio/ktor/http/Headers;", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NettyHttp1ApplicationRequest extends NettyApplicationRequest {
    private final Headers engineHeaders;
    private final HttpRequest httpRequest;
    private final NettyConnectionPoint local;

    /* JADX WARN: Illegal instructions before constructor call */
    public NettyHttp1ApplicationRequest(PipelineCall pipelineCall, CoroutineContext coroutineContext, ChannelHandlerContext channelHandlerContext, HttpRequest httpRequest, ByteReadChannel byteReadChannel) {
        pipelineCall.getClass();
        coroutineContext.getClass();
        channelHandlerContext.getClass();
        httpRequest.getClass();
        byteReadChannel.getClass();
        String strUri = httpRequest.uri();
        strUri.getClass();
        super(pipelineCall, coroutineContext, channelHandlerContext, byteReadChannel, strUri, HttpUtil.isKeepAlive(httpRequest));
        this.httpRequest = httpRequest;
        this.local = new NettyConnectionPoint(httpRequest, channelHandlerContext);
        this.engineHeaders = new NettyApplicationRequestHeaders(httpRequest);
    }

    @Override // io.ktor.server.engine.BaseApplicationRequest
    public Headers getEngineHeaders() {
        return this.engineHeaders;
    }

    public final HttpRequest getHttpRequest() {
        return this.httpRequest;
    }

    @Override // io.ktor.server.request.ApplicationRequest
    public NettyConnectionPoint getLocal() {
        return this.local;
    }
}
