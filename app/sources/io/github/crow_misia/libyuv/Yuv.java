package io.github.crow_misia.libyuv;

import io.ktor.http.ContentDisposition;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001d\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\u000b\u0010\fJ\u0098\u0001\u0010\u001e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u001e\u0010\u001fJ8\u0010%\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lio/github/crow_misia/libyuv/Yuv;", "", "<init>", "()V", "", ContentDisposition.Parameters.Size, "Ljava/nio/ByteBuffer;", "allocNativeBuffer", "(I)Ljava/nio/ByteBuffer;", "buffer", "", "freeNativeBuffer", "(Ljava/nio/ByteBuffer;)V", "srcY", "srcStrideY", "srcOffsetY", "srcUV", "srcStrideUV", "srcOffsetUV", "srcWidth", "srcHeight", "dstY", "dstStrideY", "dstOffsetY", "dstUV", "dstStrideUV", "dstOffsetUV", "dstWidth", "dstHeight", "filterMode", "scaleNV12Scale", "(Ljava/nio/ByteBuffer;IILjava/nio/ByteBuffer;IIIILjava/nio/ByteBuffer;IILjava/nio/ByteBuffer;IIIII)V", "dst", "dstOffset", "src", "srcOffset", "length", "memcopy", "(Ljava/lang/Object;ILjava/lang/Object;II)V", "core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Yuv {
    public static final Yuv INSTANCE = new Yuv();

    static {
        System.loadLibrary("yuv_android");
    }

    private Yuv() {
    }

    public final native ByteBuffer allocNativeBuffer(int size);

    public final native void freeNativeBuffer(ByteBuffer buffer);

    public final native void memcopy(Object dst, int dstOffset, Object src, int srcOffset, int length);

    public final native void scaleNV12Scale(ByteBuffer srcY, int srcStrideY, int srcOffsetY, ByteBuffer srcUV, int srcStrideUV, int srcOffsetUV, int srcWidth, int srcHeight, ByteBuffer dstY, int dstStrideY, int dstOffsetY, ByteBuffer dstUV, int dstStrideUV, int dstOffsetUV, int dstWidth, int dstHeight, int filterMode);
}
