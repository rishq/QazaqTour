package defpackage;

import io.ktor.server.netty.cio.NettyHttpResponsePipeline;
import io.ktor.server.netty.http2.NettyHttp2Handler;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class dwm implements GenericFutureListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ to6 c;

    public /* synthetic */ dwm(to6 to6Var, byte b) {
        this.b = b;
        this.c = to6Var;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public final void operationComplete(Future future) {
        byte b = this.b;
        to6 to6Var = this.c;
        switch (b) {
            case 0:
                al6.Z((NettyHttp2Handler) to6Var, null);
                break;
            default:
                NettyHttpResponsePipeline.close$lambda$5((NettyHttpResponsePipeline) to6Var, future);
                break;
        }
    }
}
