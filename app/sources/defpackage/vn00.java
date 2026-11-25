package defpackage;

import android.graphics.Rect;
import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vn00 {
    public final int a;
    public final ByteBuffer b;
    public final MediaCodec.BufferInfo c;
    public final MediaCodec d;
    public final boolean e;
    public final bfn f;

    public vn00(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, int i2, int i3, MediaCodec mediaCodec, boolean z, boolean z2) {
        byteBuffer.getClass();
        this.a = i;
        this.b = byteBuffer;
        this.c = bufferInfo;
        this.d = mediaCodec;
        this.e = z;
        if (z2) {
            Rect rect = new Rect(0, 0, i2, i3);
            if (!byteBuffer.isDirect()) {
                k530.f("Unsupported non-direct ByteBuffer.");
                throw null;
            }
            ByteBuffer[] byteBufferArrF = cm60.F(byteBuffer, iz4.j(new u74(i2 * i3), new u74(((i2 + 1) >> 1) * i3)));
            this.f = new bfn(new xeq(i2, byteBufferArrF[0]), new xeq(i2, byteBufferArrF[1]), rect, null);
        }
    }

    public /* synthetic */ vn00(int i, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, int i2, int i3, MediaCodec mediaCodec, int i4) {
        this(i, byteBuffer, bufferInfo, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? 0 : i3, (i4 & 32) != 0 ? null : mediaCodec, true, (i4 & 128) != 0);
    }
}
