package io.netty.handler.codec.http2;

import io.netty.channel.Channel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public interface Http2StreamChannel extends Channel {
    Http2FrameStream stream();
}
