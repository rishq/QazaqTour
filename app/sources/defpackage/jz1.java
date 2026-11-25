package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jz1 extends k4q {
    public final double[] h;
    public final iz1[] i;

    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, jz1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [jz1] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r21v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    public jz1(int[] iArr, double[] dArr, double[][] dArr2) {
        ?? r6;
        ?? r5;
        double d;
        boolean z;
        double[] dArr3;
        boolean z2;
        ?? r7;
        double[] dArr4 = dArr;
        ?? obj = new Object();
        obj.h = dArr4;
        boolean z3 = true;
        obj.i = new iz1[dArr4.length - 1];
        char c = 0;
        int i = 0;
        boolean z4 = true;
        ?? r8 = 1;
        ?? r0 = obj;
        while (true) {
            iz1[] iz1VarArr = r0.i;
            if (i >= iz1VarArr.length) {
                return;
            }
            int i2 = iArr[i];
            if (i2 == 0) {
                r6 = 3;
                r5 = z4;
            } else if (i2 != z3) {
                r5 = z4;
                r6 = r8;
                if (i2 != 2) {
                    if (i2 == 3) {
                        if (z4 != z3) {
                            r7 = z3;
                        }
                        r6 = r7;
                        r5 = r7;
                    } else if (i2 == 4) {
                        r6 = 4;
                        r5 = z4;
                    } else if (i2 == 5) {
                        r6 = 5;
                        r5 = z4;
                    }
                }
                r7 = 2;
                r6 = r7;
                r5 = r7;
            } else {
                r7 = z3;
                r6 = r7;
                r5 = r7;
            }
            double d2 = dArr4[i];
            int i3 = i + 1;
            double d3 = dArr4[i3];
            double[] dArr5 = dArr2[i];
            double d4 = dArr5[c];
            boolean z5 = z3;
            int i4 = i;
            double d5 = dArr5[z5 ? 1 : 0];
            double[] dArr6 = dArr2[i3];
            ?? r21 = c;
            double d6 = dArr6[r21 == true ? 1 : 0];
            double d7 = dArr6[z5 ? 1 : 0];
            iz1 iz1Var = new iz1();
            iz1Var.r = r21;
            ?? r13 = r5;
            double d8 = d6 - d4;
            double d9 = d7 - d5;
            boolean z6 = z5 ? 1 : 0;
            if (r6 != z6) {
                if (r6 == 4) {
                    z2 = d9 > 0.0d;
                    iz1Var.q = z2;
                } else if (r6 != 5) {
                    z2 = false;
                    iz1Var.q = false;
                } else {
                    z2 = d9 < 0.0d;
                    iz1Var.q = z2;
                }
                d = d2;
                z = z2;
                z6 = true;
            } else {
                iz1Var.q = z6;
                d = d2;
                z = z6 ? 1 : 0;
            }
            iz1Var.c = d;
            iz1Var.d = d3;
            double d10 = d3 - d;
            double d11 = 1.0d / d10;
            iz1Var.i = d11;
            if (3 == r6) {
                iz1Var.r = z6;
            } else {
                if (Math.abs(d8) < 0.001d || Math.abs(d9) < 0.001d) {
                    z6 = true;
                } else {
                    double[] dArr7 = new double[101];
                    iz1Var.a = dArr7;
                    iz1Var.j = ((double) (z ? -1 : 1)) * d8;
                    iz1Var.k = d9 * ((double) (z ? 1 : -1));
                    iz1Var.l = z ? d6 : d4;
                    iz1Var.m = z ? d5 : d7;
                    double d12 = d5 - d7;
                    double dHypot = 0.0d;
                    double d13 = 0.0d;
                    double d14 = 0.0d;
                    int i5 = 0;
                    while (true) {
                        dArr3 = iz1.s;
                        if (i5 >= 91) {
                            break;
                        }
                        double[] dArr8 = dArr7;
                        double radians = Math.toRadians((((double) i5) * 90.0d) / 90.0d);
                        double dSin = Math.sin(radians) * d8;
                        double dCos = Math.cos(radians) * d12;
                        if (i5 > 0) {
                            dHypot += Math.hypot(dSin - d13, dCos - d14);
                            dArr3[i5] = dHypot;
                        }
                        i5++;
                        d14 = dCos;
                        d13 = dSin;
                        dArr7 = dArr8;
                    }
                    double[] dArr9 = dArr7;
                    iz1Var.b = dHypot;
                    for (int i6 = 0; i6 < 91; i6++) {
                        dArr3[i6] = dArr3[i6] / dHypot;
                    }
                    for (int i7 = 0; i7 < 101; i7++) {
                        double d15 = ((double) i7) / 100.0d;
                        int iBinarySearch = Arrays.binarySearch(dArr3, d15);
                        if (iBinarySearch >= 0) {
                            dArr9[i7] = ((double) iBinarySearch) / 90.0d;
                        } else if (iBinarySearch == -1) {
                            dArr9[i7] = 0.0d;
                        } else {
                            int i8 = -iBinarySearch;
                            int i9 = i8 - 2;
                            double d16 = dArr3[i9];
                            dArr9[i7] = (((d15 - d16) / (dArr3[i8 - 1] - d16)) + ((double) i9)) / 90.0d;
                        }
                    }
                    iz1Var.n = iz1Var.b * iz1Var.i;
                    z6 = true;
                }
                iz1VarArr[i4] = iz1Var;
                r0 = this;
                dArr4 = dArr;
                z3 = z6;
                i = i3;
                z4 = r13 == true ? 1 : 0;
                c = 0;
                r8 = r6;
            }
            iz1Var.r = z6;
            iz1Var.e = d4;
            iz1Var.f = d6;
            iz1Var.g = d5;
            iz1Var.h = d7;
            double dHypot2 = Math.hypot(d9, d8);
            iz1Var.b = dHypot2;
            iz1Var.n = dHypot2 * d11;
            iz1Var.l = d8 / d10;
            iz1Var.m = d9 / d10;
            iz1VarArr[i4] = iz1Var;
            r0 = this;
            dArr4 = dArr;
            z3 = z6;
            i = i3;
            z4 = r13 == true ? 1 : 0;
            c = 0;
            r8 = r6;
        }
    }

    @Override // defpackage.k4q
    public final double N(double d) {
        iz1[] iz1VarArr = this.i;
        iz1 iz1Var = iz1VarArr[0];
        double d2 = iz1Var.c;
        if (d < d2) {
            double d3 = d - d2;
            if (iz1Var.r) {
                return (d3 * iz1VarArr[0].l) + iz1Var.c(d2);
            }
            iz1Var.g(d2);
            return (iz1VarArr[0].a() * d3) + iz1VarArr[0].e();
        }
        if (d > iz1VarArr[iz1VarArr.length - 1].d) {
            double d4 = iz1VarArr[iz1VarArr.length - 1].d;
            double d5 = d - d4;
            int length = iz1VarArr.length - 1;
            return (d5 * iz1VarArr[length].l) + iz1VarArr[length].c(d4);
        }
        for (int i = 0; i < iz1VarArr.length; i++) {
            iz1 iz1Var2 = iz1VarArr[i];
            if (d <= iz1Var2.d) {
                if (iz1Var2.r) {
                    return iz1Var2.c(d);
                }
                iz1Var2.g(d);
                return iz1VarArr[i].e();
            }
        }
        return Double.NaN;
    }

    @Override // defpackage.k4q
    public final void O(double d, double[] dArr) {
        iz1[] iz1VarArr = this.i;
        iz1 iz1Var = iz1VarArr[0];
        double d2 = iz1Var.c;
        if (d < d2) {
            double d3 = d - d2;
            if (iz1Var.r) {
                double dC = iz1Var.c(d2);
                iz1 iz1Var2 = iz1VarArr[0];
                dArr[0] = (iz1Var2.l * d3) + dC;
                dArr[1] = (d3 * iz1VarArr[0].m) + iz1Var2.d(d2);
                return;
            }
            iz1Var.g(d2);
            dArr[0] = (iz1VarArr[0].a() * d3) + iz1VarArr[0].e();
            dArr[1] = (iz1VarArr[0].b() * d3) + iz1VarArr[0].f();
            return;
        }
        if (d <= iz1VarArr[iz1VarArr.length - 1].d) {
            for (int i = 0; i < iz1VarArr.length; i++) {
                iz1 iz1Var3 = iz1VarArr[i];
                if (d <= iz1Var3.d) {
                    if (iz1Var3.r) {
                        dArr[0] = iz1Var3.c(d);
                        dArr[1] = iz1VarArr[i].d(d);
                        return;
                    } else {
                        iz1Var3.g(d);
                        dArr[0] = iz1VarArr[i].e();
                        dArr[1] = iz1VarArr[i].f();
                        return;
                    }
                }
            }
            return;
        }
        double d4 = iz1VarArr[iz1VarArr.length - 1].d;
        double d5 = d - d4;
        int length = iz1VarArr.length - 1;
        iz1 iz1Var4 = iz1VarArr[length];
        if (iz1Var4.r) {
            double dC2 = iz1Var4.c(d4);
            iz1 iz1Var5 = iz1VarArr[length];
            dArr[0] = (iz1Var5.l * d5) + dC2;
            dArr[1] = (d5 * iz1VarArr[length].m) + iz1Var5.d(d4);
            return;
        }
        iz1Var4.g(d);
        dArr[0] = (iz1VarArr[length].a() * d5) + iz1VarArr[length].e();
        dArr[1] = (iz1VarArr[length].b() * d5) + iz1VarArr[length].f();
    }

    @Override // defpackage.k4q
    public final void P(double d, float[] fArr) {
        iz1[] iz1VarArr = this.i;
        iz1 iz1Var = iz1VarArr[0];
        double d2 = iz1Var.c;
        if (d < d2) {
            double d3 = d - d2;
            if (iz1Var.r) {
                double dC = iz1Var.c(d2);
                iz1 iz1Var2 = iz1VarArr[0];
                fArr[0] = (float) ((iz1Var2.l * d3) + dC);
                fArr[1] = (float) ((d3 * iz1VarArr[0].m) + iz1Var2.d(d2));
                return;
            }
            iz1Var.g(d2);
            fArr[0] = (float) ((iz1VarArr[0].a() * d3) + iz1VarArr[0].e());
            fArr[1] = (float) ((iz1VarArr[0].b() * d3) + iz1VarArr[0].f());
            return;
        }
        if (d <= iz1VarArr[iz1VarArr.length - 1].d) {
            for (int i = 0; i < iz1VarArr.length; i++) {
                iz1 iz1Var3 = iz1VarArr[i];
                if (d <= iz1Var3.d) {
                    if (iz1Var3.r) {
                        fArr[0] = (float) iz1Var3.c(d);
                        fArr[1] = (float) iz1VarArr[i].d(d);
                        return;
                    } else {
                        iz1Var3.g(d);
                        fArr[0] = (float) iz1VarArr[i].e();
                        fArr[1] = (float) iz1VarArr[i].f();
                        return;
                    }
                }
            }
            return;
        }
        double d4 = iz1VarArr[iz1VarArr.length - 1].d;
        double d5 = d - d4;
        int length = iz1VarArr.length - 1;
        iz1 iz1Var4 = iz1VarArr[length];
        if (!iz1Var4.r) {
            iz1Var4.g(d);
            fArr[0] = (float) iz1VarArr[length].e();
            fArr[1] = (float) iz1VarArr[length].f();
        } else {
            double dC2 = iz1Var4.c(d4);
            iz1 iz1Var5 = iz1VarArr[length];
            fArr[0] = (float) ((iz1Var5.l * d5) + dC2);
            fArr[1] = (float) ((d5 * iz1VarArr[length].m) + iz1Var5.d(d4));
        }
    }

    @Override // defpackage.k4q
    public final void Q(double d, double[] dArr) {
        iz1[] iz1VarArr = this.i;
        double d2 = iz1VarArr[0].c;
        if (d < d2) {
            d = d2;
        } else if (d > iz1VarArr[iz1VarArr.length - 1].d) {
            d = iz1VarArr[iz1VarArr.length - 1].d;
        }
        for (int i = 0; i < iz1VarArr.length; i++) {
            iz1 iz1Var = iz1VarArr[i];
            if (d <= iz1Var.d) {
                if (iz1Var.r) {
                    dArr[0] = iz1Var.l;
                    dArr[1] = iz1Var.m;
                    return;
                } else {
                    iz1Var.g(d);
                    dArr[0] = iz1VarArr[i].a();
                    dArr[1] = iz1VarArr[i].b();
                    return;
                }
            }
        }
    }

    @Override // defpackage.k4q
    public final double[] R() {
        return this.h;
    }
}
