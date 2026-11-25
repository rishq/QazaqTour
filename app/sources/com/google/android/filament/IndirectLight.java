package com.google.android.filament;

import defpackage.k530;
import defpackage.pt3;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class IndirectLight {
    long mNativeObject;

    public IndirectLight(long j) {
        this.mNativeObject = j;
    }

    public static float[] getColorEstimate(float[] fArr, float[] fArr2, float f, float f2, float f3) {
        if (fArr2.length < 27) {
            pt3.v("3 bands SH required, array must be at least 9 x float3");
            return null;
        }
        float[] fArrAssertFloat4 = Asserts.assertFloat4(fArr);
        nGetColorEstimateStatic(fArrAssertFloat4, fArr2, f, f2, f3);
        return fArrAssertFloat4;
    }

    public static float[] getDirectionEstimate(float[] fArr, float[] fArr2) {
        if (fArr.length < 27) {
            pt3.v("3 bands SH required, array must be at least 9 x float3");
            return null;
        }
        float[] fArrAssertFloat3 = Asserts.assertFloat3(fArr2);
        nGetDirectionEstimateStatic(fArr, fArrAssertFloat3);
        return fArrAssertFloat3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nBuilderBuild(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nBuilderReflections(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nCreateBuilder();

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nDestroyBuilder(long j);

    private static native void nGetColorEstimate(long j, float[] fArr, float f, float f2, float f3);

    private static native void nGetColorEstimateStatic(float[] fArr, float[] fArr2, float f, float f2, float f3);

    private static native void nGetDirectionEstimate(long j, float[] fArr);

    private static native void nGetDirectionEstimateStatic(float[] fArr, float[] fArr2);

    private static native float nGetIntensity(long j);

    private static native long nGetIrradianceTexture(long j);

    private static native long nGetReflectionsTexture(long j);

    private static native void nGetRotation(long j, float[] fArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nIntensity(long j, float f);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nIrradiance(long j, int i, float[] fArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nIrradianceAsTexture(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nRadiance(long j, int i, float[] fArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nRotation(long j, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9);

    private static native void nSetIntensity(long j, float f);

    private static native void nSetRotation(long j, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9);

    public void clearNativeObject() {
        this.mNativeObject = 0L;
    }

    public float getIntensity() {
        return nGetIntensity(getNativeObject());
    }

    public Texture getIrradianceTexture() {
        long jNGetIrradianceTexture = nGetIrradianceTexture(getNativeObject());
        if (jNGetIrradianceTexture == 0) {
            return null;
        }
        return new Texture(jNGetIrradianceTexture);
    }

    public long getNativeObject() {
        long j = this.mNativeObject;
        if (j != 0) {
            return j;
        }
        k530.f("Calling method on destroyed IndirectLight");
        return 0L;
    }

    public Texture getReflectionsTexture() {
        long jNGetReflectionsTexture = nGetReflectionsTexture(getNativeObject());
        if (jNGetReflectionsTexture == 0) {
            return null;
        }
        return new Texture(jNGetReflectionsTexture);
    }

    public float[] getRotation(float[] fArr) {
        float[] fArrAssertMat3f = Asserts.assertMat3f(fArr);
        nGetRotation(getNativeObject(), fArrAssertMat3f);
        return fArrAssertMat3f;
    }

    public void setIntensity(float f) {
        nSetIntensity(getNativeObject(), f);
    }

    public void setRotation(float[] fArr) {
        Asserts.assertMat3fIn(fArr);
        nSetRotation(getNativeObject(), fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6], fArr[7], fArr[8]);
    }

    @Deprecated
    public float[] getColorEstimate(float[] fArr, float f, float f2, float f3) {
        float[] fArrAssertFloat4 = Asserts.assertFloat4(fArr);
        nGetColorEstimate(getNativeObject(), fArrAssertFloat4, f, f2, f3);
        return fArrAssertFloat4;
    }

    @Deprecated
    public float[] getDirectionEstimate(float[] fArr) {
        float[] fArrAssertFloat3 = Asserts.assertFloat3(fArr);
        nGetDirectionEstimate(getNativeObject(), fArrAssertFloat3);
        return fArrAssertFloat3;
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
                IndirectLight.nDestroyBuilder(this.mNativeObject);
            }
        }

        public Builder() {
            long jNCreateBuilder = IndirectLight.nCreateBuilder();
            this.mNativeBuilder = jNCreateBuilder;
            this.mFinalizer = new BuilderFinalizer(jNCreateBuilder);
        }

        public IndirectLight build(Engine engine) {
            long jNBuilderBuild = IndirectLight.nBuilderBuild(this.mNativeBuilder, engine.getNativeObject());
            if (jNBuilderBuild != 0) {
                return new IndirectLight(jNBuilderBuild);
            }
            k530.f("Couldn't create IndirectLight");
            return null;
        }

        public Builder intensity(float f) {
            IndirectLight.nIntensity(this.mNativeBuilder, f);
            return this;
        }

        public Builder irradiance(int i, float[] fArr) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        k530.l("bands must be 1, 2 or 3");
                        return null;
                    }
                    if (fArr.length < 27) {
                        pt3.v("3 bands SH, array must be at least 9 x float3");
                        return null;
                    }
                } else if (fArr.length < 12) {
                    pt3.v("2 bands SH, array must be at least 4 x float3");
                    return null;
                }
            } else if (fArr.length < 3) {
                pt3.v("1 band SH, array must be at least 1 x float3");
                return null;
            }
            IndirectLight.nIrradiance(this.mNativeBuilder, i, fArr);
            return this;
        }

        public Builder radiance(int i, float[] fArr) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        k530.l("bands must be 1, 2 or 3");
                        return null;
                    }
                    if (fArr.length < 27) {
                        pt3.v("3 bands SH, array must be at least 9 x float3");
                        return null;
                    }
                } else if (fArr.length < 12) {
                    pt3.v("2 bands SH, array must be at least 4 x float3");
                    return null;
                }
            } else if (fArr.length < 3) {
                pt3.v("1 band SH, array must be at least 1 x float3");
                return null;
            }
            IndirectLight.nRadiance(this.mNativeBuilder, i, fArr);
            return this;
        }

        public Builder reflections(Texture texture) {
            IndirectLight.nBuilderReflections(this.mNativeBuilder, texture.getNativeObject());
            return this;
        }

        public Builder rotation(float[] fArr) {
            IndirectLight.nRotation(this.mNativeBuilder, fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6], fArr[7], fArr[8]);
            return this;
        }

        public Builder irradiance(Texture texture) {
            IndirectLight.nIrradianceAsTexture(this.mNativeBuilder, texture.getNativeObject());
            return this;
        }
    }
}
