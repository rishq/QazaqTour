package io.ktor.server.netty.cio;

import io.ktor.http.HttpStatusCode;
import io.ktor.server.netty.NettyApplicationResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/ktor/server/netty/NettyApplicationResponse;", "", "isUpgradeResponse", "(Lio/ktor/server/netty/NettyApplicationResponse;)Z", "", "UNFLUSHED_LIMIT", "I", "ktor-server-netty"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NettyHttpResponsePipelineKt {
    private static final int UNFLUSHED_LIMIT = 65536;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isUpgradeResponse(NettyApplicationResponse nettyApplicationResponse) {
        HttpStatusCode httpStatusCodeStatus = nettyApplicationResponse.getStatus();
        return httpStatusCodeStatus != null && httpStatusCodeStatus.getValue() == HttpStatusCode.INSTANCE.getSwitchingProtocols().getValue();
    }
}
