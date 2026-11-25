package io.ktor.server.netty.cio;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import com.mapbox.common.HttpHeaders;
import defpackage.dwm;
import defpackage.ewm;
import defpackage.gwm;
import defpackage.hzg;
import defpackage.k530;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.m0b;
import defpackage.nam;
import defpackage.pf8;
import defpackage.to6;
import defpackage.vke;
import defpackage.vo6;
import defpackage.yk6;
import defpackage.yo6;
import io.ktor.http.ContentDisposition;
import io.ktor.server.netty.NettyApplicationCall;
import io.ktor.server.netty.NettyApplicationResponse;
import io.ktor.server.netty.NettyHttpHandlerState;
import io.ktor.server.netty.cio.NettyHttpResponsePipeline;
import io.ktor.util.cio.ChannelIOException;
import io.ktor.util.cio.ChannelWriteException;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteReadChannelOperations_jvmKt;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http2.Http2HeadersFrame;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0011J%\u0010\u001a\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J)\u0010%\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010$\u001a\u0004\u0018\u00010 2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010\fJ\u0017\u0010(\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b(\u0010\u0011J\u0017\u0010)\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J0\u00103\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b5\u00106J(\u00108\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.2\u0006\u00107\u001a\u000200H\u0082@¢\u0006\u0004\b8\u00109J(\u0010:\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.2\u0006\u00102\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b:\u0010;J(\u0010<\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.2\u0006\u00102\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b<\u0010;J0\u0010?\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.2\u0006\u00102\u001a\u00020\u00132\u0006\u0010>\u001a\u00020=H\u0082@¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010BR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010C\u001a\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006I"}, d2 = {"Lio/ktor/server/netty/cio/NettyHttpResponsePipeline;", "Lto6;", "Lio/netty/channel/ChannelHandlerContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lio/ktor/server/netty/NettyHttpHandlerState;", "httpHandlerState", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "<init>", "(Lio/netty/channel/ChannelHandlerContext;Lio/ktor/server/netty/NettyHttpHandlerState;Lkotlin/coroutines/CoroutineContext;)V", "", "flushIfNeeded$ktor_server_netty", "()V", "flushIfNeeded", "Lio/ktor/server/netty/NettyApplicationCall;", "call", "processResponse$ktor_server_netty", "(Lio/ktor/server/netty/NettyApplicationCall;)V", "processResponse", "Lio/netty/channel/ChannelFuture;", "lastFuture", "close", "(Lio/netty/channel/ChannelFuture;)V", "processElement", "Lkotlin/Function0;", "block", "setOnResponseReadyHandler", "(Lio/ktor/server/netty/NettyApplicationCall;Lkotlin/jvm/functions/Function0;)V", "", "actualException", "respondWithFailure", "(Lio/ktor/server/netty/NettyApplicationCall;Ljava/lang/Throwable;)V", "", "responseMessage", "respondWithUpgrade", "(Lio/ktor/server/netty/NettyApplicationCall;Ljava/lang/Object;)Lio/netty/channel/ChannelFuture;", "lastMessage", "handleLastResponseMessage", "(Lio/ktor/server/netty/NettyApplicationCall;Ljava/lang/Object;Lio/netty/channel/ChannelFuture;)V", "scheduleFlush", "handleRequestMessage", "respondWithHeader", "(Ljava/lang/Object;)Lio/netty/channel/ChannelFuture;", "", "isHeaderFlushNeeded", "()Z", "Lio/ktor/server/netty/NettyApplicationResponse;", "response", "", "bodySize", "requestMessageFuture", "respondWithBodyAndTrailerMessage", "(Lio/ktor/server/netty/NettyApplicationCall;Lio/ktor/server/netty/NettyApplicationResponse;ILio/netty/channel/ChannelFuture;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "respondWithEmptyBody", "(Lio/ktor/server/netty/NettyApplicationCall;Lio/netty/channel/ChannelFuture;)V", ContentDisposition.Parameters.Size, "respondWithSmallBody", "(Lio/ktor/server/netty/NettyApplicationCall;Lio/ktor/server/netty/NettyApplicationResponse;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "respondBodyWithFlushOnLimit", "(Lio/ktor/server/netty/NettyApplicationCall;Lio/ktor/server/netty/NettyApplicationResponse;Lio/netty/channel/ChannelFuture;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "respondBodyWithFlushOnLimitOrEmptyChannel", "Lio/ktor/server/netty/cio/ShouldFlush;", "shouldFlush", "respondWithBigBody", "(Lio/ktor/server/netty/NettyApplicationCall;Lio/ktor/server/netty/NettyApplicationResponse;Lio/netty/channel/ChannelFuture;Lio/ktor/server/netty/cio/ShouldFlush;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/netty/channel/ChannelHandlerContext;", "Lio/ktor/server/netty/NettyHttpHandlerState;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Lio/netty/channel/ChannelPromise;", "previousCallHandled", "Lio/netty/channel/ChannelPromise;", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NettyHttpResponsePipeline implements to6 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater isDataNotFlushed$FU = AtomicIntegerFieldUpdater.newUpdater(NettyHttpResponsePipeline.class, "isDataNotFlushed");
    private final ChannelHandlerContext context;
    private final CoroutineContext coroutineContext;
    private final NettyHttpHandlerState httpHandlerState;
    private volatile /* synthetic */ int isDataNotFlushed;
    private ChannelPromise previousCallHandled;

    /* JADX INFO: renamed from: io.ktor.server.netty.cio.NettyHttpResponsePipeline$handleRequestMessage$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.server.netty.cio.NettyHttpResponsePipeline$handleRequestMessage$1", f = "NettyHttpResponsePipeline.kt", l = {201}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $bodySize;
        final /* synthetic */ NettyApplicationCall $call;
        final /* synthetic */ ChannelFuture $requestMessageFuture;
        final /* synthetic */ NettyApplicationResponse $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NettyApplicationCall nettyApplicationCall, NettyApplicationResponse nettyApplicationResponse, int i, ChannelFuture channelFuture, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$call = nettyApplicationCall;
            this.$response = nettyApplicationResponse;
            this.$bodySize = i;
            this.$requestMessageFuture = channelFuture;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NettyHttpResponsePipeline.this.new AnonymousClass1(this.$call, this.$response, this.$bodySize, this.$requestMessageFuture, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                NettyHttpResponsePipeline nettyHttpResponsePipeline = NettyHttpResponsePipeline.this;
                NettyApplicationCall nettyApplicationCall = this.$call;
                NettyApplicationResponse nettyApplicationResponse = this.$response;
                int i2 = this.$bodySize;
                ChannelFuture channelFuture = this.$requestMessageFuture;
                this.label = 1;
                if (nettyHttpResponsePipeline.respondWithBodyAndTrailerMessage(nettyApplicationCall, nettyApplicationResponse, i2, channelFuture, this) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.netty.cio.NettyHttpResponsePipeline$respondWithBigBody$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.netty.cio.NettyHttpResponsePipeline", f = "NettyHttpResponsePipeline.kt", l = {326, 371, 348}, m = "respondWithBigBody")
    public static final class C04301 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public C04301(Continuation<? super C04301> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return NettyHttpResponsePipeline.this.respondWithBigBody(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.netty.cio.NettyHttpResponsePipeline$respondWithBodyAndTrailerMessage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.netty.cio.NettyHttpResponsePipeline", f = "NettyHttpResponsePipeline.kt", l = {248, 249, 250}, m = "respondWithBodyAndTrailerMessage")
    public static final class C04311 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04311(Continuation<? super C04311> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return NettyHttpResponsePipeline.this.respondWithBodyAndTrailerMessage(null, null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.netty.cio.NettyHttpResponsePipeline$respondWithSmallBody$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.netty.cio.NettyHttpResponsePipeline", f = "NettyHttpResponsePipeline.kt", l = {277}, m = "respondWithSmallBody")
    public static final class C04321 extends yk6 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C04321(Continuation<? super C04321> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return NettyHttpResponsePipeline.this.respondWithSmallBody(null, null, 0, this);
        }
    }

    public NettyHttpResponsePipeline(ChannelHandlerContext channelHandlerContext, NettyHttpHandlerState nettyHttpHandlerState, CoroutineContext coroutineContext) {
        channelHandlerContext.getClass();
        nettyHttpHandlerState.getClass();
        coroutineContext.getClass();
        this.context = channelHandlerContext;
        this.httpHandlerState = nettyHttpHandlerState;
        this.coroutineContext = coroutineContext;
        this.isDataNotFlushed = 0;
        ChannelPromise channelPromiseNewPromise = channelHandlerContext.newPromise();
        channelPromiseNewPromise.setSuccess();
        this.previousCallHandled = channelPromiseNewPromise;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void close$lambda$5(NettyHttpResponsePipeline nettyHttpResponsePipeline, Future future) {
        nettyHttpResponsePipeline.context.close();
    }

    private final void handleLastResponseMessage(NettyApplicationCall call, Object lastMessage, final ChannelFuture lastFuture) {
        ChannelFuture channelFutureWrite;
        final boolean z = call.isContextCloseRequired$ktor_server_netty() && (!call.getRequest().getKeepAlive() || NettyHttpResponsePipelineKt.isUpgradeResponse(call.getResponse()));
        if (lastMessage != null) {
            channelFutureWrite = this.context.write(lastMessage);
            isDataNotFlushed$FU.compareAndSet(this, 0, 1);
        } else {
            channelFutureWrite = null;
        }
        this.httpHandlerState.onLastResponseMessage$ktor_server_netty(this.context);
        call.getFinishedEvent$ktor_server_netty().setSuccess();
        if (channelFutureWrite != null) {
            channelFutureWrite.addListener(new GenericFutureListener() { // from class: hwm
                @Override // io.netty.util.concurrent.GenericFutureListener
                public final void operationComplete(Future future) {
                    NettyHttpResponsePipeline.handleLastResponseMessage$lambda$4(z, this, lastFuture, future);
                }
            });
        }
        if (z) {
            close(lastFuture);
        } else {
            scheduleFlush();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleLastResponseMessage$lambda$4(boolean z, NettyHttpResponsePipeline nettyHttpResponsePipeline, ChannelFuture channelFuture, Future future) {
        if (z) {
            nettyHttpResponsePipeline.close(channelFuture);
        }
    }

    private final void handleRequestMessage(NettyApplicationCall call) {
        int i;
        int i2;
        Object responseMessage = call.getResponse().getResponseMessage();
        NettyApplicationResponse response = call.getResponse();
        ChannelFuture channelFutureRespondWithUpgrade = NettyHttpResponsePipelineKt.isUpgradeResponse(response) ? respondWithUpgrade(call, responseMessage) : respondWithHeader(responseMessage);
        if (responseMessage instanceof FullHttpResponse) {
            handleLastResponseMessage(call, null, channelFutureRespondWithUpgrade);
            return;
        }
        boolean z = responseMessage instanceof Http2HeadersFrame;
        if (z && ((Http2HeadersFrame) responseMessage).isEndStream()) {
            handleLastResponseMessage(call, null, channelFutureRespondWithUpgrade);
            return;
        }
        if (response.getResponseChannel() == ByteReadChannel.INSTANCE.getEmpty()) {
            i2 = 0;
        } else {
            if (!(responseMessage instanceof HttpResponse)) {
                if (z) {
                    i2 = ((Http2HeadersFrame) responseMessage).headers().getInt(HttpHeaders.CONTENT_LENGTH, -1);
                } else {
                    i = -1;
                }
                EventExecutor eventExecutorExecutor = this.context.executor();
                eventExecutorExecutor.getClass();
                ln1.e0(this, new m0b(eventExecutorExecutor), yo6.UNDISPATCHED, new AnonymousClass1(call, response, i, channelFutureRespondWithUpgrade, null));
            }
            i2 = ((HttpResponse) responseMessage).headers().getInt("Content-Length", -1);
        }
        i = i2;
        EventExecutor eventExecutorExecutor2 = this.context.executor();
        eventExecutorExecutor2.getClass();
        ln1.e0(this, new m0b(eventExecutorExecutor2), yo6.UNDISPATCHED, new AnonymousClass1(call, response, i, channelFutureRespondWithUpgrade, null));
    }

    private final boolean isHeaderFlushNeeded() {
        return this.httpHandlerState.isChannelReadCompleted$internal != 0 && this.httpHandlerState.isCurrentRequestFullyRead$internal == 0 && this.httpHandlerState.activeRequests$internal == 1;
    }

    private final void processElement(NettyApplicationCall call) {
        setOnResponseReadyHandler(call, new nam(this, call, (byte) 15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit processElement$lambda$1(NettyHttpResponsePipeline nettyHttpResponsePipeline, NettyApplicationCall nettyApplicationCall) {
        try {
            nettyHttpResponsePipeline.handleRequestMessage(nettyApplicationCall);
        } catch (Throwable th) {
            try {
                nettyHttpResponsePipeline.respondWithFailure(nettyApplicationCall, th);
            } finally {
                nettyApplicationCall.getResponseWriteJob().a(null);
            }
        }
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object respondBodyWithFlushOnLimit(NettyApplicationCall nettyApplicationCall, NettyApplicationResponse nettyApplicationResponse, ChannelFuture channelFuture, Continuation<? super Unit> continuation) {
        Object objRespondWithBigBody = respondWithBigBody(nettyApplicationCall, nettyApplicationResponse, channelFuture, new gwm((byte) 0), continuation);
        return objRespondWithBigBody == vo6.COROUTINE_SUSPENDED ? objRespondWithBigBody : Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean respondBodyWithFlushOnLimit$lambda$7(ByteReadChannel byteReadChannel, int i) {
        byteReadChannel.getClass();
        return i >= 65536;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object respondBodyWithFlushOnLimitOrEmptyChannel(NettyApplicationCall nettyApplicationCall, NettyApplicationResponse nettyApplicationResponse, ChannelFuture channelFuture, Continuation<? super Unit> continuation) {
        Object objRespondWithBigBody = respondWithBigBody(nettyApplicationCall, nettyApplicationResponse, channelFuture, new gwm((byte) 1), continuation);
        return objRespondWithBigBody == vo6.COROUTINE_SUSPENDED ? objRespondWithBigBody : Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean respondBodyWithFlushOnLimitOrEmptyChannel$lambda$8(ByteReadChannel byteReadChannel, int i) {
        byteReadChannel.getClass();
        return i >= 65536 || ByteReadChannelOperationsKt.getAvailableForRead(byteReadChannel) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x00be  */
    /* JADX WARN: Code duplicated, block: B:23:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:54:0x018a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0196  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [io.ktor.server.netty.cio.NettyHttpResponsePipeline, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5, types: [io.ktor.server.netty.NettyApplicationCall] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [io.ktor.server.netty.NettyApplicationCall, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [boolean] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x01c5 -> B:61:0x01c6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x01d0 -> B:19:0x00b8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object respondWithBigBody(io.ktor.server.netty.NettyApplicationCall r19, io.ktor.server.netty.NettyApplicationResponse r20, io.netty.channel.ChannelFuture r21, io.ktor.server.netty.cio.ShouldFlush r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            Method dump skipped, instruction units count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.netty.cio.NettyHttpResponsePipeline.respondWithBigBody(io.ktor.server.netty.NettyApplicationCall, io.ktor.server.netty.NettyApplicationResponse, io.netty.channel.ChannelFuture, io.ktor.server.netty.cio.ShouldFlush, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006b, code lost:
    
        if (r6 == r1) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object respondWithBodyAndTrailerMessage(io.ktor.server.netty.NettyApplicationCall r7, io.ktor.server.netty.NettyApplicationResponse r8, int r9, io.netty.channel.ChannelFuture r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
        /*
            r6 = this;
            boolean r0 = r11 instanceof io.ktor.server.netty.cio.NettyHttpResponsePipeline.C04311
            if (r0 == 0) goto L13
            r0 = r11
            io.ktor.server.netty.cio.NettyHttpResponsePipeline$respondWithBodyAndTrailerMessage$1 r0 = (io.ktor.server.netty.cio.NettyHttpResponsePipeline.C04311) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.server.netty.cio.NettyHttpResponsePipeline$respondWithBodyAndTrailerMessage$1 r0 = new io.ktor.server.netty.cio.NettyHttpResponsePipeline$respondWithBodyAndTrailerMessage$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3a
            if (r2 == r5) goto L29
            if (r2 == r4) goto L29
            if (r2 != r3) goto L33
        L29:
            java.lang.Object r7 = r0.L$0
            io.ktor.server.netty.NettyApplicationCall r7 = (io.ktor.server.netty.NettyApplicationCall) r7
            defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L31
            goto L71
        L31:
            r8 = move-exception
            goto L6e
        L33:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L3a:
            defpackage.hzg.W(r11)
            if (r9 != 0) goto L43
            r6.respondWithEmptyBody(r7, r10)     // Catch: java.lang.Throwable -> L31
            goto L71
        L43:
            if (r5 > r9) goto L55
            r11 = 65537(0x10001, float:9.1837E-41)
            if (r9 >= r11) goto L55
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L31
            r0.label = r5     // Catch: java.lang.Throwable -> L31
            java.lang.Object r6 = r6.respondWithSmallBody(r7, r8, r9, r0)     // Catch: java.lang.Throwable -> L31
            if (r6 != r1) goto L71
            goto L6d
        L55:
            r11 = -1
            if (r9 != r11) goto L63
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L31
            r0.label = r4     // Catch: java.lang.Throwable -> L31
            java.lang.Object r6 = r6.respondBodyWithFlushOnLimitOrEmptyChannel(r7, r8, r10, r0)     // Catch: java.lang.Throwable -> L31
            if (r6 != r1) goto L71
            goto L6d
        L63:
            r0.L$0 = r7     // Catch: java.lang.Throwable -> L31
            r0.label = r3     // Catch: java.lang.Throwable -> L31
            java.lang.Object r6 = r6.respondBodyWithFlushOnLimit(r7, r8, r10, r0)     // Catch: java.lang.Throwable -> L31
            if (r6 != r1) goto L71
        L6d:
            return r1
        L6e:
            r6.respondWithFailure(r7, r8)
        L71:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.netty.cio.NettyHttpResponsePipeline.respondWithBodyAndTrailerMessage(io.ktor.server.netty.NettyApplicationCall, io.ktor.server.netty.NettyApplicationResponse, int, io.netty.channel.ChannelFuture, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void respondWithEmptyBody(NettyApplicationCall call, ChannelFuture lastFuture) {
        handleLastResponseMessage(call, call.prepareEndOfStreamMessage$ktor_server_netty(false), lastFuture);
    }

    private final void respondWithFailure(NettyApplicationCall call, Throwable actualException) {
        if ((actualException instanceof IOException) && !(actualException instanceof ChannelIOException)) {
            actualException = new ChannelWriteException(null, actualException, 1, null);
        }
        flushIfNeeded$ktor_server_netty();
        call.getResponse().getResponseChannel().cancel(actualException);
        call.getResponseWriteJob().a(null);
        call.getResponse().cancel();
        call.dispose$ktor_server_netty();
        call.getFinishedEvent$ktor_server_netty().setFailure(actualException);
        this.context.close();
    }

    private final ChannelFuture respondWithHeader(Object responseMessage) {
        boolean zIsHeaderFlushNeeded = isHeaderFlushNeeded();
        ChannelHandlerContext channelHandlerContext = this.context;
        if (zIsHeaderFlushNeeded) {
            ChannelFuture channelFutureWriteAndFlush = channelHandlerContext.writeAndFlush(responseMessage);
            isDataNotFlushed$FU.compareAndSet(this, 1, 0);
            channelFutureWriteAndFlush.getClass();
            return channelFutureWriteAndFlush;
        }
        ChannelFuture channelFutureWrite = channelHandlerContext.write(responseMessage);
        isDataNotFlushed$FU.compareAndSet(this, 0, 1);
        channelFutureWrite.getClass();
        return channelFutureWrite;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object respondWithSmallBody(NettyApplicationCall nettyApplicationCall, NettyApplicationResponse nettyApplicationResponse, int i, Continuation<? super Unit> continuation) {
        C04321 c04321;
        NettyApplicationCall nettyApplicationCall2;
        NettyApplicationResponse nettyApplicationResponse2;
        ByteBuf byteBuf;
        int i2;
        if (continuation instanceof C04321) {
            c04321 = (C04321) continuation;
            int i3 = c04321.label;
            if ((i3 & Level.ALL_INT) != 0) {
                c04321.label = i3 - Level.ALL_INT;
            } else {
                c04321 = new C04321(continuation);
            }
        } else {
            c04321 = new C04321(continuation);
        }
        Object obj = c04321.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = c04321.label;
        if (i4 == 0) {
            hzg.W(obj);
            ByteBuf byteBufBuffer = this.context.alloc().buffer(i);
            ByteReadChannel responseChannel$ktor_server_netty = nettyApplicationResponse.getResponseChannel();
            int iWriterIndex = byteBufBuffer.writerIndex();
            ByteBuffer byteBufferNioBuffer = byteBufBuffer.nioBuffer(iWriterIndex, byteBufBuffer.writableBytes());
            byteBufferNioBuffer.getClass();
            c04321.L$0 = nettyApplicationCall;
            c04321.L$1 = nettyApplicationResponse;
            c04321.L$2 = byteBufBuffer;
            c04321.I$0 = i;
            c04321.I$1 = iWriterIndex;
            c04321.label = 1;
            if (ByteReadChannelOperations_jvmKt.readFully(responseChannel$ktor_server_netty, byteBufferNioBuffer, c04321) == vo6Var) {
                return vo6Var;
            }
            nettyApplicationCall2 = nettyApplicationCall;
            nettyApplicationResponse2 = nettyApplicationResponse;
            byteBuf = byteBufBuffer;
            i2 = iWriterIndex;
        } else {
            if (i4 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = c04321.I$1;
            i = c04321.I$0;
            byteBuf = (ByteBuf) c04321.L$2;
            nettyApplicationResponse2 = (NettyApplicationResponse) c04321.L$1;
            nettyApplicationCall2 = (NettyApplicationCall) c04321.L$0;
            hzg.W(obj);
        }
        byteBuf.writerIndex(i2 + i);
        ChannelFuture channelFutureWrite = this.context.write(nettyApplicationCall2.prepareMessage$ktor_server_netty(byteBuf, true));
        isDataNotFlushed$FU.compareAndSet(this, 0, 1);
        Object objPrepareTrailerMessage$ktor_server_netty = nettyApplicationResponse2.prepareTrailerMessage$ktor_server_netty();
        if (objPrepareTrailerMessage$ktor_server_netty == null) {
            objPrepareTrailerMessage$ktor_server_netty = nettyApplicationCall2.prepareEndOfStreamMessage$ktor_server_netty(true);
        }
        channelFutureWrite.getClass();
        handleLastResponseMessage(nettyApplicationCall2, objPrepareTrailerMessage$ktor_server_netty, channelFutureWrite);
        return Unit.a;
    }

    private final ChannelFuture respondWithUpgrade(NettyApplicationCall call, Object responseMessage) {
        ChannelFuture channelFutureWrite = this.context.write(responseMessage);
        call.upgrade$ktor_server_netty(this.context);
        call.setByteBufferContent$ktor_server_netty(true);
        this.context.flush();
        isDataNotFlushed$FU.compareAndSet(this, 1, 0);
        channelFutureWrite.getClass();
        return channelFutureWrite;
    }

    private final void scheduleFlush() {
        this.context.executor().execute(new vke(this, HttpConstants.CR));
    }

    private final void setOnResponseReadyHandler(NettyApplicationCall call, Function0<Unit> block) {
        call.getResponse().getResponseReady().addListener((GenericFutureListener<? extends Future<? super Void>>) new ewm(call, this, block, (byte) 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnResponseReadyHandler$lambda$3(final NettyApplicationCall nettyApplicationCall, final NettyHttpResponsePipeline nettyHttpResponsePipeline, final Function0 function0, final Future future) {
        nettyApplicationCall.getPreviousCallFinished$ktor_server_netty().addListener(new GenericFutureListener() { // from class: fwm
            @Override // io.netty.util.concurrent.GenericFutureListener
            public final void operationComplete(Future future2) {
                NettyHttpResponsePipeline.setOnResponseReadyHandler$lambda$3$lambda$2(nettyHttpResponsePipeline, nettyApplicationCall, future, function0, future2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnResponseReadyHandler$lambda$3$lambda$2(NettyHttpResponsePipeline nettyHttpResponsePipeline, NettyApplicationCall nettyApplicationCall, Future future, Function0 function0, Future future2) {
        if (!future2.isSuccess()) {
            Throwable thCause = future2.cause();
            thCause.getClass();
            nettyHttpResponsePipeline.respondWithFailure(nettyApplicationCall, thCause);
        } else {
            if (future.isSuccess()) {
                function0.invoke();
                return;
            }
            Throwable thCause2 = future.cause();
            thCause2.getClass();
            nettyHttpResponsePipeline.respondWithFailure(nettyApplicationCall, thCause2);
        }
    }

    public final void close(ChannelFuture lastFuture) {
        lastFuture.getClass();
        this.context.flush();
        isDataNotFlushed$FU.compareAndSet(this, 1, 0);
        lastFuture.addListener((GenericFutureListener<? extends Future<? super Void>>) new dwm(this, (byte) 1));
    }

    public final void flushIfNeeded$ktor_server_netty() {
        if (this.isDataNotFlushed == 0 || this.httpHandlerState.isChannelReadCompleted$internal == 0 || this.httpHandlerState.activeRequests$internal != 0) {
            return;
        }
        this.context.flush();
        isDataNotFlushed$FU.compareAndSet(this, 1, 0);
    }

    @Override // defpackage.to6
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    public final void processResponse$ktor_server_netty(NettyApplicationCall call) {
        call.getClass();
        call.setPreviousCallFinished$ktor_server_netty(this.previousCallHandled);
        call.setFinishedEvent$ktor_server_netty(this.context.newPromise());
        this.previousCallHandled = call.getFinishedEvent$ktor_server_netty();
        processElement(call);
    }
}
