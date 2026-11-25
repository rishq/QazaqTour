package io.netty.handler.codec.compression;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
final class ZstdConstants {
    static final int DEFAULT_BLOCK_SIZE = 65536;
    static final int DEFAULT_COMPRESSION_LEVEL;
    static final int MAX_BLOCK_SIZE;
    static final int MAX_COMPRESSION_LEVEL;
    static final int MIN_COMPRESSION_LEVEL;

    static {
        int iDefaultCompressionLevel = com.github.luben.zstd.Zstd.defaultCompressionLevel();
        DEFAULT_COMPRESSION_LEVEL = iDefaultCompressionLevel;
        MIN_COMPRESSION_LEVEL = com.github.luben.zstd.Zstd.minCompressionLevel();
        MAX_COMPRESSION_LEVEL = com.github.luben.zstd.Zstd.maxCompressionLevel();
        MAX_BLOCK_SIZE = 1 << (iDefaultCompressionLevel + 22);
    }

    private ZstdConstants() {
    }
}
