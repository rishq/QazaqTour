package com.google.android.filament;

import defpackage.k530;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class ToneMapper {
    private final long mNativeObject;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class ACES extends ToneMapper {
        public ACES() {
            super(ToneMapper.nCreateACESToneMapper(), 0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class ACESLegacy extends ToneMapper {
        public ACESLegacy() {
            super(ToneMapper.nCreateACESLegacyToneMapper(), 0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class Filmic extends ToneMapper {
        public Filmic() {
            super(ToneMapper.nCreateFilmicToneMapper(), 0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class Linear extends ToneMapper {
        public Linear() {
            super(ToneMapper.nCreateLinearToneMapper(), 0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class PBRNeutralToneMapper extends ToneMapper {
        public PBRNeutralToneMapper() {
            super(ToneMapper.nCreatePBRNeutralToneMapper(), 0);
        }
    }

    private ToneMapper(long j) {
        this.mNativeObject = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nCreateACESLegacyToneMapper();

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nCreateACESToneMapper();

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nCreateAgxToneMapper(int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nCreateFilmicToneMapper();

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nCreateGenericToneMapper(float f, float f2, float f3, float f4);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nCreateLinearToneMapper();

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nCreatePBRNeutralToneMapper();

    private static native void nDestroyToneMapper(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native float nGenericGetContrast(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native float nGenericGetHdrMax(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native float nGenericGetMidGrayIn(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native float nGenericGetMidGrayOut(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nGenericSetContrast(long j, float f);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nGenericSetHdrMax(long j, float f);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nGenericSetMidGrayIn(long j, float f);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nGenericSetMidGrayOut(long j, float f);

    public void finalize() throws Throwable {
        try {
            super.finalize();
        } finally {
            nDestroyToneMapper(this.mNativeObject);
        }
    }

    public long getNativeObject() {
        long j = this.mNativeObject;
        if (j != 0) {
            return j;
        }
        k530.f("Calling method on destroyed ToneMapper");
        return 0L;
    }

    public /* synthetic */ ToneMapper(long j, int i) {
        this(j);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class Agx extends ToneMapper {

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public enum AgxLook {
            NONE,
            PUNCHY,
            GOLDEN
        }

        public Agx(AgxLook agxLook) {
            super(ToneMapper.nCreateAgxToneMapper(agxLook.ordinal()), 0);
        }

        public Agx() {
            this(AgxLook.NONE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class Generic extends ToneMapper {
        public Generic() {
            this(1.55f, 0.18f, 0.215f, 10.0f);
        }

        public float getContrast() {
            return ToneMapper.nGenericGetContrast(getNativeObject());
        }

        public float getHdrMax() {
            return ToneMapper.nGenericGetHdrMax(getNativeObject());
        }

        public float getMidGrayIn() {
            return ToneMapper.nGenericGetMidGrayIn(getNativeObject());
        }

        public float getMidGrayOut() {
            return ToneMapper.nGenericGetMidGrayOut(getNativeObject());
        }

        public void setContrast(float f) {
            ToneMapper.nGenericSetContrast(getNativeObject(), f);
        }

        public void setHdrMax(float f) {
            ToneMapper.nGenericSetHdrMax(getNativeObject(), f);
        }

        public void setMidGrayIn(float f) {
            ToneMapper.nGenericSetMidGrayIn(getNativeObject(), f);
        }

        public void setMidGrayOut(float f) {
            ToneMapper.nGenericSetMidGrayOut(getNativeObject(), f);
        }

        public Generic(float f, float f2, float f3, float f4) {
            super(ToneMapper.nCreateGenericToneMapper(f, f2, f3, f4), 0);
        }
    }
}
