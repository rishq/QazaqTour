package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lbl implements Comparable {
    public static final String[] s = {"position", "x", "y", "width", "height", "pathRotate"};
    public tx9 b;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public int c = 0;
    public float j = Float.NaN;
    public int k = -1;
    public int l = -1;
    public float m = Float.NaN;
    public yal n = null;
    public LinkedHashMap o = new LinkedHashMap();
    public int p = 0;
    public double[] q = new double[18];
    public double[] r = new double[18];

    public static boolean b(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return Float.isNaN(f) != Float.isNaN(f2);
        }
        return Math.abs(f - f2) > 1.0E-6f;
    }

    public static void e(float f, float f2, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f7 = (float) dArr[i];
            double d = dArr2[i];
            int i2 = iArr[i];
            if (i2 == 1) {
                f3 = f7;
            } else if (i2 == 2) {
                f5 = f7;
            } else if (i2 == 3) {
                f4 = f7;
            } else if (i2 == 4) {
                f6 = f7;
            }
        }
        float f8 = f3 - ((0.0f * f4) / 2.0f);
        float f9 = f5 - ((0.0f * f6) / 2.0f);
        fArr[0] = (((f4 * 1.0f) + f8) * f) + ((1.0f - f) * f8) + 0.0f;
        fArr[1] = (((f6 * 1.0f) + f9) * f2) + ((1.0f - f2) * f9) + 0.0f;
    }

    public final void a(g86 g86Var) {
        int iOrdinal;
        this.b = tx9.e(g86Var.d.d);
        i86 i86Var = g86Var.d;
        this.k = i86Var.e;
        this.l = i86Var.b;
        this.j = i86Var.h;
        this.c = i86Var.f;
        this.m = g86Var.e.C;
        for (String str : g86Var.g.keySet()) {
            l76 l76Var = (l76) g86Var.g.get(str);
            if (l76Var != null && (iOrdinal = l76Var.c.ordinal()) != 4 && iOrdinal != 5 && iOrdinal != 7) {
                this.o.put(str, l76Var);
            }
        }
    }

    public final void c(double d, int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.f;
        float fCos = this.g;
        float f2 = this.h;
        float f3 = this.i;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f4 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f = f4;
            } else if (i3 == 2) {
                fCos = f4;
            } else if (i3 == 3) {
                f2 = f4;
            } else if (i3 == 4) {
                f3 = f4;
            }
        }
        yal yalVar = this.n;
        if (yalVar != null) {
            float[] fArr2 = new float[2];
            yalVar.b(d, fArr2, new float[2]);
            float f5 = fArr2[0];
            float f6 = fArr2[1];
            double d2 = f;
            double d3 = fCos;
            double dSin = Math.sin(d3) * d2;
            fCos = (float) ((((double) f6) - (Math.cos(d3) * d2)) - ((double) (f3 / 2.0f)));
            f = (float) ((dSin + ((double) f5)) - ((double) (f2 / 2.0f)));
        }
        fArr[i] = (f2 / 2.0f) + f + 0.0f;
        fArr[i + 1] = (f3 / 2.0f) + fCos + 0.0f;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.e, ((lbl) obj).e);
    }

    public final void d(float f, float f2, float f3, float f4) {
        this.f = f;
        this.g = f2;
        this.h = f3;
        this.i = f4;
    }

    public final void f(yal yalVar, lbl lblVar) {
        double d = (((this.h / 2.0f) + this.f) - lblVar.f) - (lblVar.h / 2.0f);
        double d2 = (((this.i / 2.0f) + this.g) - lblVar.g) - (lblVar.i / 2.0f);
        this.n = yalVar;
        this.f = (float) Math.hypot(d2, d);
        if (Float.isNaN(this.m)) {
            this.g = (float) (Math.atan2(d2, d) + 1.5707963267948966d);
        } else {
            this.g = (float) Math.toRadians(this.m);
        }
    }
}
