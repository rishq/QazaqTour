package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public interface SpdyUnknownFrame extends SpdyFrame, ByteBufHolder {
    @Override // io.netty.buffer.ByteBufHolder
    SpdyUnknownFrame copy();

    @Override // io.netty.buffer.ByteBufHolder
    SpdyUnknownFrame duplicate();

    byte flags();

    int frameType();

    @Override // io.netty.buffer.ByteBufHolder
    SpdyUnknownFrame replace(ByteBuf byteBuf);

    @Override // io.netty.buffer.ByteBufHolder, io.netty.util.ReferenceCounted
    SpdyUnknownFrame retain();

    @Override // io.netty.buffer.ByteBufHolder, io.netty.util.ReferenceCounted
    SpdyUnknownFrame retain(int i);

    @Override // io.netty.buffer.ByteBufHolder
    SpdyUnknownFrame retainedDuplicate();

    @Override // io.netty.buffer.ByteBufHolder, io.netty.util.ReferenceCounted
    SpdyUnknownFrame touch();

    @Override // io.netty.buffer.ByteBufHolder, io.netty.util.ReferenceCounted
    SpdyUnknownFrame touch(Object obj);
}
