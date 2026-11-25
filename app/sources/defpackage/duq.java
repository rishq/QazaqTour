package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class duq {
    public final double[][] a;
    public final int b;
    public final huq c;

    public duq(int i, huq huqVar) {
        this.b = i;
        this.c = huqVar;
        double[][] dArr = new double[i][];
        for (int i2 = 0; i2 < i; i2++) {
            dArr[i2] = new double[2];
        }
        this.a = dArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof duq)) {
            duq duqVar = (duq) obj;
            if (this.c.equals(duqVar.c) && this.b == duqVar.b) {
                for (double[] dArr : this.a) {
                    for (double d : dArr) {
                        if (Math.abs(d - d) < 1.0E-4d) {
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a) + ((((this.c.hashCode() + 31) * 31) + this.b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PolylineJson \n format=");
        sb.append(this.c);
        sb.append(",\n numPoints=");
        sb.append(this.b);
        sb.append(",\n points=");
        double[][] dArr = this.a;
        int length = dArr.length;
        for (int i = 0; i < length; i++) {
            double[] dArr2 = dArr[i];
            sb.append("\n row:" + i);
            String string = Arrays.toString(dArr2);
            string.getClass();
            sb.append(string);
        }
        sb.append("\n ]");
        return sb.toString();
    }
}
