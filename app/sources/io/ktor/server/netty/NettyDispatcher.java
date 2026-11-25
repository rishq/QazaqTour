package io.ktor.server.netty;

import ch.qos.logback.core.CoreConstants;
import defpackage.ect;
import defpackage.fct;
import defpackage.gct;
import defpackage.io6;
import io.netty.channel.ChannelHandlerContext;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.a;
import kotlin.coroutines.g;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u000f\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u000b\u001a\u00060\tj\u0002`\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lio/ktor/server/netty/NettyDispatcher;", "Lio6;", "<init>", "()V", "Lkotlin/coroutines/CoroutineContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "isDispatchNeeded", "(Lkotlin/coroutines/CoroutineContext;)Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "dispatch", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "CurrentContext", "CurrentContextKey", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NettyDispatcher extends io6 {
    public static final NettyDispatcher INSTANCE = new NettyDispatcher();

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/ktor/server/netty/NettyDispatcher$CurrentContext;", "Lkotlin/coroutines/a;", "Lio/netty/channel/ChannelHandlerContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Lio/netty/channel/ChannelHandlerContext;)V", "Lio/netty/channel/ChannelHandlerContext;", "getContext", "()Lio/netty/channel/ChannelHandlerContext;", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CurrentContext extends a {
        private final ChannelHandlerContext context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CurrentContext(ChannelHandlerContext channelHandlerContext) {
            super(CurrentContextKey.INSTANCE);
            channelHandlerContext.getClass();
            this.context = channelHandlerContext;
        }

        public final ChannelHandlerContext getContext() {
            return this.context;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/server/netty/NettyDispatcher$CurrentContextKey;", "Lkotlin/coroutines/g;", "Lio/ktor/server/netty/NettyDispatcher$CurrentContext;", "<init>", "()V", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CurrentContextKey implements g {
        public static final CurrentContextKey INSTANCE = new CurrentContextKey();

        private CurrentContextKey() {
        }
    }

    private NettyDispatcher() {
    }

    @Override // defpackage.io6
    public void dispatch(CoroutineContext context, Runnable block) {
        Object fctVar;
        context.getClass();
        block.getClass();
        CoroutineContext.Element element = context.get(CurrentContextKey.INSTANCE);
        element.getClass();
        ChannelHandlerContext context2 = ((CurrentContext) element).getContext();
        try {
            ect ectVar = gct.c;
            context2.executor().execute(block);
            fctVar = Unit.a;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            CIOKt.LOG.error("Failed to dispatch", gct.b(fctVar));
        }
    }

    @Override // defpackage.io6
    public boolean isDispatchNeeded(CoroutineContext context) {
        context.getClass();
        CoroutineContext.Element element = context.get(CurrentContextKey.INSTANCE);
        element.getClass();
        return !((CurrentContext) element).getContext().executor().inEventLoop();
    }
}
