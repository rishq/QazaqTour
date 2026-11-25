package io.ktor.server.netty;

import ch.qos.logback.core.CoreConstants;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.m7h;
import defpackage.oo6;
import defpackage.pf8;
import defpackage.to6;
import defpackage.vo6;
import defpackage.yo6;
import io.ktor.http.HttpStatusCode;
import io.ktor.server.application.ApplicationKt;
import io.ktor.server.application.PipelineCall;
import io.ktor.server.engine.EnginePipeline;
import io.ktor.server.netty.http1.NettyHttp1ApplicationCall;
import io.ktor.server.response.ResponseHeaders;
import io.ktor.utils.io.ByteReadChannel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.handler.timeout.ReadTimeoutException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001(B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010$\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lio/ktor/server/netty/NettyApplicationCallHandler;", "Lio/netty/channel/ChannelInboundHandlerAdapter;", "Lto6;", "Lkotlin/coroutines/CoroutineContext;", "userCoroutineContext", "Lio/ktor/server/engine/EnginePipeline;", "enginePipeline", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lio/ktor/server/engine/EnginePipeline;)V", "Lio/netty/channel/ChannelHandlerContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lio/ktor/server/application/PipelineCall;", "call", "", "handleRequest", "(Lio/netty/channel/ChannelHandlerContext;Lio/ktor/server/application/PipelineCall;)V", "ctx", "respond408RequestTimeout", "(Lio/netty/channel/ChannelHandlerContext;)V", "Lio/ktor/server/netty/http1/NettyHttp1ApplicationCall;", "respondError400BadRequest", "(Lio/ktor/server/netty/http1/NettyHttp1ApplicationCall;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logCause", "(Lio/ktor/server/netty/http1/NettyHttp1ApplicationCall;)V", "", "msg", "channelRead", "(Lio/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V", "", "cause", "exceptionCaught", "(Lio/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V", "Lio/ktor/server/engine/EnginePipeline;", "Lm7h;", "currentJob", "Lm7h;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Companion", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NettyApplicationCallHandler extends ChannelInboundHandlerAdapter implements to6 {
    private final CoroutineContext coroutineContext;
    private m7h currentJob;
    private final EnginePipeline enginePipeline;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final oo6 CallHandlerCoroutineName = new oo6("call-handler");

    /* JADX INFO: renamed from: io.ktor.server.netty.NettyApplicationCallHandler$handleRequest$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.server.netty.NettyApplicationCallHandler$handleRequest$1", f = "NettyApplicationCallHandler.kt", l = {44, 140, 51}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        final /* synthetic */ PipelineCall $call;
        int label;
        final /* synthetic */ NettyApplicationCallHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PipelineCall pipelineCall, NettyApplicationCallHandler nettyApplicationCallHandler, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$call = pipelineCall;
            this.this$0 = nettyApplicationCallHandler;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$call, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
        
            if (r7.respondError400BadRequest(r1, r6) == r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
        
            if (r6 == r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
        
            if (io.ktor.server.engine.DefaultEnginePipelineKt.handleFailure(r1, r7, r6) == r0) goto L27;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v8 */
        @Override // defpackage.x23
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
                int r1 = r6.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L21
                if (r1 == r4) goto L1d
                if (r1 == r3) goto L17
                if (r1 != r2) goto L10
                goto L1d
            L10:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.k530.f(r6)
                r6 = 0
                return r6
            L17:
                defpackage.hzg.W(r7)     // Catch: java.lang.Throwable -> L1b
                goto L67
            L1b:
                r7 = move-exception
                goto L5c
            L1d:
                defpackage.hzg.W(r7)
                goto L67
            L21:
                defpackage.hzg.W(r7)
                io.ktor.server.application.PipelineCall r7 = r6.$call
                boolean r1 = r7 instanceof io.ktor.server.netty.http1.NettyHttp1ApplicationCall
                if (r1 == 0) goto L45
                io.ktor.server.netty.http1.NettyHttp1ApplicationCall r7 = (io.ktor.server.netty.http1.NettyHttp1ApplicationCall) r7
                io.ktor.server.netty.http1.NettyHttp1ApplicationRequest r7 = r7.getRequest()
                boolean r7 = io.ktor.server.netty.NettyApplicationCallHandlerKt.isValid(r7)
                if (r7 != 0) goto L45
                io.ktor.server.netty.NettyApplicationCallHandler r7 = r6.this$0
                io.ktor.server.application.PipelineCall r1 = r6.$call
                io.ktor.server.netty.http1.NettyHttp1ApplicationCall r1 = (io.ktor.server.netty.http1.NettyHttp1ApplicationCall) r1
                r6.label = r4
                java.lang.Object r6 = io.ktor.server.netty.NettyApplicationCallHandler.access$respondError400BadRequest(r7, r1, r6)
                if (r6 != r0) goto L67
                goto L66
            L45:
                io.ktor.server.netty.NettyApplicationCallHandler r7 = r6.this$0     // Catch: java.lang.Throwable -> L1b
                io.ktor.server.engine.EnginePipeline r7 = io.ktor.server.netty.NettyApplicationCallHandler.access$getEnginePipeline$p(r7)     // Catch: java.lang.Throwable -> L1b
                io.ktor.server.application.PipelineCall r1 = r6.$call     // Catch: java.lang.Throwable -> L1b
                io.ktor.server.netty.NettyApplicationCallHandler$handleRequest$1$invokeSuspend$$inlined$execute$1 r4 = new io.ktor.server.netty.NettyApplicationCallHandler$handleRequest$1$invokeSuspend$$inlined$execute$1     // Catch: java.lang.Throwable -> L1b
                r5 = 0
                r4.<init>(r7, r1, r5)     // Catch: java.lang.Throwable -> L1b
                r6.label = r3     // Catch: java.lang.Throwable -> L1b
                java.lang.Object r6 = io.ktor.util.debug.ContextUtilsKt.initContextInDebugMode(r4, r6)     // Catch: java.lang.Throwable -> L1b
                if (r6 != r0) goto L67
                goto L66
            L5c:
                io.ktor.server.application.PipelineCall r1 = r6.$call
                r6.label = r2
                java.lang.Object r6 = io.ktor.server.engine.DefaultEnginePipelineKt.handleFailure(r1, r7, r6)
                if (r6 != r0) goto L67
            L66:
                return r0
            L67:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.netty.NettyApplicationCallHandler.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public NettyApplicationCallHandler(CoroutineContext coroutineContext, EnginePipeline enginePipeline) {
        coroutineContext.getClass();
        enginePipeline.getClass();
        this.enginePipeline = enginePipeline;
        this.coroutineContext = coroutineContext;
    }

    private final void handleRequest(ChannelHandlerContext context, PipelineCall call) {
        this.currentJob = ln1.e0(this, CallHandlerCoroutineName.plus(new NettyDispatcher.CurrentContext(context)), yo6.UNDISPATCHED, new AnonymousClass1(call, this, null));
    }

    private final void logCause(NettyHttp1ApplicationCall call) {
        DecoderResult decoderResult;
        Throwable thCause;
        if (!ApplicationKt.getLog(call.getApplication()).isTraceEnabled() || (decoderResult = call.getRequest().getHttpRequest().decoderResult()) == null || (thCause = decoderResult.cause()) == null) {
            return;
        }
        ApplicationKt.getLog(call.getApplication()).trace("Failed to decode request", thCause);
    }

    private final void respond408RequestTimeout(ChannelHandlerContext ctx) {
        DefaultFullHttpResponse defaultFullHttpResponse = new DefaultFullHttpResponse(HttpVersion.HTTP_1_1, HttpResponseStatus.REQUEST_TIMEOUT);
        HttpHeaders httpHeadersHeaders = defaultFullHttpResponse.headers();
        io.ktor.http.HttpHeaders httpHeaders = io.ktor.http.HttpHeaders.INSTANCE;
        httpHeadersHeaders.add(httpHeaders.getContentLength(), (Object) "0");
        defaultFullHttpResponse.headers().add(httpHeaders.getConnection(), (Object) "close");
        ctx.writeAndFlush(defaultFullHttpResponse);
        ctx.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object respondError400BadRequest(NettyHttp1ApplicationCall nettyHttp1ApplicationCall, Continuation<? super Unit> continuation) {
        logCause(nettyHttp1ApplicationCall);
        nettyHttp1ApplicationCall.getResponse().status(HttpStatusCode.INSTANCE.getBadRequest());
        ResponseHeaders headers = nettyHttp1ApplicationCall.getResponse().getHeaders();
        io.ktor.http.HttpHeaders httpHeaders = io.ktor.http.HttpHeaders.INSTANCE;
        headers.append(httpHeaders.getContentLength(), "0", false);
        nettyHttp1ApplicationCall.getResponse().getHeaders().append(httpHeaders.getConnection(), "close", false);
        nettyHttp1ApplicationCall.getResponse().sendResponse$ktor_server_netty(false, ByteReadChannel.INSTANCE.getEmpty());
        Object objFinish$ktor_server_netty = nettyHttp1ApplicationCall.finish$ktor_server_netty(continuation);
        return objFinish$ktor_server_netty == vo6.COROUTINE_SUSPENDED ? objFinish$ktor_server_netty : Unit.a;
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelRead(ChannelHandlerContext ctx, Object msg) {
        ctx.getClass();
        msg.getClass();
        if (msg instanceof PipelineCall) {
            handleRequest(ctx, (PipelineCall) msg);
        } else {
            ctx.fireChannelRead(msg);
        }
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler, io.netty.channel.ChannelInboundHandler
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        ctx.getClass();
        cause.getClass();
        if (!(cause instanceof ReadTimeoutException)) {
            ctx.fireExceptionCaught(cause);
            return;
        }
        m7h m7hVar = this.currentJob;
        if (m7hVar == null) {
            ctx.fireExceptionCaught(cause);
            return;
        }
        respond408RequestTimeout(ctx);
        CancellationException cancellationException = new CancellationException(cause.toString());
        cancellationException.initCause(cause);
        m7hVar.a(cancellationException);
        Unit unit = Unit.a;
    }

    @Override // defpackage.to6
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/ktor/server/netty/NettyApplicationCallHandler$Companion;", "", "<init>", "()V", "Loo6;", "CallHandlerCoroutineName", "Loo6;", "getCallHandlerCoroutineName$ktor_server_netty", "()Loo6;", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final oo6 getCallHandlerCoroutineName$ktor_server_netty() {
            return NettyApplicationCallHandler.CallHandlerCoroutineName;
        }

        private Companion() {
        }
    }
}
