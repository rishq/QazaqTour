package io.ktor.server.netty;

import com.appsflyer.AppsFlyerProperties;
import defpackage.ceh;
import defpackage.v39;
import io.ktor.http.LinkHeader;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelPromise;
import io.netty.channel.EventLoop;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.epoll.Epoll;
import io.netty.channel.epoll.EpollEventLoopGroup;
import io.netty.channel.kqueue.KQueue;
import io.netty.channel.kqueue.KQueueEventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.util.concurrent.DefaultThreadFactory;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.ScheduledFuture;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u001f\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 O2\u00020\u0001:\u0001OB\u001f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\n \t*\u0004\u0018\u00010\b0\bH\u0096\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u000f\u001a\n \t*\u0004\u0018\u00010\u000e0\u000e2\u000e\u0010\r\u001a\n \t*\u0004\u0018\u00010\f0\fH\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u000f\u001a\n \t*\u0004\u0018\u00010\u000e0\u000e2\u000e\u0010\r\u001a\n \t*\u0004\u0018\u00010\u00110\u0011H\u0096\u0001¢\u0006\u0004\b\u000f\u0010\u0012J8\u0010\u000f\u001a\n \t*\u0004\u0018\u00010\u000e0\u000e2\u000e\u0010\r\u001a\n \t*\u0004\u0018\u00010\f0\f2\u000e\u0010\u0013\u001a\n \t*\u0004\u0018\u00010\u00110\u0011H\u0097\u0001¢\u0006\u0004\b\u000f\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\u0019\u001a\u0012\u0012\u0002\b\u0003 \t*\b\u0012\u0002\b\u0003\u0018\u00010\u00180\u0018H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ@\u0010\u0019\u001a\u0012\u0012\u0002\b\u0003 \t*\b\u0012\u0002\b\u0003\u0018\u00010\u00180\u00182\u0006\u0010\r\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u001b2\u000e\u0010\u001d\u001a\n \t*\u0004\u0018\u00010\u001c0\u001cH\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u001eJ \u0010\u001f\u001a\u0012\u0012\u0002\b\u0003 \t*\b\u0012\u0002\b\u0003\u0018\u00010\u00180\u0018H\u0096\u0001¢\u0006\u0004\b\u001f\u0010\u001aJ\u0010\u0010!\u001a\u00020 H\u0097\u0001¢\u0006\u0004\b!\u0010\"J4\u0010&\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00010$0$ \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00010$0$\u0018\u00010%0#H\u0097\u0001¢\u0006\u0004\b&\u0010'J#\u0010+\u001a\u0015\u0012\f\u0012\n \t*\u0004\u0018\u00010)0)0(¢\u0006\u0002\b*H\u0096\u0003¢\u0006\u0004\b+\u0010,J0\u0010-\u001a\u0012\u0012\u0002\b\u0003 \t*\b\u0012\u0002\b\u0003\u0018\u00010\u00180\u00182\u000e\u0010\r\u001a\n \t*\u0004\u0018\u00010$0$H\u0096\u0001¢\u0006\u0004\b-\u0010.Jf\u0010-\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\u00180\u0018\"\u0010\b\u0000\u00100*\n \t*\u0004\u0018\u00010/0/2\u000e\u0010\r\u001a\n \t*\u0004\u0018\u00010$0$2\u000e\u0010\u0013\u001a\n \t*\u0004\u0018\u00018\u00008\u0000H\u0096\u0001¢\u0006\u0004\b-\u00101Jr\u0010-\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000\u0018\u00010\u00180\u0018\"\u0010\b\u0000\u00100*\n \t*\u0004\u0018\u00010/0/2*\u0010\r\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000\u0018\u00010202H\u0096\u0001¢\u0006\u0004\b-\u00103JH\u00105\u001a\u0012\u0012\u0002\b\u0003 \t*\b\u0012\u0002\b\u0003\u0018\u000104042\u000e\u0010\r\u001a\n \t*\u0004\u0018\u00010$0$2\u0006\u0010\u0013\u001a\u00020\u001b2\u000e\u0010\u001d\u001a\n \t*\u0004\u0018\u00010\u001c0\u001cH\u0096\u0001¢\u0006\u0004\b5\u00106J\u008a\u0001\u00105\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000\u0018\u00010404\"\u0010\b\u0000\u00107*\n \t*\u0004\u0018\u00010/0/2*\u0010\r\u001a&\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000\u0018\u000102022\u0006\u0010\u0013\u001a\u00020\u001b2\u000e\u0010\u001d\u001a\n \t*\u0004\u0018\u00010\u001c0\u001cH\u0096\u0001¢\u0006\u0004\b5\u00108JP\u0010:\u001a\u0012\u0012\u0002\b\u0003 \t*\b\u0012\u0002\b\u0003\u0018\u000104042\u000e\u0010\r\u001a\n \t*\u0004\u0018\u00010$0$2\u0006\u0010\u0013\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u000e\u00109\u001a\n \t*\u0004\u0018\u00010\u001c0\u001cH\u0096\u0001¢\u0006\u0004\b:\u0010;JP\u0010<\u001a\u0012\u0012\u0002\b\u0003 \t*\b\u0012\u0002\b\u0003\u0018\u000104042\u000e\u0010\r\u001a\n \t*\u0004\u0018\u00010$0$2\u0006\u0010\u0013\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u000e\u00109\u001a\n \t*\u0004\u0018\u00010\u001c0\u001cH\u0096\u0001¢\u0006\u0004\b<\u0010;J\u0010\u0010=\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\b=\u0010\u0017J\u0010\u0010>\u001a\u00020\u0015H\u0096\u0001¢\u0006\u0004\b>\u0010\u0017J(\u0010?\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\u001b2\u000e\u0010\u0013\u001a\n \t*\u0004\u0018\u00010\u001c0\u001cH\u0096\u0001¢\u0006\u0004\b?\u0010@Jæ\u0001\u0010D\u001a^\u0012(\u0012&\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000\u0018\u00010C0C \t*.\u0012(\u0012&\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000\u0018\u00010C0C\u0018\u00010%0#\"\u0010\b\u0000\u00100*\n \t*\u0004\u0018\u00010/0/2f\u0010\r\u001ab\u0012*\b\u0001\u0012&\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000\u0018\u00010202 \t*0\u0012*\b\u0001\u0012&\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000\u0018\u00010202\u0018\u00010B0AH\u0096\u0001¢\u0006\u0004\bD\u0010EJþ\u0001\u0010D\u001a^\u0012(\u0012&\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000\u0018\u00010C0C \t*.\u0012(\u0012&\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000\u0018\u00010C0C\u0018\u00010%0#\"\u0010\b\u0000\u00100*\n \t*\u0004\u0018\u00010/0/2f\u0010\r\u001ab\u0012*\b\u0001\u0012&\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000\u0018\u00010202 \t*0\u0012*\b\u0001\u0012&\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000\u0018\u00010202\u0018\u00010B0A2\u0006\u0010\u0013\u001a\u00020\u001b2\u000e\u0010\u001d\u001a\n \t*\u0004\u0018\u00010\u001c0\u001cH\u0096\u0001¢\u0006\u0004\bD\u0010FJ\u0092\u0001\u0010G\u001a\n \t*\u0004\u0018\u00018\u00008\u0000\"\u0010\b\u0000\u00100*\n \t*\u0004\u0018\u00010/0/2f\u0010\r\u001ab\u0012*\b\u0001\u0012&\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000\u0018\u00010202 \t*0\u0012*\b\u0001\u0012&\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000\u0018\u00010202\u0018\u00010B0AH\u0096\u0001¢\u0006\u0004\bG\u0010HJª\u0001\u0010G\u001a\n \t*\u0004\u0018\u00018\u00008\u0000\"\u0010\b\u0000\u00100*\n \t*\u0004\u0018\u00010/0/2f\u0010\r\u001ab\u0012*\b\u0001\u0012&\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000\u0018\u00010202 \t*0\u0012*\b\u0001\u0012&\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000 \t*\u0012\u0012\f\u0012\n \t*\u0004\u0018\u00018\u00008\u0000\u0018\u00010202\u0018\u00010B0A2\u0006\u0010\u0013\u001a\u00020\u001b2\u000e\u0010\u001d\u001a\n \t*\u0004\u0018\u00010\u001c0\u001cH\u0096\u0001¢\u0006\u0004\bG\u0010IJ \u0010J\u001a\u00020 2\u000e\u0010\r\u001a\n \t*\u0004\u0018\u00010$0$H\u0096\u0001¢\u0006\u0004\bJ\u0010KR\u001f\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010L\u001a\u0004\bM\u0010N¨\u0006P"}, d2 = {"Lio/ktor/server/netty/EventLoopGroupProxy;", "Lio/netty/channel/EventLoopGroup;", "Lceh;", "Lio/netty/channel/socket/ServerSocketChannel;", AppsFlyerProperties.CHANNEL, "group", "<init>", "(Lceh;Lio/netty/channel/EventLoopGroup;)V", "Lio/netty/channel/EventLoop;", "kotlin.jvm.PlatformType", LinkHeader.Rel.Next, "()Lio/netty/channel/EventLoop;", "Lio/netty/channel/Channel;", "p0", "Lio/netty/channel/ChannelFuture;", "register", "(Lio/netty/channel/Channel;)Lio/netty/channel/ChannelFuture;", "Lio/netty/channel/ChannelPromise;", "(Lio/netty/channel/ChannelPromise;)Lio/netty/channel/ChannelFuture;", "p1", "(Lio/netty/channel/Channel;Lio/netty/channel/ChannelPromise;)Lio/netty/channel/ChannelFuture;", "", "isShuttingDown", "()Z", "Lio/netty/util/concurrent/Future;", "shutdownGracefully", "()Lio/netty/util/concurrent/Future;", "", "Ljava/util/concurrent/TimeUnit;", "p2", "(JJLjava/util/concurrent/TimeUnit;)Lio/netty/util/concurrent/Future;", "terminationFuture", "", "shutdown", "()V", "", "Ljava/lang/Runnable;", "", "shutdownNow", "()Ljava/util/List;", "", "Lio/netty/util/concurrent/EventExecutor;", "Lkotlin/jvm/internal/EnhancedNullability;", "iterator", "()Ljava/util/Iterator;", "submit", "(Ljava/lang/Runnable;)Lio/netty/util/concurrent/Future;", "", "T", "(Ljava/lang/Runnable;Ljava/lang/Object;)Lio/netty/util/concurrent/Future;", "Ljava/util/concurrent/Callable;", "(Ljava/util/concurrent/Callable;)Lio/netty/util/concurrent/Future;", "Lio/netty/util/concurrent/ScheduledFuture;", "schedule", "(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lio/netty/util/concurrent/ScheduledFuture;", "V", "(Ljava/util/concurrent/Callable;JLjava/util/concurrent/TimeUnit;)Lio/netty/util/concurrent/ScheduledFuture;", "p3", "scheduleAtFixedRate", "(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Lio/netty/util/concurrent/ScheduledFuture;", "scheduleWithFixedDelay", "isShutdown", "isTerminated", "awaitTermination", "(JLjava/util/concurrent/TimeUnit;)Z", "", "", "Ljava/util/concurrent/Future;", "invokeAll", "(Ljava/util/Collection;)Ljava/util/List;", "(Ljava/util/Collection;JLjava/util/concurrent/TimeUnit;)Ljava/util/List;", "invokeAny", "(Ljava/util/Collection;)Ljava/lang/Object;", "(Ljava/util/Collection;JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;", "execute", "(Ljava/lang/Runnable;)V", "Lceh;", "getChannel", "()Lceh;", "Companion", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EventLoopGroupProxy implements EventLoopGroup {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final /* synthetic */ EventLoopGroup $$delegate_0;
    private final ceh channel;

    public EventLoopGroupProxy(ceh cehVar, EventLoopGroup eventLoopGroup) {
        cehVar.getClass();
        eventLoopGroup.getClass();
        this.$$delegate_0 = eventLoopGroup;
        this.channel = cehVar;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long p0, TimeUnit p1) {
        return this.$$delegate_0.awaitTermination(p0, p1);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable p0) {
        this.$$delegate_0.execute(p0);
    }

    public final ceh getChannel() {
        return this.channel;
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> p0) {
        return this.$$delegate_0.invokeAll(p0);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> p0) {
        return (T) this.$$delegate_0.invokeAny(p0);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.$$delegate_0.isShutdown();
    }

    @Override // io.netty.util.concurrent.EventExecutorGroup
    public boolean isShuttingDown() {
        return this.$$delegate_0.isShuttingDown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.$$delegate_0.isTerminated();
    }

    @Override // io.netty.util.concurrent.EventExecutorGroup, java.lang.Iterable
    public Iterator<EventExecutor> iterator() {
        Iterator<EventExecutor> it = this.$$delegate_0.iterator();
        it.getClass();
        return it;
    }

    @Override // io.netty.util.concurrent.EventExecutorGroup
    public EventLoop next() {
        return this.$$delegate_0.next();
    }

    @Override // io.netty.channel.EventLoopGroup
    public ChannelFuture register(Channel p0) {
        return this.$$delegate_0.register(p0);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Runnable p0, long p1, TimeUnit p2) {
        return this.$$delegate_0.schedule(p0, p1, p2);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable p0, long p1, long p2, TimeUnit p3) {
        return this.$$delegate_0.scheduleAtFixedRate(p0, p1, p2, p3);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable p0, long p1, long p2, TimeUnit p3) {
        return this.$$delegate_0.scheduleWithFixedDelay(p0, p1, p2, p3);
    }

    @Override // io.netty.util.concurrent.EventExecutorGroup, java.util.concurrent.ExecutorService
    @v39
    public void shutdown() {
        this.$$delegate_0.shutdown();
    }

    @Override // io.netty.util.concurrent.EventExecutorGroup
    public io.netty.util.concurrent.Future<?> shutdownGracefully() {
        return this.$$delegate_0.shutdownGracefully();
    }

    @Override // io.netty.util.concurrent.EventExecutorGroup, java.util.concurrent.ExecutorService
    @v39
    public List<Runnable> shutdownNow() {
        return this.$$delegate_0.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public io.netty.util.concurrent.Future<?> submit(Runnable p0) {
        return this.$$delegate_0.submit(p0);
    }

    @Override // io.netty.util.concurrent.EventExecutorGroup
    public io.netty.util.concurrent.Future<?> terminationFuture() {
        return this.$$delegate_0.terminationFuture();
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/ktor/server/netty/EventLoopGroupProxy$Companion;", "", "<init>", "()V", "", "parallelism", "Lio/ktor/server/netty/EventLoopGroupProxy;", "create", "(I)Lio/ktor/server/netty/EventLoopGroupProxy;", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EventLoopGroupProxy create(int parallelism) {
            DefaultThreadFactory defaultThreadFactory = new DefaultThreadFactory((Class<?>) EventLoopGroupProxy.class, true);
            ceh channelClass = NettyApplicationEngineKt.getChannelClass();
            if (KQueue.isAvailable()) {
                return new EventLoopGroupProxy(channelClass, new KQueueEventLoopGroup(parallelism, defaultThreadFactory));
            }
            return Epoll.isAvailable() ? new EventLoopGroupProxy(channelClass, new EpollEventLoopGroup(parallelism, defaultThreadFactory)) : new EventLoopGroupProxy(channelClass, new NioEventLoopGroup(parallelism, defaultThreadFactory));
        }

        private Companion() {
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> p0, long p1, TimeUnit p2) {
        return this.$$delegate_0.invokeAll(p0, p1, p2);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> p0, long p1, TimeUnit p2) {
        return (T) this.$$delegate_0.invokeAny(p0, p1, p2);
    }

    @Override // io.netty.channel.EventLoopGroup
    @v39
    public ChannelFuture register(Channel p0, ChannelPromise p1) {
        return this.$$delegate_0.register(p0, p1);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(Callable<V> p0, long p1, TimeUnit p2) {
        return this.$$delegate_0.schedule((Callable) p0, p1, p2);
    }

    @Override // io.netty.util.concurrent.EventExecutorGroup
    public io.netty.util.concurrent.Future<?> shutdownGracefully(long p0, long p1, TimeUnit p2) {
        return this.$$delegate_0.shutdownGracefully(p0, p1, p2);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> io.netty.util.concurrent.Future<T> submit(Runnable p0, T p1) {
        return this.$$delegate_0.submit(p0, (Object) p1);
    }

    @Override // io.netty.channel.EventLoopGroup
    public ChannelFuture register(ChannelPromise p0) {
        return this.$$delegate_0.register(p0);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> io.netty.util.concurrent.Future<T> submit(Callable<T> p0) {
        return this.$$delegate_0.submit((Callable) p0);
    }
}
