package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class kd20 extends imk {
    public final int e;

    public kd20(int i, double[] dArr) {
        super(i, 1, dArr);
        this.e = i;
        if (dArr.length == i) {
            return;
        }
        k530.l("Vector.init: length of the data is not valid");
        throw null;
    }

    public kd20 j(Double d) {
        int i = this.e;
        double[] dArr = new double[i];
        for (int i2 = 0; i2 < i; i2++) {
            dArr[i2] = l(i2) / d.doubleValue();
        }
        return new kd20(i, dArr);
    }

    public final double k(kd20 kd20Var) {
        kd20Var.getClass();
        double dDoubleValue = 0.0d;
        if (this.e != kd20Var.e) {
            k530.l("Vector.dot: Both operands must have the same size");
            return 0.0d;
        }
        double[] dArr = this.c;
        ArrayList arrayList = new ArrayList(dArr.length);
        int length = dArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            arrayList.add(Double.valueOf(kd20Var.l(i2) * dArr[i]));
            i++;
            i2++;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            dDoubleValue += ((Number) it.next()).doubleValue();
        }
        return dDoubleValue;
    }

    public final double l(int i) {
        if (i >= 0 && i < this.e) {
            return this.c[i];
        }
        k530.l("Vector.get: Index out of bounds");
        return 0.0d;
    }

    public final double m() {
        double dPow = 0.0d;
        for (double d : this.c) {
            dPow += Math.pow(d, 2.0d);
        }
        return Math.sqrt(dPow);
    }

    public final kd20 n(kd20 kd20Var) {
        kd20Var.getClass();
        int i = kd20Var.e;
        int i2 = this.e;
        if (i2 != i) {
            k530.l("Vector.minus: Two vectors should have the same size.");
            return null;
        }
        double[] dArr = new double[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            dArr[i3] = this.c[i3] - kd20Var.c[i3];
        }
        return new kd20(i2, dArr);
    }

    public kd20 o() {
        double dM = m();
        if (dM != 0.0d) {
            return j(Double.valueOf(dM));
        }
        double[] dArr = this.c;
        return new kd20(this.e, Arrays.copyOf(dArr, dArr.length));
    }

    public final kd20 p(kd20 kd20Var) {
        kd20Var.getClass();
        int i = kd20Var.e;
        int i2 = this.e;
        if (i2 != i) {
            k530.l("Vector.plus: Two vectors should have the same size.");
            return null;
        }
        double[] dArr = new double[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            dArr[i3] = this.c[i3] + kd20Var.c[i3];
        }
        return new kd20(i2, dArr);
    }

    public final void q(int i, Double d) {
        if (i < 0 || i >= this.e) {
            k530.l("Vector.set: Index out of bounds");
        } else {
            this.c[i] = d.doubleValue();
        }
    }

    @Override // defpackage.imk
    public kd20 r(Double d) {
        int i = this.e;
        double[] dArr = new double[i];
        for (int i2 = 0; i2 < i; i2++) {
            dArr[i2] = l(i2) * d.doubleValue();
        }
        return new kd20(i, dArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ kd20(int i) {
        double[] dArr = new double[i];
        for (int i2 = 0; i2 < i; i2++) {
            dArr[i2] = 0.0d;
        }
        this(i, dArr);
    }
}
