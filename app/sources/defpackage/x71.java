package defpackage;

import android.graphics.Path;
import android.graphics.PathMeasure;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x71 {
    public final PathMeasure a;
    public float[] b;
    public float[] c;

    public x71(PathMeasure pathMeasure) {
        this.a = pathMeasure;
    }

    public final float a() {
        return this.a.getLength();
    }

    public final long b(float f) {
        float[] fArr = this.b;
        if (fArr == null) {
            fArr = new float[2];
            this.b = fArr;
        }
        float[] fArr2 = this.c;
        if (fArr2 == null) {
            fArr2 = new float[2];
            this.c = fArr2;
        }
        if (!this.a.getPosTan(f, fArr, fArr2)) {
            return 9205357640488583168L;
        }
        float[] fArr3 = this.b;
        fArr3.getClass();
        float f2 = fArr3[0];
        float[] fArr4 = this.b;
        fArr4.getClass();
        return (((long) Float.floatToRawIntBits(fArr4[1])) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public final void c(float f, float f2, v71 v71Var) {
        this.a.getSegment(f, f2, v71Var.a, true);
    }

    public final void d(v71 v71Var) {
        Path path;
        if (v71Var == null) {
            path = null;
        } else {
            if (!(v71Var instanceof v71)) {
                k530.o("Unable to obtain android.graphics.Path");
                return;
            }
            path = v71Var.a;
        }
        this.a.setPath(path, false);
    }
}
