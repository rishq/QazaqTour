package io.ktor.server.netty;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import defpackage.cn3;
import defpackage.hzg;
import defpackage.k530;
import defpackage.m7h;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.yk6;
import io.ktor.http.ContentType;
import io.ktor.server.application.Application;
import io.ktor.server.engine.BaseApplicationCall;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.ReferenceCountUtil;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0017\u001a\u00020\u0012H\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0004H\u0010¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010!\u001a\u00020\u0012H ¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010#\u001a\u00020\nH\u0080@¢\u0006\u0004\b\"\u0010\fJ\u000f\u0010%\u001a\u00020\nH\u0000¢\u0006\u0004\b$\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\"\u0010+\u001a\u00020*8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00101\u001a\u00020*8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b1\u0010,\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R\u0017\u00105\u001a\u0002048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\"\u00109\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010 \"\u0004\b<\u0010=R\u0014\u0010A\u001a\u00020>8&X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8&X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lio/ktor/server/netty/NettyApplicationCall;", "Lio/ktor/server/engine/BaseApplicationCall;", "Lio/ktor/server/application/Application;", ContentType.Application.TYPE, "Lio/netty/channel/ChannelHandlerContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "requestMessage", "<init>", "(Lio/ktor/server/application/Application;Lio/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V", "", "finishSuspend", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finishComplete", "()V", "releaseRequestMessage", "Lio/netty/buffer/ByteBuf;", "buf", "", "isLastContent", "prepareMessage$ktor_server_netty", "(Lio/netty/buffer/ByteBuf;Z)Ljava/lang/Object;", "prepareMessage", "lastTransformed", "prepareEndOfStreamMessage$ktor_server_netty", "(Z)Ljava/lang/Object;", "prepareEndOfStreamMessage", "dst", "upgrade$ktor_server_netty", "(Lio/netty/channel/ChannelHandlerContext;)V", "upgrade", "isContextCloseRequired$ktor_server_netty", "()Z", "isContextCloseRequired", "finish$ktor_server_netty", "finish", "dispose$ktor_server_netty", "dispose", "Lio/netty/channel/ChannelHandlerContext;", "getContext", "()Lio/netty/channel/ChannelHandlerContext;", "Ljava/lang/Object;", "Lio/netty/channel/ChannelPromise;", "previousCallFinished", "Lio/netty/channel/ChannelPromise;", "getPreviousCallFinished$ktor_server_netty", "()Lio/netty/channel/ChannelPromise;", "setPreviousCallFinished$ktor_server_netty", "(Lio/netty/channel/ChannelPromise;)V", "finishedEvent", "getFinishedEvent$ktor_server_netty", "setFinishedEvent$ktor_server_netty", "Lm7h;", "responseWriteJob", "Lm7h;", "getResponseWriteJob", "()Lm7h;", "isByteBufferContent", "Z", "isByteBufferContent$ktor_server_netty", "setByteBufferContent$ktor_server_netty", "(Z)V", "Lio/ktor/server/netty/NettyApplicationRequest;", "getRequest", "()Lio/ktor/server/netty/NettyApplicationRequest;", "request", "Lio/ktor/server/netty/NettyApplicationResponse;", "getResponse", "()Lio/ktor/server/netty/NettyApplicationResponse;", "response", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class NettyApplicationCall extends BaseApplicationCall {
    private static final /* synthetic */ AtomicIntegerFieldUpdater messageReleased$FU = AtomicIntegerFieldUpdater.newUpdater(NettyApplicationCall.class, "messageReleased");
    private final ChannelHandlerContext context;
    public ChannelPromise finishedEvent;
    private boolean isByteBufferContent;
    private volatile /* synthetic */ int messageReleased;
    public ChannelPromise previousCallFinished;
    private final Object requestMessage;
    private final m7h responseWriteJob;

    /* JADX INFO: renamed from: io.ktor.server.netty.NettyApplicationCall$finishSuspend$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.server.netty.NettyApplicationCall", f = "NettyApplicationCall.kt", l = {83}, m = "finishSuspend")
    public static final class AnonymousClass1 extends yk6 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return NettyApplicationCall.this.finishSuspend(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NettyApplicationCall(Application application, ChannelHandlerContext channelHandlerContext, Object obj) {
        super(application);
        application.getClass();
        channelHandlerContext.getClass();
        obj.getClass();
        this.context = channelHandlerContext;
        this.requestMessage = obj;
        this.responseWriteJob = cn3.h();
        this.messageReleased = 0;
    }

    private final void finishComplete() {
        this.responseWriteJob.a(null);
        getRequest().close();
        releaseRequestMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [io.ktor.server.netty.NettyApplicationCall] */
    /* JADX WARN: Type inference failed for: r4v1, types: [io.ktor.server.netty.NettyApplicationCall] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, kotlin.Unit] */
    public final Object finishSuspend(Continuation<? super Unit> continuation) {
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
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                m7h m7hVar = this.responseWriteJob;
                anonymousClass1.label = 1;
                if (m7hVar.w(anonymousClass1) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            finishComplete();
            this = Unit.a;
            return this;
        } catch (Throwable th) {
            this.finishComplete();
            throw th;
        }
    }

    private final void releaseRequestMessage() {
        if (messageReleased$FU.compareAndSet(this, 0, 1)) {
            ReferenceCountUtil.release(this.requestMessage);
        }
    }

    public final void dispose$ktor_server_netty() {
        getResponse().close$ktor_server_netty();
        getRequest().close();
        releaseRequestMessage();
    }

    public final Object finish$ktor_server_netty(Continuation<? super Unit> continuation) {
        try {
            getResponse().ensureResponseSent$ktor_server_netty();
            if (this.responseWriteJob.isCompleted()) {
                finishComplete();
                return Unit.a;
            }
            Object objFinishSuspend = finishSuspend(continuation);
            return objFinishSuspend == vo6.COROUTINE_SUSPENDED ? objFinishSuspend : Unit.a;
        } catch (Throwable th) {
            getFinishedEvent$ktor_server_netty().setFailure(th);
            finishComplete();
            throw th;
        }
    }

    public final ChannelHandlerContext getContext() {
        return this.context;
    }

    @Override // io.ktor.server.engine.BaseApplicationCall, io.ktor.server.application.PipelineCall, io.ktor.server.application.ApplicationCall, defpackage.to6
    public abstract /* synthetic */ CoroutineContext getCoroutineContext();

    public final ChannelPromise getFinishedEvent$ktor_server_netty() {
        ChannelPromise channelPromise = this.finishedEvent;
        if (channelPromise != null) {
            return channelPromise;
        }
        Intrinsics.l("finishedEvent");
        throw null;
    }

    public final ChannelPromise getPreviousCallFinished$ktor_server_netty() {
        ChannelPromise channelPromise = this.previousCallFinished;
        if (channelPromise != null) {
            return channelPromise;
        }
        Intrinsics.l("previousCallFinished");
        throw null;
    }

    @Override // io.ktor.server.engine.BaseApplicationCall, io.ktor.server.application.PipelineCall, io.ktor.server.application.ApplicationCall
    public abstract NettyApplicationRequest getRequest();

    @Override // io.ktor.server.engine.BaseApplicationCall, io.ktor.server.application.PipelineCall, io.ktor.server.application.ApplicationCall
    public abstract NettyApplicationResponse getResponse();

    public final m7h getResponseWriteJob() {
        return this.responseWriteJob;
    }

    /* JADX INFO: renamed from: isByteBufferContent$ktor_server_netty, reason: from getter */
    public final boolean getIsByteBufferContent() {
        return this.isByteBufferContent;
    }

    public abstract boolean isContextCloseRequired$ktor_server_netty();

    public Object prepareEndOfStreamMessage$ktor_server_netty(boolean lastTransformed) {
        return null;
    }

    public Object prepareMessage$ktor_server_netty(ByteBuf buf, boolean isLastContent) {
        buf.getClass();
        return buf;
    }

    public final void setByteBufferContent$ktor_server_netty(boolean z) {
        this.isByteBufferContent = z;
    }

    public final void setFinishedEvent$ktor_server_netty(ChannelPromise channelPromise) {
        channelPromise.getClass();
        this.finishedEvent = channelPromise;
    }

    public final void setPreviousCallFinished$ktor_server_netty(ChannelPromise channelPromise) {
        channelPromise.getClass();
        this.previousCallFinished = channelPromise;
    }

    public void upgrade$ktor_server_netty(ChannelHandlerContext dst) {
        dst.getClass();
        throw new IllegalStateException("Already upgraded");
    }
}
