package defpackage;

import android.graphics.Color;
import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yt9 {
    public float a;
    public float b;
    public float c;
    public int d;
    public float[] e = null;

    public yt9(yt9 yt9Var) {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0;
        this.a = yt9Var.a;
        this.b = yt9Var.b;
        this.c = yt9Var.c;
        this.d = yt9Var.d;
    }

    public final void a(kz2 kz2Var) {
        if (Color.alpha(this.d) > 0) {
            kz2Var.d = this;
        } else {
            kz2Var.d = null;
        }
    }

    public final void b(int i, mnh mnhVar) {
        int iAlpha = Color.alpha(this.d);
        int iC = t4l.c(i);
        Matrix matrix = ib20.a;
        int i2 = (int) ((((iAlpha / 255.0f) * iC) / 255.0f) * 255.0f);
        if (i2 <= 0) {
            mnhVar.clearShadowLayer();
        } else {
            mnhVar.setShadowLayer(Math.max(this.a, Float.MIN_VALUE), this.b, this.c, Color.argb(i2, Color.red(this.d), Color.green(this.d), Color.blue(this.d)));
        }
    }

    public final void c(int i) {
        this.d = Color.argb(Math.round((t4l.c(i) * Color.alpha(this.d)) / 255.0f), Color.red(this.d), Color.green(this.d), Color.blue(this.d));
    }

    public final void d(Matrix matrix) {
        float[] fArr = this.e;
        if (fArr == null) {
            fArr = new float[2];
            this.e = fArr;
        }
        fArr[0] = this.b;
        fArr[1] = this.c;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.e;
        this.b = fArr2[0];
        this.c = fArr2[1];
        this.a = matrix.mapRadius(this.a);
    }
}
