package io.ktor.server.netty.http1;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import defpackage.jz4;
import defpackage.k530;
import defpackage.pf8;
import defpackage.w52;
import defpackage.y9a;
import defpackage.yk6;
import io.ktor.http.ContentType;
import io.ktor.http.HttpStatusCode;
import io.ktor.server.netty.NettyApplicationCall;
import io.ktor.server.netty.NettyApplicationResponse;
import io.ktor.server.netty.cio.RequestBodyHandler;
import io.ktor.server.response.ResponseHeaders;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.DefaultHttpHeaders;
import io.netty.handler.codec.http.DefaultHttpResponse;
import io.netty.handler.codec.http.EmptyHttpHeaders;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.HttpVersion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u0016\u0010\u001aJ\u0018\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0094@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010-\u001a\u00020,8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00061"}, d2 = {"Lio/ktor/server/netty/http1/NettyHttp1ApplicationResponse;", "Lio/ktor/server/netty/NettyApplicationResponse;", "Lio/ktor/server/netty/NettyApplicationCall;", "call", "Lio/netty/channel/ChannelHandlerContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/coroutines/CoroutineContext;", "engineContext", "userContext", "Lio/netty/handler/codec/http/HttpVersion;", "protocol", "<init>", "(Lio/ktor/server/netty/NettyApplicationCall;Lio/netty/channel/ChannelHandlerContext;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lio/netty/handler/codec/http/HttpVersion;)V", "Lio/ktor/http/HttpStatusCode;", "statusCode", "", "setStatus", "(Lio/ktor/http/HttpStatusCode;)V", "", HttpHeaders.Values.CHUNKED, "last", "", "responseMessage", "(ZZ)Ljava/lang/Object;", "", "data", "(Z[B)Ljava/lang/Object;", "Lio/ktor/http/content/OutgoingContent$ProtocolUpgrade;", "upgrade", "respondUpgrade", "(Lio/ktor/http/content/OutgoingContent$ProtocolUpgrade;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/netty/handler/codec/http/HttpResponse;", ContentType.Message.TYPE, "setChunked", "(Lio/netty/handler/codec/http/HttpResponse;)V", "Lio/netty/handler/codec/http/HttpVersion;", "getProtocol", "()Lio/netty/handler/codec/http/HttpVersion;", "Lio/netty/handler/codec/http/HttpResponseStatus;", "responseStatus", "Lio/netty/handler/codec/http/HttpResponseStatus;", "Lio/netty/handler/codec/http/DefaultHttpHeaders;", "responseHeaders", "Lio/netty/handler/codec/http/DefaultHttpHeaders;", "Lio/ktor/server/response/ResponseHeaders;", "headers", "Lio/ktor/server/response/ResponseHeaders;", "getHeaders", "()Lio/ktor/server/response/ResponseHeaders;", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NettyHttp1ApplicationResponse extends NettyApplicationResponse {
    private final ResponseHeaders headers;
    private final HttpVersion protocol;
    private final DefaultHttpHeaders responseHeaders;
    private HttpResponseStatus responseStatus;

    /* JADX INFO: renamed from: io.ktor.server.netty.http1.NettyHttp1ApplicationResponse$respondUpgrade$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.netty.http1.NettyHttp1ApplicationResponse", f = "NettyHttp1ApplicationResponse.kt", l = {103, 117, 118}, m = "respondUpgrade")
    public static final class AnonymousClass1 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return NettyHttp1ApplicationResponse.this.respondUpgrade(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NettyHttp1ApplicationResponse(NettyApplicationCall nettyApplicationCall, ChannelHandlerContext channelHandlerContext, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, HttpVersion httpVersion) {
        super(nettyApplicationCall, channelHandlerContext, coroutineContext, coroutineContext2);
        nettyApplicationCall.getClass();
        channelHandlerContext.getClass();
        coroutineContext.getClass();
        coroutineContext2.getClass();
        httpVersion.getClass();
        this.protocol = httpVersion;
        HttpResponseStatus httpResponseStatus = HttpResponseStatus.OK;
        httpResponseStatus.getClass();
        this.responseStatus = httpResponseStatus;
        this.responseHeaders = new DefaultHttpHeaders();
        this.headers = new ResponseHeaders() { // from class: io.ktor.server.netty.http1.NettyHttp1ApplicationResponse$headers$1
            @Override // io.ktor.server.response.ResponseHeaders
            public void engineAppendHeader(String name, String value) {
                name.getClass();
                value.getClass();
                boolean responseMessageSent = this.this$0.getResponseMessageSent();
                NettyHttp1ApplicationResponse nettyHttp1ApplicationResponse = this.this$0;
                if (!responseMessageSent) {
                    nettyHttp1ApplicationResponse.responseHeaders.add(name, (Object) value);
                } else {
                    if (nettyHttp1ApplicationResponse.getResponseReady().isCancelled()) {
                        throw new CancellationException("Call execution has been cancelled");
                    }
                    k530.o("Headers can no longer be set because response was already completed");
                }
            }

            @Override // io.ktor.server.response.ResponseHeaders
            public String get(String name) {
                name.getClass();
                return this.this$0.responseHeaders.get(name);
            }

            @Override // io.ktor.server.response.ResponseHeaders
            public List<String> getEngineHeaderNames() {
                DefaultHttpHeaders defaultHttpHeaders = this.this$0.responseHeaders;
                ArrayList arrayList = new ArrayList(jz4.q(10, defaultHttpHeaders));
                Iterator<Map.Entry<String, String>> it = defaultHttpHeaders.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getKey());
                }
                return arrayList;
            }

            @Override // io.ktor.server.response.ResponseHeaders
            public List<String> getEngineHeaderValues(String name) {
                name.getClass();
                List<String> all = this.this$0.responseHeaders.getAll(name);
                return all == null ? y9a.b : all;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit respondUpgrade$lambda$2(ByteChannel byteChannel, RequestBodyHandler requestBodyHandler, ByteReadChannel byteReadChannel, NettyHttp1ApplicationResponse nettyHttp1ApplicationResponse, Throwable th) {
        byteChannel.close();
        requestBodyHandler.close();
        byteReadChannel.cancel(th);
        nettyHttp1ApplicationResponse.getContext().channel().close();
        return Unit.a;
    }

    private final void setChunked(HttpResponse message) {
        if (message.status().code() != HttpStatusCode.INSTANCE.getSwitchingProtocols().getValue()) {
            HttpUtil.setTransferEncodingChunked(message, true);
        }
    }

    @Override // io.ktor.server.response.ApplicationResponse
    public ResponseHeaders getHeaders() {
        return this.headers;
    }

    public final HttpVersion getProtocol() {
        return this.protocol;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ed, code lost:
    
        if (r1.w(r10) == r11) goto L31;
     */
    @Override // io.ktor.server.engine.BaseApplicationResponse
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object respondUpgrade(io.ktor.http.content.OutgoingContent.ProtocolUpgrade r17, kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.netty.http1.NettyHttp1ApplicationResponse.respondUpgrade(io.ktor.http.content.OutgoingContent$ProtocolUpgrade, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // io.ktor.server.netty.NettyApplicationResponse
    public Object responseMessage(boolean chunked, byte[] data) {
        data.getClass();
        DefaultFullHttpResponse defaultFullHttpResponse = new DefaultFullHttpResponse(this.protocol, this.responseStatus, Unpooled.wrappedBuffer(data), this.responseHeaders, EmptyHttpHeaders.INSTANCE);
        if (chunked) {
            setChunked(defaultFullHttpResponse);
        }
        return defaultFullHttpResponse;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    @Override // io.ktor.server.engine.BaseApplicationResponse
    public void setStatus(HttpStatusCode statusCode) {
        HttpResponseStatus httpResponseStatus;
        HttpResponseStatus httpResponseStatus2;
        statusCode.getClass();
        int value = statusCode.getValue();
        if (1 <= value) {
            NettyApplicationResponse.Companion companion = NettyApplicationResponse.INSTANCE;
            if (value <= w52.A(companion.getResponseStatusCache())) {
                httpResponseStatus = companion.getResponseStatusCache()[value];
            } else {
                httpResponseStatus = null;
            }
        } else {
            httpResponseStatus = null;
        }
        if (httpResponseStatus == null) {
            httpResponseStatus2 = new HttpResponseStatus(statusCode.getValue(), statusCode.getDescription());
        } else {
            httpResponseStatus2 = Intrinsics.f(httpResponseStatus.reasonPhrase(), statusCode.getDescription()) ? httpResponseStatus : null;
            if (httpResponseStatus2 == null) {
                httpResponseStatus2 = new HttpResponseStatus(statusCode.getValue(), statusCode.getDescription());
            }
        }
        this.responseStatus = httpResponseStatus2;
    }

    @Override // io.ktor.server.netty.NettyApplicationResponse
    public Object responseMessage(boolean chunked, boolean last) {
        DefaultHttpResponse defaultHttpResponse = new DefaultHttpResponse(this.protocol, this.responseStatus, this.responseHeaders);
        if (chunked) {
            setChunked(defaultHttpResponse);
        }
        return defaultHttpResponse;
    }
}
