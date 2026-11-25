package defpackage;

import io.ktor.server.netty.cio.NettyHttpResponsePipeline;
import io.ktor.server.netty.cio.ShouldFlush;
import io.ktor.utils.io.ByteReadChannel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class gwm implements ShouldFlush {
    public final /* synthetic */ byte a;

    public /* synthetic */ gwm(byte b) {
        this.a = b;
    }

    @Override // io.ktor.server.netty.cio.ShouldFlush
    public final boolean invoke(ByteReadChannel byteReadChannel, int i) {
        switch (this.a) {
            case 0:
                return NettyHttpResponsePipeline.respondBodyWithFlushOnLimit$lambda$7(byteReadChannel, i);
            default:
                return NettyHttpResponsePipeline.respondBodyWithFlushOnLimitOrEmptyChannel$lambda$8(byteReadChannel, i);
        }
    }
}
