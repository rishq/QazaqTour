package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kv40 {
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final int g;
    public final int h;
    public final short[] i;
    public short[] j;
    public int k;
    public short[] l;
    public int m;
    public short[] n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public double w;

    public kv40(int i, int i2, float f, float f2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
        this.e = i / i3;
        this.f = i / 400;
        int i4 = i / 65;
        this.g = i4;
        int i5 = i4 + i4;
        this.h = i5;
        this.i = new short[i5];
        int i6 = i5 * i2;
        this.j = new short[i6];
        this.l = new short[i6];
        this.n = new short[i6];
    }

    public static void d(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i4 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i3 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i9] = (short) (((sArr3[i8] * i10) + ((i - i10) * sArr2[i7])) / i);
                i9 += i2;
                i7 += i2;
                i8 += i2;
            }
        }
    }

    public final int a(short[] sArr, int i, int i2, int i3) {
        int i4 = 1;
        int i5 = 255;
        int i6 = 0;
        int i7 = 0;
        while (i2 <= i3) {
            int iAbs = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                int i9 = this.b * i;
                iAbs += Math.abs(sArr[i9 + i8] - sArr[(i9 + i2) + i8]);
            }
            int i10 = iAbs * i6;
            int i11 = i4 * i2;
            if (i10 < i11) {
                i4 = iAbs;
            }
            if (i10 < i11) {
                i6 = i2;
            }
            int i12 = iAbs * i5;
            int i13 = i7 * i2;
            if (i12 > i13) {
                i7 = iAbs;
            }
            if (i12 > i13) {
                i5 = i2;
            }
            i2++;
        }
        this.u = i4 / i6;
        this.v = i7 / i5;
        return i6;
    }

    public final void b(short[] sArr, int i, int i2) {
        short[] sArrF = f(this.l, this.m, i2);
        this.l = sArrF;
        int i3 = this.m;
        int i4 = this.b;
        System.arraycopy(sArr, i * i4, sArrF, i3 * i4, i2 * i4);
        this.m += i2;
    }

    public final void c(short[] sArr, int i, int i2) {
        int i3;
        for (int i4 = 0; i4 < this.h / i2; i4++) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                int i7 = this.b;
                i3 = i7 * i2;
                if (i5 < i3) {
                    i6 += sArr[(i3 * i4) + (i7 * i) + i5];
                    i5++;
                }
            }
            this.i[i4] = (short) (i6 / i3);
        }
    }

    public final void e() {
        float f;
        double d;
        int iA;
        int i;
        int iRound;
        int iRound2;
        float f2;
        int i2;
        int i3;
        int i4;
        long j;
        long j2;
        float f3 = this.c;
        float f4 = this.d;
        double d2 = f3 / f4;
        int i5 = this.m;
        int i6 = this.a;
        int i7 = this.b;
        int i8 = 0;
        int i9 = 1;
        if (d2 > 1.0000100135803223d || d2 < 0.9999899864196777d) {
            int i10 = this.k;
            int i11 = this.h;
            if (i10 >= i11) {
                int i12 = 0;
                while (true) {
                    int i13 = this.r;
                    short[] sArr = this.j;
                    if (i13 > 0) {
                        int iMin = Math.min(i11, i13);
                        b(sArr, i12, iMin);
                        this.r -= iMin;
                        i12 += iMin;
                        f = f4;
                        d = d2;
                    } else {
                        int i14 = i6 > 4000 ? i6 / 4000 : i9;
                        int i15 = this.g;
                        int i16 = this.f;
                        if (i7 == i9 && i14 == i9) {
                            iA = a(sArr, i12, i16, i15);
                            f = f4;
                            d = d2;
                        } else {
                            c(sArr, i12, i14);
                            f = f4;
                            d = d2;
                            short[] sArr2 = this.i;
                            int iA2 = a(sArr2, i8, i16 / i14, i15 / i14);
                            if (i14 != 1) {
                                int i17 = iA2 * i14;
                                int i18 = i14 * 4;
                                int i19 = i17 - i18;
                                if (i19 >= i16) {
                                    i16 = i19;
                                }
                                int i20 = i17 + i18;
                                if (i20 <= i15) {
                                    i15 = i20;
                                }
                                if (i7 == 1) {
                                    iA = a(sArr, i12, i16, i15);
                                } else {
                                    c(sArr, i12, 1);
                                    iA = a(sArr2, i8, i16, i15);
                                }
                            } else {
                                iA = iA2;
                            }
                        }
                        int i21 = this.u;
                        int i22 = this.v;
                        if (i21 == 0 || (i = this.s) == 0 || i22 > i21 * 3 || i21 + i21 <= this.t * 3) {
                            i = iA;
                        }
                        int i23 = i12 + i;
                        this.t = i21;
                        this.s = iA;
                        double d3 = i;
                        short[] sArr3 = this.j;
                        double d4 = this.w;
                        if (d > 1.0d) {
                            double d5 = d - 1.0d;
                            if (d >= 2.0d) {
                                double d6 = (d3 / d5) + d4;
                                iRound2 = (int) Math.round(d6);
                                this.w = d6 - ((double) iRound2);
                            } else {
                                double d7 = (((2.0d - d) * d3) / d5) + d4;
                                int iRound3 = (int) Math.round(d7);
                                this.r = iRound3;
                                this.w = d7 - ((double) iRound3);
                                iRound2 = i;
                            }
                            short[] sArrF = f(this.l, this.m, iRound2);
                            this.l = sArrF;
                            int i24 = i12;
                            int i25 = iRound2;
                            d(i25, this.b, sArrF, this.m, sArr3, i24, sArr3, i23);
                            this.m += i25;
                            i12 = i + i25 + i24;
                        } else {
                            int i26 = i12;
                            double d8 = 1.0d - d;
                            if (d < 0.5d) {
                                double d9 = ((d3 * d) / d8) + d4;
                                iRound = (int) Math.round(d9);
                                this.w = d9 - ((double) iRound);
                            } else {
                                double d10 = ((((d + d) - 1.0d) * d3) / d8) + d4;
                                int iRound4 = (int) Math.round(d10);
                                this.r = iRound4;
                                this.w = d10 - ((double) iRound4);
                                iRound = i;
                            }
                            int i27 = i + iRound;
                            short[] sArrF2 = f(this.l, this.m, i27);
                            this.l = sArrF2;
                            System.arraycopy(sArr3, i26 * i7, sArrF2, this.m * i7, i * i7);
                            int i28 = iRound;
                            d(i28, this.b, this.l, this.m + i, sArr3, i23, sArr3, i26);
                            this.m += i27;
                            i12 = i26 + i28;
                        }
                    }
                    if (i12 + i11 > i10) {
                        break;
                    }
                    i9 = 1;
                    f4 = f;
                    d2 = d;
                    i8 = 0;
                }
                int i29 = this.k - i12;
                short[] sArr4 = this.j;
                System.arraycopy(sArr4, i12 * i7, sArr4, 0, i29 * i7);
                this.k = i29;
            }
            f2 = this.e * f;
            if (f2 != 1.0f || this.m == i5) {
            }
            long j3 = i6;
            long j4 = (long) (i6 / f2);
            while (j4 != 0 && j3 != 0 && j4 % 2 == 0 && j3 % 2 == 0) {
                j4 /= 2;
                j3 /= 2;
            }
            int i30 = this.m - i5;
            short[] sArrF3 = f(this.n, this.o, i30);
            this.n = sArrF3;
            System.arraycopy(this.l, i5 * i7, sArrF3, this.o * i7, i30 * i7);
            this.m = i5;
            this.o += i30;
            int i31 = 0;
            while (true) {
                i2 = this.o;
                i3 = i2 - 1;
                if (i31 >= i3) {
                    break;
                }
                while (true) {
                    i4 = this.p + 1;
                    j = i4;
                    long j5 = j * j4;
                    j2 = this.q;
                    if (j5 <= j2 * j3) {
                        break;
                    }
                    this.l = f(this.l, this.m, 1);
                    int i32 = 0;
                    while (i32 < i7) {
                        short[] sArr5 = this.l;
                        int i33 = this.m * i7;
                        short[] sArr6 = this.n;
                        int i34 = (i31 * i7) + i32;
                        short s = sArr6[i34];
                        short s2 = sArr6[i34 + i7];
                        long j6 = ((long) this.q) * j3;
                        int i35 = this.p;
                        long j7 = j4;
                        long j8 = ((long) (i35 + 1)) * j7;
                        long j9 = j8 - (((long) i35) * j7);
                        long j10 = j8 - j6;
                        sArr5[i33 + i32] = (short) ((((j9 - j10) * ((long) s2)) + (j10 * ((long) s))) / j9);
                        i32++;
                        j4 = j7;
                    }
                    this.q++;
                    this.m++;
                    j4 = j4;
                }
                long j11 = j4;
                this.p = i4;
                if (j == j3) {
                    this.p = 0;
                    i150.f(j2 == j11);
                    this.q = 0;
                }
                i31++;
                j4 = j11;
            }
            if (i3 != 0) {
                short[] sArr7 = this.n;
                System.arraycopy(sArr7, i3 * i7, sArr7, 0, (i2 - i3) * i7);
                this.o -= i3;
                return;
            }
            return;
        }
        b(this.j, 0, this.k);
        this.k = 0;
        f = f4;
        f2 = this.e * f;
        if (f2 != 1.0f) {
        }
    }

    public final short[] f(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.b;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }
}
