package com.google.ar.sceneform.rendering;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class Texture {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes4.dex */
    public static class Sampler {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static final class MagFilter {
            public static final MagFilter LINEAR;
            public static final MagFilter NEAREST;
            public static final /* synthetic */ MagFilter[] b;

            static {
                MagFilter magFilter = new MagFilter("NEAREST", 0);
                NEAREST = magFilter;
                MagFilter magFilter2 = new MagFilter("LINEAR", 1);
                LINEAR = magFilter2;
                b = new MagFilter[]{magFilter, magFilter2};
            }

            public static MagFilter valueOf(String str) {
                return (MagFilter) Enum.valueOf(MagFilter.class, str);
            }

            public static MagFilter[] values() {
                return (MagFilter[]) b.clone();
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static final class MinFilter {
            public static final MinFilter LINEAR;
            public static final MinFilter LINEAR_MIPMAP_LINEAR;
            public static final MinFilter LINEAR_MIPMAP_NEAREST;
            public static final MinFilter NEAREST;
            public static final MinFilter NEAREST_MIPMAP_LINEAR;
            public static final MinFilter NEAREST_MIPMAP_NEAREST;
            public static final /* synthetic */ MinFilter[] b;

            static {
                MinFilter minFilter = new MinFilter("NEAREST", 0);
                NEAREST = minFilter;
                MinFilter minFilter2 = new MinFilter("LINEAR", 1);
                LINEAR = minFilter2;
                MinFilter minFilter3 = new MinFilter("NEAREST_MIPMAP_NEAREST", 2);
                NEAREST_MIPMAP_NEAREST = minFilter3;
                MinFilter minFilter4 = new MinFilter("LINEAR_MIPMAP_NEAREST", 3);
                LINEAR_MIPMAP_NEAREST = minFilter4;
                MinFilter minFilter5 = new MinFilter("NEAREST_MIPMAP_LINEAR", 4);
                NEAREST_MIPMAP_LINEAR = minFilter5;
                MinFilter minFilter6 = new MinFilter("LINEAR_MIPMAP_LINEAR", 5);
                LINEAR_MIPMAP_LINEAR = minFilter6;
                b = new MinFilter[]{minFilter, minFilter2, minFilter3, minFilter4, minFilter5, minFilter6};
            }

            public static MinFilter valueOf(String str) {
                return (MinFilter) Enum.valueOf(MinFilter.class, str);
            }

            public static MinFilter[] values() {
                return (MinFilter[]) b.clone();
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static final class WrapMode {
            public static final WrapMode CLAMP_TO_EDGE;
            public static final WrapMode MIRRORED_REPEAT;
            public static final WrapMode REPEAT;
            public static final /* synthetic */ WrapMode[] b;

            static {
                WrapMode wrapMode = new WrapMode("CLAMP_TO_EDGE", 0);
                CLAMP_TO_EDGE = wrapMode;
                WrapMode wrapMode2 = new WrapMode("REPEAT", 1);
                REPEAT = wrapMode2;
                WrapMode wrapMode3 = new WrapMode("MIRRORED_REPEAT", 2);
                MIRRORED_REPEAT = wrapMode3;
                b = new WrapMode[]{wrapMode, wrapMode2, wrapMode3};
            }

            public static WrapMode valueOf(String str) {
                return (WrapMode) Enum.valueOf(WrapMode.class, str);
            }

            public static WrapMode[] values() {
                return (WrapMode[]) b.clone();
            }
        }
    }

    private Texture(TextureInternalData textureInternalData) {
    }
}
