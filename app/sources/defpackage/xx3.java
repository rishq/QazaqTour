package defpackage;

import android.graphics.Color;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xx3 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public xx3(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
    }

    public static xx3 a(int i) {
        xn20 xn20Var = xn20.k;
        float fD = nie.D(Color.red(i));
        float fD2 = nie.D(Color.green(i));
        float fD3 = nie.D(Color.blue(i));
        float[][] fArr = nie.d;
        float[] fArr2 = fArr[0];
        float f = (fArr2[2] * fD3) + (fArr2[1] * fD2) + (fArr2[0] * fD);
        float[] fArr3 = fArr[1];
        float f2 = (fArr3[2] * fD3) + (fArr3[1] * fD2) + (fArr3[0] * fD);
        float[] fArr4 = fArr[2];
        float f3 = (fD3 * fArr4[2]) + (fD2 * fArr4[1]) + (fD * fArr4[0]);
        float[][] fArr5 = nie.a;
        float[] fArr6 = fArr5[0];
        float f4 = (fArr6[2] * f3) + (fArr6[1] * f2) + (fArr6[0] * f);
        float[] fArr7 = fArr5[1];
        float f5 = (fArr7[2] * f3) + (fArr7[1] * f2) + (fArr7[0] * f);
        float[] fArr8 = fArr5[2];
        float f6 = (f3 * fArr8[2]) + (f2 * fArr8[1]) + (f * fArr8[0]);
        float[] fArr9 = xn20Var.g;
        float f7 = xn20Var.i;
        float f8 = xn20Var.d;
        float f9 = xn20Var.a;
        float f10 = fArr9[0] * f4;
        float f11 = fArr9[1] * f5;
        float f12 = fArr9[2] * f6;
        float f13 = xn20Var.h;
        float fPow = (float) Math.pow(((double) (Math.abs(f10) * f13)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (Math.abs(f11) * f13)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (Math.abs(f12) * f13)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f10) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f11) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f12) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d = fSignum3;
        float f14 = ((float) (((((double) fSignum2) * (-12.0d)) + (((double) fSignum) * 11.0d)) + d)) / 11.0f;
        float f15 = ((float) (((double) (fSignum + fSignum2)) - (d * 2.0d))) / 9.0f;
        float f16 = fSignum2 * 20.0f;
        float f17 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f16)) / 20.0f;
        float f18 = (((fSignum * 40.0f) + f16) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f15, f14)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f19 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f18 * xn20Var.b) / f9, xn20Var.j * f8)) * 100.0f;
        Math.sqrt(fPow4 / 100.0f);
        float f20 = f9 + 4.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, xn20Var.f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * xn20Var.e) * xn20Var.c) * ((float) Math.sqrt((f15 * f15) + (f14 * f14)))) / (f17 + 0.305f), 0.9d));
        float fSqrt = fPow5 * ((float) Math.sqrt(((double) fPow4) / 100.0d));
        Math.sqrt((fPow5 * f8) / f20);
        float f21 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f7 * fSqrt * 0.0228f) + 1.0f)) * 43.85965f;
        double d2 = f19;
        return new xx3(fAtan2, fSqrt, fPow4, f21, fLog * ((float) Math.cos(d2)), fLog * ((float) Math.sin(d2)));
    }

    public static xx3 b(float f, float f2, float f3) {
        xn20 xn20Var = xn20.k;
        float f4 = xn20Var.d;
        double d = ((double) f) / 100.0d;
        Math.sqrt(d);
        float f5 = xn20Var.a + 4.0f;
        float f6 = xn20Var.i * f2;
        Math.sqrt(((f2 / ((float) Math.sqrt(d))) * xn20Var.d) / f5);
        float f7 = (1.7f * f) / ((0.007f * f) + 1.0f);
        float fLog = ((float) Math.log((((double) f6) * 0.0228d) + 1.0d)) * 43.85965f;
        double d2 = (3.1415927f * f3) / 180.0f;
        return new xx3(f3, f2, f, f7, fLog * ((float) Math.cos(d2)), fLog * ((float) Math.sin(d2)));
    }

    public static int e(float f, float f2, float f3) {
        float f4;
        float f5;
        float f6;
        xn20 xn20Var = xn20.k;
        float f7 = f2;
        if (f7 < 1.0d || Math.round(f3) <= 0.0d || Math.round(f3) >= 100.0d) {
            return nie.C(f3);
        }
        float f8 = 0.0f;
        float fMin = f < 0.0f ? 0.0f : Math.min(360.0f, f);
        float fA = f7;
        float f9 = 0.0f;
        xx3 xx3Var = null;
        boolean z = true;
        while (Math.abs(f9 - f7) >= 0.4f) {
            float f10 = 1000.0f;
            float f11 = f8;
            float f12 = 1000.0f;
            float f13 = 100.0f;
            xx3 xx3Var2 = null;
            while (true) {
                f4 = f8;
                if (Math.abs(f11 - f13) <= 0.01f) {
                    f5 = fMin;
                    f6 = fA;
                    break;
                }
                float fA2 = cy3.a(f13, f11, 2.0f, f11);
                int iF = b(fA2, fA, fMin).f(xn20.k);
                float fD = nie.D(Color.red(iF));
                float fD2 = nie.D(Color.green(iF));
                float fD3 = nie.D(Color.blue(iF));
                float[] fArr = nie.d[1];
                float f14 = ((fD3 * fArr[2]) + ((fD2 * fArr[1]) + (fD * fArr[0]))) / 100.0f;
                float fCbrt = f14 <= 0.008856452f ? f14 * 903.2963f : (((float) Math.cbrt(f14)) * 116.0f) - 16.0f;
                float fAbs = Math.abs(f3 - fCbrt);
                if (fAbs < 0.2f) {
                    xx3 xx3VarA = a(iF);
                    xx3 xx3VarB = b(xx3VarA.c, xx3VarA.b, fMin);
                    f5 = fMin;
                    float f15 = xx3VarA.d - xx3VarB.d;
                    float f16 = xx3VarA.e - xx3VarB.e;
                    float f17 = xx3VarA.f - xx3VarB.f;
                    double dSqrt = Math.sqrt((f17 * f17) + (f16 * f16) + (f15 * f15));
                    f6 = fA;
                    float fPow = (float) (Math.pow(dSqrt, 0.63d) * 1.41d);
                    if (fPow <= 1.0f) {
                        f12 = fPow;
                        f10 = fAbs;
                        xx3Var2 = xx3VarA;
                    }
                } else {
                    f5 = fMin;
                    f6 = fA;
                }
                if (f10 == f4 && f12 == f4) {
                    break;
                }
                if (fCbrt < f3) {
                    f11 = fA2;
                } else {
                    f13 = fA2;
                }
                fA = f6;
                f8 = f4;
                fMin = f5;
            }
            if (!z) {
                if (xx3Var2 == null) {
                    f7 = f6;
                } else {
                    f9 = f6;
                    xx3Var = xx3Var2;
                }
                fA = cy3.a(f7, f9, 2.0f, f9);
            } else {
                if (xx3Var2 != null) {
                    return xx3Var2.f(xn20Var);
                }
                fA = cy3.a(f7, f9, 2.0f, f9);
                z = false;
            }
            f8 = f4;
            fMin = f5;
        }
        return xx3Var == null ? nie.C(f3) : xx3Var.f(xn20Var);
    }

    public final float c() {
        return this.b;
    }

    public final float d() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    public final int f(xn20 xn20Var) {
        float fSqrt;
        float f = this.b;
        double d = f;
        float f2 = this.c;
        if (d != 0.0d) {
            double d2 = f2;
            if (d2 == 0.0d) {
                fSqrt = 0.0f;
            } else {
                fSqrt = f / ((float) Math.sqrt(d2 / 100.0d));
            }
        } else {
            fSqrt = 0.0f;
        }
        float f3 = xn20Var.f;
        float f4 = xn20Var.h;
        float fPow = (float) Math.pow(((double) fSqrt) / Math.pow(1.64d - Math.pow(0.29d, f3), 0.73d), 1.1111111111111112d);
        double d3 = (this.a * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d3) + 3.8d)) * 0.25f;
        float fPow2 = xn20Var.a * ((float) Math.pow(((double) f2) / 100.0d, (1.0d / ((double) xn20Var.d)) / ((double) xn20Var.j)));
        float f5 = fCos * 3846.1538f * xn20Var.e * xn20Var.c;
        float f6 = fPow2 / xn20Var.b;
        float fSin = (float) Math.sin(d3);
        float fCos2 = (float) Math.cos(d3);
        float fA = (((0.305f + f6) * 23.0f) * fPow) / (((fPow * 108.0f) * fSin) + h18.a(fPow, 11.0f, fCos2, f5 * 23.0f));
        float f7 = fCos2 * fA;
        float f8 = fA * fSin;
        float f9 = f6 * 460.0f;
        float f10 = ((288.0f * f8) + ((451.0f * f7) + f9)) / 1403.0f;
        float fA2 = rr4.a(f8, 261.0f, f9 - (891.0f * f7), 1403.0f);
        float fA3 = rr4.a(f8, 6300.0f, f9 - (f7 * 220.0f), 1403.0f);
        float f11 = 100.0f / f4;
        float fSignum = Math.signum(f10) * f11 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f10)) * 27.13d) / (400.0d - ((double) Math.abs(f10)))), 2.380952380952381d));
        float fSignum2 = Math.signum(fA2) * f11 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(fA2)) * 27.13d) / (400.0d - ((double) Math.abs(fA2)))), 2.380952380952381d));
        float fSignum3 = Math.signum(fA3) * f11 * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(fA3)) * 27.13d) / (400.0d - ((double) Math.abs(fA3)))), 2.380952380952381d));
        float[] fArr = xn20Var.g;
        float f12 = fSignum / fArr[0];
        float f13 = fSignum2 / fArr[1];
        float f14 = fSignum3 / fArr[2];
        float[][] fArr2 = nie.b;
        float[] fArr3 = fArr2[0];
        float f15 = (fArr3[2] * f14) + (fArr3[1] * f13) + (fArr3[0] * f12);
        float[] fArr4 = fArr2[1];
        float f16 = (fArr4[2] * f14) + (fArr4[1] * f13) + (fArr4[0] * f12);
        float[] fArr5 = fArr2[2];
        return r05.a(f15, f16, (f14 * fArr5[2]) + (f13 * fArr5[1]) + (f12 * fArr5[0]));
    }
}
