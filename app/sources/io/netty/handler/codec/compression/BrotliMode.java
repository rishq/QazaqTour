package io.netty.handler.codec.compression;

import com.aayushatharva.brotli4j.encoder.Encoder;
import defpackage.qfu;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public enum BrotliMode {
    GENERIC,
    TEXT,
    FONT;

    /* JADX INFO: renamed from: io.netty.handler.codec.compression.BrotliMode$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$BrotliMode;

        static {
            int[] iArr = new int[BrotliMode.values().length];
            $SwitchMap$io$netty$handler$codec$compression$BrotliMode = iArr;
            try {
                iArr[BrotliMode.GENERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$BrotliMode[BrotliMode.TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$netty$handler$codec$compression$BrotliMode[BrotliMode.FONT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public Encoder.Mode adapt() {
        int i = AnonymousClass1.$SwitchMap$io$netty$handler$codec$compression$BrotliMode[ordinal()];
        if (i == 1) {
            return Encoder.Mode.GENERIC;
        }
        if (i == 2) {
            return Encoder.Mode.TEXT;
        }
        if (i == 3) {
            return Encoder.Mode.FONT;
        }
        qfu.h(this, "Unsupported enum value: ");
        return null;
    }
}
