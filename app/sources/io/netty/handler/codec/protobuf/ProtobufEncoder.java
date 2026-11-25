package io.netty.handler.codec.protobuf;

import com.google.protobuf.a;
import defpackage.lhe;
import defpackage.q1l;
import defpackage.s1l;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageEncoder;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@ChannelHandler.Sharable
public class ProtobufEncoder extends MessageToMessageEncoder<s1l> {
    /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
    public void encode2(ChannelHandlerContext channelHandlerContext, s1l s1lVar, List<Object> list) throws Exception {
        if (s1lVar instanceof q1l) {
            list.add(Unpooled.wrappedBuffer(((a) ((q1l) s1lVar)).i()));
        } else if (s1lVar instanceof lhe) {
            list.add(Unpooled.wrappedBuffer(((lhe) s1lVar).i().i()));
        }
    }

    @Override // io.netty.handler.codec.MessageToMessageEncoder
    public /* bridge */ /* synthetic */ void encode(ChannelHandlerContext channelHandlerContext, s1l s1lVar, List list) throws Exception {
        encode2(channelHandlerContext, s1lVar, (List<Object>) list);
    }
}
