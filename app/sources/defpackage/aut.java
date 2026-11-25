package defpackage;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class aut extends h05 {
    public static final bwm r = new bwm(24);
    public final o230 d;
    public final float e;
    public final float f;
    public final zn00 g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final ll9 k;
    public final ztt l;
    public final wtt m;
    public final ll9 n;
    public final ztt o;
    public final wtt p;
    public final boolean q;

    /* JADX WARN: Code duplicated, block: B:41:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:42:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:45:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:47:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:53:0x0210  */
    /* JADX WARN: Code duplicated, block: B:56:0x0219  */
    /* JADX WARN: Code duplicated, block: B:63:0x022d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0245  */
    /* JADX WARN: Code duplicated, block: B:75:0x0210 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x020a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public aut(String str, float[] fArr, o230 o230Var, float[] fArr2, ll9 ll9Var, ll9 ll9Var2, float f, float f2, zn00 zn00Var, int i) {
        char c;
        int i2;
        int i3;
        float f3;
        float[] fArr3;
        float f4;
        float[] fArr4;
        aut autVar;
        double d;
        boolean z;
        int i4;
        super(i, 12884901888L, str);
        this.d = o230Var;
        this.e = f;
        this.f = f2;
        this.g = zn00Var;
        this.k = ll9Var;
        byte b = 1;
        this.l = new ztt(this, b);
        byte b2 = 0;
        this.m = new wtt(this, b2);
        this.n = ll9Var2;
        this.o = new ztt(this, b2);
        this.p = new wtt(this, b);
        if (fArr.length != 6 && fArr.length != 9) {
            k530.l("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
            throw null;
        }
        if (f >= f2) {
            bwm.n("Invalid range: min=", f, ", max=", f2, "; min must be strictly < max");
            throw null;
        }
        float[] fArr5 = new float[6];
        if (fArr.length == 9) {
            float f5 = fArr[0];
            float f6 = fArr[1];
            float f7 = f5 + f6 + fArr[2];
            fArr5[0] = f5 / f7;
            fArr5[1] = f6 / f7;
            float f8 = fArr[3];
            float f9 = fArr[4];
            float f10 = f8 + f9 + fArr[5];
            fArr5[2] = f8 / f10;
            fArr5[3] = f9 / f10;
            float f11 = fArr[6];
            float f12 = fArr[7];
            float f13 = f11 + f12 + fArr[8];
            fArr5[4] = f11 / f13;
            fArr5[5] = f12 / f13;
        } else {
            System.arraycopy(fArr, 0, fArr5, 0, 6);
        }
        this.h = fArr5;
        if (fArr2 == null) {
            float f14 = fArr5[0];
            float f15 = fArr5[1];
            float f16 = fArr5[2];
            float f17 = fArr5[3];
            float f18 = fArr5[4];
            float f19 = fArr5[5];
            f3 = 1.0f;
            float f20 = o230Var.a;
            c = 1;
            float f21 = o230Var.b;
            float f22 = 1.0f - f14;
            float f23 = f22 / f15;
            float f24 = 1.0f - f16;
            float f25 = 1.0f - f18;
            float f26 = (1.0f - f20) / f21;
            float f27 = f14 / f15;
            float f28 = f20 / f21;
            float f29 = (f16 / f17) - f27;
            float f30 = f28 - f27;
            float f31 = (f24 / f17) - f23;
            float f32 = ((f26 - f23) * f29) - (f30 * f31);
            float f33 = ((f25 / f19) - f23) * f29;
            i2 = 0;
            float f34 = (f18 / f19) - f27;
            float f35 = f33 - (f31 * f34);
            i3 = 6;
            float f36 = f32 / f35;
            float fA = rr4.a(f36, f34, f30, f29);
            float f37 = (1.0f - fA) - f36;
            float f38 = f37 / f15;
            float f39 = fA / f17;
            float f40 = f36 / f19;
            fArr3 = new float[]{f14 * f38, f37, (f22 - f15) * f38, f16 * f39, fA, (f24 - f17) * f39, f18 * f40, f36, (f25 - f19) * f40};
            this.i = fArr3;
        } else {
            c = 1;
            i2 = 0;
            i3 = 6;
            f3 = 1.0f;
            if (fArr2.length != 9) {
                rbc.g(fArr2.length, "Transform must have 9 entries! Has ");
                throw null;
            }
            this.i = fArr2;
            fArr3 = fArr2;
        }
        this.j = o41.J(fArr3);
        float fH = szr.h(fArr5);
        float[] fArr6 = j05.a;
        if (fH / szr.h(j05.b) > 0.9f) {
            float[] fArr7 = j05.a;
            float f41 = fArr5[i2];
            float f42 = fArr7[i2];
            float f43 = fArr5[c];
            float f44 = fArr7[c];
            float f45 = fArr5[2];
            float f46 = fArr7[2];
            float f47 = fArr5[3];
            float f48 = fArr7[3];
            float f49 = fArr5[4];
            float f50 = fArr7[4];
            float f51 = fArr5[5];
            float f52 = fArr7[5];
            float f53 = f51 - f52;
            f4 = 0.0f;
            float[] fArr8 = new float[i3];
            fArr8[i2] = f41 - f42;
            fArr8[c] = f43 - f44;
            fArr8[2] = f45 - f46;
            fArr8[3] = f47 - f48;
            fArr8[4] = f49 - f50;
            fArr8[5] = f53;
            float f54 = fArr8[i2];
            float f55 = fArr8[c];
            if (((f44 - f52) * f54) - ((f42 - f50) * f55) >= 0.0f && ((f42 - f46) * f55) - ((f44 - f48) * f54) >= 0.0f) {
                float f56 = fArr8[2];
                float f57 = fArr8[3];
                if (((f48 - f44) * f56) - ((f46 - f42) * f57) >= 0.0f && ((f46 - f50) * f57) - ((f48 - f52) * f56) >= 0.0f) {
                    float f58 = fArr8[4];
                    float f59 = fArr8[5];
                    if (((f52 - f48) * f58) - ((f50 - f46) * f59) < 0.0f || ((f50 - f42) * f59) - ((f52 - f44) * f58) < 0.0f) {
                    }
                }
            }
            if (i != 0) {
                fArr4 = j05.a;
                if (fArr5 == fArr4) {
                    i4 = i2;
                    while (true) {
                        if (i4 < 6) {
                            if (Float.compare(fArr5[i4], fArr4[i4]) != 0 || Math.abs(fArr5[i4] - fArr4[i4]) <= 0.001f) {
                                i4++;
                            }
                        } else if (o41.k(o230Var, oo3.f)) {
                            float[] fArr9 = j05.a;
                            autVar = j05.e;
                            d = 0.0d;
                            while (true) {
                                if (d <= 1.0d) {
                                    z = c;
                                } else if (Math.abs(ll9Var.c(d) - autVar.k.c(d)) > 0.001d) {
                                }
                                d += 0.00392156862745098d;
                            }
                        }
                    }
                } else if (o41.k(o230Var, oo3.f) && f == f4 && f2 == f3) {
                    float[] fArr10 = j05.a;
                    autVar = j05.e;
                    d = 0.0d;
                    while (true) {
                        if (d <= 1.0d) {
                            z = c;
                        } else if (Math.abs(ll9Var.c(d) - autVar.k.c(d)) > 0.001d && Math.abs(ll9Var2.c(d) - autVar.n.c(d)) <= 0.001d) {
                            d += 0.00392156862745098d;
                        }
                    }
                }
                z = i2;
            } else {
                z = c;
            }
            this.q = z;
        }
        f4 = 0.0f;
        int i5 = (f > f4 ? 1 : (f == f4 ? 0 : -1));
        if (i != 0) {
            fArr4 = j05.a;
            if (fArr5 == fArr4) {
                i4 = i2;
                while (true) {
                    if (i4 < 6) {
                        if (Float.compare(fArr5[i4], fArr4[i4]) != 0) {
                        }
                        i4++;
                    } else if (o41.k(o230Var, oo3.f)) {
                        float[] fArr11 = j05.a;
                        autVar = j05.e;
                        d = 0.0d;
                        while (true) {
                            if (d <= 1.0d) {
                                z = c;
                            } else if (Math.abs(ll9Var.c(d) - autVar.k.c(d)) > 0.001d) {
                            }
                            d += 0.00392156862745098d;
                        }
                    }
                }
            } else if (o41.k(o230Var, oo3.f)) {
                float[] fArr12 = j05.a;
                autVar = j05.e;
                d = 0.0d;
                while (true) {
                    if (d <= 1.0d) {
                        z = c;
                    } else if (Math.abs(ll9Var.c(d) - autVar.k.c(d)) > 0.001d) {
                    }
                    d += 0.00392156862745098d;
                }
            }
            z = i2;
        } else {
            z = c;
        }
        this.q = z;
    }

    @Override // defpackage.h05
    public final float a(int i) {
        return this.f;
    }

    @Override // defpackage.h05
    public final float b(int i) {
        return this.e;
    }

    @Override // defpackage.h05
    public final boolean c() {
        return this.q;
    }

    @Override // defpackage.h05
    public final long d(float f, float f2, float f3) {
        double d = f;
        wtt wttVar = this.p;
        float fC = (float) wttVar.c(d);
        float fC2 = (float) wttVar.c(f2);
        float fC3 = (float) wttVar.c(f3);
        float[] fArr = this.i;
        if (fArr.length < 9) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits((fArr[6] * fC3) + ((fArr[3] * fC2) + (fArr[0] * fC)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits((fArr[7] * fC3) + (fArr[4] * fC2) + (fArr[1] * fC))));
    }

    @Override // defpackage.h05
    public final float e(float f, float f2, float f3) {
        double d = f;
        wtt wttVar = this.p;
        float fC = (float) wttVar.c(d);
        float fC2 = (float) wttVar.c(f2);
        float fC3 = (float) wttVar.c(f3);
        float[] fArr = this.i;
        return (fArr[8] * fC3) + (fArr[5] * fC2) + (fArr[2] * fC);
    }

    @Override // defpackage.h05
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || aut.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        aut autVar = (aut) obj;
        if (Float.compare(autVar.e, this.e) != 0 || Float.compare(autVar.f, this.f) != 0 || !Intrinsics.f(this.d, autVar.d) || !Arrays.equals(this.h, autVar.h)) {
            return false;
        }
        zn00 zn00Var = autVar.g;
        zn00 zn00Var2 = this.g;
        if (zn00Var2 != null) {
            return Intrinsics.f(zn00Var2, zn00Var);
        }
        if (zn00Var == null) {
            return true;
        }
        if (Intrinsics.f(this.k, autVar.k)) {
            return Intrinsics.f(this.n, autVar.n);
        }
        return false;
    }

    @Override // defpackage.h05
    public final long f(float f, float f2, float f3, float f4, h05 h05Var) {
        float[] fArr = this.j;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        wtt wttVar = this.m;
        return uq50.a((float) wttVar.c(f5), (float) wttVar.c(f6), (float) wttVar.c(f7), f4, h05Var);
    }

    @Override // defpackage.h05
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.h) + ((this.d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.e;
        int iFloatToIntBits = (iHashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        zn00 zn00Var = this.g;
        int iHashCode2 = iFloatToIntBits2 + (zn00Var != null ? zn00Var.hashCode() : 0);
        if (zn00Var != null) {
            return iHashCode2;
        }
        return this.n.hashCode() + ((this.k.hashCode() + (iHashCode2 * 31)) * 31);
    }

    public aut(String str, float[] fArr, o230 o230Var, final zn00 zn00Var, int i) {
        double d;
        ll9 ll9Var;
        ll9 ll9Var2;
        double d2 = zn00Var.a;
        final byte b = 0;
        final byte b2 = 1;
        boolean z = d2 == -3.0d;
        double d3 = zn00Var.g;
        double d4 = zn00Var.f;
        if (z) {
            d = -3.0d;
            final byte b3 = 4;
            ll9Var = new ll9() { // from class: ytt
                @Override // defpackage.ll9
                public final double c(double d5) {
                    byte b4 = b3;
                    zn00 zn00Var2 = zn00Var;
                    switch (b4) {
                        case 0:
                            float[] fArr2 = j05.a;
                            return j05.a(zn00Var2, d5);
                        case 1:
                            float[] fArr3 = j05.a;
                            return j05.c(zn00Var2, d5);
                        case 2:
                            double d6 = zn00Var2.b;
                            return d5 >= zn00Var2.e ? Math.pow((d6 * d5) + zn00Var2.c, zn00Var2.a) : zn00Var2.d * d5;
                        case 3:
                            double d7 = zn00Var2.b;
                            double d8 = zn00Var2.c;
                            double d9 = zn00Var2.d;
                            return d5 >= zn00Var2.e ? Math.pow((d7 * d5) + d8, zn00Var2.a) + zn00Var2.f : (d9 * d5) + zn00Var2.g;
                        case 4:
                            float[] fArr4 = j05.a;
                            return j05.b(zn00Var2, d5);
                        case 5:
                            float[] fArr5 = j05.a;
                            return j05.d(zn00Var2, d5);
                        case 6:
                            double d10 = zn00Var2.b;
                            double d11 = zn00Var2.c;
                            double d12 = zn00Var2.d;
                            return d5 >= zn00Var2.e * d12 ? (Math.pow(d5, 1.0d / zn00Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = zn00Var2.b;
                            double d14 = zn00Var2.c;
                            double d15 = zn00Var2.d;
                            return d5 >= zn00Var2.e * d15 ? (Math.pow(d5 - zn00Var2.f, 1.0d / zn00Var2.a) - d14) / d13 : (d5 - zn00Var2.g) / d15;
                    }
                }
            };
        } else {
            d = -3.0d;
            if (d2 == -2.0d) {
                final byte b4 = 5;
                ll9Var = new ll9() { // from class: ytt
                    @Override // defpackage.ll9
                    public final double c(double d5) {
                        byte b5 = b4;
                        zn00 zn00Var2 = zn00Var;
                        switch (b5) {
                            case 0:
                                float[] fArr2 = j05.a;
                                return j05.a(zn00Var2, d5);
                            case 1:
                                float[] fArr3 = j05.a;
                                return j05.c(zn00Var2, d5);
                            case 2:
                                double d6 = zn00Var2.b;
                                return d5 >= zn00Var2.e ? Math.pow((d6 * d5) + zn00Var2.c, zn00Var2.a) : zn00Var2.d * d5;
                            case 3:
                                double d7 = zn00Var2.b;
                                double d8 = zn00Var2.c;
                                double d9 = zn00Var2.d;
                                return d5 >= zn00Var2.e ? Math.pow((d7 * d5) + d8, zn00Var2.a) + zn00Var2.f : (d9 * d5) + zn00Var2.g;
                            case 4:
                                float[] fArr4 = j05.a;
                                return j05.b(zn00Var2, d5);
                            case 5:
                                float[] fArr5 = j05.a;
                                return j05.d(zn00Var2, d5);
                            case 6:
                                double d10 = zn00Var2.b;
                                double d11 = zn00Var2.c;
                                double d12 = zn00Var2.d;
                                return d5 >= zn00Var2.e * d12 ? (Math.pow(d5, 1.0d / zn00Var2.a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = zn00Var2.b;
                                double d14 = zn00Var2.c;
                                double d15 = zn00Var2.d;
                                return d5 >= zn00Var2.e * d15 ? (Math.pow(d5 - zn00Var2.f, 1.0d / zn00Var2.a) - d14) / d13 : (d5 - zn00Var2.g) / d15;
                        }
                    }
                };
            } else if (d4 == 0.0d && d3 == 0.0d) {
                final byte b5 = 6;
                ll9Var = new ll9() { // from class: ytt
                    @Override // defpackage.ll9
                    public final double c(double d5) {
                        byte b6 = b5;
                        zn00 zn00Var2 = zn00Var;
                        switch (b6) {
                            case 0:
                                float[] fArr2 = j05.a;
                                return j05.a(zn00Var2, d5);
                            case 1:
                                float[] fArr3 = j05.a;
                                return j05.c(zn00Var2, d5);
                            case 2:
                                double d6 = zn00Var2.b;
                                return d5 >= zn00Var2.e ? Math.pow((d6 * d5) + zn00Var2.c, zn00Var2.a) : zn00Var2.d * d5;
                            case 3:
                                double d7 = zn00Var2.b;
                                double d8 = zn00Var2.c;
                                double d9 = zn00Var2.d;
                                return d5 >= zn00Var2.e ? Math.pow((d7 * d5) + d8, zn00Var2.a) + zn00Var2.f : (d9 * d5) + zn00Var2.g;
                            case 4:
                                float[] fArr4 = j05.a;
                                return j05.b(zn00Var2, d5);
                            case 5:
                                float[] fArr5 = j05.a;
                                return j05.d(zn00Var2, d5);
                            case 6:
                                double d10 = zn00Var2.b;
                                double d11 = zn00Var2.c;
                                double d12 = zn00Var2.d;
                                return d5 >= zn00Var2.e * d12 ? (Math.pow(d5, 1.0d / zn00Var2.a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = zn00Var2.b;
                                double d14 = zn00Var2.c;
                                double d15 = zn00Var2.d;
                                return d5 >= zn00Var2.e * d15 ? (Math.pow(d5 - zn00Var2.f, 1.0d / zn00Var2.a) - d14) / d13 : (d5 - zn00Var2.g) / d15;
                        }
                    }
                };
            } else {
                final byte b6 = 7;
                ll9Var = new ll9() { // from class: ytt
                    @Override // defpackage.ll9
                    public final double c(double d5) {
                        byte b7 = b6;
                        zn00 zn00Var2 = zn00Var;
                        switch (b7) {
                            case 0:
                                float[] fArr2 = j05.a;
                                return j05.a(zn00Var2, d5);
                            case 1:
                                float[] fArr3 = j05.a;
                                return j05.c(zn00Var2, d5);
                            case 2:
                                double d6 = zn00Var2.b;
                                return d5 >= zn00Var2.e ? Math.pow((d6 * d5) + zn00Var2.c, zn00Var2.a) : zn00Var2.d * d5;
                            case 3:
                                double d7 = zn00Var2.b;
                                double d8 = zn00Var2.c;
                                double d9 = zn00Var2.d;
                                return d5 >= zn00Var2.e ? Math.pow((d7 * d5) + d8, zn00Var2.a) + zn00Var2.f : (d9 * d5) + zn00Var2.g;
                            case 4:
                                float[] fArr4 = j05.a;
                                return j05.b(zn00Var2, d5);
                            case 5:
                                float[] fArr5 = j05.a;
                                return j05.d(zn00Var2, d5);
                            case 6:
                                double d10 = zn00Var2.b;
                                double d11 = zn00Var2.c;
                                double d12 = zn00Var2.d;
                                return d5 >= zn00Var2.e * d12 ? (Math.pow(d5, 1.0d / zn00Var2.a) - d11) / d10 : d5 / d12;
                            default:
                                double d13 = zn00Var2.b;
                                double d14 = zn00Var2.c;
                                double d15 = zn00Var2.d;
                                return d5 >= zn00Var2.e * d15 ? (Math.pow(d5 - zn00Var2.f, 1.0d / zn00Var2.a) - d14) / d13 : (d5 - zn00Var2.g) / d15;
                        }
                    }
                };
            }
        }
        if (d2 == d) {
            ll9Var2 = new ll9() { // from class: ytt
                @Override // defpackage.ll9
                public final double c(double d5) {
                    byte b7 = b;
                    zn00 zn00Var2 = zn00Var;
                    switch (b7) {
                        case 0:
                            float[] fArr2 = j05.a;
                            return j05.a(zn00Var2, d5);
                        case 1:
                            float[] fArr3 = j05.a;
                            return j05.c(zn00Var2, d5);
                        case 2:
                            double d6 = zn00Var2.b;
                            return d5 >= zn00Var2.e ? Math.pow((d6 * d5) + zn00Var2.c, zn00Var2.a) : zn00Var2.d * d5;
                        case 3:
                            double d7 = zn00Var2.b;
                            double d8 = zn00Var2.c;
                            double d9 = zn00Var2.d;
                            return d5 >= zn00Var2.e ? Math.pow((d7 * d5) + d8, zn00Var2.a) + zn00Var2.f : (d9 * d5) + zn00Var2.g;
                        case 4:
                            float[] fArr4 = j05.a;
                            return j05.b(zn00Var2, d5);
                        case 5:
                            float[] fArr5 = j05.a;
                            return j05.d(zn00Var2, d5);
                        case 6:
                            double d10 = zn00Var2.b;
                            double d11 = zn00Var2.c;
                            double d12 = zn00Var2.d;
                            return d5 >= zn00Var2.e * d12 ? (Math.pow(d5, 1.0d / zn00Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = zn00Var2.b;
                            double d14 = zn00Var2.c;
                            double d15 = zn00Var2.d;
                            return d5 >= zn00Var2.e * d15 ? (Math.pow(d5 - zn00Var2.f, 1.0d / zn00Var2.a) - d14) / d13 : (d5 - zn00Var2.g) / d15;
                    }
                }
            };
        } else if (d2 == -2.0d) {
            ll9Var2 = new ll9() { // from class: ytt
                @Override // defpackage.ll9
                public final double c(double d5) {
                    byte b7 = b2;
                    zn00 zn00Var2 = zn00Var;
                    switch (b7) {
                        case 0:
                            float[] fArr2 = j05.a;
                            return j05.a(zn00Var2, d5);
                        case 1:
                            float[] fArr3 = j05.a;
                            return j05.c(zn00Var2, d5);
                        case 2:
                            double d6 = zn00Var2.b;
                            return d5 >= zn00Var2.e ? Math.pow((d6 * d5) + zn00Var2.c, zn00Var2.a) : zn00Var2.d * d5;
                        case 3:
                            double d7 = zn00Var2.b;
                            double d8 = zn00Var2.c;
                            double d9 = zn00Var2.d;
                            return d5 >= zn00Var2.e ? Math.pow((d7 * d5) + d8, zn00Var2.a) + zn00Var2.f : (d9 * d5) + zn00Var2.g;
                        case 4:
                            float[] fArr4 = j05.a;
                            return j05.b(zn00Var2, d5);
                        case 5:
                            float[] fArr5 = j05.a;
                            return j05.d(zn00Var2, d5);
                        case 6:
                            double d10 = zn00Var2.b;
                            double d11 = zn00Var2.c;
                            double d12 = zn00Var2.d;
                            return d5 >= zn00Var2.e * d12 ? (Math.pow(d5, 1.0d / zn00Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = zn00Var2.b;
                            double d14 = zn00Var2.c;
                            double d15 = zn00Var2.d;
                            return d5 >= zn00Var2.e * d15 ? (Math.pow(d5 - zn00Var2.f, 1.0d / zn00Var2.a) - d14) / d13 : (d5 - zn00Var2.g) / d15;
                    }
                }
            };
        } else if (d4 == 0.0d && d3 == 0.0d) {
            final byte b7 = 2;
            ll9Var2 = new ll9() { // from class: ytt
                @Override // defpackage.ll9
                public final double c(double d5) {
                    byte b8 = b7;
                    zn00 zn00Var2 = zn00Var;
                    switch (b8) {
                        case 0:
                            float[] fArr2 = j05.a;
                            return j05.a(zn00Var2, d5);
                        case 1:
                            float[] fArr3 = j05.a;
                            return j05.c(zn00Var2, d5);
                        case 2:
                            double d6 = zn00Var2.b;
                            return d5 >= zn00Var2.e ? Math.pow((d6 * d5) + zn00Var2.c, zn00Var2.a) : zn00Var2.d * d5;
                        case 3:
                            double d7 = zn00Var2.b;
                            double d8 = zn00Var2.c;
                            double d9 = zn00Var2.d;
                            return d5 >= zn00Var2.e ? Math.pow((d7 * d5) + d8, zn00Var2.a) + zn00Var2.f : (d9 * d5) + zn00Var2.g;
                        case 4:
                            float[] fArr4 = j05.a;
                            return j05.b(zn00Var2, d5);
                        case 5:
                            float[] fArr5 = j05.a;
                            return j05.d(zn00Var2, d5);
                        case 6:
                            double d10 = zn00Var2.b;
                            double d11 = zn00Var2.c;
                            double d12 = zn00Var2.d;
                            return d5 >= zn00Var2.e * d12 ? (Math.pow(d5, 1.0d / zn00Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = zn00Var2.b;
                            double d14 = zn00Var2.c;
                            double d15 = zn00Var2.d;
                            return d5 >= zn00Var2.e * d15 ? (Math.pow(d5 - zn00Var2.f, 1.0d / zn00Var2.a) - d14) / d13 : (d5 - zn00Var2.g) / d15;
                    }
                }
            };
        } else {
            final byte b8 = 3;
            ll9Var2 = new ll9() { // from class: ytt
                @Override // defpackage.ll9
                public final double c(double d5) {
                    byte b9 = b8;
                    zn00 zn00Var2 = zn00Var;
                    switch (b9) {
                        case 0:
                            float[] fArr2 = j05.a;
                            return j05.a(zn00Var2, d5);
                        case 1:
                            float[] fArr3 = j05.a;
                            return j05.c(zn00Var2, d5);
                        case 2:
                            double d6 = zn00Var2.b;
                            return d5 >= zn00Var2.e ? Math.pow((d6 * d5) + zn00Var2.c, zn00Var2.a) : zn00Var2.d * d5;
                        case 3:
                            double d7 = zn00Var2.b;
                            double d8 = zn00Var2.c;
                            double d9 = zn00Var2.d;
                            return d5 >= zn00Var2.e ? Math.pow((d7 * d5) + d8, zn00Var2.a) + zn00Var2.f : (d9 * d5) + zn00Var2.g;
                        case 4:
                            float[] fArr4 = j05.a;
                            return j05.b(zn00Var2, d5);
                        case 5:
                            float[] fArr5 = j05.a;
                            return j05.d(zn00Var2, d5);
                        case 6:
                            double d10 = zn00Var2.b;
                            double d11 = zn00Var2.c;
                            double d12 = zn00Var2.d;
                            return d5 >= zn00Var2.e * d12 ? (Math.pow(d5, 1.0d / zn00Var2.a) - d11) / d10 : d5 / d12;
                        default:
                            double d13 = zn00Var2.b;
                            double d14 = zn00Var2.c;
                            double d15 = zn00Var2.d;
                            return d5 >= zn00Var2.e * d15 ? (Math.pow(d5 - zn00Var2.f, 1.0d / zn00Var2.a) - d14) / d13 : (d5 - zn00Var2.g) / d15;
                    }
                }
            };
        }
        this(str, fArr, o230Var, null, ll9Var, ll9Var2, 0.0f, 1.0f, zn00Var, i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public aut(String str, float[] fArr, o230 o230Var, final double d, float f, float f2, int i) {
        ll9 ll9Var;
        ll9 ll9Var2 = r;
        if (d == 1.0d) {
            ll9Var = ll9Var2;
        } else {
            final byte b = 0;
            ll9Var = new ll9() { // from class: xtt
                @Override // defpackage.ll9
                public final double c(double d2) {
                    switch (b) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        if (d != 1.0d) {
            final byte b2 = 1;
            ll9Var2 = new ll9() { // from class: xtt
                @Override // defpackage.ll9
                public final double c(double d2) {
                    switch (b2) {
                        case 0:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, 1.0d / d);
                        default:
                            if (d2 < 0.0d) {
                                d2 = 0.0d;
                            }
                            return Math.pow(d2, d);
                    }
                }
            };
        }
        ll9 ll9Var3 = ll9Var2;
        this(str, fArr, o230Var, null, ll9Var, ll9Var3, f, f2, new zn00(d, 1.0d, 0.0d, 0.0d, 0.0d), i);
    }
}
