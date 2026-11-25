package io.ktor.server.netty;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import defpackage.ct10;
import defpackage.jz4;
import defpackage.k530;
import defpackage.pf8;
import defpackage.rjk;
import defpackage.vo6;
import defpackage.yk6;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.server.engine.BaseApplicationResponse;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteChannelCtorKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.LastHttpContent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0015\b&\u0018\u0000 J2\u00020\u0001:\u0001JB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0094@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0094@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0094@¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0017H\u0094@¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH$¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u001e\u0010!J\u0011\u0010$\u001a\u0004\u0018\u00010\u001dH\u0010¢\u0006\u0004\b\"\u0010#J!\u0010(\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020%H\u0000¢\u0006\u0004\b&\u0010'J\u000f\u0010+\u001a\u00020\rH\u0000¢\u0006\u0004\b)\u0010*J\u000f\u0010-\u001a\u00020\rH\u0000¢\u0006\u0004\b,\u0010*J\r\u0010.\u001a\u00020\r¢\u0006\u0004\b.\u0010*R\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u0007\u001a\u00020\u00068\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b3\u00104R\u001a\u0010\b\u001a\u00020\u00068\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b5\u00104R\u001a\u00107\u001a\u0002068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010;\u001a\u0004\b<\u0010#\"\u0004\b=\u0010>R\"\u0010?\u001a\u00020\u001a8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010\u0015\u001a\u00020%8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010I¨\u0006K"}, d2 = {"Lio/ktor/server/netty/NettyApplicationResponse;", "Lio/ktor/server/engine/BaseApplicationResponse;", "Lio/ktor/server/netty/NettyApplicationCall;", "call", "Lio/netty/channel/ChannelHandlerContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lkotlin/coroutines/CoroutineContext;", "engineContext", "userContext", "<init>", "(Lio/ktor/server/netty/NettyApplicationCall;Lio/netty/channel/ChannelHandlerContext;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;)V", "Lio/ktor/http/content/OutgoingContent;", "content", "", "respondOutgoingContent", "(Lio/ktor/http/content/OutgoingContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "bytes", "respondFromBytes", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteWriteChannel;", "responseChannel", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/content/OutgoingContent$NoContent;", "respondNoContent", "(Lio/ktor/http/content/OutgoingContent$NoContent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", HttpHeaders.Values.CHUNKED, "last", "", "responseMessage", "(ZZ)Ljava/lang/Object;", "data", "(Z[B)Ljava/lang/Object;", "prepareTrailerMessage$ktor_server_netty", "()Ljava/lang/Object;", "prepareTrailerMessage", "Lio/ktor/utils/io/ByteReadChannel;", "sendResponse$ktor_server_netty", "(ZLio/ktor/utils/io/ByteReadChannel;)V", "sendResponse", "ensureResponseSent$ktor_server_netty", "()V", "ensureResponseSent", "close$ktor_server_netty", "close", "cancel", "Lio/netty/channel/ChannelHandlerContext;", "getContext", "()Lio/netty/channel/ChannelHandlerContext;", "Lkotlin/coroutines/CoroutineContext;", "getEngineContext", "()Lkotlin/coroutines/CoroutineContext;", "getUserContext", "Lio/netty/channel/ChannelPromise;", "responseReady", "Lio/netty/channel/ChannelPromise;", "getResponseReady$ktor_server_netty", "()Lio/netty/channel/ChannelPromise;", "Ljava/lang/Object;", "getResponseMessage", "setResponseMessage", "(Ljava/lang/Object;)V", "responseMessageSent", "Z", "getResponseMessageSent", "()Z", "setResponseMessageSent", "(Z)V", "Lio/ktor/utils/io/ByteReadChannel;", "getResponseChannel$ktor_server_netty", "()Lio/ktor/utils/io/ByteReadChannel;", "setResponseChannel$ktor_server_netty", "(Lio/ktor/utils/io/ByteReadChannel;)V", "Companion", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class NettyApplicationResponse extends BaseApplicationResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final byte[] EmptyByteArray = new byte[0];
    private static final HttpResponseStatus[] responseStatusCache;
    private final ChannelHandlerContext context;
    private final CoroutineContext engineContext;
    private ByteReadChannel responseChannel;
    public Object responseMessage;
    private volatile boolean responseMessageSent;
    private final ChannelPromise responseReady;
    private final CoroutineContext userContext;

    /* JADX INFO: renamed from: io.ktor.server.netty.NettyApplicationResponse$respondOutgoingContent$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.netty.NettyApplicationResponse", f = "NettyApplicationResponse.kt", l = {ct10.SUBSCRIPTIONTIER_FIELD_NUMBER, 44, 44}, m = "respondOutgoingContent$suspendImpl")
    public static final class AnonymousClass1 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return NettyApplicationResponse.respondOutgoingContent$suspendImpl(NettyApplicationResponse.this, (OutgoingContent) null, (Continuation<? super Unit>) this);
        }
    }

    static {
        HttpResponseStatus httpResponseStatus;
        List<HttpStatusCode> allStatusCodes = HttpStatusCode.INSTANCE.getAllStatusCodes();
        int iA = rjk.a(jz4.q(10, allStatusCodes));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj : allStatusCodes) {
            linkedHashMap.put(Integer.valueOf(((HttpStatusCode) obj).getValue()), obj);
        }
        HttpResponseStatus[] httpResponseStatusArr = new HttpResponseStatus[1000];
        for (int i = 0; i < 1000; i++) {
            if (linkedHashMap.keySet().contains(Integer.valueOf(i))) {
                Object obj2 = linkedHashMap.get(Integer.valueOf(i));
                obj2.getClass();
                httpResponseStatus = new HttpResponseStatus(i, ((HttpStatusCode) obj2).getDescription());
            } else {
                httpResponseStatus = null;
            }
            httpResponseStatusArr[i] = httpResponseStatus;
        }
        responseStatusCache = httpResponseStatusArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NettyApplicationResponse(NettyApplicationCall nettyApplicationCall, ChannelHandlerContext channelHandlerContext, CoroutineContext coroutineContext, CoroutineContext coroutineContext2) {
        super(nettyApplicationCall);
        nettyApplicationCall.getClass();
        channelHandlerContext.getClass();
        coroutineContext.getClass();
        coroutineContext2.getClass();
        this.context = channelHandlerContext;
        this.engineContext = coroutineContext;
        this.userContext = coroutineContext2;
        ChannelPromise channelPromiseNewPromise = channelHandlerContext.newPromise();
        channelPromiseNewPromise.getClass();
        this.responseReady = channelPromiseNewPromise;
        this.responseChannel = ByteReadChannel.INSTANCE.getEmpty();
    }

    public static /* synthetic */ Object respondFromBytes$suspendImpl(NettyApplicationResponse nettyApplicationResponse, byte[] bArr, Continuation<? super Unit> continuation) {
        boolean zF = Intrinsics.f(nettyApplicationResponse.getHeaders().get(io.ktor.http.HttpHeaders.INSTANCE.getTransferEncoding()), HttpHeaders.Values.CHUNKED);
        if (nettyApplicationResponse.responseMessageSent) {
            return Unit.a;
        }
        Object objResponseMessage = nettyApplicationResponse.responseMessage(zF, bArr);
        nettyApplicationResponse.responseChannel = objResponseMessage instanceof LastHttpContent ? ByteReadChannel.INSTANCE.getEmpty() : ByteChannelCtorKt.ByteReadChannel$default(bArr, 0, 0, 6, null);
        nettyApplicationResponse.setResponseMessage(objResponseMessage);
        nettyApplicationResponse.responseReady.setSuccess();
        nettyApplicationResponse.responseMessageSent = true;
        return Unit.a;
    }

    public static Object respondNoContent$suspendImpl(NettyApplicationResponse nettyApplicationResponse, OutgoingContent.NoContent noContent, Continuation<? super Unit> continuation) {
        Object objRespondFromBytes = nettyApplicationResponse.respondFromBytes(EmptyByteArray, continuation);
        return objRespondFromBytes == vo6.COROUTINE_SUSPENDED ? objRespondFromBytes : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0069, code lost:
    
        if (r7.flushAndClose(r0) == r1) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [io.ktor.server.engine.BaseApplicationResponse, io.ktor.server.netty.NettyApplicationResponse, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [io.ktor.server.netty.NettyApplicationResponse] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v6, types: [io.ktor.server.netty.NettyApplicationResponse] */
    /* JADX WARN: Type inference failed for: r7v7, types: [io.ktor.utils.io.ByteReadChannel] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object respondOutgoingContent$suspendImpl(io.ktor.server.netty.NettyApplicationResponse r7, io.ktor.http.content.OutgoingContent r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws java.lang.Throwable {
        /*
            boolean r0 = r9 instanceof io.ktor.server.netty.NettyApplicationResponse.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.server.netty.NettyApplicationResponse$respondOutgoingContent$1 r0 = (io.ktor.server.netty.NettyApplicationResponse.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.server.netty.NettyApplicationResponse$respondOutgoingContent$1 r0 = new io.ktor.server.netty.NettyApplicationResponse$respondOutgoingContent$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L47
            if (r2 == r5) goto L3d
            if (r2 == r4) goto L39
            if (r2 == r3) goto L30
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r6
        L30:
            java.lang.Object r7 = r0.L$0
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            defpackage.hzg.W(r9)
            goto L98
        L39:
            defpackage.hzg.W(r9)
            goto L6c
        L3d:
            java.lang.Object r7 = r0.L$0
            io.ktor.server.netty.NettyApplicationResponse r7 = (io.ktor.server.netty.NettyApplicationResponse) r7
            defpackage.hzg.W(r9)     // Catch: java.lang.Throwable -> L45
            goto L55
        L45:
            r8 = move-exception
            goto L6f
        L47:
            defpackage.hzg.W(r9)
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L45
            r0.label = r5     // Catch: java.lang.Throwable -> L45
            java.lang.Object r8 = super.respondOutgoingContent(r8, r0)     // Catch: java.lang.Throwable -> L45
            if (r8 != r1) goto L55
            goto L96
        L55:
            io.ktor.utils.io.ByteReadChannel r7 = r7.responseChannel
            boolean r8 = r7 instanceof io.ktor.utils.io.ByteWriteChannel
            if (r8 == 0) goto L5e
            io.ktor.utils.io.ByteWriteChannel r7 = (io.ktor.utils.io.ByteWriteChannel) r7
            goto L5f
        L5e:
            r7 = r6
        L5f:
            if (r7 == 0) goto L6c
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.flushAndClose(r0)
            if (r7 != r1) goto L6c
            goto L96
        L6c:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L6f:
            io.ktor.utils.io.ByteReadChannel r9 = r7.responseChannel     // Catch: java.lang.Throwable -> L78
            boolean r2 = r9 instanceof io.ktor.utils.io.ByteWriteChannel     // Catch: java.lang.Throwable -> L78
            if (r2 == 0) goto L7a
            io.ktor.utils.io.ByteWriteChannel r9 = (io.ktor.utils.io.ByteWriteChannel) r9     // Catch: java.lang.Throwable -> L78
            goto L7b
        L78:
            r8 = move-exception
            goto L81
        L7a:
            r9 = r6
        L7b:
            if (r9 == 0) goto L80
            io.ktor.utils.io.ByteWriteChannelOperationsKt.close(r9, r8)     // Catch: java.lang.Throwable -> L78
        L80:
            throw r8     // Catch: java.lang.Throwable -> L78
        L81:
            io.ktor.utils.io.ByteReadChannel r7 = r7.responseChannel
            boolean r9 = r7 instanceof io.ktor.utils.io.ByteWriteChannel
            if (r9 == 0) goto L8a
            r6 = r7
            io.ktor.utils.io.ByteWriteChannel r6 = (io.ktor.utils.io.ByteWriteChannel) r6
        L8a:
            if (r6 == 0) goto L99
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r7 = r6.flushAndClose(r0)
            if (r7 != r1) goto L97
        L96:
            return r1
        L97:
            r7 = r8
        L98:
            r8 = r7
        L99:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.netty.NettyApplicationResponse.respondOutgoingContent$suspendImpl(io.ktor.server.netty.NettyApplicationResponse, io.ktor.http.content.OutgoingContent, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object responseChannel$suspendImpl(NettyApplicationResponse nettyApplicationResponse, Continuation<? super ByteWriteChannel> continuation) {
        ByteChannel byteChannel = new ByteChannel(false, 1, null);
        nettyApplicationResponse.sendResponse$ktor_server_netty(Intrinsics.f(nettyApplicationResponse.getHeaders().get(io.ktor.http.HttpHeaders.INSTANCE.getTransferEncoding()), HttpHeaders.Values.CHUNKED), byteChannel);
        return byteChannel;
    }

    public static /* synthetic */ void sendResponse$ktor_server_netty$default(NettyApplicationResponse nettyApplicationResponse, boolean z, ByteReadChannel byteReadChannel, int i, Object obj) {
        if (obj != null) {
            k530.o("Super calls with default arguments not supported in this target, function: sendResponse");
            return;
        }
        if ((i & 1) != 0) {
            z = true;
        }
        nettyApplicationResponse.sendResponse$ktor_server_netty(z, byteReadChannel);
    }

    public final void cancel() {
        if (this.responseMessageSent) {
            return;
        }
        this.responseChannel = ByteReadChannel.INSTANCE.getEmpty();
        this.responseReady.setFailure((Throwable) new CancellationException("Response was cancelled"));
        this.responseMessageSent = true;
    }

    public final void close$ktor_server_netty() {
        ByteReadChannel byteReadChannel = this.responseChannel;
        if (byteReadChannel instanceof ByteWriteChannel) {
            ByteWriteChannelOperationsKt.close((ByteWriteChannel) byteReadChannel, null);
            this.responseChannel = ByteReadChannel.INSTANCE.getEmpty();
        }
        ensureResponseSent$ktor_server_netty();
    }

    public final void ensureResponseSent$ktor_server_netty() {
        sendResponse$ktor_server_netty$default(this, false, ByteReadChannel.INSTANCE.getEmpty(), 1, null);
    }

    public final ChannelHandlerContext getContext() {
        return this.context;
    }

    public final CoroutineContext getEngineContext() {
        return this.engineContext;
    }

    /* JADX INFO: renamed from: getResponseChannel$ktor_server_netty, reason: from getter */
    public final ByteReadChannel getResponseChannel() {
        return this.responseChannel;
    }

    public final Object getResponseMessage() {
        Object obj = this.responseMessage;
        if (obj != null) {
            return obj;
        }
        Intrinsics.l("responseMessage");
        throw null;
    }

    public final boolean getResponseMessageSent() {
        return this.responseMessageSent;
    }

    /* JADX INFO: renamed from: getResponseReady$ktor_server_netty, reason: from getter */
    public final ChannelPromise getResponseReady() {
        return this.responseReady;
    }

    public final CoroutineContext getUserContext() {
        return this.userContext;
    }

    public Object prepareTrailerMessage$ktor_server_netty() {
        return null;
    }

    @Override // io.ktor.server.engine.BaseApplicationResponse
    public Object respondFromBytes(byte[] bArr, Continuation<? super Unit> continuation) {
        return respondFromBytes$suspendImpl(this, bArr, continuation);
    }

    @Override // io.ktor.server.engine.BaseApplicationResponse
    public Object respondNoContent(OutgoingContent.NoContent noContent, Continuation<? super Unit> continuation) {
        return respondNoContent$suspendImpl(this, noContent, continuation);
    }

    @Override // io.ktor.server.engine.BaseApplicationResponse
    public Object respondOutgoingContent(OutgoingContent outgoingContent, Continuation<? super Unit> continuation) {
        return respondOutgoingContent$suspendImpl(this, outgoingContent, continuation);
    }

    @Override // io.ktor.server.engine.BaseApplicationResponse
    public Object responseChannel(Continuation<? super ByteWriteChannel> continuation) {
        return responseChannel$suspendImpl(this, continuation);
    }

    public abstract Object responseMessage(boolean chunked, boolean last);

    public Object responseMessage(boolean chunked, byte[] data) {
        data.getClass();
        return responseMessage(chunked, true);
    }

    public final void sendResponse$ktor_server_netty(boolean chunked, ByteReadChannel content) {
        content.getClass();
        if (this.responseMessageSent) {
            return;
        }
        this.responseChannel = content;
        setResponseMessage(content.isClosedForRead() ? responseMessage(false, EmptyByteArray) : responseMessage(chunked, false));
        this.responseReady.setSuccess();
        this.responseMessageSent = true;
    }

    public final void setResponseChannel$ktor_server_netty(ByteReadChannel byteReadChannel) {
        byteReadChannel.getClass();
        this.responseChannel = byteReadChannel;
    }

    public final void setResponseMessage(Object obj) {
        obj.getClass();
        this.responseMessage = obj;
    }

    public final void setResponseMessageSent(boolean z) {
        this.responseMessageSent = z;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lio/ktor/server/netty/NettyApplicationResponse$Companion;", "", "<init>", "()V", "", "EmptyByteArray", "[B", "", "Lio/netty/handler/codec/http/HttpResponseStatus;", "responseStatusCache", "[Lio/netty/handler/codec/http/HttpResponseStatus;", "getResponseStatusCache", "()[Lio/netty/handler/codec/http/HttpResponseStatus;", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HttpResponseStatus[] getResponseStatusCache() {
            return NettyApplicationResponse.responseStatusCache;
        }

        private Companion() {
        }
    }
}
