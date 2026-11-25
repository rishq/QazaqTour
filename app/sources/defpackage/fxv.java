package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fxv extends jxv {
    public final hxv b;
    public final float c;
    public final float d;

    public fxv(hxv hxvVar, float f, float f2) {
        this.b = hxvVar;
        this.c = f;
        this.d = f2;
    }

    @Override // defpackage.jxv
    public final void a(Matrix matrix, hwv hwvVar, int i, Canvas canvas) {
        hxv hxvVar = this.b;
        float f = hxvVar.c;
        float f2 = this.d;
        float f3 = hxvVar.b;
        float f4 = this.c;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f - f2, f3 - f4), 0.0f);
        Matrix matrix2 = new Matrix(matrix);
        matrix2.preTranslate(f4, f2);
        matrix2.preRotate(b());
        hwvVar.getClass();
        rectF.bottom += i;
        rectF.offset(0.0f, -i);
        int i2 = hwvVar.f;
        int[] iArr = hwv.i;
        iArr[0] = i2;
        iArr[1] = hwvVar.e;
        iArr[2] = hwvVar.d;
        Paint paint = hwvVar.c;
        float f5 = rectF.left;
        paint.setShader(new LinearGradient(f5, rectF.top, f5, rectF.bottom, iArr, hwv.j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        hxv hxvVar = this.b;
        return (float) Math.toDegrees(Math.atan((hxvVar.c - this.d) / (hxvVar.b - this.c)));
    }
}
