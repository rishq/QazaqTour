package io.netty.handler.codec.http;

import defpackage.i1f;
import defpackage.k530;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.handler.codec.compression.Brotli;
import io.netty.handler.codec.compression.BrotliEncoder;
import io.netty.handler.codec.compression.BrotliOptions;
import io.netty.handler.codec.compression.CompressionOptions;
import io.netty.handler.codec.compression.DeflateOptions;
import io.netty.handler.codec.compression.GzipOptions;
import io.netty.handler.codec.compression.SnappyFrameEncoder;
import io.netty.handler.codec.compression.SnappyOptions;
import io.netty.handler.codec.compression.StandardCompressionOptions;
import io.netty.handler.codec.compression.ZlibCodecFactory;
import io.netty.handler.codec.compression.ZlibWrapper;
import io.netty.handler.codec.compression.Zstd;
import io.netty.handler.codec.compression.ZstdEncoder;
import io.netty.handler.codec.compression.ZstdOptions;
import io.netty.util.internal.ObjectUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public class HttpContentCompressor extends HttpContentEncoder {
    private final BrotliOptions brotliOptions;
    private final int contentSizeThreshold;
    private ChannelHandlerContext ctx;
    private final DeflateOptions deflateOptions;
    private final Map<String, CompressionEncoderFactory> factories;
    private final GzipOptions gzipOptions;
    private final SnappyOptions snappyOptions;
    private final ZstdOptions zstdOptions;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public final class BrEncoderFactory implements CompressionEncoderFactory {
        private BrEncoderFactory() {
        }

        @Override // io.netty.handler.codec.http.CompressionEncoderFactory
        public MessageToByteEncoder<ByteBuf> createEncoder() {
            return new BrotliEncoder(HttpContentCompressor.this.brotliOptions.parameters());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public final class DeflateEncoderFactory implements CompressionEncoderFactory {
        private DeflateEncoderFactory() {
        }

        @Override // io.netty.handler.codec.http.CompressionEncoderFactory
        public MessageToByteEncoder<ByteBuf> createEncoder() {
            return ZlibCodecFactory.newZlibEncoder(ZlibWrapper.ZLIB, HttpContentCompressor.this.deflateOptions.compressionLevel(), HttpContentCompressor.this.deflateOptions.windowBits(), HttpContentCompressor.this.deflateOptions.memLevel());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public final class GzipEncoderFactory implements CompressionEncoderFactory {
        private GzipEncoderFactory() {
        }

        @Override // io.netty.handler.codec.http.CompressionEncoderFactory
        public MessageToByteEncoder<ByteBuf> createEncoder() {
            return ZlibCodecFactory.newZlibEncoder(ZlibWrapper.GZIP, HttpContentCompressor.this.gzipOptions.compressionLevel(), HttpContentCompressor.this.gzipOptions.windowBits(), HttpContentCompressor.this.gzipOptions.memLevel());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class SnappyEncoderFactory implements CompressionEncoderFactory {
        private SnappyEncoderFactory() {
        }

        @Override // io.netty.handler.codec.http.CompressionEncoderFactory
        public MessageToByteEncoder<ByteBuf> createEncoder() {
            return new SnappyFrameEncoder();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public final class ZstdEncoderFactory implements CompressionEncoderFactory {
        private ZstdEncoderFactory() {
        }

        @Override // io.netty.handler.codec.http.CompressionEncoderFactory
        public MessageToByteEncoder<ByteBuf> createEncoder() {
            return new ZstdEncoder(HttpContentCompressor.this.zstdOptions.compressionLevel(), HttpContentCompressor.this.zstdOptions.blockSize(), HttpContentCompressor.this.zstdOptions.maxEncodeSize());
        }
    }

    public HttpContentCompressor(int i, CompressionOptions... compressionOptionsArr) {
        this.contentSizeThreshold = ObjectUtil.checkPositiveOrZero(i, "contentSizeThreshold");
        compressionOptionsArr = (compressionOptionsArr == null || compressionOptionsArr.length == 0) ? defaultCompressionOptions(StandardCompressionOptions.gzip(), StandardCompressionOptions.deflate()) : compressionOptionsArr;
        ObjectUtil.deepCheckNotNull("compressionOptions", compressionOptionsArr);
        GzipOptions gzipOptions = null;
        DeflateOptions deflateOptions = null;
        BrotliOptions brotliOptions = null;
        ZstdOptions zstdOptions = null;
        SnappyOptions snappyOptions = null;
        for (CompressionOptions compressionOptions : compressionOptionsArr) {
            if (Brotli.isAvailable() && (compressionOptions instanceof BrotliOptions)) {
                brotliOptions = (BrotliOptions) compressionOptions;
            } else if (compressionOptions instanceof GzipOptions) {
                gzipOptions = (GzipOptions) compressionOptions;
            } else if (compressionOptions instanceof DeflateOptions) {
                deflateOptions = (DeflateOptions) compressionOptions;
            } else if (Zstd.isAvailable() && (compressionOptions instanceof ZstdOptions)) {
                zstdOptions = (ZstdOptions) compressionOptions;
            } else {
                if (!(compressionOptions instanceof SnappyOptions)) {
                    i1f.i(compressionOptions, "Unsupported CompressionOptions: ");
                    throw null;
                }
                snappyOptions = (SnappyOptions) compressionOptions;
            }
        }
        this.gzipOptions = gzipOptions;
        this.deflateOptions = deflateOptions;
        this.brotliOptions = brotliOptions;
        this.zstdOptions = zstdOptions;
        this.snappyOptions = snappyOptions;
        HashMap map = new HashMap();
        this.factories = map;
        if (gzipOptions != null) {
            map.put("gzip", new GzipEncoderFactory());
        }
        if (deflateOptions != null) {
            map.put("deflate", new DeflateEncoderFactory());
        }
        if (Brotli.isAvailable() && brotliOptions != null) {
            map.put("br", new BrEncoderFactory());
        }
        if (zstdOptions != null) {
            map.put("zstd", new ZstdEncoderFactory());
        }
        if (snappyOptions != null) {
            map.put("snappy", new SnappyEncoderFactory());
        }
    }

    private static CompressionOptions[] defaultCompressionOptions(GzipOptions gzipOptions, DeflateOptions deflateOptions) {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(gzipOptions);
        arrayList.add(deflateOptions);
        arrayList.add(StandardCompressionOptions.snappy());
        if (Brotli.isAvailable()) {
            arrayList.add(StandardCompressionOptions.brotli());
        }
        if (Zstd.isAvailable()) {
            arrayList.add(StandardCompressionOptions.zstd());
        }
        return (CompressionOptions[]) arrayList.toArray(new CompressionOptions[0]);
    }

    @Override // io.netty.handler.codec.http.HttpContentEncoder
    public HttpContentEncoder.Result beginEncode(HttpResponse httpResponse, String str) throws Exception {
        String strDetermineEncoding;
        if ((this.contentSizeThreshold > 0 && (httpResponse instanceof HttpContent) && ((HttpContent) httpResponse).content().readableBytes() < this.contentSizeThreshold) || httpResponse.headers().get(HttpHeaderNames.CONTENT_ENCODING) != null || (strDetermineEncoding = determineEncoding(str)) == null) {
            return null;
        }
        CompressionEncoderFactory compressionEncoderFactory = this.factories.get(strDetermineEncoding);
        if (compressionEncoderFactory != null) {
            return new HttpContentEncoder.Result(strDetermineEncoding, new EmbeddedChannel(this.ctx.channel().id(), this.ctx.channel().metadata().hasDisconnect(), this.ctx.channel().config(), compressionEncoderFactory.createEncoder()));
        }
        k530.f("Couldn't find CompressionEncoderFactory: ".concat(strDetermineEncoding));
        return null;
    }

    public String determineEncoding(String str) {
        String[] strArrSplit = str.split(",");
        int length = strArrSplit.length;
        int i = 0;
        float f = -1.0f;
        float f2 = -1.0f;
        float f3 = -1.0f;
        float f4 = -1.0f;
        float f5 = -1.0f;
        float f6 = -1.0f;
        while (true) {
            float f7 = 0.0f;
            if (i >= length) {
                break;
            }
            String str2 = strArrSplit[i];
            String[] strArr = strArrSplit;
            int iIndexOf = str2.indexOf(61);
            int i2 = length;
            if (iIndexOf != -1) {
                try {
                    f7 = Float.parseFloat(str2.substring(iIndexOf + 1));
                } catch (NumberFormatException unused) {
                }
            } else {
                f7 = 1.0f;
            }
            if (str2.contains("*")) {
                f6 = f7;
            } else if (str2.contains("br") && f7 > f) {
                f = f7;
            } else if (str2.contains("zstd") && f7 > f2) {
                f2 = f7;
            } else if (str2.contains("snappy") && f7 > f3) {
                f3 = f7;
            } else if (str2.contains("gzip") && f7 > f4) {
                f4 = f7;
            } else if (str2.contains("deflate") && f7 > f5) {
                f5 = f7;
            }
            i++;
            strArrSplit = strArr;
            length = i2;
        }
        if (f > 0.0f || f2 > 0.0f || f3 > 0.0f || f4 > 0.0f || f5 > 0.0f) {
            if (f != -1.0f && f >= f2 && this.brotliOptions != null) {
                return "br";
            }
            if (f2 != -1.0f && f2 >= f3 && this.zstdOptions != null) {
                return "zstd";
            }
            if (f3 != -1.0f && f3 >= f4 && this.snappyOptions != null) {
                return "snappy";
            }
            if (f4 != -1.0f && f4 >= f5 && this.gzipOptions != null) {
                return "gzip";
            }
            if (f5 != -1.0f && this.deflateOptions != null) {
                return "deflate";
            }
        }
        if (f6 <= 0.0f) {
            return null;
        }
        if (f == -1.0f && this.brotliOptions != null) {
            return "br";
        }
        if (f2 == -1.0f && this.zstdOptions != null) {
            return "zstd";
        }
        if (f3 == -1.0f && this.snappyOptions != null) {
            return "snappy";
        }
        if (f4 == -1.0f && this.gzipOptions != null) {
            return "gzip";
        }
        if (f5 != -1.0f || this.deflateOptions == null) {
            return null;
        }
        return "deflate";
    }

    @Deprecated
    public ZlibWrapper determineWrapper(String str) {
        String[] strArrSplit = str.split(",");
        int length = strArrSplit.length;
        int i = 0;
        float f = -1.0f;
        float f2 = -1.0f;
        float f3 = -1.0f;
        while (true) {
            float f4 = 0.0f;
            if (i >= length) {
                break;
            }
            String str2 = strArrSplit[i];
            int iIndexOf = str2.indexOf(61);
            if (iIndexOf != -1) {
                try {
                    f4 = Float.parseFloat(str2.substring(iIndexOf + 1));
                } catch (NumberFormatException unused) {
                }
            } else {
                f4 = 1.0f;
            }
            if (str2.contains("*")) {
                f3 = f4;
            } else if (str2.contains("gzip") && f4 > f) {
                f = f4;
            } else if (str2.contains("deflate") && f4 > f2) {
                f2 = f4;
            }
            i++;
        }
        if (f > 0.0f || f2 > 0.0f) {
            return f >= f2 ? ZlibWrapper.GZIP : ZlibWrapper.ZLIB;
        }
        if (f3 <= 0.0f) {
            return null;
        }
        if (f == -1.0f) {
            return ZlibWrapper.GZIP;
        }
        if (f2 == -1.0f) {
            return ZlibWrapper.ZLIB;
        }
        return null;
    }

    @Override // io.netty.channel.ChannelHandlerAdapter, io.netty.channel.ChannelHandler
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.ctx = channelHandlerContext;
    }

    @Deprecated
    public HttpContentCompressor(int i) {
        this(i, 15, 8, 0);
    }

    @Deprecated
    public HttpContentCompressor(int i, int i2, int i3) {
        this(i, i2, i3, 0);
    }

    @Deprecated
    public HttpContentCompressor(int i, int i2, int i3, int i4) {
        this(i4, defaultCompressionOptions(StandardCompressionOptions.gzip(ObjectUtil.checkInRange(i, 0, 9, "compressionLevel"), ObjectUtil.checkInRange(i2, 9, 15, "windowBits"), ObjectUtil.checkInRange(i3, 1, 9, "memLevel")), StandardCompressionOptions.deflate(ObjectUtil.checkInRange(i, 0, 9, "compressionLevel"), ObjectUtil.checkInRange(i2, 9, 15, "windowBits"), ObjectUtil.checkInRange(i3, 1, 9, "memLevel"))));
    }

    public HttpContentCompressor(CompressionOptions... compressionOptionsArr) {
        this(0, compressionOptionsArr);
    }

    public HttpContentCompressor() {
        this(0, null);
    }
}
