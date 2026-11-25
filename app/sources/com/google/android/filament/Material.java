package com.google.android.filament;

import defpackage.k530;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class Material {
    private final MaterialInstance mDefaultInstance;
    private long mNativeObject;
    private Set<VertexBuffer.VertexAttribute> mRequiredAttributes;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum BlendingMode {
        OPAQUE,
        TRANSPARENT,
        ADD,
        MASKED,
        FADE,
        MULTIPLY,
        SCREEN
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class Builder {
        private Buffer mBuffer;
        private int mShBandCount = 0;
        private int mSize;

        public Material build(Engine engine) {
            long jA = Material.a(engine.getNativeObject(), this.mSize, this.mBuffer, this.mShBandCount);
            if (jA != 0) {
                return new Material(jA);
            }
            k530.f("Couldn't create Material");
            return null;
        }

        public Builder payload(Buffer buffer, int i) {
            this.mBuffer = buffer;
            this.mSize = i;
            return this;
        }

        public Builder sphericalHarmonicsBandCount(int i) {
            this.mShBandCount = i;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum CompilerPriorityQueue {
        HIGH,
        LOW
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum CullingMode {
        NONE,
        FRONT,
        BACK,
        FRONT_AND_BACK
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class EnumCache {
        static final Shading[] sShadingValues = Shading.values();
        static final Interpolation[] sInterpolationValues = Interpolation.values();
        static final BlendingMode[] sBlendingModeValues = BlendingMode.values();
        static final RefractionMode[] sRefractionModeValues = RefractionMode.values();
        static final RefractionType[] sRefractionTypeValues = RefractionType.values();
        static final ReflectionMode[] sReflectionModeValues = ReflectionMode.values();
        static final Engine.FeatureLevel[] sFeatureLevelValues = Engine.FeatureLevel.values();
        static final VertexDomain[] sVertexDomainValues = VertexDomain.values();
        static final CullingMode[] sCullingModeValues = CullingMode.values();
        static final VertexBuffer.VertexAttribute[] sVertexAttributeValues = VertexBuffer.VertexAttribute.values();

        private EnumCache() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum Interpolation {
        SMOOTH,
        FLAT
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class Parameter {
        public final int count;
        public final String name;
        public final Precision precision;
        public final Type type;
        private static final Type[] sTypeValues = Type.values();
        private static final int SAMPLER_OFFSET = Type.MAT4.ordinal() + 1;
        private static final int SUBPASS_OFFSET = Type.SAMPLER_3D.ordinal() + 1;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public enum Precision {
            LOW,
            MEDIUM,
            HIGH,
            DEFAULT
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public enum Type {
            BOOL,
            BOOL2,
            BOOL3,
            BOOL4,
            FLOAT,
            FLOAT2,
            FLOAT3,
            FLOAT4,
            INT,
            INT2,
            INT3,
            INT4,
            UINT,
            UINT2,
            UINT3,
            UINT4,
            MAT3,
            MAT4,
            SAMPLER_2D,
            SAMPLER_2D_ARRAY,
            SAMPLER_CUBEMAP,
            SAMPLER_EXTERNAL,
            SAMPLER_3D,
            SUBPASS_INPUT
        }

        private Parameter(String str, Type type, Precision precision, int i) {
            this.name = str;
            this.type = type;
            this.precision = precision;
            this.count = i;
        }

        private static void add(List<Parameter> list, String str, int i, int i2, int i3) {
            list.add(new Parameter(str, sTypeValues[i], Precision.values()[i2], i3));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum ReflectionMode {
        DEFAULT,
        SCREEN_SPACE
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum RefractionMode {
        NONE,
        CUBEMAP,
        SCREEN_SPACE
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum RefractionType {
        SOLID,
        THIN
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum Shading {
        UNLIT,
        LIT,
        SUBSURFACE,
        CLOTH,
        SPECULAR_GLOSSINESS
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class UserVariantFilterBit {
        public static int ALL = 255;
        public static int DIRECTIONAL_LIGHTING = 1;
        public static int DYNAMIC_LIGHTING = 2;
        public static int FOG = 16;
        public static int SHADOW_RECEIVER = 4;
        public static int SKINNING = 8;
        public static int SSR = 64;
        public static int STE = 128;
        public static int VSM = 32;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum VertexDomain {
        OBJECT,
        WORLD,
        VIEW,
        DEVICE
    }

    public Material(long j) {
        this.mNativeObject = j;
        this.mDefaultInstance = new MaterialInstance(this, nGetDefaultInstance(j));
    }

    public static /* bridge */ /* synthetic */ long a(long j, int i, Buffer buffer, int i2) {
        return nBuilderBuild(j, buffer, i, i2);
    }

    private static native long nBuilderBuild(long j, Buffer buffer, int i, int i2);

    private static native void nCompile(long j, int i, int i2, Object obj, Runnable runnable);

    private static native long nCreateInstance(long j);

    private static native long nCreateInstanceWithName(long j, String str);

    private static native int nGetBlendingMode(long j);

    private static native int nGetCullingMode(long j);

    private static native long nGetDefaultInstance(long j);

    private static native int nGetFeatureLevel(long j);

    private static native int nGetInterpolation(long j);

    private static native float nGetMaskThreshold(long j);

    private static native String nGetName(long j);

    private static native int nGetParameterCount(long j);

    private static native void nGetParameters(long j, List<Parameter> list, int i);

    private static native int nGetReflectionMode(long j);

    private static native int nGetRefractionMode(long j);

    private static native int nGetRefractionType(long j);

    private static native int nGetRequiredAttributes(long j);

    private static native int nGetShading(long j);

    private static native float nGetSpecularAntiAliasingThreshold(long j);

    private static native float nGetSpecularAntiAliasingVariance(long j);

    private static native int nGetVertexDomain(long j);

    private static native boolean nHasParameter(long j, String str);

    private static native boolean nIsAlphaToCoverageEnabled(long j);

    private static native boolean nIsColorWriteEnabled(long j);

    private static native boolean nIsDepthCullingEnabled(long j);

    private static native boolean nIsDepthWriteEnabled(long j);

    private static native boolean nIsDoubleSided(long j);

    public void clearNativeObject() {
        this.mNativeObject = 0L;
    }

    public void compile(CompilerPriorityQueue compilerPriorityQueue, int i, Object obj, Runnable runnable) {
        nCompile(getNativeObject(), compilerPriorityQueue.ordinal(), i, obj, runnable);
    }

    public MaterialInstance createInstance() {
        long jNCreateInstance = nCreateInstance(getNativeObject());
        if (jNCreateInstance != 0) {
            return new MaterialInstance(this, jNCreateInstance);
        }
        k530.f("Couldn't create MaterialInstance");
        return null;
    }

    public BlendingMode getBlendingMode() {
        return EnumCache.sBlendingModeValues[nGetBlendingMode(getNativeObject())];
    }

    public CullingMode getCullingMode() {
        return EnumCache.sCullingModeValues[nGetCullingMode(getNativeObject())];
    }

    public MaterialInstance getDefaultInstance() {
        return this.mDefaultInstance;
    }

    public Engine.FeatureLevel getFeatureLevel() {
        return EnumCache.sFeatureLevelValues[nGetFeatureLevel(getNativeObject())];
    }

    public Interpolation getInterpolation() {
        return EnumCache.sInterpolationValues[nGetInterpolation(getNativeObject())];
    }

    public float getMaskThreshold() {
        return nGetMaskThreshold(getNativeObject());
    }

    public String getName() {
        return nGetName(getNativeObject());
    }

    public long getNativeObject() {
        long j = this.mNativeObject;
        if (j != 0) {
            return j;
        }
        k530.f("Calling method on destroyed Material");
        return 0L;
    }

    public int getParameterCount() {
        return nGetParameterCount(getNativeObject());
    }

    public List<Parameter> getParameters() {
        int parameterCount = getParameterCount();
        ArrayList arrayList = new ArrayList(parameterCount);
        if (parameterCount > 0) {
            nGetParameters(getNativeObject(), arrayList, parameterCount);
        }
        return arrayList;
    }

    public ReflectionMode getReflectionMode() {
        return EnumCache.sReflectionModeValues[nGetReflectionMode(getNativeObject())];
    }

    public RefractionMode getRefractionMode() {
        return EnumCache.sRefractionModeValues[nGetRefractionMode(getNativeObject())];
    }

    public RefractionType getRefractionType() {
        return EnumCache.sRefractionTypeValues[nGetRefractionType(getNativeObject())];
    }

    public Set<VertexBuffer.VertexAttribute> getRequiredAttributes() {
        Set<VertexBuffer.VertexAttribute> set = this.mRequiredAttributes;
        if (set != null) {
            return set;
        }
        int iNGetRequiredAttributes = nGetRequiredAttributes(getNativeObject());
        this.mRequiredAttributes = EnumSet.noneOf(VertexBuffer.VertexAttribute.class);
        VertexBuffer.VertexAttribute[] vertexAttributeArr = EnumCache.sVertexAttributeValues;
        for (int i = 0; i < vertexAttributeArr.length; i++) {
            if (((1 << i) & iNGetRequiredAttributes) != 0) {
                this.mRequiredAttributes.add(vertexAttributeArr[i]);
            }
        }
        Set<VertexBuffer.VertexAttribute> setUnmodifiableSet = Collections.unmodifiableSet(this.mRequiredAttributes);
        this.mRequiredAttributes = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    public int getRequiredAttributesAsInt() {
        return nGetRequiredAttributes(getNativeObject());
    }

    public Shading getShading() {
        return EnumCache.sShadingValues[nGetShading(getNativeObject())];
    }

    public float getSpecularAntiAliasingThreshold() {
        return nGetSpecularAntiAliasingThreshold(getNativeObject());
    }

    public float getSpecularAntiAliasingVariance() {
        return nGetSpecularAntiAliasingVariance(getNativeObject());
    }

    public VertexDomain getVertexDomain() {
        return EnumCache.sVertexDomainValues[nGetVertexDomain(getNativeObject())];
    }

    public boolean hasParameter(String str) {
        return nHasParameter(getNativeObject(), str);
    }

    public boolean isAlphaToCoverageEnabled() {
        return nIsAlphaToCoverageEnabled(getNativeObject());
    }

    public boolean isColorWriteEnabled() {
        return nIsColorWriteEnabled(getNativeObject());
    }

    public boolean isDepthCullingEnabled() {
        return nIsDepthCullingEnabled(getNativeObject());
    }

    public boolean isDepthWriteEnabled() {
        return nIsDepthWriteEnabled(getNativeObject());
    }

    public boolean isDoubleSided() {
        return nIsDoubleSided(getNativeObject());
    }

    public void setDefaultParameter(String str, boolean z) {
        this.mDefaultInstance.setParameter(str, z);
    }

    public void setDefaultParameter(String str, float f) {
        this.mDefaultInstance.setParameter(str, f);
    }

    public void setDefaultParameter(String str, int i) {
        this.mDefaultInstance.setParameter(str, i);
    }

    public void setDefaultParameter(String str, boolean z, boolean z2) {
        this.mDefaultInstance.setParameter(str, z, z2);
    }

    public void setDefaultParameter(String str, float f, float f2) {
        this.mDefaultInstance.setParameter(str, f, f2);
    }

    public void setDefaultParameter(String str, int i, int i2) {
        this.mDefaultInstance.setParameter(str, i, i2);
    }

    public void setDefaultParameter(String str, boolean z, boolean z2, boolean z3) {
        this.mDefaultInstance.setParameter(str, z, z2, z3);
    }

    public void setDefaultParameter(String str, float f, float f2, float f3) {
        this.mDefaultInstance.setParameter(str, f, f2, f3);
    }

    public void setDefaultParameter(String str, int i, int i2, int i3) {
        this.mDefaultInstance.setParameter(str, i, i2, i3);
    }

    public void setDefaultParameter(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        this.mDefaultInstance.setParameter(str, z, z2, z3, z4);
    }

    public void setDefaultParameter(String str, float f, float f2, float f3, float f4) {
        this.mDefaultInstance.setParameter(str, f, f2, f3, f4);
    }

    public void setDefaultParameter(String str, int i, int i2, int i3, int i4) {
        this.mDefaultInstance.setParameter(str, i, i2, i3, i4);
    }

    public void setDefaultParameter(String str, MaterialInstance.BooleanElement booleanElement, boolean[] zArr, int i, int i2) {
        this.mDefaultInstance.setParameter(str, booleanElement, zArr, i, i2);
    }

    public void setDefaultParameter(String str, MaterialInstance.IntElement intElement, int[] iArr, int i, int i2) {
        this.mDefaultInstance.setParameter(str, intElement, iArr, i, i2);
    }

    public void setDefaultParameter(String str, MaterialInstance.FloatElement floatElement, float[] fArr, int i, int i2) {
        this.mDefaultInstance.setParameter(str, floatElement, fArr, i, i2);
    }

    public void setDefaultParameter(String str, Colors.RgbType rgbType, float f, float f2, float f3) {
        this.mDefaultInstance.setParameter(str, rgbType, f, f2, f3);
    }

    public void setDefaultParameter(String str, Colors.RgbaType rgbaType, float f, float f2, float f3, float f4) {
        this.mDefaultInstance.setParameter(str, rgbaType, f, f2, f3, f4);
    }

    public void setDefaultParameter(String str, Texture texture, TextureSampler textureSampler) {
        this.mDefaultInstance.setParameter(str, texture, textureSampler);
    }

    public MaterialInstance createInstance(String str) {
        long jNCreateInstanceWithName = nCreateInstanceWithName(getNativeObject(), str);
        if (jNCreateInstanceWithName != 0) {
            return new MaterialInstance(this, jNCreateInstanceWithName);
        }
        k530.f("Couldn't create MaterialInstance");
        return null;
    }
}
