package io.ktor.server.netty;

import defpackage.ceh;
import defpackage.tos;
import io.ktor.util.pipeline.PipelinePhase;
import io.netty.channel.epoll.Epoll;
import io.netty.channel.epoll.EpollServerSocketChannel;
import io.netty.channel.kqueue.KQueue;
import io.netty.channel.kqueue.KQueueServerSocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lceh;", "Lio/netty/channel/socket/ServerSocketChannel;", "getChannelClass", "()Lceh;", "Lio/ktor/util/pipeline/PipelinePhase;", "AFTER_CALL_PHASE", "Lio/ktor/util/pipeline/PipelinePhase;", "ktor-server-netty"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NettyApplicationEngineKt {
    private static final PipelinePhase AFTER_CALL_PHASE = new PipelinePhase("After");

    public static final ceh getChannelClass() {
        if (KQueue.isAvailable()) {
            return tos.a.b(KQueueServerSocketChannel.class);
        }
        return Epoll.isAvailable() ? tos.a.b(EpollServerSocketChannel.class) : tos.a.b(NioServerSocketChannel.class);
    }
}
