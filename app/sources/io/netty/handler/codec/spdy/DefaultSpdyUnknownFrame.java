package io.netty.handler.codec.spdy;

import ch.qos.logback.core.CoreConstants;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.DefaultByteBufHolder;
import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class DefaultSpdyUnknownFrame extends DefaultByteBufHolder implements SpdyUnknownFrame {
    private final byte flags;
    private final int frameType;

    public DefaultSpdyUnknownFrame(int i, byte b, ByteBuf byteBuf) {
        super(byteBuf);
        this.frameType = i;
        this.flags = b;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder, io.netty.buffer.ByteBufHolder
    public DefaultSpdyUnknownFrame copy() {
        return replace(content().copy());
    }

    @Override // io.netty.buffer.DefaultByteBufHolder, io.netty.buffer.ByteBufHolder
    public DefaultSpdyUnknownFrame duplicate() {
        return replace(content().duplicate());
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public boolean equals(Object obj) {
        if (!(obj instanceof DefaultSpdyUnknownFrame)) {
            return false;
        }
        DefaultSpdyUnknownFrame defaultSpdyUnknownFrame = (DefaultSpdyUnknownFrame) obj;
        return this.frameType == defaultSpdyUnknownFrame.frameType && this.flags == defaultSpdyUnknownFrame.flags && super.equals(defaultSpdyUnknownFrame);
    }

    @Override // io.netty.handler.codec.spdy.SpdyUnknownFrame
    public byte flags() {
        return this.flags;
    }

    @Override // io.netty.handler.codec.spdy.SpdyUnknownFrame
    public int frameType() {
        return this.frameType;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public int hashCode() {
        return (((super.hashCode() * 31) + this.frameType) * 31) + this.flags;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder, io.netty.buffer.ByteBufHolder
    public DefaultSpdyUnknownFrame replace(ByteBuf byteBuf) {
        return new DefaultSpdyUnknownFrame(this.frameType, this.flags, byteBuf);
    }

    @Override // io.netty.buffer.DefaultByteBufHolder, io.netty.buffer.ByteBufHolder
    public DefaultSpdyUnknownFrame retainedDuplicate() {
        return replace(content().retainedDuplicate());
    }

    @Override // io.netty.buffer.DefaultByteBufHolder
    public String toString() {
        return StringUtil.simpleClassName(this) + "(frameType=" + this.frameType + ", flags=" + ((int) this.flags) + ", content=" + contentToString() + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder, io.netty.util.ReferenceCounted
    public DefaultSpdyUnknownFrame retain() {
        super.retain();
        return this;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder, io.netty.util.ReferenceCounted
    public DefaultSpdyUnknownFrame touch() {
        super.touch();
        return this;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder, io.netty.util.ReferenceCounted
    public DefaultSpdyUnknownFrame retain(int i) {
        super.retain(i);
        return this;
    }

    @Override // io.netty.buffer.DefaultByteBufHolder, io.netty.util.ReferenceCounted
    public DefaultSpdyUnknownFrame touch(Object obj) {
        super.touch(obj);
        return this;
    }
}
