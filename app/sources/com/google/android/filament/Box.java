package com.google.android.filament;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class Box {
    private final float[] mCenter;
    private final float[] mHalfExtent;

    public Box(float[] fArr, float[] fArr2) {
        this.mCenter = new float[]{fArr[0], fArr[1], fArr[2]};
        this.mHalfExtent = new float[]{fArr2[0], fArr2[1], fArr2[2]};
    }

    public float[] getCenter() {
        return this.mCenter;
    }

    public float[] getHalfExtent() {
        return this.mHalfExtent;
    }

    public void setCenter(float f, float f2, float f3) {
        float[] fArr = this.mCenter;
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
    }

    public void setHalfExtent(float f, float f2, float f3) {
        float[] fArr = this.mHalfExtent;
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
    }

    public Box(float f, float f2, float f3, float f4, float f5, float f6) {
        this.mCenter = new float[]{f, f2, f3};
        this.mHalfExtent = new float[]{f4, f5, f6};
    }

    public Box() {
        this.mCenter = new float[3];
        this.mHalfExtent = new float[3];
    }
}
