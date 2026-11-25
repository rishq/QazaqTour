package defpackage;

import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yz9 implements rwv {
    public final float a;
    public final hg20 b;

    public yz9(float f, hg20 hg20Var) {
        hg20Var.getClass();
        this.a = f;
        this.b = hg20Var;
    }

    @Override // defpackage.rwv
    public final p45 a(long j, huh huhVar, j39 j39Var) {
        v71 v71VarA;
        huhVar.getClass();
        j39Var.getClass();
        int i = xz9.a[this.b.ordinal()];
        float f = this.a;
        if (i == 1) {
            float fX0 = j39Var.x0(f);
            v71VarA = z71.a();
            Path path = v71VarA.a;
            v71VarA.j();
            v71VarA.g(0.0f, 0.0f);
            int i2 = (int) (4294967295L & j);
            v71VarA.f(0.0f, Float.intBitsToFloat(i2) - fX0);
            float f2 = 2.0f * fX0;
            float fIntBitsToFloat = Float.intBitsToFloat(i2) - f2;
            float fIntBitsToFloat2 = Float.intBitsToFloat(i2);
            RectF rectF = v71VarA.b;
            if (rectF == null) {
                rectF = new RectF();
                v71VarA.b = rectF;
            }
            rectF.set(0.0f, fIntBitsToFloat, f2, fIntBitsToFloat2);
            RectF rectF2 = v71VarA.b;
            rectF2.getClass();
            path.arcTo(rectF2, 180.0f, -90.0f, false);
            int i3 = (int) (j >> 32);
            v71VarA.f(Float.intBitsToFloat(i3) - fX0, Float.intBitsToFloat(i2));
            float fIntBitsToFloat3 = Float.intBitsToFloat(i3) - f2;
            float fIntBitsToFloat4 = Float.intBitsToFloat(i2) - f2;
            float fIntBitsToFloat5 = Float.intBitsToFloat(i3);
            float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
            RectF rectF3 = v71VarA.b;
            if (rectF3 == null) {
                rectF3 = new RectF();
                v71VarA.b = rectF3;
            }
            rectF3.set(fIntBitsToFloat3, fIntBitsToFloat4, fIntBitsToFloat5, fIntBitsToFloat6);
            RectF rectF4 = v71VarA.b;
            rectF4.getClass();
            path.arcTo(rectF4, 90.0f, -90.0f, false);
            v71VarA.f(Float.intBitsToFloat(i3), 0.0f);
        } else {
            if (i != 2) {
                k530.a();
                return null;
            }
            float fX1 = j39Var.x0(f);
            v71VarA = z71.a();
            Path path2 = v71VarA.a;
            v71VarA.j();
            int i4 = (int) (4294967295L & j);
            v71VarA.g(0.0f, Float.intBitsToFloat(i4));
            v71VarA.f(0.0f, fX1);
            float f3 = 2.0f * fX1;
            RectF rectF5 = v71VarA.b;
            if (rectF5 == null) {
                rectF5 = new RectF();
                v71VarA.b = rectF5;
            }
            rectF5.set(0.0f, 0.0f, f3, f3);
            RectF rectF6 = v71VarA.b;
            rectF6.getClass();
            path2.arcTo(rectF6, 180.0f, 90.0f, false);
            int i5 = (int) (j >> 32);
            v71VarA.f(Float.intBitsToFloat(i5) - fX1, 0.0f);
            float fIntBitsToFloat7 = Float.intBitsToFloat(i5) - f3;
            float fIntBitsToFloat8 = Float.intBitsToFloat(i5);
            RectF rectF7 = v71VarA.b;
            if (rectF7 == null) {
                rectF7 = new RectF();
                v71VarA.b = rectF7;
            }
            rectF7.set(fIntBitsToFloat7, 0.0f, fIntBitsToFloat8, f3);
            RectF rectF8 = v71VarA.b;
            rectF8.getClass();
            path2.arcTo(rectF8, -90.0f, 90.0f, false);
            v71VarA.f(Float.intBitsToFloat(i5), Float.intBitsToFloat(i4));
        }
        return new ieo(v71VarA);
    }
}
