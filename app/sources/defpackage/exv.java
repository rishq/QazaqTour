package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class exv extends jxv {
    public final gxv b;

    public exv(gxv gxvVar) {
        this.b = gxvVar;
    }

    @Override // defpackage.jxv
    public final void a(Matrix matrix, hwv hwvVar, int i, Canvas canvas) {
        RectF rectF = gxv.h;
        gxv gxvVar = this.b;
        float f = gxvVar.f;
        float f2 = gxvVar.g;
        RectF rectF2 = new RectF(gxvVar.b, gxvVar.c, gxvVar.d, gxvVar.e);
        Paint paint = hwvVar.b;
        boolean z = f2 < 0.0f;
        Path path = hwvVar.g;
        int[] iArr = hwv.k;
        if (z) {
            iArr[0] = 0;
            iArr[1] = hwvVar.f;
            iArr[2] = hwvVar.e;
            iArr[3] = hwvVar.d;
        } else {
            path.rewind();
            path.moveTo(rectF2.centerX(), rectF2.centerY());
            path.arcTo(rectF2, f, f2);
            path.close();
            float f3 = -i;
            rectF2.inset(f3, f3);
            iArr[0] = 0;
            iArr[1] = hwvVar.d;
            iArr[2] = hwvVar.e;
            iArr[3] = hwvVar.f;
        }
        float fWidth = rectF2.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f4 = 1.0f - (i / fWidth);
        float fA = cy3.a(1.0f, f4, 2.0f, f4);
        float[] fArr = hwv.l;
        fArr[1] = f4;
        fArr[2] = fA;
        paint.setShader(new RadialGradient(rectF2.centerX(), rectF2.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF2.height() / rectF2.width());
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, hwvVar.h);
        }
        canvas.drawArc(rectF2, f, f2, true, paint);
        canvas.restore();
    }
}
