package io.ktor.server.netty.http2;

import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.yn;
import io.ktor.utils.io.ByteChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lyn;", "Lio/netty/handler/codec/http2/Http2DataFrame;", "", "<anonymous>", "(Lyn;)V"}, k = 3, mv = {2, 1, 0})
@pf8(c = "io.ktor.server.netty.http2.NettyHttp2ApplicationRequest$contentActor$1", f = "NettyHttp2ApplicationRequest.kt", l = {52}, m = "invokeSuspend")
public final class NettyHttp2ApplicationRequest$contentActor$1 extends lwx implements Function2<yn, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NettyHttp2ApplicationRequest this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NettyHttp2ApplicationRequest$contentActor$1(NettyHttp2ApplicationRequest nettyHttp2ApplicationRequest, Continuation<? super NettyHttp2ApplicationRequest$contentActor$1> continuation) {
        super(2, continuation);
        this.this$0 = nettyHttp2ApplicationRequest;
    }

    @Override // defpackage.x23
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NettyHttp2ApplicationRequest$contentActor$1 nettyHttp2ApplicationRequest$contentActor$1 = new NettyHttp2ApplicationRequest$contentActor$1(this.this$0, continuation);
        nettyHttp2ApplicationRequest$contentActor$1.L$0 = obj;
        return nettyHttp2ApplicationRequest$contentActor$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(yn ynVar, Continuation<? super Unit> continuation) {
        return ((NettyHttp2ApplicationRequest$contentActor$1) create(ynVar, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            hzg.W(obj);
            yn ynVar = (yn) this.L$0;
            ByteChannel contentByteChannel = this.this$0.getContentByteChannel();
            this.label = 1;
            if (HttpFrameAdapterKt.http2frameLoop(ynVar, contentByteChannel, this) == vo6Var) {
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
