package io.netty.handler.codec.protobuf;

import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.d;
import defpackage.lhe;
import defpackage.phe;
import defpackage.q1l;
import defpackage.whe;
import defpackage.y5c;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import io.netty.util.internal.ObjectUtil;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@ChannelHandler.Sharable
public class ProtobufDecoder extends MessageToMessageDecoder<ByteBuf> {
    private static final boolean HAS_PARSER;
    private final y5c extensionRegistry;
    private final q1l prototype;

    static {
        boolean z;
        try {
            q1l.class.getDeclaredMethod("g", null);
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        HAS_PARSER = z;
    }

    public ProtobufDecoder(q1l q1lVar, y5c y5cVar) {
        this.prototype = (d) ((d) ((q1l) ObjectUtil.checkNotNull(q1lVar, "prototype"))).k(whe.GET_DEFAULT_INSTANCE);
        this.extensionRegistry = y5cVar;
    }

    /* JADX INFO: renamed from: decode, reason: avoid collision after fix types in other method */
    public void decode2(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        byte[] bytes;
        int iArrayOffset;
        int i = byteBuf.readableBytes();
        if (byteBuf.hasArray()) {
            bytes = byteBuf.array();
            iArrayOffset = byteBuf.readerIndex() + byteBuf.arrayOffset();
        } else {
            bytes = ByteBufUtil.getBytes(byteBuf, byteBuf.readerIndex(), i, false);
            iArrayOffset = 0;
        }
        y5c y5cVar = this.extensionRegistry;
        q1l q1lVar = this.prototype;
        if (y5cVar == null) {
            if (HAS_PARSER) {
                list.add(((phe) ((d) q1lVar).g()).a(bytes, iArrayOffset, i, phe.b));
                return;
            }
            lhe lheVar = (lhe) ((d) q1lVar).k(whe.NEW_BUILDER);
            lheVar.getClass();
            lheVar.m(bytes, iArrayOffset, i, y5c.a());
            list.add(lheVar.i());
            return;
        }
        if (HAS_PARSER) {
            list.add(((phe) ((d) q1lVar).g()).a(bytes, iArrayOffset, i, this.extensionRegistry));
        } else {
            lhe lheVar2 = (lhe) ((d) q1lVar).k(whe.NEW_BUILDER);
            lheVar2.m(bytes, iArrayOffset, i, this.extensionRegistry);
            list.add(lheVar2.i());
        }
    }

    public ProtobufDecoder(q1l q1lVar, ExtensionRegistry extensionRegistry) {
        this(q1lVar, (y5c) extensionRegistry);
    }

    public ProtobufDecoder(q1l q1lVar) {
        this(q1lVar, (ExtensionRegistry) null);
    }

    @Override // io.netty.handler.codec.MessageToMessageDecoder
    public /* bridge */ /* synthetic */ void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List list) throws Exception {
        decode2(channelHandlerContext, byteBuf, (List<Object>) list);
    }
}
