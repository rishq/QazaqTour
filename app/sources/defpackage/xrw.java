package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xrw extends v33 {
    public final RectF D;
    public final mnh E;
    public final float[] F;
    public final Path G;
    public final rrh H;
    public xb20 I;
    public xb20 J;

    public xrw(ylj yljVar, rrh rrhVar) {
        super(yljVar, rrhVar);
        this.D = new RectF();
        mnh mnhVar = new mnh();
        this.E = mnhVar;
        this.F = new float[8];
        this.G = new Path();
        this.H = rrhVar;
        mnhVar.setAlpha(0);
        mnhVar.setStyle(Paint.Style.FILL);
        mnhVar.setColor(rrhVar.l);
    }

    @Override // defpackage.v33, defpackage.rhh
    public final void d(s39 s39Var, Object obj) {
        super.d(s39Var, obj);
        if (obj == gmj.I) {
            if (s39Var == null) {
                this.I = null;
                return;
            } else {
                this.I = new xb20(s39Var, null);
                return;
            }
        }
        if (obj == 1) {
            if (s39Var != null) {
                this.J = new xb20(s39Var, null);
                return;
            }
            this.J = null;
            this.E.setColor(this.H.l);
        }
    }

    @Override // defpackage.v33, defpackage.ht9
    public final void e(RectF rectF, Matrix matrix, boolean z) {
        super.e(rectF, matrix, z);
        rrh rrhVar = this.H;
        float f = rrhVar.j;
        float f2 = rrhVar.k;
        RectF rectF2 = this.D;
        rectF2.set(0.0f, 0.0f, f, f2);
        this.n.mapRect(rectF2);
        rectF.set(rectF2);
    }

    @Override // defpackage.v33
    public final void i(Canvas canvas, Matrix matrix, int i, yt9 yt9Var) {
        rrh rrhVar = this.H;
        int iAlpha = Color.alpha(rrhVar.l);
        if (iAlpha == 0) {
            return;
        }
        xb20 xb20Var = this.J;
        Integer num = xb20Var == null ? null : (Integer) xb20Var.f();
        mnh mnhVar = this.E;
        if (num != null) {
            mnhVar.setColor(num.intValue());
        } else {
            mnhVar.setColor(rrhVar.l);
        }
        t33 t33Var = this.w.p;
        int iIntValue = (int) ((((iAlpha / 255.0f) * (t33Var == null ? 100 : ((Integer) t33Var.f()).intValue())) / 100.0f) * (i / 255.0f) * 255.0f);
        mnhVar.setAlpha(iIntValue);
        if (yt9Var == null || Color.alpha(yt9Var.d) <= 0) {
            mnhVar.clearShadowLayer();
        } else {
            mnhVar.setShadowLayer(Math.max(yt9Var.a, Float.MIN_VALUE), yt9Var.b, yt9Var.c, yt9Var.d);
        }
        xb20 xb20Var2 = this.I;
        if (xb20Var2 != null) {
            mnhVar.setColorFilter((ColorFilter) xb20Var2.f());
        }
        if (iIntValue > 0) {
            float[] fArr = this.F;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            float f = rrhVar.j;
            fArr[2] = f;
            fArr[3] = 0.0f;
            fArr[4] = f;
            float f2 = rrhVar.k;
            fArr[5] = f2;
            fArr[6] = 0.0f;
            fArr[7] = f2;
            matrix.mapPoints(fArr);
            Path path = this.G;
            path.reset();
            path.moveTo(fArr[0], fArr[1]);
            path.lineTo(fArr[2], fArr[3]);
            path.lineTo(fArr[4], fArr[5]);
            path.lineTo(fArr[6], fArr[7]);
            path.lineTo(fArr[0], fArr[1]);
            path.close();
            canvas.drawPath(path, mnhVar);
        }
    }
}
