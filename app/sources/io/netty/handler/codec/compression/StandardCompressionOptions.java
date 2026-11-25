package io.netty.handler.codec.compression;

import com.aayushatharva.brotli4j.encoder.Encoder;
import io.netty.handler.codec.rtsp.RtspHeaders;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class StandardCompressionOptions {
    private StandardCompressionOptions() {
    }

    public static BrotliOptions brotli(int i, int i2, BrotliMode brotliMode) {
        ObjectUtil.checkInRange(i, 0, 11, "quality");
        ObjectUtil.checkInRange(i2, 10, 24, "window");
        ObjectUtil.checkNotNull(brotliMode, RtspHeaders.Values.MODE);
        return new BrotliOptions(new Encoder.Parameters().setQuality(i).setWindow(i2).setMode(brotliMode.adapt()));
    }

    public static DeflateOptions deflate(int i, int i2, int i3) {
        return new DeflateOptions(i, i2, i3);
    }

    public static GzipOptions gzip(int i, int i2, int i3) {
        return new GzipOptions(i, i2, i3);
    }

    public static SnappyOptions snappy() {
        return new SnappyOptions();
    }

    public static ZstdOptions zstd(int i, int i2, int i3) {
        return new ZstdOptions(i, i2, i3);
    }

    public static DeflateOptions deflate() {
        return DeflateOptions.DEFAULT;
    }

    public static GzipOptions gzip() {
        return GzipOptions.DEFAULT;
    }

    public static ZstdOptions zstd() {
        return ZstdOptions.DEFAULT;
    }

    @Deprecated
    public static BrotliOptions brotli(Encoder.Parameters parameters) {
        return new BrotliOptions(parameters);
    }

    public static BrotliOptions brotli() {
        return BrotliOptions.DEFAULT;
    }
}
