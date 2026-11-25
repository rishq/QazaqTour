package io.netty.handler.codec.compression;

import com.aayushatharva.brotli4j.encoder.Encoder;
import defpackage.i1f;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class BrotliOptions implements CompressionOptions {
    static final BrotliOptions DEFAULT = new BrotliOptions(new Encoder.Parameters().setQuality(4).setMode(Encoder.Mode.TEXT));
    private final Encoder.Parameters parameters;

    public BrotliOptions(Encoder.Parameters parameters) {
        if (Brotli.isAvailable()) {
            this.parameters = (Encoder.Parameters) ObjectUtil.checkNotNull(parameters, "Parameters");
        } else {
            i1f.n("Brotli is not available", Brotli.cause());
            throw null;
        }
    }

    public Encoder.Parameters parameters() {
        return this.parameters;
    }
}
