package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i14 implements f54 {
    public final /* synthetic */ double a;
    public final /* synthetic */ double b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ double d;
    public final /* synthetic */ double e;
    public final /* synthetic */ double f;

    public i14(double d, j14 j14Var, double d2, boolean z, double d3, double d4, double d5) {
        this.a = d;
        this.b = d2;
        this.c = z;
        this.d = d3;
        this.e = d4;
        this.f = d5;
    }

    @Override // defpackage.f54
    public final boolean a(Serializable serializable, Object obj, Object[] objArr) {
        serializable.getClass();
        obj.getClass();
        objArr.getClass();
        return this.a == 0.0d;
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f, Object obj, Object obj2) {
        double dCosh;
        ((Number) obj).doubleValue();
        ((Number) obj2).doubleValue();
        if (Float.isNaN(f)) {
            f = 0.0f;
        }
        double d = ((double) f) * this.a;
        if (this.c) {
            dCosh = Math.exp(((double) (this.d < this.e ? -1 : 1)) * 1.42d * d);
        } else {
            double d2 = this.f;
            dCosh = Math.cosh(d2) / Math.cosh((1.42d * d) + d2);
        }
        return Double.valueOf((Math.log(1.0d / dCosh) / c76.b) + this.b);
    }
}
