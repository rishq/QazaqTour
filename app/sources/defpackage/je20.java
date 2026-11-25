package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class je20 {
    public final boolean a;
    public final he20 b;
    public final int c;
    public final g88[] d;
    public int e;
    public final float[] f;
    public final float[] g;
    public final float[] h;

    public je20(boolean z, he20 he20Var) {
        this.a = z;
        this.b = he20Var;
        if (z && he20Var.equals(he20.Lsq2)) {
            k530.f("Lsq2 not (yet) supported for differential axes");
            throw null;
        }
        int i = ie20.a[he20Var.ordinal()];
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                k530.a();
                throw null;
            }
            i2 = 3;
        }
        this.c = i2;
        this.d = new g88[20];
        this.f = new float[20];
        this.g = new float[20];
        this.h = new float[3];
    }

    public final void a(long j, float f) {
        int i = (this.e + 1) % 20;
        this.e = i;
        g88[] g88VarArr = this.d;
        g88 g88Var = g88VarArr[i];
        if (g88Var != null) {
            g88Var.a = j;
            g88Var.b = f;
        } else {
            g88 g88Var2 = new g88();
            g88Var2.a = j;
            g88Var2.b = f;
            g88VarArr[i] = g88Var2;
        }
    }

    public final float b(float f) {
        he20 he20Var;
        float[] fArr;
        float[] fArr2;
        float f2;
        boolean z;
        int i;
        float f3;
        float fSignum;
        float f4 = 0.0f;
        if (f <= 0.0f) {
            gmg.b("maximumVelocity should be a positive value. You specified=" + f);
        }
        int i2 = this.e;
        g88[] g88VarArr = this.d;
        g88 g88Var = g88VarArr[i2];
        if (g88Var == null) {
            f3 = 0.0f;
            f2 = 0.0f;
        } else {
            int i3 = 0;
            g88 g88Var2 = g88Var;
            while (true) {
                g88 g88Var3 = g88VarArr[i2];
                boolean z2 = this.a;
                he20Var = this.b;
                fArr = this.f;
                fArr2 = this.g;
                if (g88Var3 == null) {
                    f2 = f4;
                    z = z2;
                    i = 1;
                    break;
                }
                long j = g88Var.a;
                f2 = f4;
                int i4 = i2;
                long j2 = g88Var3.a;
                float f5 = j - j2;
                z = z2;
                i = 1;
                float fAbs = Math.abs(j2 - g88Var2.a);
                g88Var2 = (he20Var == he20.Lsq2 || z) ? g88Var3 : g88Var;
                if (f5 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                fArr[i3] = g88Var3.b;
                fArr2[i3] = -f5;
                i2 = (i4 == 0 ? 20 : i4) - 1;
                i3++;
                if (i3 >= 20) {
                    break;
                }
                f4 = f2;
            }
            if (i3 >= this.c) {
                int i5 = ie20.a[he20Var.ordinal()];
                if (i5 == i) {
                    int i6 = i3 - i;
                    float f6 = fArr2[i6];
                    int i7 = i6;
                    float fAbs2 = f2;
                    while (i7 > 0) {
                        int i8 = i7 - 1;
                        float f7 = fArr2[i8];
                        if (f6 != f7) {
                            float f8 = (z ? -fArr[i8] : fArr[i7] - fArr[i8]) / (f6 - f7);
                            fAbs2 += Math.abs(f8) * (f8 - (Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2.0f))));
                            if (i7 == i6) {
                                fAbs2 *= 0.5f;
                            }
                        }
                        i7--;
                        f6 = f7;
                    }
                    fSignum = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2.0f));
                } else {
                    if (i5 != 2) {
                        k530.a();
                        return f2;
                    }
                    try {
                        float[] fArr3 = this.h;
                        wsy.d(fArr2, fArr, i3, fArr3);
                        fSignum = fArr3[i];
                    } catch (IllegalArgumentException unused) {
                        fSignum = f2;
                    }
                }
                f3 = fSignum * 1000.0f;
            } else {
                f3 = f2;
            }
        }
        if (f3 == f2 || Float.isNaN(f3)) {
            return f2;
        }
        if (f3 <= f2) {
            float f9 = -f;
            if (f3 < f9) {
                return f9;
            }
        } else if (f3 > f) {
            f3 = f;
        }
        return f3;
    }

    public je20() {
        this(true, he20.Impulse);
    }
}
