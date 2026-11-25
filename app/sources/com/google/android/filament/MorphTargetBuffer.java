package com.google.android.filament;

import defpackage.k530;
import java.nio.BufferOverflowException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class MorphTargetBuffer {
    private long mNativeObject;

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
                MorphTargetBuffer.nDestroyBuilder(this.mNativeObject);
            }
        }

        public Builder() {
            long jNCreateBuilder = MorphTargetBuffer.nCreateBuilder();
            this.mNativeBuilder = jNCreateBuilder;
            this.mFinalizer = new BuilderFinalizer(jNCreateBuilder);
        }

        public MorphTargetBuffer build(Engine engine) {
            long jNBuilderBuild = MorphTargetBuffer.nBuilderBuild(this.mNativeBuilder, engine.getNativeObject());
            if (jNBuilderBuild != 0) {
                return new MorphTargetBuffer(jNBuilderBuild, 0);
            }
            k530.f("Couldn't create MorphTargetBuffer");
            return null;
        }

        public Builder count(int i) {
            MorphTargetBuffer.nBuilderCount(this.mNativeBuilder, i);
            return this;
        }

        public Builder vertexCount(int i) {
            MorphTargetBuffer.nBuilderVertexCount(this.mNativeBuilder, i);
            return this;
        }
    }

    private MorphTargetBuffer(long j) {
        this.mNativeObject = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nBuilderBuild(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderCount(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderVertexCount(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nCreateBuilder();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nDestroyBuilder(long j);

    private static native int nGetCount(long j);

    private static native int nGetVertexCount(long j);

    private static native int nSetPositionsAt(long j, long j2, int i, float[] fArr, int i2);

    private static native int nSetTangentsAt(long j, long j2, int i, short[] sArr, int i2);

    public void clearNativeObject() {
        this.mNativeObject = 0L;
    }

    public int getCount() {
        return nGetCount(this.mNativeObject);
    }

    public long getNativeObject() {
        long j = this.mNativeObject;
        if (j != 0) {
            return j;
        }
        k530.f("Calling method on destroyed MorphTargetBuffer");
        return 0L;
    }

    public int getVertexCount() {
        return nGetVertexCount(this.mNativeObject);
    }

    public void setPositionsAt(Engine engine, int i, float[] fArr, int i2) {
        if (nSetPositionsAt(this.mNativeObject, engine.getNativeObject(), i, fArr, i2) < 0) {
            throw new BufferOverflowException();
        }
    }

    public void setTangentsAt(Engine engine, int i, short[] sArr, int i2) {
        if (nSetTangentsAt(this.mNativeObject, engine.getNativeObject(), i, sArr, i2) < 0) {
            throw new BufferOverflowException();
        }
    }

    public /* synthetic */ MorphTargetBuffer(long j, int i) {
        this(j);
    }
}
