package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xkk {
    public final double[] a;

    public xkk(double[] dArr) {
        this.a = dArr;
    }

    public final jd20 a(int i) {
        int i2 = i * 4;
        double[] dArr = this.a;
        return new jd20(dArr[i2], dArr[i2 + 1], dArr[i2 + 2], dArr[i2 + 3]);
    }

    public final xkk b() {
        double[] dArr = this.a;
        return new xkk(Arrays.copyOf(dArr, dArr.length));
    }

    public final double c(int i, int i2) {
        return this.a[(i * 4) + i2];
    }

    public final void d(double d, int i, int i2) {
        this.a[(i * 4) + i2] = d;
    }

    public final void e(int i, jd20 jd20Var) {
        int i2 = i * 4;
        double d = jd20Var.a;
        double[] dArr = this.a;
        dArr[i2] = d;
        dArr[i2 + 1] = jd20Var.b;
        dArr[i2 + 2] = jd20Var.c;
        dArr[i2 + 3] = jd20Var.d;
    }

    public final xkk f(xkk xkkVar) {
        double[] dArr = xkkVar.a;
        double[] dArr2 = new double[16];
        for (int i = 0; i < 4; i++) {
            for (int i2 = 0; i2 < 4; i2++) {
                double[] dArr3 = this.a;
                int i3 = i * 4;
                dArr2[i3 + i2] = w7.g(dArr3[i2 + 12], dArr[i3 + 3], w7.g(dArr3[i2 + 8], dArr[i3 + 2], w7.g(dArr3[i2 + 4], dArr[i3 + 1], dArr3[i2] * dArr[i3])));
            }
        }
        return new xkk(dArr2);
    }
}
