package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q47 extends k4q {
    public double h;
    public double[] i;

    @Override // defpackage.k4q
    public final double N(double d) {
        return this.i[0];
    }

    @Override // defpackage.k4q
    public final void O(double d, double[] dArr) {
        double[] dArr2 = this.i;
        System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
    }

    @Override // defpackage.k4q
    public final void P(double d, float[] fArr) {
        int i = 0;
        while (true) {
            double[] dArr = this.i;
            if (i >= dArr.length) {
                return;
            }
            fArr[i] = (float) dArr[i];
            i++;
        }
    }

    @Override // defpackage.k4q
    public final void Q(double d, double[] dArr) {
        for (int i = 0; i < this.i.length; i++) {
            dArr[i] = 0.0d;
        }
    }

    @Override // defpackage.k4q
    public final double[] R() {
        return new double[]{this.h};
    }
}
