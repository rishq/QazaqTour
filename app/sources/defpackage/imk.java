package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class imk {
    public final int a;
    public final int b;
    public final double[] c;
    public final int d;

    public imk(int i, int i2, double[] dArr) {
        dArr.getClass();
        this.a = i;
        this.b = i2;
        this.c = dArr;
        int i3 = i * i2;
        this.d = i3;
        if (i3 == dArr.length) {
            return;
        }
        k530.l("Matrix.init: Invalid data length");
        throw null;
    }

    public final void a(imk imkVar) {
        imkVar.getClass();
        if (this.a != imkVar.a || this.b != imkVar.b) {
            k530.l("Matrix.copyTo: shapes not equal");
            return;
        }
        double[] dArr = this.c;
        int length = dArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            imkVar.c[i2] = dArr[i];
            i++;
            i2++;
        }
    }

    public final double b(int i, int i2) {
        int i3;
        if (i >= 0 && i2 >= 0 && i < this.a && i2 < (i3 = this.b)) {
            return this.c[(i * i3) + i2];
        }
        k530.l("Matrix.get: Index out of bounds");
        return 0.0d;
    }

    public final imk c(int i, int i2, int i3, int i4) {
        if (i < 0 || i3 < 0 || i >= i2 || i3 >= i4 || i2 > this.a || i4 > this.b) {
            k530.l("Matrix.Submatrix: Index out of bounds");
            return null;
        }
        int i5 = i2 - i;
        int i6 = i4 - i3;
        int i7 = i5 * i6;
        double[] dArr = new double[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            dArr[i8] = b((i8 / i6) + i, (i8 % i6) + i3);
        }
        return new imk(i5, i6, dArr);
    }

    public final void d(int i, int i2, Double d) {
        int i3;
        if (i < 0 || i2 < 0 || i >= this.a || i2 >= (i3 = this.b)) {
            k530.l("Matrix.set: Index out of bounds");
        } else {
            this.c[(i * i3) + i2] = d.doubleValue();
        }
    }

    public final void e(int i, int i2, int i3, int i4, imk imkVar) {
        imkVar.getClass();
        int i5 = i2 - i;
        int i6 = i4 - i3;
        if (i >= 0 && i3 >= 0 && i < i2 && i3 < i4 && i2 <= this.a && i4 <= this.b) {
            int i7 = imkVar.a;
            int i8 = imkVar.b;
            if (i5 == i7 && i6 == i8) {
                double[] dArr = imkVar.c;
                int length = dArr.length;
                int i9 = 0;
                int i10 = 0;
                while (i9 < length) {
                    d((i10 / i8) + i, (i10 % i8) + i3, Double.valueOf(dArr[i9]));
                    i9++;
                    i10++;
                }
                return;
            }
        }
        k530.l("Matrix.Submatrix: Index out of bounds");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof imk) {
            imk imkVar = (imk) obj;
            if (this.a == imkVar.a && this.b == imkVar.b) {
                double[] dArr = this.c;
                int length = dArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    double d = dArr[i];
                    int i3 = i2 + 1;
                    double d2 = imkVar.c[i2];
                    if (d2 != d && Math.abs(d2 - d) > 1.0E-9d) {
                        return false;
                    }
                    i++;
                    i2 = i3;
                }
                return true;
            }
        }
        return false;
    }

    public final void f(double[] dArr) {
        dArr.getClass();
        double[] dArr2 = this.c;
        if (dArr2.length != dArr.length) {
            k530.l("Matrix.setValues: data size not equal");
            return;
        }
        int length = dArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            dArr2[i2] = dArr[i];
            i++;
            i2++;
        }
    }

    /* JADX INFO: renamed from: g */
    public imk r(Double d) {
        int i = this.a;
        int i2 = this.b;
        int i3 = i * i2;
        double[] dArr = new double[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            dArr[i4] = b(i4 / i2, i4 % i2) * d.doubleValue();
        }
        return new imk(i, i2, dArr);
    }

    public final kd20 h(kd20 kd20Var) {
        kd20Var.getClass();
        int i = kd20Var.e;
        int i2 = this.b;
        if (i2 != i) {
            k530.l("Matrix.times: Illegal Matrix multiplication.");
            return null;
        }
        int i3 = this.a;
        double[] dArr = new double[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            double dL = 0.0d;
            for (int i5 = 0; i5 < i2; i5++) {
                dL += kd20Var.l(i5) * b(i4, i5);
            }
            dArr[i4] = dL;
        }
        return new kd20(i3, dArr);
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.c) + (((this.a * 31) + this.b) * 31)) * 31) + this.d;
    }

    public final imk i() {
        int i = this.a;
        int i2 = this.b;
        int i3 = i * i2;
        double[] dArr = new double[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            dArr[i4] = b(i4 % i, i4 / i);
        }
        return new imk(i2, i, dArr);
    }

    public final String toString() {
        String strB0;
        int i = this.b;
        int i2 = this.a;
        if (i == 1) {
            IntRange intRangeL = ixr.l(0, i2);
            ArrayList arrayList = new ArrayList(jz4.q(10, intRangeL));
            Iterator it = intRangeL.iterator();
            while (((oug) it).d) {
                arrayList.add(d3j.F(Double.valueOf(b(((hug) it).nextInt(), 0))));
            }
            strB0 = d6e.B("[ ", CollectionsKt.b0(arrayList, ServerSentEventKt.SPACE, null, null, null, 62), " ]");
        } else {
            IntRange intRangeL2 = ixr.l(0, i2);
            ArrayList arrayList2 = new ArrayList(jz4.q(10, intRangeL2));
            Iterator it2 = intRangeL2.iterator();
            while (((oug) it2).d) {
                int iNextInt = ((hug) it2).nextInt();
                IntRange intRangeL3 = ixr.l(0, i);
                ArrayList arrayList3 = new ArrayList(jz4.q(10, intRangeL3));
                Iterator it3 = intRangeL3.iterator();
                while (((oug) it3).d) {
                    arrayList3.add(d3j.F(Double.valueOf(b(iNextInt, ((hug) it3).nextInt()))));
                }
                arrayList2.add("[ " + CollectionsKt.b0(arrayList3, ServerSentEventKt.SPACE, null, null, null, 62) + " ]");
            }
            strB0 = CollectionsKt.b0(arrayList2, "\n", null, null, null, 62);
        }
        return strB0.concat("\n");
    }
}
