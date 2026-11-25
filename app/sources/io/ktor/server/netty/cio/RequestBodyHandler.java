package io.ktor.server.netty.cio;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import defpackage.ch4;
import defpackage.cn3;
import defpackage.fe5;
import defpackage.ge5;
import defpackage.hzg;
import defpackage.k530;
import defpackage.ln1;
import defpackage.m0b;
import defpackage.m7h;
import defpackage.pf8;
import defpackage.rh4;
import defpackage.sh4;
import defpackage.to6;
import defpackage.u7h;
import defpackage.ut3;
import defpackage.vo6;
import defpackage.yk6;
import defpackage.yo6;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperations_jvmKt;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.timeout.ReadTimeoutException;
import io.netty.util.ReferenceCounted;
import io.netty.util.concurrent.EventExecutor;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001?B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0010\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J \u0010\u0019\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b\"\u0010!J\r\u0010#\u001a\u00020\t¢\u0006\u0004\b#\u0010\u0016J!\u0010%\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b%\u0010&J!\u0010*\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u00032\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b,\u0010\u0006J\u0019\u0010-\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b-\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u000202018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u0007058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020;8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lio/ktor/server/netty/cio/RequestBodyHandler;", "Lio/netty/channel/ChannelInboundHandlerAdapter;", "Lto6;", "Lio/netty/channel/ChannelHandlerContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Lio/netty/channel/ChannelHandlerContext;)V", "", "token", "", "tryOfferChannelOrToken", "(Ljava/lang/Object;)V", "Lio/ktor/utils/io/ByteWriteChannel;", "current", "Lio/netty/buffer/ByteBufHolder;", "event", "processContent", "(Lio/ktor/utils/io/ByteWriteChannel;Lio/netty/buffer/ByteBufHolder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/netty/buffer/ByteBuf;", "buf", "(Lio/ktor/utils/io/ByteWriteChannel;Lio/netty/buffer/ByteBuf;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestMoreEvents", "()V", "consumeAndReleaseQueue", "dst", "copy", "(Lio/netty/buffer/ByteBuf;Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/netty/util/ReferenceCounted;", "content", "handleBytesRead", "(Lio/netty/util/ReferenceCounted;)V", "Lio/ktor/utils/io/ByteReadChannel;", "upgrade", "()Lio/ktor/utils/io/ByteReadChannel;", "newChannel", "close", "msg", "channelRead", "(Lio/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V", "ctx", "", "cause", "exceptionCaught", "(Lio/netty/channel/ChannelHandlerContext;Ljava/lang/Throwable;)V", "handlerRemoved", "handlerAdded", "Lio/netty/channel/ChannelHandlerContext;", "getContext", "()Lio/netty/channel/ChannelHandlerContext;", "Lfe5;", "", "handlerJob", "Lfe5;", "Lch4;", "queue", "Lch4;", "Lm7h;", "job", "Lm7h;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Upgrade", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RequestBodyHandler extends ChannelInboundHandlerAdapter implements to6 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater buffersInProcessingCount$FU = AtomicIntegerFieldUpdater.newUpdater(RequestBodyHandler.class, "buffersInProcessingCount");
    private volatile /* synthetic */ int buffersInProcessingCount;
    private final ChannelHandlerContext context;
    private final fe5 handlerJob;
    private final m7h job;
    private final ch4 queue;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/server/netty/cio/RequestBodyHandler$Upgrade;", "", "<init>", "()V", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Upgrade {
        public static final Upgrade INSTANCE = new Upgrade();

        private Upgrade() {
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.netty.cio.RequestBodyHandler$processContent$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.netty.cio.RequestBodyHandler", f = "RequestBodyHandler.kt", l = {134}, m = "processContent")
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
            return RequestBodyHandler.this.processContent((ByteWriteChannel) null, (ByteBufHolder) null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.server.netty.cio.RequestBodyHandler$processContent$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.netty.cio.RequestBodyHandler", f = "RequestBodyHandler.kt", l = {142}, m = "processContent")
    public static final class AnonymousClass2 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return RequestBodyHandler.this.processContent((ByteWriteChannel) null, (ByteBuf) null, this);
        }
    }

    public RequestBodyHandler(ChannelHandlerContext channelHandlerContext) {
        channelHandlerContext.getClass();
        this.context = channelHandlerContext;
        this.handlerJob = cn3.d();
        this.buffersInProcessingCount = 0;
        this.queue = ut3.I(Integer.MAX_VALUE, null, null, 6);
        EventExecutor eventExecutorExecutor = channelHandlerContext.executor();
        eventExecutorExecutor.getClass();
        this.job = ln1.e0(this, new m0b(eventExecutorExecutor), yo6.LAZY, new RequestBodyHandler$job$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void consumeAndReleaseQueue() {
        Object objB;
        while (!this.queue.isEmpty()) {
            try {
                objB = sh4.b(this.queue.n());
            } catch (Throwable unused) {
                objB = null;
            }
            if (objB == null) {
                return;
            }
            if (objB instanceof ByteChannel) {
                ((ByteChannel) objB).close();
            } else if (objB instanceof ReferenceCounted) {
                ((ReferenceCounted) objB).release();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object copy(ByteBuf byteBuf, ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation) {
        int i = byteBuf.readableBytes();
        if (i <= 0) {
            return Unit.a;
        }
        ByteBuffer byteBufferInternalNioBuffer = byteBuf.internalNioBuffer(byteBuf.readerIndex(), i);
        byteBufferInternalNioBuffer.getClass();
        Object objWriteFully = ByteWriteChannelOperations_jvmKt.writeFully(byteWriteChannel, byteBufferInternalNioBuffer, continuation);
        return objWriteFully == vo6.COROUTINE_SUSPENDED ? objWriteFully : Unit.a;
    }

    private final void handleBytesRead(ReferenceCounted content) {
        buffersInProcessingCount$FU.incrementAndGet(this);
        if (this.queue.mo44trySendJP2dKIU(content) instanceof rh4) {
            content.release();
            k530.f("Unable to process received buffer: queue offer failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object processContent(ByteWriteChannel byteWriteChannel, ByteBufHolder byteBufHolder, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Level.ALL_INT) != 0) {
                anonymousClass1.label = i - Level.ALL_INT;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                ByteBuf byteBufContent = byteBufHolder.content();
                byteBufContent.getClass();
                anonymousClass1.L$0 = byteBufHolder;
                anonymousClass1.label = 1;
                if (copy(byteBufContent, byteWriteChannel, anonymousClass1) == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                byteBufHolder = (ByteBufHolder) anonymousClass1.L$0;
                hzg.W(obj);
            }
            byteBufHolder.release();
            return Unit.a;
        } catch (Throwable th) {
            byteBufHolder.release();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestMoreEvents() {
        if (buffersInProcessingCount$FU.decrementAndGet(this) == 0) {
            this.context.read();
        }
    }

    private final void tryOfferChannelOrToken(Object token) {
        Object objMo44trySendJP2dKIU = this.queue.mo44trySendJP2dKIU(token);
        if (objMo44trySendJP2dKIU instanceof rh4) {
            if (this.queue.isClosedForSend()) {
                throw cn3.c("HTTP pipeline has been terminated.", sh4.a(objMo44trySendJP2dKIU));
            }
            StringBuilder sb = new StringBuilder("Unable to start request processing: failed to offer ");
            sb.append(token);
            boolean zIsClosedForSend = this.queue.isClosedForSend();
            sb.append(" to the HTTP pipeline queue. Queue closed: ");
            sb.append(zIsClosedForSend);
            throw new IllegalStateException(sb.toString());
        }
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelRead(ChannelHandlerContext context, Object msg) {
        context.getClass();
        if (msg instanceof ByteBufHolder) {
            handleBytesRead((ReferenceCounted) msg);
        } else if (msg instanceof ByteBuf) {
            handleBytesRead((ReferenceCounted) msg);
        } else {
            context.fireChannelRead(msg);
        }
    }

    public final void close() {
        this.queue.close(null);
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler, io.netty.channel.ChannelInboundHandler
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        cause.getClass();
        if (!(cause instanceof ReadTimeoutException)) {
            ((ge5) this.handlerJob).f0(cause);
            this.queue.close(cause);
        } else if (ctx != null) {
            ctx.fireExceptionCaught(cause);
        }
    }

    public final ChannelHandlerContext getContext() {
        return this.context;
    }

    @Override // defpackage.to6
    public CoroutineContext getCoroutineContext() {
        return this.handlerJob;
    }

    @Override // io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public void handlerAdded(ChannelHandlerContext ctx) {
        this.job.start();
    }

    @Override // io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public void handlerRemoved(ChannelHandlerContext ctx) {
        if (this.queue.close(null) && this.job.isCompleted()) {
            consumeAndReleaseQueue();
            ((u7h) this.handlerJob).a(null);
        }
    }

    public final ByteReadChannel newChannel() {
        ByteChannel byteChannel = new ByteChannel(false, 1, null);
        tryOfferChannelOrToken(byteChannel);
        return byteChannel;
    }

    public final ByteReadChannel upgrade() {
        ch4 ch4Var = this.queue;
        Upgrade upgrade = Upgrade.INSTANCE;
        Object objMo44trySendJP2dKIU = ch4Var.mo44trySendJP2dKIU(upgrade);
        if (!(objMo44trySendJP2dKIU instanceof rh4)) {
            return newChannel();
        }
        if (this.queue.isClosedForSend()) {
            throw cn3.c("HTTP pipeline has been terminated.", sh4.a(objMo44trySendJP2dKIU));
        }
        StringBuilder sb = new StringBuilder("Unable to start request processing: failed to offer ");
        sb.append(upgrade);
        boolean zIsClosedForSend = this.queue.isClosedForSend();
        sb.append(" to the HTTP pipeline queue. Queue closed: ");
        sb.append(zIsClosedForSend);
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object processContent(ByteWriteChannel byteWriteChannel, ByteBuf byteBuf, Continuation<? super Unit> continuation) {
        AnonymousClass2 anonymousClass2;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            int i = anonymousClass2.label;
            if ((i & Level.ALL_INT) != 0) {
                anonymousClass2.label = i - Level.ALL_INT;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        } else {
            anonymousClass2 = new AnonymousClass2(continuation);
        }
        Object obj = anonymousClass2.result;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass2.label;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                anonymousClass2.L$0 = byteBuf;
                anonymousClass2.label = 1;
                if (copy(byteBuf, byteWriteChannel, anonymousClass2) == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                byteBuf = (ByteBuf) anonymousClass2.L$0;
                hzg.W(obj);
            }
            byteBuf.release();
            return Unit.a;
        } catch (Throwable th) {
            byteBuf.release();
            throw th;
        }
    }
}
