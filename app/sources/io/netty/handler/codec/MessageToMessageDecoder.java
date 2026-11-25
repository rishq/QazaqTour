package io.netty.handler.codec;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.TypeParameterMatcher;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MessageToMessageDecoder<I> extends ChannelInboundHandlerAdapter {
    private boolean decodeCalled;
    private final TypeParameterMatcher matcher;
    private boolean messageProduced;

    public MessageToMessageDecoder() {
        this.matcher = TypeParameterMatcher.find(this, MessageToMessageDecoder.class, "I");
    }

    public boolean acceptInboundMessage(Object obj) throws Exception {
        return this.matcher.match(obj);
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        boolean z = true;
        this.decodeCalled = true;
        CodecOutputList codecOutputListNewInstance = CodecOutputList.newInstance();
        int i = 0;
        try {
            try {
                if (acceptInboundMessage(obj)) {
                    try {
                        decode(channelHandlerContext, obj, codecOutputListNewInstance);
                        ReferenceCountUtil.release(obj);
                    } catch (Throwable th) {
                        ReferenceCountUtil.release(obj);
                        throw th;
                    }
                } else {
                    codecOutputListNewInstance.add(obj);
                }
                try {
                    int size = codecOutputListNewInstance.size();
                    boolean z2 = this.messageProduced;
                    if (size <= 0) {
                        z = false;
                    }
                    this.messageProduced = z | z2;
                    while (i < size) {
                        channelHandlerContext.fireChannelRead(codecOutputListNewInstance.getUnsafe(i));
                        i++;
                    }
                    codecOutputListNewInstance.recycle();
                } catch (Throwable th2) {
                    codecOutputListNewInstance.recycle();
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    int size2 = codecOutputListNewInstance.size();
                    boolean z3 = this.messageProduced;
                    if (size2 <= 0) {
                        z = false;
                    }
                    this.messageProduced = z | z3;
                    while (i < size2) {
                        channelHandlerContext.fireChannelRead(codecOutputListNewInstance.getUnsafe(i));
                        i++;
                    }
                    codecOutputListNewInstance.recycle();
                    throw th3;
                } catch (Throwable th4) {
                    codecOutputListNewInstance.recycle();
                    throw th4;
                }
            }
        } catch (DecoderException e) {
            throw e;
        } catch (Exception e2) {
            throw new DecoderException(e2);
        }
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelInboundHandler
    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (!isSharable()) {
            if (this.decodeCalled && !this.messageProduced && !channelHandlerContext.channel().config().isAutoRead()) {
                channelHandlerContext.read();
            }
            this.decodeCalled = false;
            this.messageProduced = false;
        }
        channelHandlerContext.fireChannelReadComplete();
    }

    public abstract void decode(ChannelHandlerContext channelHandlerContext, I i, List<Object> list) throws Exception;

    public MessageToMessageDecoder(Class<? extends I> cls) {
        this.matcher = TypeParameterMatcher.get(cls);
    }
}
