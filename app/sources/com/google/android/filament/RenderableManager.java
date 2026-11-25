package com.google.android.filament;

import defpackage.d6e;
import defpackage.k530;
import java.nio.Buffer;
import java.nio.BufferOverflowException;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class RenderableManager {
    private static final String LOG_TAG = "Filament";
    private static final VertexBuffer.VertexAttribute[] sVertexAttributeValues = VertexBuffer.VertexAttribute.values();
    private long mNativeObject;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public enum PrimitiveType {
        POINTS(0),
        LINES(1),
        LINE_STRIP(3),
        TRIANGLES(4),
        TRIANGLE_STRIP(5);

        private final int mType;

        PrimitiveType(int i) {
            this.mType = i;
        }

        public int getValue() {
            return this.mType;
        }
    }

    public RenderableManager(long j) {
        this.mNativeObject = j;
    }

    public static /* bridge */ /* synthetic */ boolean c(long j, int i, long j2) {
        return nBuilderBuild(j, j2, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderBlendOrder(long j, int i, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderBoundingBox(long j, float f, float f2, float f3, float f4, float f5, float f6);

    private static native boolean nBuilderBuild(long j, long j2, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderCastShadows(long j, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderChannel(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderCulling(long j, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderEnableSkinningBuffers(long j, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderFog(long j, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderGeometry(long j, int i, int i2, long j2, long j3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderGeometry(long j, int i, int i2, long j2, long j3, int i3, int i4);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderGeometry(long j, int i, int i2, long j2, long j3, int i3, int i4, int i5, int i6);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderGeometryType(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderGlobalBlendOrderEnabled(long j, int i, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderInstances(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderLayerMask(long j, int i, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderLightChannel(long j, int i, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderMaterial(long j, int i, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderMorphing(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderMorphingStandard(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderPriority(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderReceiveShadows(long j, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderScreenSpaceContactShadows(long j, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderSetMorphTargetBufferOffsetAt(long j, int i, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderSkinning(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int nBuilderSkinningBones(long j, int i, Buffer buffer, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderSkinningBuffer(long j, long j2, int i, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nCreateBuilder(int i);

    private static native void nDestroy(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nDestroyBuilder(long j);

    private static native void nGetAxisAlignedBoundingBox(long j, int i, float[] fArr, float[] fArr2);

    private static native int nGetEnabledAttributesAt(long j, int i, int i2);

    private static native boolean nGetFogEnabled(long j, int i);

    private static native int nGetInstance(long j, int i);

    private static native boolean nGetLightChannel(long j, int i, int i2);

    private static native long nGetMaterialInstanceAt(long j, int i, int i2);

    private static native int nGetMorphTargetCount(long j, int i);

    private static native int nGetPrimitiveCount(long j, int i);

    private static native boolean nHasComponent(long j, int i);

    private static native boolean nIsShadowCaster(long j, int i);

    private static native boolean nIsShadowReceiver(long j, int i);

    private static native void nSetAxisAlignedBoundingBox(long j, int i, float f, float f2, float f3, float f4, float f5, float f6);

    private static native void nSetBlendOrderAt(long j, int i, int i2, int i3);

    private static native int nSetBonesAsMatrices(long j, int i, Buffer buffer, int i2, int i3, int i4);

    private static native int nSetBonesAsQuaternions(long j, int i, Buffer buffer, int i2, int i3, int i4);

    private static native void nSetCastShadows(long j, int i, boolean z);

    private static native void nSetChannel(long j, int i, int i2);

    private static native void nSetCulling(long j, int i, boolean z);

    private static native void nSetFogEnabled(long j, int i, boolean z);

    private static native void nSetGeometryAt(long j, int i, int i2, int i3, long j2, long j3, int i4, int i5);

    private static native void nSetGlobalBlendOrderEnabledAt(long j, int i, int i2, boolean z);

    private static native void nSetLayerMask(long j, int i, int i2, int i3);

    private static native void nSetLightChannel(long j, int i, int i2, boolean z);

    private static native void nSetMaterialInstanceAt(long j, int i, int i2, long j2);

    private static native void nSetMorphTargetBufferOffsetAt(long j, int i, int i2, int i3, long j2, int i4);

    private static native void nSetMorphWeights(long j, int i, float[] fArr, int i2);

    private static native void nSetPriority(long j, int i, int i2);

    private static native void nSetReceiveShadows(long j, int i, boolean z);

    private static native void nSetScreenSpaceContactShadows(long j, int i, boolean z);

    private static native void nSetSkinningBuffer(long j, int i, long j2, int i2, int i3);

    public void destroy(int i) {
        nDestroy(this.mNativeObject, i);
    }

    public Box getAxisAlignedBoundingBox(int i, Box box) {
        if (box == null) {
            box = new Box();
        }
        nGetAxisAlignedBoundingBox(this.mNativeObject, i, box.getCenter(), box.getHalfExtent());
        return box;
    }

    public Set<VertexBuffer.VertexAttribute> getEnabledAttributesAt(int i, int i2) {
        int iNGetEnabledAttributesAt = nGetEnabledAttributesAt(this.mNativeObject, i, i2);
        EnumSet enumSetNoneOf = EnumSet.noneOf(VertexBuffer.VertexAttribute.class);
        VertexBuffer.VertexAttribute[] vertexAttributeArr = sVertexAttributeValues;
        for (int i3 = 0; i3 < vertexAttributeArr.length; i3++) {
            if (((1 << i3) & iNGetEnabledAttributesAt) != 0) {
                enumSetNoneOf.add(vertexAttributeArr[i3]);
            }
        }
        return Collections.unmodifiableSet(enumSetNoneOf);
    }

    public boolean getFogEnabled(int i) {
        return nGetFogEnabled(this.mNativeObject, i);
    }

    public int getInstance(int i) {
        return nGetInstance(this.mNativeObject, i);
    }

    public boolean getLightChannel(int i, int i2) {
        return nGetLightChannel(this.mNativeObject, i, i2);
    }

    public MaterialInstance getMaterialInstanceAt(int i, int i2) {
        return new MaterialInstance(nGetMaterialInstanceAt(this.mNativeObject, i, i2));
    }

    public int getMorphTargetCount(int i) {
        return nGetMorphTargetCount(this.mNativeObject, i);
    }

    public long getNativeObject() {
        return this.mNativeObject;
    }

    public int getPrimitiveCount(int i) {
        return nGetPrimitiveCount(this.mNativeObject, i);
    }

    public boolean hasComponent(int i) {
        return nHasComponent(this.mNativeObject, i);
    }

    public boolean isShadowCaster(int i) {
        return nIsShadowCaster(this.mNativeObject, i);
    }

    public boolean isShadowReceiver(int i) {
        return nIsShadowReceiver(this.mNativeObject, i);
    }

    public void setAxisAlignedBoundingBox(int i, Box box) {
        nSetAxisAlignedBoundingBox(this.mNativeObject, i, box.getCenter()[0], box.getCenter()[1], box.getCenter()[2], box.getHalfExtent()[0], box.getHalfExtent()[1], box.getHalfExtent()[2]);
    }

    public void setBlendOrderAt(int i, int i2, int i3) {
        nSetBlendOrderAt(this.mNativeObject, i, i2, i3);
    }

    public void setBonesAsMatrices(int i, Buffer buffer, int i2, int i3) {
        if (nSetBonesAsMatrices(this.mNativeObject, i, buffer, buffer.remaining(), i2, i3) < 0) {
            throw new BufferOverflowException();
        }
    }

    public void setBonesAsQuaternions(int i, Buffer buffer, int i2, int i3) {
        if (nSetBonesAsQuaternions(this.mNativeObject, i, buffer, buffer.remaining(), i2, i3) < 0) {
            throw new BufferOverflowException();
        }
    }

    public void setCastShadows(int i, boolean z) {
        nSetCastShadows(this.mNativeObject, i, z);
    }

    public void setChannel(int i, int i2) {
        nSetChannel(this.mNativeObject, i, i2);
    }

    public void setCulling(int i, boolean z) {
        nSetCulling(this.mNativeObject, i, z);
    }

    public void setFogEnabled(int i, boolean z) {
        nSetFogEnabled(this.mNativeObject, i, z);
    }

    public void setGeometryAt(int i, int i2, PrimitiveType primitiveType, VertexBuffer vertexBuffer, IndexBuffer indexBuffer) {
        nSetGeometryAt(this.mNativeObject, i, i2, primitiveType.getValue(), vertexBuffer.getNativeObject(), indexBuffer.getNativeObject(), 0, indexBuffer.getIndexCount());
    }

    public void setGlobalBlendOrderEnabledAt(int i, int i2, boolean z) {
        nSetGlobalBlendOrderEnabledAt(this.mNativeObject, i, i2, z);
    }

    public void setLayerMask(int i, int i2, int i3) {
        nSetLayerMask(this.mNativeObject, i, i2, i3);
    }

    public void setLightChannel(int i, int i2, boolean z) {
        nSetLightChannel(this.mNativeObject, i, i2, z);
    }

    public void setMaterialInstanceAt(int i, int i2, MaterialInstance materialInstance) {
        int requiredAttributesAsInt = materialInstance.getMaterial().getRequiredAttributesAsInt();
        if ((nGetEnabledAttributesAt(this.mNativeObject, i, i2) & requiredAttributesAsInt) != requiredAttributesAsInt) {
            Platform platform = Platform.get();
            StringBuilder sbS = d6e.s(i2, i, "setMaterialInstanceAt() on primitive ", " of Renderable at ", ": declared attributes ");
            sbS.append(getEnabledAttributesAt(i, i2));
            sbS.append(" do no satisfy required attributes ");
            sbS.append(materialInstance.getMaterial().getRequiredAttributes());
            platform.warn(sbS.toString());
        }
        nSetMaterialInstanceAt(this.mNativeObject, i, i2, materialInstance.getNativeObject());
    }

    public void setMorphTargetBufferOffsetAt(int i, int i2, int i3, int i4) {
        nSetMorphTargetBufferOffsetAt(this.mNativeObject, i, i2, i3, 0L, i4);
    }

    public void setMorphWeights(int i, float[] fArr, int i2) {
        nSetMorphWeights(this.mNativeObject, i, fArr, i2);
    }

    public void setPriority(int i, int i2) {
        nSetPriority(this.mNativeObject, i, i2);
    }

    public void setReceiveShadows(int i, boolean z) {
        nSetReceiveShadows(this.mNativeObject, i, z);
    }

    public void setScreenSpaceContactShadows(int i, boolean z) {
        nSetScreenSpaceContactShadows(this.mNativeObject, i, z);
    }

    public void setSkinningBuffer(int i, SkinningBuffer skinningBuffer, int i2, int i3) {
        nSetSkinningBuffer(this.mNativeObject, i, skinningBuffer.getNativeObject(), i2, i3);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class Builder {
        private final BuilderFinalizer mFinalizer;
        private final long mNativeBuilder;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public static class BuilderFinalizer {
            private final long mNativeObject;

            public BuilderFinalizer(long j) {
                this.mNativeObject = j;
            }

            public void finalize() {
                try {
                    super.finalize();
                } catch (Throwable unused) {
                }
                RenderableManager.nDestroyBuilder(this.mNativeObject);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public enum GeometryType {
            DYNAMIC,
            STATIC_BOUNDS,
            STATIC
        }

        public Builder(int i) {
            long jNCreateBuilder = RenderableManager.nCreateBuilder(i);
            this.mNativeBuilder = jNCreateBuilder;
            this.mFinalizer = new BuilderFinalizer(jNCreateBuilder);
        }

        public Builder blendOrder(int i, int i2) {
            RenderableManager.nBuilderBlendOrder(this.mNativeBuilder, i, i2);
            return this;
        }

        public Builder boundingBox(Box box) {
            RenderableManager.nBuilderBoundingBox(this.mNativeBuilder, box.getCenter()[0], box.getCenter()[1], box.getCenter()[2], box.getHalfExtent()[0], box.getHalfExtent()[1], box.getHalfExtent()[2]);
            return this;
        }

        public void build(Engine engine, int i) {
            if (RenderableManager.c(this.mNativeBuilder, i, engine.getNativeObject())) {
                return;
            }
            k530.f(d6e.h(i, "Couldn't create Renderable component for entity ", ", see log."));
        }

        public Builder castShadows(boolean z) {
            RenderableManager.nBuilderCastShadows(this.mNativeBuilder, z);
            return this;
        }

        public Builder channel(int i) {
            RenderableManager.nBuilderChannel(this.mNativeBuilder, i);
            return this;
        }

        public Builder culling(boolean z) {
            RenderableManager.nBuilderCulling(this.mNativeBuilder, z);
            return this;
        }

        public Builder enableSkinningBuffers(boolean z) {
            RenderableManager.nBuilderEnableSkinningBuffers(this.mNativeBuilder, z);
            return this;
        }

        public Builder fog(boolean z) {
            RenderableManager.nBuilderFog(this.mNativeBuilder, z);
            return this;
        }

        public Builder geometry(int i, PrimitiveType primitiveType, VertexBuffer vertexBuffer, IndexBuffer indexBuffer, int i2, int i3, int i4, int i5) {
            RenderableManager.nBuilderGeometry(this.mNativeBuilder, i, primitiveType.getValue(), vertexBuffer.getNativeObject(), indexBuffer.getNativeObject(), i2, i3, i4, i5);
            return this;
        }

        public Builder geometryType(GeometryType geometryType) {
            RenderableManager.nBuilderGeometryType(this.mNativeBuilder, geometryType.ordinal());
            return this;
        }

        public Builder globalBlendOrderEnabled(int i, boolean z) {
            RenderableManager.nBuilderGlobalBlendOrderEnabled(this.mNativeBuilder, i, z);
            return this;
        }

        public Builder instances(int i) {
            RenderableManager.nBuilderInstances(this.mNativeBuilder, i);
            return this;
        }

        public Builder layerMask(int i, int i2) {
            RenderableManager.nBuilderLayerMask(this.mNativeBuilder, i & 255, i2 & 255);
            return this;
        }

        public Builder lightChannel(int i, boolean z) {
            RenderableManager.nBuilderLightChannel(this.mNativeBuilder, i, z);
            return this;
        }

        public Builder material(int i, MaterialInstance materialInstance) {
            RenderableManager.nBuilderMaterial(this.mNativeBuilder, i, materialInstance.getNativeObject());
            return this;
        }

        public Builder morphing(MorphTargetBuffer morphTargetBuffer) {
            RenderableManager.nBuilderMorphingStandard(this.mNativeBuilder, morphTargetBuffer.getNativeObject());
            return this;
        }

        public Builder priority(int i) {
            RenderableManager.nBuilderPriority(this.mNativeBuilder, i);
            return this;
        }

        public Builder receiveShadows(boolean z) {
            RenderableManager.nBuilderReceiveShadows(this.mNativeBuilder, z);
            return this;
        }

        public Builder screenSpaceContactShadows(boolean z) {
            RenderableManager.nBuilderScreenSpaceContactShadows(this.mNativeBuilder, z);
            return this;
        }

        public Builder skinning(SkinningBuffer skinningBuffer, int i, int i2) {
            RenderableManager.nBuilderSkinningBuffer(this.mNativeBuilder, skinningBuffer != null ? skinningBuffer.getNativeObject() : 0L, i, i2);
            return this;
        }

        public Builder morphing(int i) {
            RenderableManager.nBuilderMorphing(this.mNativeBuilder, i);
            return this;
        }

        public Builder morphing(int i, int i2, int i3) {
            RenderableManager.nBuilderSetMorphTargetBufferOffsetAt(this.mNativeBuilder, i, i2, i3);
            return this;
        }

        public Builder skinning(int i) {
            RenderableManager.nBuilderSkinning(this.mNativeBuilder, i);
            return this;
        }

        public Builder skinning(int i, Buffer buffer) {
            if (RenderableManager.nBuilderSkinningBones(this.mNativeBuilder, i, buffer, buffer.remaining()) >= 0) {
                return this;
            }
            throw new BufferOverflowException();
        }

        public Builder geometry(int i, PrimitiveType primitiveType, VertexBuffer vertexBuffer, IndexBuffer indexBuffer, int i2, int i3) {
            RenderableManager.nBuilderGeometry(this.mNativeBuilder, i, primitiveType.getValue(), vertexBuffer.getNativeObject(), indexBuffer.getNativeObject(), i2, i3);
            return this;
        }

        public Builder geometry(int i, PrimitiveType primitiveType, VertexBuffer vertexBuffer, IndexBuffer indexBuffer) {
            RenderableManager.nBuilderGeometry(this.mNativeBuilder, i, primitiveType.getValue(), vertexBuffer.getNativeObject(), indexBuffer.getNativeObject());
            return this;
        }
    }

    public void setGeometryAt(int i, int i2, PrimitiveType primitiveType, VertexBuffer vertexBuffer, IndexBuffer indexBuffer, int i3, int i4) {
        nSetGeometryAt(this.mNativeObject, i, i2, primitiveType.getValue(), vertexBuffer.getNativeObject(), indexBuffer.getNativeObject(), i3, i4);
    }
}
