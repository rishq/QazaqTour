package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public interface SpdyFrameDecoderDelegate {
    void readDataFrame(int i, boolean z, ByteBuf byteBuf);

    void readFrameError(String str);

    void readGoAwayFrame(int i, int i2);

    void readHeaderBlock(ByteBuf byteBuf);

    void readHeaderBlockEnd();

    void readHeadersFrame(int i, boolean z);

    void readPingFrame(int i);

    void readRstStreamFrame(int i, int i2);

    void readSetting(int i, int i2, boolean z, boolean z2);

    void readSettingsEnd();

    void readSettingsFrame(boolean z);

    void readSynReplyFrame(int i, boolean z);

    void readSynStreamFrame(int i, int i2, byte b, boolean z, boolean z2);

    void readWindowUpdateFrame(int i, int i2);
}
