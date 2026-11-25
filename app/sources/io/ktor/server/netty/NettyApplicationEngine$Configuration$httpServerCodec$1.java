package io.ktor.server.netty;

import defpackage.v4e;
import io.netty.handler.codec.http.HttpServerCodec;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public /* synthetic */ class NettyApplicationEngine$Configuration$httpServerCodec$1 extends v4e implements Function0<HttpServerCodec> {
    public NettyApplicationEngine$Configuration$httpServerCodec$1(Object obj) {
        super(0, obj, NettyApplicationEngine.Configuration.class, "defaultHttpServerCodec", "defaultHttpServerCodec()Lio/netty/handler/codec/http/HttpServerCodec;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final HttpServerCodec invoke() {
        return ((NettyApplicationEngine.Configuration) this.receiver).defaultHttpServerCodec();
    }
}
