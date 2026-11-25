package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g3b implements rwv {
    public final /* synthetic */ byte a = 1;
    public final Object b;

    public g3b(h62 h62Var) {
        h62Var.getClass();
        this.b = h62Var;
    }

    public static float b(boolean z, wvq wvqVar, long j, float f) {
        float f2 = wvqVar.g;
        float f3 = wvqVar.c;
        float f4 = (!z ? f3 : 0.0f) + f2;
        int i = (int) (j >> 32);
        float fIntBitsToFloat = (Float.intBitsToFloat(i) - f2) - (z ? f3 : 0.0f);
        if (f4 >= fIntBitsToFloat) {
            return Float.intBitsToFloat(i) / 2.0f;
        }
        return ((Number) ixr.h(Float.valueOf((Float.intBitsToFloat(i) * f) + ((f3 / 2.0f) * (z ? -1 : 1))), new or4(f4, fIntBitsToFloat))).floatValue();
    }

    @Override // defpackage.rwv
    public final p45 a(long j, huh huhVar, j39 j39Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                huhVar.getClass();
                j39Var.getClass();
                v71 v71VarA = z71.a();
                v71VarA.j();
                zis zisVar = (zis) obj;
                v71.b(v71VarA, new zis(0.0f, 0.0f, Float.intBitsToFloat((int) (j >> 32)), zisVar.b));
                v71.b(v71VarA, new zis(0.0f, zisVar.b, zisVar.a, Float.intBitsToFloat((int) (j & 4294967295L))));
                v71VarA.d();
                return new ieo(v71VarA);
            case 1:
                h62 h62Var = (h62) obj;
                huhVar.getClass();
                j39Var.getClass();
                int i = (int) (j >> 32);
                float fIntBitsToFloat = Float.intBitsToFloat(i);
                int i2 = (int) (4294967295L & j);
                float fIntBitsToFloat2 = Float.intBitsToFloat(i2);
                float fX0 = j39Var.x0(18.0f);
                float fX1 = j39Var.x0(4.0f);
                float fX2 = j39Var.x0(8.0f);
                float fX3 = j39Var.x0(2.0f);
                float fX4 = j39Var.x0(16.0f);
                wvq wvqVar = new wvq(fIntBitsToFloat, fIntBitsToFloat2, fX0, fX1, fX2, fX3, fX4);
                v71 v71VarA2 = z71.a();
                Path path = v71VarA2.a;
                v71VarA2.j();
                v71VarA2.g(0.0f, fX4 + fX2);
                float f = fX4 * 2.0f;
                float f2 = f + fX2;
                RectF rectF = v71VarA2.b;
                if (rectF == null) {
                    rectF = new RectF();
                    v71VarA2.b = rectF;
                }
                rectF.set(0.0f, fX2, f, f2);
                RectF rectF2 = v71VarA2.b;
                rectF2.getClass();
                path.arcTo(rectF2, 180.0f, 90.0f, false);
                if (Intrinsics.f(h62Var, e62.a)) {
                    a0t.U(v71VarA2, wvqVar);
                } else if (Intrinsics.f(h62Var, f62.a)) {
                    v71VarA2.f((Float.intBitsToFloat(i) / 2.0f) - (fX0 / 2.0f), fX2);
                    a0t.U(v71VarA2, wvqVar);
                } else if (Intrinsics.f(h62Var, g62.a)) {
                    v71VarA2.f((Float.intBitsToFloat(i) - fX4) - fX0, fX2);
                    a0t.U(v71VarA2, wvqVar);
                } else if (h62Var instanceof d62) {
                    v71VarA2.f(b(true, wvqVar, j, ((d62) h62Var).a), fX2);
                    a0t.U(v71VarA2, wvqVar);
                }
                v71VarA2.f(Float.intBitsToFloat(i) - fX4, fX2);
                float f3 = fIntBitsToFloat - f;
                RectF rectF3 = v71VarA2.b;
                if (rectF3 == null) {
                    rectF3 = new RectF();
                    v71VarA2.b = rectF3;
                }
                rectF3.set(f3, fX2, fIntBitsToFloat, f2);
                RectF rectF4 = v71VarA2.b;
                rectF4.getClass();
                path.arcTo(rectF4, 270.0f, 90.0f, false);
                v71VarA2.f(Float.intBitsToFloat(i), (Float.intBitsToFloat(i2) - fX2) - fX4);
                float f4 = fIntBitsToFloat2 - fX2;
                float f5 = f4 - f;
                RectF rectF5 = v71VarA2.b;
                if (rectF5 == null) {
                    rectF5 = new RectF();
                    v71VarA2.b = rectF5;
                }
                rectF5.set(f3, f5, fIntBitsToFloat, f4);
                RectF rectF6 = v71VarA2.b;
                rectF6.getClass();
                path.arcTo(rectF6, 0.0f, 90.0f, false);
                if (Intrinsics.f(h62Var, a62.a)) {
                    a0t.T(v71VarA2, wvqVar);
                } else if (Intrinsics.f(h62Var, z52.a)) {
                    v71VarA2.f((fX0 / 2.0f) + (Float.intBitsToFloat(i) / 2.0f), Float.intBitsToFloat(i2) - fX2);
                    a0t.T(v71VarA2, wvqVar);
                } else if (Intrinsics.f(h62Var, y52.a)) {
                    v71VarA2.f(fX0 + fX4, Float.intBitsToFloat(i2) - fX2);
                    a0t.T(v71VarA2, wvqVar);
                } else if (h62Var instanceof x52) {
                    v71VarA2.f(b(false, wvqVar, j, ((x52) h62Var).a), Float.intBitsToFloat(i2) - fX2);
                    a0t.T(v71VarA2, wvqVar);
                }
                v71VarA2.f(fX4, Float.intBitsToFloat(i2) - fX2);
                RectF rectF7 = v71VarA2.b;
                if (rectF7 == null) {
                    rectF7 = new RectF();
                    v71VarA2.b = rectF7;
                }
                rectF7.set(0.0f, f5, f, f4);
                RectF rectF8 = v71VarA2.b;
                rectF8.getClass();
                path.arcTo(rectF8, 90.0f, 90.0f, false);
                v71VarA2.f(0.0f, f2);
                v71VarA2.d();
                return new ieo(v71VarA2);
            default:
                return new ieo((v71) obj);
        }
    }

    public g3b(v71 v71Var) {
        this.b = v71Var;
    }

    public g3b(zis zisVar) {
        zisVar.getClass();
        this.b = zisVar;
    }
}
