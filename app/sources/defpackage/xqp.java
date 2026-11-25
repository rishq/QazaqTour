package defpackage;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xqp extends jih {
    public final PointF i;
    public final float[] j;
    public final float[] k;
    public final PathMeasure l;
    public wqp m;

    public xqp(ArrayList arrayList) {
        super(arrayList);
        this.i = new PointF();
        this.j = new float[2];
        this.k = new float[2];
        this.l = new PathMeasure();
    }

    @Override // defpackage.t33
    public final Object g(iih iihVar, float f) {
        float f2;
        wqp wqpVar = (wqp) iihVar;
        Path path = wqpVar.q;
        s39 s39Var = this.e;
        if (s39Var == null || iihVar.h == null) {
            f2 = f;
        } else {
            f2 = f;
            PointF pointF = (PointF) s39Var.E(wqpVar.g, wqpVar.h.floatValue(), (PointF) wqpVar.b, (PointF) wqpVar.c, e(), f2, this.d);
            if (pointF != null) {
                return pointF;
            }
        }
        if (path == null) {
            return (PointF) iihVar.b;
        }
        wqp wqpVar2 = this.m;
        PathMeasure pathMeasure = this.l;
        if (wqpVar2 != wqpVar) {
            pathMeasure.setPath(path, false);
            this.m = wqpVar;
        }
        float length = pathMeasure.getLength();
        float f3 = f2 * length;
        float[] fArr = this.j;
        float[] fArr2 = this.k;
        pathMeasure.getPosTan(f3, fArr, fArr2);
        float f4 = fArr[0];
        float f5 = fArr[1];
        PointF pointF2 = this.i;
        pointF2.set(f4, f5);
        if (f3 < 0.0f) {
            pointF2.offset(fArr2[0] * f3, fArr2[1] * f3);
            return pointF2;
        }
        if (f3 > length) {
            float f6 = f3 - length;
            pointF2.offset(fArr2[0] * f6, fArr2[1] * f6);
        }
        return pointF2;
    }
}
