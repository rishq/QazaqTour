package com.google.android.filament;

import defpackage.k530;
import java.util.EnumSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class View {
    private AmbientOcclusionOptions mAmbientOcclusionOptions;
    private BlendMode mBlendMode;
    private BloomOptions mBloomOptions;
    private Camera mCamera;
    private ColorGrading mColorGrading;
    private DepthOfFieldOptions mDepthOfFieldOptions;
    private DynamicResolutionOptions mDynamicResolution;
    private FogOptions mFogOptions;
    private GuardBandOptions mGuardBandOptions;
    private MultiSampleAntiAliasingOptions mMultiSampleAntiAliasingOptions;
    private String mName;
    private long mNativeObject;
    private RenderQuality mRenderQuality;
    private RenderTarget mRenderTarget;
    private Scene mScene;
    private ScreenSpaceReflectionsOptions mScreenSpaceReflectionsOptions;
    private SoftShadowOptions mSoftShadowOptions;
    private StereoscopicOptions mStereoscopicOptions;
    private TemporalAntiAliasingOptions mTemporalAntiAliasingOptions;
    private Viewport mViewport = new Viewport(0, 0, 0, 0);
    private VignetteOptions mVignetteOptions;
    private VsmShadowOptions mVsmShadowOptions;
    private static final AntiAliasing[] sAntiAliasingValues = AntiAliasing.values();
    private static final Dithering[] sDitheringValues = Dithering.values();
    private static final AmbientOcclusion[] sAmbientOcclusionValues = AmbientOcclusion.values();

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Deprecated
    public enum AmbientOcclusion {
        NONE,
        SSAO
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class AmbientOcclusionOptions {
        public boolean bentNormals;
        public boolean enabled;
        public QualityLevel lowPassFilter;
        public float minHorizonAngleRad;
        public QualityLevel quality;
        public float ssctContactDistanceMax;
        public float ssctDepthBias;
        public float ssctDepthSlopeBias;
        public boolean ssctEnabled;
        public float ssctIntensity;
        public float ssctLightConeRad;
        public float[] ssctLightDirection;
        public int ssctRayCount;
        public int ssctSampleCount;
        public float ssctShadowDistance;
        public QualityLevel upsampling;
        public float radius = 0.3f;
        public float power = 1.0f;
        public float bias = 5.0E-4f;
        public float resolution = 0.5f;
        public float intensity = 1.0f;
        public float bilateralThreshold = 0.05f;

        public AmbientOcclusionOptions() {
            QualityLevel qualityLevel = QualityLevel.LOW;
            this.quality = qualityLevel;
            this.lowPassFilter = QualityLevel.MEDIUM;
            this.upsampling = qualityLevel;
            this.enabled = false;
            this.bentNormals = false;
            this.minHorizonAngleRad = 0.0f;
            this.ssctLightConeRad = 1.0f;
            this.ssctShadowDistance = 0.3f;
            this.ssctContactDistanceMax = 1.0f;
            this.ssctIntensity = 0.8f;
            this.ssctLightDirection = new float[]{0.0f, -1.0f, 0.0f};
            this.ssctDepthBias = 0.01f;
            this.ssctDepthSlopeBias = 0.01f;
            this.ssctSampleCount = 4;
            this.ssctRayCount = 1;
            this.ssctEnabled = false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum AntiAliasing {
        NONE,
        FXAA
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    public enum BlendMode {
        OPAQUE,
        TRANSLUCENT
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class BloomOptions {
        public Texture dirt = null;
        public float dirtStrength = 0.2f;
        public float strength = 0.1f;
        public int resolution = 384;
        public int levels = 6;
        public BlendMode blendMode = BlendMode.ADD;
        public boolean threshold = true;
        public boolean enabled = false;
        public float highlight = 1000.0f;
        public QualityLevel quality = QualityLevel.LOW;
        public boolean lensFlare = false;
        public boolean starburst = true;
        public float chromaticAberration = 0.005f;
        public int ghostCount = 4;
        public float ghostSpacing = 0.6f;
        public float ghostThreshold = 10.0f;
        public float haloThickness = 0.1f;
        public float haloRadius = 0.4f;
        public float haloThreshold = 10.0f;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public enum BlendMode {
            ADD,
            INTERPOLATE
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class DepthOfFieldOptions {
        public float cocScale = 1.0f;
        public float cocAspectRatio = 1.0f;
        public float maxApertureDiameter = 0.01f;
        public boolean enabled = false;
        public Filter filter = Filter.MEDIAN;
        public boolean nativeResolution = false;
        public int foregroundRingCount = 0;
        public int backgroundRingCount = 0;
        public int fastGatherRingCount = 0;
        public int maxForegroundCOC = 0;
        public int maxBackgroundCOC = 0;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public enum Filter {
            NONE,
            UNUSED,
            MEDIAN
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum Dithering {
        NONE,
        TEMPORAL
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class DynamicResolutionOptions {
        public float minScale = 0.5f;
        public float maxScale = 1.0f;
        public float sharpness = 0.9f;
        public boolean enabled = false;
        public boolean homogeneousScaling = false;
        public QualityLevel quality = QualityLevel.LOW;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class FogOptions {
        public float distance = 0.0f;
        public float cutOffDistance = Float.POSITIVE_INFINITY;
        public float maximumOpacity = 1.0f;
        public float height = 0.0f;
        public float heightFalloff = 1.0f;
        public float[] color = {1.0f, 1.0f, 1.0f};
        public float density = 0.1f;
        public float inScatteringStart = 0.0f;
        public float inScatteringSize = -1.0f;
        public boolean fogColorFromIbl = false;
        public Texture skyColor = null;
        public boolean enabled = false;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class GuardBandOptions {
        public boolean enabled = false;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class InternalOnPickCallback implements Runnable {
        float mDepth;
        float mFragCoordsX;
        float mFragCoordsY;
        float mFragCoordsZ;
        private final PickingQueryResult mPickingQueryResult = new PickingQueryResult();
        int mRenderable;
        private final OnPickCallback mUserCallback;

        public InternalOnPickCallback(OnPickCallback onPickCallback) {
            this.mUserCallback = onPickCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            PickingQueryResult pickingQueryResult = this.mPickingQueryResult;
            pickingQueryResult.renderable = this.mRenderable;
            pickingQueryResult.depth = this.mDepth;
            float[] fArr = pickingQueryResult.fragCoords;
            fArr[0] = this.mFragCoordsX;
            fArr[1] = this.mFragCoordsY;
            fArr[2] = this.mFragCoordsZ;
            this.mUserCallback.onPick(pickingQueryResult);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class MultiSampleAntiAliasingOptions {
        public boolean enabled = false;
        public int sampleCount = 4;
        public boolean customResolve = false;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public interface OnPickCallback {
        void onPick(PickingQueryResult pickingQueryResult);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class PickingQueryResult {
        public float depth;
        public float[] fragCoords = new float[3];
        public int renderable;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum QualityLevel {
        LOW,
        MEDIUM,
        HIGH,
        ULTRA
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class RenderQuality {
        public QualityLevel hdrColorBuffer = QualityLevel.HIGH;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class ScreenSpaceReflectionsOptions {
        public float thickness = 0.1f;
        public float bias = 0.01f;
        public float maxDistance = 3.0f;
        public float stride = 2.0f;
        public boolean enabled = false;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum ShadowType {
        PCF,
        VSM,
        DPCF,
        PCSS,
        PCFd
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class SoftShadowOptions {
        public float penumbraScale = 1.0f;
        public float penumbraRatioScale = 1.0f;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class StereoscopicOptions {
        public boolean enabled = false;
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v1 com.google.android.filament.View$TargetBufferFlags, still in use, count: 1, list:
  (r1v1 com.google.android.filament.View$TargetBufferFlags) from 0x0050: INVOKE 
  (r0v0 com.google.android.filament.View$TargetBufferFlags)
  (r1v1 com.google.android.filament.View$TargetBufferFlags)
  (r2v2 com.google.android.filament.View$TargetBufferFlags)
  (r3v2 com.google.android.filament.View$TargetBufferFlags)
 STATIC call: java.util.EnumSet.of(java.lang.Enum, java.lang.Enum, java.lang.Enum, java.lang.Enum):java.util.EnumSet A[MD:<E extends java.lang.Enum<E>>:(E extends java.lang.Enum<E>, E extends java.lang.Enum<E>, E extends java.lang.Enum<E>, E extends java.lang.Enum<E>):java.util.EnumSet<E extends java.lang.Enum<E>> (c), WRAPPED] (LINE:81)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class TargetBufferFlags {
        COLOR0(1),
        COLOR1(2),
        COLOR2(4),
        COLOR3(8),
        DEPTH(16),
        STENCIL(32);

        public static EnumSet<TargetBufferFlags> ALL;
        public static EnumSet<TargetBufferFlags> ALL_COLOR;
        public static EnumSet<TargetBufferFlags> DEPTH_STENCIL;
        public static EnumSet<TargetBufferFlags> NONE;
        private int mFlags;

        static {
            TargetBufferFlags targetBufferFlags = COLOR0;
            TargetBufferFlags targetBufferFlags2 = STENCIL;
            NONE = EnumSet.noneOf(TargetBufferFlags.class);
            ALL_COLOR = EnumSet.of(targetBufferFlags, targetBufferFlags, targetBufferFlags, targetBufferFlags);
            DEPTH_STENCIL = EnumSet.of(targetBufferFlags, targetBufferFlags2);
            ALL = EnumSet.range(targetBufferFlags, targetBufferFlags2);
        }

        private TargetBufferFlags(int i) {
            super(str, i);
            this.mFlags = i;
        }

        public static int flags(EnumSet<TargetBufferFlags> enumSet) {
            Iterator<TargetBufferFlags> it = enumSet.iterator();
            int i = 0;
            while (it.hasNext()) {
                i |= it.next().mFlags;
            }
            return i;
        }

        public static TargetBufferFlags valueOf(String str) {
            return (TargetBufferFlags) Enum.valueOf(TargetBufferFlags.class, str);
        }

        public static TargetBufferFlags[] values() {
            return (TargetBufferFlags[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class TemporalAntiAliasingOptions {
        public float filterWidth = 1.0f;
        public float feedback = 0.12f;
        public float lodBias = -1.0f;
        public float sharpness = 0.0f;
        public boolean enabled = false;
        public boolean upscaling = false;
        public boolean filterHistory = true;
        public boolean filterInput = true;
        public boolean useYCoCg = false;
        public BoxType boxType = BoxType.AABB;
        public BoxClipping boxClipping = BoxClipping.ACCURATE;
        public JitterPattern jitterPattern = JitterPattern.HALTON_23_X16;
        public float varianceGamma = 1.0f;
        public boolean preventFlickering = false;
        public boolean historyReprojection = true;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public enum BoxClipping {
            ACCURATE,
            CLAMP,
            NONE
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public enum BoxType {
            AABB,
            VARIANCE,
            AABB_VARIANCE
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public enum JitterPattern {
            RGSS_X4,
            UNIFORM_HELIX_X4,
            HALTON_23_X8,
            HALTON_23_X16,
            HALTON_23_X32
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Deprecated
    public enum ToneMapping {
        LINEAR,
        ACES
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class VignetteOptions {
        public float midPoint = 0.5f;
        public float roundness = 0.5f;
        public float feather = 0.5f;
        public float[] color = {0.0f, 0.0f, 0.0f, 1.0f};
        public boolean enabled = false;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class VsmShadowOptions {
        public int anisotropy = 0;
        public boolean mipmapping = false;
        public int msaaSamples = 1;
        public boolean highPrecision = false;
        public float minVarianceScale = 0.5f;
        public float lightBleedReduction = 0.15f;
    }

    public View(long j) {
        this.mNativeObject = j;
    }

    private static native void nClearFrameHistory(long j, long j2);

    private static native int nGetAmbientOcclusion(long j);

    private static native int nGetAntiAliasing(long j);

    private static native int nGetDithering(long j);

    private static native int nGetFogEntity(long j);

    private static native void nGetMaterialGlobal(long j, int i, float[] fArr);

    private static native int nGetSampleCount(long j);

    private static native boolean nHasCamera(long j);

    private static native boolean nIsFrontFaceWindingInverted(long j);

    private static native boolean nIsPostProcessingEnabled(long j);

    private static native boolean nIsScreenSpaceRefractionEnabled(long j);

    private static native boolean nIsShadowingEnabled(long j);

    private static native boolean nIsStencilBufferEnabled(long j);

    private static native boolean nIsTransparentPickingEnabled(long j);

    private static native void nPick(long j, int i, int i2, Object obj, InternalOnPickCallback internalOnPickCallback);

    private static native void nSetAmbientOcclusion(long j, int i);

    private static native void nSetAmbientOcclusionOptions(long j, float f, float f2, float f3, float f4, float f5, float f6, int i, int i2, int i3, boolean z, boolean z2, float f7);

    private static native void nSetAntiAliasing(long j, int i);

    private static native void nSetBlendMode(long j, int i);

    private static native void nSetBloomOptions(long j, long j2, float f, float f2, int i, int i2, int i3, boolean z, boolean z2, float f3, boolean z3, boolean z4, float f4, int i4, float f5, float f6, float f7, float f8, float f9);

    private static native void nSetCamera(long j, long j2);

    private static native void nSetColorGrading(long j, long j2);

    private static native void nSetDepthOfFieldOptions(long j, float f, float f2, boolean z, int i, boolean z2, int i2, int i3, int i4, int i5, int i6);

    private static native void nSetDithering(long j, int i);

    private static native void nSetDynamicLightingOptions(long j, float f, float f2);

    private static native void nSetDynamicResolutionOptions(long j, boolean z, boolean z2, float f, float f2, float f3, int i);

    private static native void nSetFogOptions(long j, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, boolean z, long j2, boolean z2);

    private static native void nSetFrontFaceWindingInverted(long j, boolean z);

    private static native void nSetGuardBandOptions(long j, boolean z);

    private static native void nSetMaterialGlobal(long j, int i, float f, float f2, float f3, float f4);

    private static native void nSetMultiSampleAntiAliasingOptions(long j, boolean z, int i, boolean z2);

    private static native void nSetName(long j, String str);

    private static native void nSetPostProcessingEnabled(long j, boolean z);

    private static native void nSetRenderQuality(long j, int i);

    private static native void nSetRenderTarget(long j, long j2);

    private static native void nSetSSCTOptions(long j, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int i, int i2, boolean z);

    private static native void nSetSampleCount(long j, int i);

    private static native void nSetScene(long j, long j2);

    private static native void nSetScreenSpaceReflectionsOptions(long j, float f, float f2, float f3, float f4, boolean z);

    private static native void nSetScreenSpaceRefractionEnabled(long j, boolean z);

    private static native void nSetShadowType(long j, int i);

    private static native void nSetShadowingEnabled(long j, boolean z);

    private static native void nSetSoftShadowOptions(long j, float f, float f2);

    private static native void nSetStencilBufferEnabled(long j, boolean z);

    private static native void nSetStereoscopicOptions(long j, boolean z);

    private static native void nSetTemporalAntiAliasingOptions(long j, float f, float f2, boolean z);

    private static native void nSetTransparentPickingEnabled(long j, boolean z);

    private static native void nSetViewport(long j, int i, int i2, int i3, int i4);

    private static native void nSetVignetteOptions(long j, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z);

    private static native void nSetVisibleLayers(long j, int i, int i2);

    private static native void nSetVsmShadowOptions(long j, int i, boolean z, boolean z2, float f, float f2);

    public void clearFrameHistory(Engine engine) {
        nClearFrameHistory(getNativeObject(), engine.getNativeObject());
    }

    public void clearNativeObject() {
        this.mNativeObject = 0L;
    }

    @Deprecated
    public AmbientOcclusion getAmbientOcclusion() {
        return sAmbientOcclusionValues[nGetAmbientOcclusion(getNativeObject())];
    }

    public AmbientOcclusionOptions getAmbientOcclusionOptions() {
        AmbientOcclusionOptions ambientOcclusionOptions = this.mAmbientOcclusionOptions;
        if (ambientOcclusionOptions != null) {
            return ambientOcclusionOptions;
        }
        AmbientOcclusionOptions ambientOcclusionOptions2 = new AmbientOcclusionOptions();
        this.mAmbientOcclusionOptions = ambientOcclusionOptions2;
        return ambientOcclusionOptions2;
    }

    public AntiAliasing getAntiAliasing() {
        return sAntiAliasingValues[nGetAntiAliasing(getNativeObject())];
    }

    public BlendMode getBlendMode() {
        return this.mBlendMode;
    }

    public BloomOptions getBloomOptions() {
        BloomOptions bloomOptions = this.mBloomOptions;
        if (bloomOptions != null) {
            return bloomOptions;
        }
        BloomOptions bloomOptions2 = new BloomOptions();
        this.mBloomOptions = bloomOptions2;
        return bloomOptions2;
    }

    public Camera getCamera() {
        return this.mCamera;
    }

    public ColorGrading getColorGrading() {
        return this.mColorGrading;
    }

    public DepthOfFieldOptions getDepthOfFieldOptions() {
        DepthOfFieldOptions depthOfFieldOptions = this.mDepthOfFieldOptions;
        if (depthOfFieldOptions != null) {
            return depthOfFieldOptions;
        }
        DepthOfFieldOptions depthOfFieldOptions2 = new DepthOfFieldOptions();
        this.mDepthOfFieldOptions = depthOfFieldOptions2;
        return depthOfFieldOptions2;
    }

    public Dithering getDithering() {
        return sDitheringValues[nGetDithering(getNativeObject())];
    }

    public DynamicResolutionOptions getDynamicResolutionOptions() {
        DynamicResolutionOptions dynamicResolutionOptions = this.mDynamicResolution;
        if (dynamicResolutionOptions != null) {
            return dynamicResolutionOptions;
        }
        DynamicResolutionOptions dynamicResolutionOptions2 = new DynamicResolutionOptions();
        this.mDynamicResolution = dynamicResolutionOptions2;
        return dynamicResolutionOptions2;
    }

    public int getFogEntity() {
        return nGetFogEntity(getNativeObject());
    }

    public FogOptions getFogOptions() {
        FogOptions fogOptions = this.mFogOptions;
        if (fogOptions != null) {
            return fogOptions;
        }
        FogOptions fogOptions2 = new FogOptions();
        this.mFogOptions = fogOptions2;
        return fogOptions2;
    }

    public GuardBandOptions getGuardBandOptions() {
        GuardBandOptions guardBandOptions = this.mGuardBandOptions;
        if (guardBandOptions != null) {
            return guardBandOptions;
        }
        GuardBandOptions guardBandOptions2 = new GuardBandOptions();
        this.mGuardBandOptions = guardBandOptions2;
        return guardBandOptions2;
    }

    public float[] getMaterialGlobal(int i, float[] fArr) {
        float[] fArrAssertFloat4 = Asserts.assertFloat4(fArr);
        nGetMaterialGlobal(getNativeObject(), i, fArrAssertFloat4);
        return fArrAssertFloat4;
    }

    public MultiSampleAntiAliasingOptions getMultiSampleAntiAliasingOptions() {
        MultiSampleAntiAliasingOptions multiSampleAntiAliasingOptions = this.mMultiSampleAntiAliasingOptions;
        if (multiSampleAntiAliasingOptions != null) {
            return multiSampleAntiAliasingOptions;
        }
        MultiSampleAntiAliasingOptions multiSampleAntiAliasingOptions2 = new MultiSampleAntiAliasingOptions();
        this.mMultiSampleAntiAliasingOptions = multiSampleAntiAliasingOptions2;
        return multiSampleAntiAliasingOptions2;
    }

    public String getName() {
        return this.mName;
    }

    public long getNativeObject() {
        long j = this.mNativeObject;
        if (j != 0) {
            return j;
        }
        k530.f("Calling method on destroyed View");
        return 0L;
    }

    public RenderQuality getRenderQuality() {
        RenderQuality renderQuality = this.mRenderQuality;
        if (renderQuality != null) {
            return renderQuality;
        }
        RenderQuality renderQuality2 = new RenderQuality();
        this.mRenderQuality = renderQuality2;
        return renderQuality2;
    }

    public RenderTarget getRenderTarget() {
        return this.mRenderTarget;
    }

    @Deprecated
    public int getSampleCount() {
        return nGetSampleCount(getNativeObject());
    }

    public Scene getScene() {
        return this.mScene;
    }

    public ScreenSpaceReflectionsOptions getScreenSpaceReflectionsOptions() {
        ScreenSpaceReflectionsOptions screenSpaceReflectionsOptions = this.mScreenSpaceReflectionsOptions;
        if (screenSpaceReflectionsOptions != null) {
            return screenSpaceReflectionsOptions;
        }
        ScreenSpaceReflectionsOptions screenSpaceReflectionsOptions2 = new ScreenSpaceReflectionsOptions();
        this.mScreenSpaceReflectionsOptions = screenSpaceReflectionsOptions2;
        return screenSpaceReflectionsOptions2;
    }

    public SoftShadowOptions getSoftShadowOptions() {
        SoftShadowOptions softShadowOptions = this.mSoftShadowOptions;
        if (softShadowOptions != null) {
            return softShadowOptions;
        }
        SoftShadowOptions softShadowOptions2 = new SoftShadowOptions();
        this.mSoftShadowOptions = softShadowOptions2;
        return softShadowOptions2;
    }

    public StereoscopicOptions getStereoscopicOptions() {
        StereoscopicOptions stereoscopicOptions = this.mStereoscopicOptions;
        if (stereoscopicOptions != null) {
            return stereoscopicOptions;
        }
        StereoscopicOptions stereoscopicOptions2 = new StereoscopicOptions();
        this.mStereoscopicOptions = stereoscopicOptions2;
        return stereoscopicOptions2;
    }

    public TemporalAntiAliasingOptions getTemporalAntiAliasingOptions() {
        TemporalAntiAliasingOptions temporalAntiAliasingOptions = this.mTemporalAntiAliasingOptions;
        if (temporalAntiAliasingOptions != null) {
            return temporalAntiAliasingOptions;
        }
        TemporalAntiAliasingOptions temporalAntiAliasingOptions2 = new TemporalAntiAliasingOptions();
        this.mTemporalAntiAliasingOptions = temporalAntiAliasingOptions2;
        return temporalAntiAliasingOptions2;
    }

    @Deprecated
    public ToneMapping getToneMapping() {
        return ToneMapping.ACES;
    }

    public Viewport getViewport() {
        return this.mViewport;
    }

    public VignetteOptions getVignetteOptions() {
        VignetteOptions vignetteOptions = this.mVignetteOptions;
        if (vignetteOptions != null) {
            return vignetteOptions;
        }
        VignetteOptions vignetteOptions2 = new VignetteOptions();
        this.mVignetteOptions = vignetteOptions2;
        return vignetteOptions2;
    }

    public VsmShadowOptions getVsmShadowOptions() {
        VsmShadowOptions vsmShadowOptions = this.mVsmShadowOptions;
        if (vsmShadowOptions != null) {
            return vsmShadowOptions;
        }
        VsmShadowOptions vsmShadowOptions2 = new VsmShadowOptions();
        this.mVsmShadowOptions = vsmShadowOptions2;
        return vsmShadowOptions2;
    }

    public boolean hasCamera() {
        return nHasCamera(getNativeObject());
    }

    public boolean isFrontFaceWindingInverted() {
        return nIsFrontFaceWindingInverted(getNativeObject());
    }

    public boolean isPostProcessingEnabled() {
        return nIsPostProcessingEnabled(getNativeObject());
    }

    public boolean isScreenSpaceRefractionEnabled() {
        return nIsScreenSpaceRefractionEnabled(getNativeObject());
    }

    public boolean isShadowingEnabled() {
        return nIsShadowingEnabled(getNativeObject());
    }

    public boolean isStencilBufferEnabled() {
        return nIsStencilBufferEnabled(getNativeObject());
    }

    public boolean isTransparentPickingEnabled() {
        return nIsTransparentPickingEnabled(getNativeObject());
    }

    public void pick(int i, int i2, Object obj, OnPickCallback onPickCallback) {
        nPick(getNativeObject(), i, i2, obj, new InternalOnPickCallback(onPickCallback));
    }

    @Deprecated
    public void setAmbientOcclusion(AmbientOcclusion ambientOcclusion) {
        nSetAmbientOcclusion(getNativeObject(), ambientOcclusion.ordinal());
    }

    public void setAmbientOcclusionOptions(AmbientOcclusionOptions ambientOcclusionOptions) {
        this.mAmbientOcclusionOptions = ambientOcclusionOptions;
        nSetAmbientOcclusionOptions(getNativeObject(), ambientOcclusionOptions.radius, ambientOcclusionOptions.bias, ambientOcclusionOptions.power, ambientOcclusionOptions.resolution, ambientOcclusionOptions.intensity, ambientOcclusionOptions.bilateralThreshold, ambientOcclusionOptions.quality.ordinal(), ambientOcclusionOptions.lowPassFilter.ordinal(), ambientOcclusionOptions.upsampling.ordinal(), ambientOcclusionOptions.enabled, ambientOcclusionOptions.bentNormals, ambientOcclusionOptions.minHorizonAngleRad);
        long nativeObject = getNativeObject();
        float f = ambientOcclusionOptions.ssctLightConeRad;
        float f2 = ambientOcclusionOptions.ssctShadowDistance;
        float f3 = ambientOcclusionOptions.ssctContactDistanceMax;
        float f4 = ambientOcclusionOptions.ssctIntensity;
        float[] fArr = ambientOcclusionOptions.ssctLightDirection;
        nSetSSCTOptions(nativeObject, f, f2, f3, f4, fArr[0], fArr[1], fArr[2], ambientOcclusionOptions.ssctDepthBias, ambientOcclusionOptions.ssctDepthSlopeBias, ambientOcclusionOptions.ssctSampleCount, ambientOcclusionOptions.ssctRayCount, ambientOcclusionOptions.ssctEnabled);
    }

    public void setAntiAliasing(AntiAliasing antiAliasing) {
        nSetAntiAliasing(getNativeObject(), antiAliasing.ordinal());
    }

    public void setBlendMode(BlendMode blendMode) {
        this.mBlendMode = blendMode;
        nSetBlendMode(getNativeObject(), blendMode.ordinal());
    }

    public void setBloomOptions(BloomOptions bloomOptions) {
        this.mBloomOptions = bloomOptions;
        long nativeObject = getNativeObject();
        Texture texture = bloomOptions.dirt;
        nSetBloomOptions(nativeObject, texture != null ? texture.getNativeObject() : 0L, bloomOptions.dirtStrength, bloomOptions.strength, bloomOptions.resolution, bloomOptions.levels, bloomOptions.blendMode.ordinal(), bloomOptions.threshold, bloomOptions.enabled, bloomOptions.highlight, bloomOptions.lensFlare, bloomOptions.starburst, bloomOptions.chromaticAberration, bloomOptions.ghostCount, bloomOptions.ghostSpacing, bloomOptions.ghostThreshold, bloomOptions.haloThickness, bloomOptions.haloRadius, bloomOptions.haloThreshold);
    }

    public void setCamera(Camera camera) {
        this.mCamera = camera;
        nSetCamera(getNativeObject(), camera == null ? 0L : camera.getNativeObject());
    }

    public void setColorGrading(ColorGrading colorGrading) {
        nSetColorGrading(getNativeObject(), colorGrading != null ? colorGrading.getNativeObject() : 0L);
        this.mColorGrading = colorGrading;
    }

    public void setDepthOfFieldOptions(DepthOfFieldOptions depthOfFieldOptions) {
        this.mDepthOfFieldOptions = depthOfFieldOptions;
        nSetDepthOfFieldOptions(getNativeObject(), depthOfFieldOptions.cocScale, depthOfFieldOptions.maxApertureDiameter, depthOfFieldOptions.enabled, depthOfFieldOptions.filter.ordinal(), depthOfFieldOptions.nativeResolution, depthOfFieldOptions.foregroundRingCount, depthOfFieldOptions.backgroundRingCount, depthOfFieldOptions.fastGatherRingCount, depthOfFieldOptions.maxForegroundCOC, depthOfFieldOptions.maxBackgroundCOC);
    }

    public void setDithering(Dithering dithering) {
        nSetDithering(getNativeObject(), dithering.ordinal());
    }

    public void setDynamicLightingOptions(float f, float f2) {
        nSetDynamicLightingOptions(getNativeObject(), f, f2);
    }

    public void setDynamicResolutionOptions(DynamicResolutionOptions dynamicResolutionOptions) {
        this.mDynamicResolution = dynamicResolutionOptions;
        nSetDynamicResolutionOptions(getNativeObject(), dynamicResolutionOptions.enabled, dynamicResolutionOptions.homogeneousScaling, dynamicResolutionOptions.minScale, dynamicResolutionOptions.maxScale, dynamicResolutionOptions.sharpness, dynamicResolutionOptions.quality.ordinal());
    }

    public void setFogOptions(FogOptions fogOptions) {
        Asserts.assertFloat3In(fogOptions.color);
        this.mFogOptions = fogOptions;
        long nativeObject = getNativeObject();
        float f = fogOptions.distance;
        float f2 = fogOptions.maximumOpacity;
        float f3 = fogOptions.height;
        float f4 = fogOptions.heightFalloff;
        float f5 = fogOptions.cutOffDistance;
        float[] fArr = fogOptions.color;
        float f6 = fArr[0];
        float f7 = fArr[1];
        float f8 = fArr[2];
        float f9 = fogOptions.density;
        float f10 = fogOptions.inScatteringStart;
        float f11 = fogOptions.inScatteringSize;
        boolean z = fogOptions.fogColorFromIbl;
        Texture texture = fogOptions.skyColor;
        nSetFogOptions(nativeObject, f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, z, texture == null ? 0L : texture.getNativeObject(), fogOptions.enabled);
    }

    public void setFrontFaceWindingInverted(boolean z) {
        nSetFrontFaceWindingInverted(getNativeObject(), z);
    }

    public void setGuardBandOptions(GuardBandOptions guardBandOptions) {
        this.mGuardBandOptions = guardBandOptions;
        nSetGuardBandOptions(getNativeObject(), guardBandOptions.enabled);
    }

    public void setMaterialGlobal(int i, float[] fArr) {
        Asserts.assertFloat4In(fArr);
        nSetMaterialGlobal(getNativeObject(), i, fArr[0], fArr[1], fArr[2], fArr[3]);
    }

    public void setMultiSampleAntiAliasingOptions(MultiSampleAntiAliasingOptions multiSampleAntiAliasingOptions) {
        this.mMultiSampleAntiAliasingOptions = multiSampleAntiAliasingOptions;
        nSetMultiSampleAntiAliasingOptions(getNativeObject(), multiSampleAntiAliasingOptions.enabled, multiSampleAntiAliasingOptions.sampleCount, multiSampleAntiAliasingOptions.customResolve);
    }

    public void setName(String str) {
        this.mName = str;
        nSetName(getNativeObject(), str);
    }

    public void setPostProcessingEnabled(boolean z) {
        nSetPostProcessingEnabled(getNativeObject(), z);
    }

    public void setRenderQuality(RenderQuality renderQuality) {
        this.mRenderQuality = renderQuality;
        nSetRenderQuality(getNativeObject(), renderQuality.hdrColorBuffer.ordinal());
    }

    public void setRenderTarget(RenderTarget renderTarget) {
        this.mRenderTarget = renderTarget;
        nSetRenderTarget(getNativeObject(), renderTarget != null ? renderTarget.getNativeObject() : 0L);
    }

    @Deprecated
    public void setSampleCount(int i) {
        nSetSampleCount(getNativeObject(), i);
    }

    public void setScene(Scene scene) {
        this.mScene = scene;
        nSetScene(getNativeObject(), scene == null ? 0L : scene.getNativeObject());
    }

    public void setScreenSpaceReflectionsOptions(ScreenSpaceReflectionsOptions screenSpaceReflectionsOptions) {
        this.mScreenSpaceReflectionsOptions = screenSpaceReflectionsOptions;
        nSetScreenSpaceReflectionsOptions(getNativeObject(), screenSpaceReflectionsOptions.thickness, screenSpaceReflectionsOptions.bias, screenSpaceReflectionsOptions.maxDistance, screenSpaceReflectionsOptions.stride, screenSpaceReflectionsOptions.enabled);
    }

    public void setScreenSpaceRefractionEnabled(boolean z) {
        nSetScreenSpaceRefractionEnabled(getNativeObject(), z);
    }

    public void setShadowType(ShadowType shadowType) {
        nSetShadowType(getNativeObject(), shadowType.ordinal());
    }

    public void setShadowingEnabled(boolean z) {
        nSetShadowingEnabled(getNativeObject(), z);
    }

    public void setSoftShadowOptions(SoftShadowOptions softShadowOptions) {
        this.mSoftShadowOptions = softShadowOptions;
        nSetSoftShadowOptions(getNativeObject(), softShadowOptions.penumbraScale, softShadowOptions.penumbraRatioScale);
    }

    public void setStencilBufferEnabled(boolean z) {
        nSetStencilBufferEnabled(getNativeObject(), z);
    }

    public void setStereoscopicOptions(StereoscopicOptions stereoscopicOptions) {
        this.mStereoscopicOptions = stereoscopicOptions;
        nSetStereoscopicOptions(getNativeObject(), stereoscopicOptions.enabled);
    }

    public void setTemporalAntiAliasingOptions(TemporalAntiAliasingOptions temporalAntiAliasingOptions) {
        this.mTemporalAntiAliasingOptions = temporalAntiAliasingOptions;
        nSetTemporalAntiAliasingOptions(getNativeObject(), temporalAntiAliasingOptions.feedback, temporalAntiAliasingOptions.filterWidth, temporalAntiAliasingOptions.enabled);
    }

    public void setTransparentPickingEnabled(boolean z) {
        nSetTransparentPickingEnabled(getNativeObject(), z);
    }

    public void setViewport(Viewport viewport) {
        this.mViewport = viewport;
        long nativeObject = getNativeObject();
        Viewport viewport2 = this.mViewport;
        nSetViewport(nativeObject, viewport2.left, viewport2.bottom, viewport2.width, viewport2.height);
    }

    public void setVignetteOptions(VignetteOptions vignetteOptions) {
        Asserts.assertFloat4In(vignetteOptions.color);
        this.mVignetteOptions = vignetteOptions;
        long nativeObject = getNativeObject();
        float f = vignetteOptions.midPoint;
        float f2 = vignetteOptions.roundness;
        float f3 = vignetteOptions.feather;
        float[] fArr = vignetteOptions.color;
        nSetVignetteOptions(nativeObject, f, f2, f3, fArr[0], fArr[1], fArr[2], fArr[3], vignetteOptions.enabled);
    }

    public void setVisibleLayers(int i, int i2) {
        nSetVisibleLayers(getNativeObject(), i & 255, i2 & 255);
    }

    public void setVsmShadowOptions(VsmShadowOptions vsmShadowOptions) {
        this.mVsmShadowOptions = vsmShadowOptions;
        nSetVsmShadowOptions(getNativeObject(), vsmShadowOptions.anisotropy, vsmShadowOptions.mipmapping, vsmShadowOptions.highPrecision, vsmShadowOptions.minVarianceScale, vsmShadowOptions.lightBleedReduction);
    }

    @Deprecated
    public void setToneMapping(ToneMapping toneMapping) {
    }
}
