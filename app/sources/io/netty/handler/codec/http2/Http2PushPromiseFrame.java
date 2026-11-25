package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public interface Http2PushPromiseFrame extends Http2StreamFrame {
    Http2Headers http2Headers();

    int padding();

    int promisedStreamId();

    Http2FrameStream pushStream();

    Http2StreamFrame pushStream(Http2FrameStream http2FrameStream);

    @Override // io.netty.handler.codec.http2.Http2StreamFrame
    Http2PushPromiseFrame stream(Http2FrameStream http2FrameStream);
}
