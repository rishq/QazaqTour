package defpackage;

import io.ktor.server.netty.NettyApplicationCall;
import io.ktor.server.netty.cio.NettyHttpResponsePipeline;
import io.ktor.server.netty.http2.NettyHttp2Handler;
import io.netty.handler.codec.http2.DefaultHttp2Headers;
import io.netty.handler.codec.http2.Http2StreamChannel;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ewm implements GenericFutureListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ to6 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ewm(to6 to6Var, Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = to6Var;
        this.d = obj;
        this.e = obj2;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public final void operationComplete(Future future) throws ExecutionException, InterruptedException {
        byte b = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        to6 to6Var = this.c;
        switch (b) {
            case 0:
                NettyHttp2Handler.startHttp2PushPromise$lambda$4((NettyHttp2Handler) to6Var, (Http2StreamChannel) obj2, (DefaultHttp2Headers) obj, future);
                break;
            default:
                NettyHttpResponsePipeline.setOnResponseReadyHandler$lambda$3((NettyApplicationCall) to6Var, (NettyHttpResponsePipeline) obj2, (Function0) obj, future);
                break;
        }
    }
}
