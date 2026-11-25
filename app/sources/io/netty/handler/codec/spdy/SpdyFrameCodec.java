package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandler;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.UnsupportedMessageTypeException;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.net.SocketAddress;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class SpdyFrameCodec extends ByteToMessageDecoder implements SpdyFrameDecoderDelegate, ChannelOutboundHandler {
    protected static final SpdyProtocolException INVALID_FRAME = new SpdyProtocolException("Received invalid frame");
    private ChannelHandlerContext ctx;
    private boolean read;
    protected final SpdyFrameDecoder spdyFrameDecoder;
    protected final SpdyFrameEncoder spdyFrameEncoder;
    private final SpdyHeaderBlockDecoder spdyHeaderBlockDecoder;
    private final SpdyHeaderBlockEncoder spdyHeaderBlockEncoder;
    private SpdyHeadersFrame spdyHeadersFrame;
    private SpdySettingsFrame spdySettingsFrame;
    private final boolean supportsUnknownFrames;
    private final boolean validateHeaders;

    public SpdyFrameCodec(SpdyVersion spdyVersion, int i, SpdyHeaderBlockDecoder spdyHeaderBlockDecoder, SpdyHeaderBlockEncoder spdyHeaderBlockEncoder, boolean z, boolean z2) {
        this.supportsUnknownFrames = z2;
        this.spdyFrameDecoder = createDecoder(spdyVersion, z2 ? new SpdyFrameDecoderExtendedDelegate() { // from class: io.netty.handler.codec.spdy.SpdyFrameCodec.1
            @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
            public void readDataFrame(int i2, boolean z3, ByteBuf byteBuf) {
                SpdyFrameCodec.this.readDataFrame(i2, z3, byteBuf);
            }

            @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
            public void readFrameError(String str) {
                SpdyFrameCodec.this.readFrameError(str);
            }

            @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
            public void readGoAwayFrame(int i2, int i3) {
                SpdyFrameCodec.this.readGoAwayFrame(i2, i3);
            }

            @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
            public void readHeaderBlock(ByteBuf byteBuf) {
                SpdyFrameCodec.this.readHeaderBlock(byteBuf);
            }

            @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
            public void readHeaderBlockEnd() {
                SpdyFrameCodec.this.readHeaderBlockEnd();
            }

            @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
            public void readHeadersFrame(int i2, boolean z3) {
                SpdyFrameCodec.this.readHeadersFrame(i2, z3);
            }

            @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
            public void readPingFrame(int i2) {
                SpdyFrameCodec.this.readPingFrame(i2);
            }

            @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
            public void readRstStreamFrame(int i2, int i3) {
                SpdyFrameCodec.this.readRstStreamFrame(i2, i3);
            }

            @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
            public void readSetting(int i2, int i3, boolean z3, boolean z4) {
                SpdyFrameCodec.this.readSetting(i2, i3, z3, z4);
            }

            @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
            public void readSettingsEnd() {
                SpdyFrameCodec.this.readSettingsEnd();
            }

            @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
            public void readSettingsFrame(boolean z3) {
                SpdyFrameCodec.this.readSettingsFrame(z3);
            }

            @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
            public void readSynReplyFrame(int i2, boolean z3) {
                SpdyFrameCodec.this.readSynReplyFrame(i2, z3);
            }

            @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
            public void readSynStreamFrame(int i2, int i3, byte b, boolean z3, boolean z4) {
                SpdyFrameCodec.this.readSynStreamFrame(i2, i3, b, z3, z4);
            }

            @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderExtendedDelegate
            public void readUnknownFrame(int i2, byte b, ByteBuf byteBuf) {
                SpdyFrameCodec.this.readUnknownFrame(i2, b, byteBuf);
            }

            @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
            public void readWindowUpdateFrame(int i2, int i3) {
                SpdyFrameCodec.this.readWindowUpdateFrame(i2, i3);
            }
        } : this, i);
        this.spdyFrameEncoder = createEncoder(spdyVersion);
        this.spdyHeaderBlockDecoder = spdyHeaderBlockDecoder;
        this.spdyHeaderBlockEncoder = spdyHeaderBlockEncoder;
        this.validateHeaders = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void readUnknownFrame(int i, byte b, ByteBuf byteBuf) {
        this.read = true;
        this.ctx.fireChannelRead((Object) newSpdyUnknownFrame(i, b, byteBuf));
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void bind(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.bind(socketAddress, channelPromise);
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (!this.read && !channelHandlerContext.channel().config().isAutoRead()) {
            channelHandlerContext.read();
        }
        this.read = false;
        super.channelReadComplete(channelHandlerContext);
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void close(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.close(channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void connect(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.connect(socketAddress, socketAddress2, channelPromise);
    }

    public SpdyFrameDecoder createDecoder(SpdyVersion spdyVersion, SpdyFrameDecoderDelegate spdyFrameDecoderDelegate, int i) {
        return new SpdyFrameDecoder(spdyVersion, spdyFrameDecoderDelegate, i) { // from class: io.netty.handler.codec.spdy.SpdyFrameCodec.2
            @Override // io.netty.handler.codec.spdy.SpdyFrameDecoder
            public boolean isValidUnknownFrameHeader(int i2, int i3, byte b, int i4) {
                return SpdyFrameCodec.this.supportsUnknownFrames ? SpdyFrameCodec.this.isValidUnknownFrameHeader(i2, i3, b, i4) : super.isValidUnknownFrameHeader(i2, i3, b, i4);
            }
        };
    }

    public SpdyFrameEncoder createEncoder(SpdyVersion spdyVersion) {
        return new SpdyFrameEncoder(spdyVersion);
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        this.spdyFrameDecoder.decode(byteBuf);
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void deregister(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.deregister(channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void disconnect(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.disconnect(channelPromise);
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void flush(ChannelHandlerContext channelHandlerContext) throws Exception {
        channelHandlerContext.flush();
    }

    @Override // io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        super.handlerAdded(channelHandlerContext);
        this.ctx = channelHandlerContext;
        channelHandlerContext.channel().closeFuture().addListener((GenericFutureListener<? extends Future<? super Void>>) new ChannelFutureListener() { // from class: io.netty.handler.codec.spdy.SpdyFrameCodec.3
            @Override // io.netty.util.concurrent.GenericFutureListener
            public void operationComplete(ChannelFuture channelFuture) throws Exception {
                SpdyFrameCodec.this.spdyHeaderBlockDecoder.end();
                SpdyFrameCodec.this.spdyHeaderBlockEncoder.end();
            }
        });
    }

    public boolean isValidUnknownFrameHeader(int i, int i2, byte b, int i3) {
        return false;
    }

    public SpdyFrame newSpdyUnknownFrame(int i, byte b, ByteBuf byteBuf) {
        return new DefaultSpdyUnknownFrame(i, b, byteBuf);
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void read(ChannelHandlerContext channelHandlerContext) throws Exception {
        channelHandlerContext.read();
    }

    @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
    public void readDataFrame(int i, boolean z, ByteBuf byteBuf) {
        this.read = true;
        DefaultSpdyDataFrame defaultSpdyDataFrame = new DefaultSpdyDataFrame(i, byteBuf);
        defaultSpdyDataFrame.setLast(z);
        this.ctx.fireChannelRead((Object) defaultSpdyDataFrame);
    }

    @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
    public void readFrameError(String str) {
        this.ctx.fireExceptionCaught((Throwable) INVALID_FRAME);
    }

    @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
    public void readGoAwayFrame(int i, int i2) {
        this.read = true;
        this.ctx.fireChannelRead((Object) new DefaultSpdyGoAwayFrame(i, i2));
    }

    @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
    public void readHeaderBlock(ByteBuf byteBuf) {
        try {
            this.spdyHeaderBlockDecoder.decode(this.ctx.alloc(), byteBuf, this.spdyHeadersFrame);
        } catch (Exception e) {
            this.ctx.fireExceptionCaught((Throwable) e);
        } finally {
            byteBuf.release();
        }
    }

    @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
    public void readHeaderBlockEnd() {
        SpdyHeadersFrame spdyHeadersFrame;
        Exception e;
        try {
            this.spdyHeaderBlockDecoder.endHeaderBlock(this.spdyHeadersFrame);
            spdyHeadersFrame = this.spdyHeadersFrame;
            try {
                this.spdyHeadersFrame = null;
            } catch (Exception e2) {
                e = e2;
                this.ctx.fireExceptionCaught((Throwable) e);
            }
        } catch (Exception e3) {
            spdyHeadersFrame = null;
            e = e3;
        }
        if (spdyHeadersFrame != null) {
            this.read = true;
            this.ctx.fireChannelRead((Object) spdyHeadersFrame);
        }
    }

    @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
    public void readHeadersFrame(int i, boolean z) {
        DefaultSpdyHeadersFrame defaultSpdyHeadersFrame = new DefaultSpdyHeadersFrame(i, this.validateHeaders);
        this.spdyHeadersFrame = defaultSpdyHeadersFrame;
        defaultSpdyHeadersFrame.setLast(z);
    }

    @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
    public void readPingFrame(int i) {
        this.read = true;
        this.ctx.fireChannelRead((Object) new DefaultSpdyPingFrame(i));
    }

    @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
    public void readRstStreamFrame(int i, int i2) {
        this.read = true;
        this.ctx.fireChannelRead((Object) new DefaultSpdyRstStreamFrame(i, i2));
    }

    @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
    public void readSetting(int i, int i2, boolean z, boolean z2) {
        this.spdySettingsFrame.setValue(i, i2, z, z2);
    }

    @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
    public void readSettingsEnd() {
        this.read = true;
        SpdySettingsFrame spdySettingsFrame = this.spdySettingsFrame;
        this.spdySettingsFrame = null;
        this.ctx.fireChannelRead((Object) spdySettingsFrame);
    }

    @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
    public void readSettingsFrame(boolean z) {
        this.read = true;
        DefaultSpdySettingsFrame defaultSpdySettingsFrame = new DefaultSpdySettingsFrame();
        this.spdySettingsFrame = defaultSpdySettingsFrame;
        defaultSpdySettingsFrame.setClearPreviouslyPersistedSettings(z);
    }

    @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
    public void readSynReplyFrame(int i, boolean z) {
        DefaultSpdySynReplyFrame defaultSpdySynReplyFrame = new DefaultSpdySynReplyFrame(i, this.validateHeaders);
        defaultSpdySynReplyFrame.setLast(z);
        this.spdyHeadersFrame = defaultSpdySynReplyFrame;
    }

    @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
    public void readSynStreamFrame(int i, int i2, byte b, boolean z, boolean z2) {
        DefaultSpdySynStreamFrame defaultSpdySynStreamFrame = new DefaultSpdySynStreamFrame(i, i2, b, this.validateHeaders);
        defaultSpdySynStreamFrame.setLast(z);
        defaultSpdySynStreamFrame.setUnidirectional(z2);
        this.spdyHeadersFrame = defaultSpdySynStreamFrame;
    }

    @Override // io.netty.handler.codec.spdy.SpdyFrameDecoderDelegate
    public void readWindowUpdateFrame(int i, int i2) {
        this.read = true;
        this.ctx.fireChannelRead((Object) new DefaultSpdyWindowUpdateFrame(i, i2));
    }

    @Override // io.netty.channel.ChannelOutboundHandler
    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        if (obj instanceof SpdyDataFrame) {
            SpdyDataFrame spdyDataFrame = (SpdyDataFrame) obj;
            try {
                channelHandlerContext.write(this.spdyFrameEncoder.encodeDataFrame(channelHandlerContext.alloc(), spdyDataFrame.streamId(), spdyDataFrame.isLast(), spdyDataFrame.content()), channelPromise);
                return;
            } finally {
                spdyDataFrame.release();
            }
        }
        if (obj instanceof SpdySynStreamFrame) {
            SpdySynStreamFrame spdySynStreamFrame = (SpdySynStreamFrame) obj;
            ByteBuf byteBufEncode = this.spdyHeaderBlockEncoder.encode(channelHandlerContext.alloc(), spdySynStreamFrame);
            try {
                ByteBuf byteBufEncodeSynStreamFrame = this.spdyFrameEncoder.encodeSynStreamFrame(channelHandlerContext.alloc(), spdySynStreamFrame.streamId(), spdySynStreamFrame.associatedStreamId(), spdySynStreamFrame.priority(), spdySynStreamFrame.isLast(), spdySynStreamFrame.isUnidirectional(), byteBufEncode);
                byteBufEncode.release();
                channelHandlerContext.write(byteBufEncodeSynStreamFrame, channelPromise);
                return;
            } catch (Throwable th) {
                byteBufEncode.release();
                throw th;
            }
        }
        if (obj instanceof SpdySynReplyFrame) {
            SpdySynReplyFrame spdySynReplyFrame = (SpdySynReplyFrame) obj;
            ByteBuf byteBufEncode2 = this.spdyHeaderBlockEncoder.encode(channelHandlerContext.alloc(), spdySynReplyFrame);
            try {
                ByteBuf byteBufEncodeSynReplyFrame = this.spdyFrameEncoder.encodeSynReplyFrame(channelHandlerContext.alloc(), spdySynReplyFrame.streamId(), spdySynReplyFrame.isLast(), byteBufEncode2);
                byteBufEncode2.release();
                channelHandlerContext.write(byteBufEncodeSynReplyFrame, channelPromise);
                return;
            } catch (Throwable th2) {
                byteBufEncode2.release();
                throw th2;
            }
        }
        if (obj instanceof SpdyRstStreamFrame) {
            SpdyRstStreamFrame spdyRstStreamFrame = (SpdyRstStreamFrame) obj;
            channelHandlerContext.write(this.spdyFrameEncoder.encodeRstStreamFrame(channelHandlerContext.alloc(), spdyRstStreamFrame.streamId(), spdyRstStreamFrame.status().code()), channelPromise);
            return;
        }
        if (obj instanceof SpdySettingsFrame) {
            channelHandlerContext.write(this.spdyFrameEncoder.encodeSettingsFrame(channelHandlerContext.alloc(), (SpdySettingsFrame) obj), channelPromise);
            return;
        }
        if (obj instanceof SpdyPingFrame) {
            channelHandlerContext.write(this.spdyFrameEncoder.encodePingFrame(channelHandlerContext.alloc(), ((SpdyPingFrame) obj).id()), channelPromise);
            return;
        }
        if (obj instanceof SpdyGoAwayFrame) {
            SpdyGoAwayFrame spdyGoAwayFrame = (SpdyGoAwayFrame) obj;
            channelHandlerContext.write(this.spdyFrameEncoder.encodeGoAwayFrame(channelHandlerContext.alloc(), spdyGoAwayFrame.lastGoodStreamId(), spdyGoAwayFrame.status().code()), channelPromise);
            return;
        }
        if (obj instanceof SpdyHeadersFrame) {
            SpdyHeadersFrame spdyHeadersFrame = (SpdyHeadersFrame) obj;
            ByteBuf byteBufEncode3 = this.spdyHeaderBlockEncoder.encode(channelHandlerContext.alloc(), spdyHeadersFrame);
            try {
                ByteBuf byteBufEncodeHeadersFrame = this.spdyFrameEncoder.encodeHeadersFrame(channelHandlerContext.alloc(), spdyHeadersFrame.streamId(), spdyHeadersFrame.isLast(), byteBufEncode3);
                byteBufEncode3.release();
                channelHandlerContext.write(byteBufEncodeHeadersFrame, channelPromise);
                return;
            } catch (Throwable th3) {
                byteBufEncode3.release();
                throw th3;
            }
        }
        if (obj instanceof SpdyWindowUpdateFrame) {
            SpdyWindowUpdateFrame spdyWindowUpdateFrame = (SpdyWindowUpdateFrame) obj;
            channelHandlerContext.write(this.spdyFrameEncoder.encodeWindowUpdateFrame(channelHandlerContext.alloc(), spdyWindowUpdateFrame.streamId(), spdyWindowUpdateFrame.deltaWindowSize()), channelPromise);
        } else {
            if (!(obj instanceof SpdyUnknownFrame)) {
                throw new UnsupportedMessageTypeException(obj, (Class<?>[]) new Class[0]);
            }
            SpdyUnknownFrame spdyUnknownFrame = (SpdyUnknownFrame) obj;
            try {
                channelHandlerContext.write(this.spdyFrameEncoder.encodeUnknownFrame(channelHandlerContext.alloc(), spdyUnknownFrame.frameType(), spdyUnknownFrame.flags(), spdyUnknownFrame.content()), channelPromise);
            } finally {
                spdyUnknownFrame.release();
            }
        }
    }

    public SpdyFrameCodec(SpdyVersion spdyVersion, boolean z) {
        this(spdyVersion, 8192, 16384, 6, 15, 8, z);
    }

    public SpdyFrameCodec(SpdyVersion spdyVersion, int i, int i2, int i3, int i4, int i5) {
        this(spdyVersion, i, i2, i3, i4, i5, true);
    }

    public SpdyFrameCodec(SpdyVersion spdyVersion, int i, int i2, int i3, int i4, int i5, boolean z) {
        this(spdyVersion, i, SpdyHeaderBlockDecoder.newInstance(spdyVersion, i2), SpdyHeaderBlockEncoder.newInstance(spdyVersion, i3, i4, i5), z, false);
    }

    public SpdyFrameCodec(SpdyVersion spdyVersion, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        this(spdyVersion, i, SpdyHeaderBlockDecoder.newInstance(spdyVersion, i2), SpdyHeaderBlockEncoder.newInstance(spdyVersion, i3, i4, i5), z, z2);
    }

    public SpdyFrameCodec(SpdyVersion spdyVersion, int i, SpdyHeaderBlockDecoder spdyHeaderBlockDecoder, SpdyHeaderBlockEncoder spdyHeaderBlockEncoder, boolean z) {
        this(spdyVersion, i, spdyHeaderBlockDecoder, spdyHeaderBlockEncoder, z, false);
    }

    public SpdyFrameCodec(SpdyVersion spdyVersion) {
        this(spdyVersion, true);
    }
}
