package com.google.android.filament;

import defpackage.k530;
import java.nio.Buffer;
import java.nio.BufferOverflowException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class SkinningBuffer {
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
                SkinningBuffer.nDestroyBuilder(this.mNativeObject);
            }
        }

        public Builder() {
            long jNCreateBuilder = SkinningBuffer.nCreateBuilder();
            this.mNativeBuilder = jNCreateBuilder;
            this.mFinalizer = new BuilderFinalizer(jNCreateBuilder);
        }

        public Builder boneCount(int i) {
            SkinningBuffer.nBuilderBoneCount(this.mNativeBuilder, i);
            return this;
        }

        public SkinningBuffer build(Engine engine) {
            long jNBuilderBuild = SkinningBuffer.nBuilderBuild(this.mNativeBuilder, engine.getNativeObject());
            if (jNBuilderBuild != 0) {
                return new SkinningBuffer(jNBuilderBuild, 0);
            }
            k530.f("Couldn't create SkinningBuffer");
            return null;
        }

        public Builder initialize(boolean z) {
            SkinningBuffer.nBuilderInitialize(this.mNativeBuilder, z);
            return this;
        }
    }

    private SkinningBuffer(long j) {
        this.mNativeObject = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderBoneCount(long j, int i);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nBuilderBuild(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderInitialize(long j, boolean z);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nCreateBuilder();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nDestroyBuilder(long j);

    private static native int nGetBoneCount(long j);

    private static native int nSetBonesAsMatrices(long j, long j2, Buffer buffer, int i, int i2, int i3);

    private static native int nSetBonesAsQuaternions(long j, long j2, Buffer buffer, int i, int i2, int i3);

    public void clearNativeObject() {
        this.mNativeObject = 0L;
    }

    public int getBoneCount() {
        return nGetBoneCount(this.mNativeObject);
    }

    public long getNativeObject() {
        long j = this.mNativeObject;
        if (j != 0) {
            return j;
        }
        k530.f("Calling method on destroyed IndexBuffer");
        return 0L;
    }

    public void setBonesAsMatrices(Engine engine, Buffer buffer, int i, int i2) {
        if (nSetBonesAsMatrices(this.mNativeObject, engine.getNativeObject(), buffer, buffer.remaining(), i, i2) < 0) {
            throw new BufferOverflowException();
        }
    }

    public void setBonesAsQuaternions(Engine engine, Buffer buffer, int i, int i2) {
        if (nSetBonesAsQuaternions(this.mNativeObject, engine.getNativeObject(), buffer, buffer.remaining(), i, i2) < 0) {
            throw new BufferOverflowException();
        }
    }

    public /* synthetic */ SkinningBuffer(long j, int i) {
        this(j);
    }
}
