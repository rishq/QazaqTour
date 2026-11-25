package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class id20 extends kd20 {
    public id20(double d, double d2, double d3) {
        super(3, new double[]{d, d2, d3});
    }

    @Override // defpackage.kd20
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final id20 j(Number number) {
        double[] dArr = new double[3];
        for (int i = 0; i < 3; i++) {
            dArr[i] = l(i) / number.doubleValue();
        }
        return new id20(3, dArr);
    }

    public final id20 t(id20 id20Var) {
        return new id20(l(0) / id20Var.l(0), l(1) / id20Var.l(1), l(2) / id20Var.l(2));
    }

    public final id20 u(Function2 function2) {
        double[] dArr = new double[3];
        for (int i = 0; i < 3; i++) {
            dArr[i] = ((Number) function2.invoke(Integer.valueOf(i), Double.valueOf(this.c[i]))).doubleValue();
        }
        return new id20(3, dArr);
    }

    public final id20 v(id20 id20Var) {
        id20Var.getClass();
        double[] dArr = new double[3];
        for (int i = 0; i < 3; i++) {
            dArr[i] = this.c[i] - id20Var.c[i];
        }
        return new id20(3, dArr);
    }

    @Override // defpackage.kd20
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final id20 o() {
        return szi.c0(super.o());
    }

    public final id20 x(id20 id20Var) {
        id20Var.getClass();
        double[] dArr = new double[3];
        for (int i = 0; i < 3; i++) {
            dArr[i] = this.c[i] + id20Var.c[i];
        }
        return new id20(3, dArr);
    }

    @Override // defpackage.kd20
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final id20 r(Number number) {
        double[] dArr = new double[3];
        for (int i = 0; i < 3; i++) {
            dArr[i] = l(i) * number.doubleValue();
        }
        return new id20(3, dArr);
    }
}
