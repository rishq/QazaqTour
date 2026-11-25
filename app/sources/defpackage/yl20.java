package defpackage;

import android.view.View;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yl20 {
    public m45 a;
    public String b;
    public int c = 0;
    public String d = null;
    public int e = 0;
    public final ArrayList f = new ArrayList();

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static yl20 b(String str) {
        if (str.startsWith("CUSTOM")) {
            vl20 vl20Var = new vl20();
            vl20Var.g = new float[1];
            return vl20Var;
        }
        byte b = -1;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    b = 0;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    b = 1;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    b = 2;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    b = 3;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    b = 4;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    b = 5;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b = 6;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b = 7;
                }
                break;
            case -797520672:
                if (str.equals("waveVariesBy")) {
                    b = 8;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    b = 9;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b = 10;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    b = 11;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b = 12;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    b = HttpConstants.CR;
                }
                break;
        }
        switch (b) {
            case 0:
                return new ul20((byte) 3);
            case 1:
                return new ul20((byte) 4);
            case 2:
                return new ul20((byte) 7);
            case 3:
                return new ul20((byte) 8);
            case 4:
                return new ul20((byte) 9);
            case 5:
                xl20 xl20Var = new xl20();
                xl20Var.g = false;
                return xl20Var;
            case 6:
                return new ul20((byte) 5);
            case 7:
                return new ul20((byte) 6);
            case 8:
                return new ul20((byte) 0);
            case 9:
                return new ul20((byte) 2);
            case 10:
                return new ul20((byte) 1);
            case 11:
                return new wl20();
            case 12:
                return new ul20((byte) 0);
            case 13:
                return new ul20((byte) 0);
            default:
                return null;
        }
    }

    public final float a(float f) {
        double dSignum;
        double dAbs;
        m45 m45Var = this.a;
        k4q k4qVar = (k4q) m45Var.h;
        double[] dArr = (double[]) m45Var.i;
        if (k4qVar != null) {
            k4qVar.O(f, dArr);
        } else {
            dArr[0] = ((float[]) m45Var.f)[0];
            dArr[1] = ((float[]) m45Var.g)[0];
            dArr[2] = ((float[]) m45Var.c)[0];
        }
        double[] dArr2 = (double[]) m45Var.i;
        double d = dArr2[0];
        double d2 = dArr2[1];
        zez zezVar = (zez) m45Var.b;
        double d3 = f;
        zezVar.getClass();
        double dA = 0.0d;
        if (d3 > 0.0d) {
            if (d3 >= 1.0d) {
                dA = 1.0d;
            } else {
                int iBinarySearch = Arrays.binarySearch((double[]) zezVar.f, d3);
                if (iBinarySearch < 0) {
                    iBinarySearch = (-iBinarySearch) - 1;
                }
                float[] fArr = (float[]) zezVar.e;
                float f2 = fArr[iBinarySearch];
                int i = iBinarySearch - 1;
                float f3 = fArr[i];
                double d4 = f2 - f3;
                double[] dArr3 = (double[]) zezVar.f;
                double d5 = dArr3[iBinarySearch];
                double d6 = dArr3[i];
                double d7 = d4 / (d5 - d6);
                dA = ((((d3 * d3) - (d6 * d6)) * d7) / 2.0d) + phd.a(d3, d6, ((double) f3) - (d7 * d6), ((double[]) zezVar.g)[i]);
            }
        }
        double d8 = dA + d2;
        switch (zezVar.c) {
            case 1:
                dSignum = Math.signum(0.5d - (d8 % 1.0d));
                break;
            case 2:
                dAbs = Math.abs((((d8 * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                dSignum = 1.0d - dAbs;
                break;
            case 3:
                dSignum = (((d8 * 2.0d) + 1.0d) % 2.0d) - 1.0d;
                break;
            case 4:
                dSignum = 1.0d - (((d8 * 2.0d) + 1.0d) % 2.0d);
                break;
            case 5:
                dSignum = Math.cos((d2 + d8) * 6.283185307179586d);
                break;
            case 6:
                double dAbs2 = 1.0d - Math.abs(((d8 * 4.0d) % 4.0d) - 2.0d);
                dAbs = dAbs2 * dAbs2;
                dSignum = 1.0d - dAbs;
                break;
            case 7:
                dSignum = ((kal) zezVar.d).N(d8 % 1.0d);
                break;
            default:
                dSignum = Math.sin(6.283185307179586d * d8);
                break;
        }
        return (float) ((dSignum * ((double[]) m45Var.i)[2]) + d);
    }

    public final void e() {
        int i;
        int i2;
        double d;
        int i3;
        ArrayList<hhh> arrayList = this.f;
        int size = arrayList.size();
        if (size == 0) {
            return;
        }
        Collections.sort(arrayList, new lff((byte) 11));
        double[] dArr = new double[size];
        Class cls = Double.TYPE;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) cls, size, 3);
        int i4 = this.c;
        String str = this.d;
        m45 m45Var = new m45();
        zez zezVar = new zez();
        zezVar.e = new float[0];
        zezVar.f = new double[0];
        m45Var.b = zezVar;
        zezVar.c = i4;
        if (str != null) {
            double[] dArr3 = new double[str.length() / 2];
            int iIndexOf = str.indexOf(40) + 1;
            i2 = 0;
            i = 1;
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            int i5 = 0;
            d = 1.0d;
            while (iIndexOf2 != -1) {
                dArr3[i5] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
                iIndexOf = iIndexOf2 + 1;
                iIndexOf2 = str.indexOf(44, iIndexOf);
                i5++;
            }
            dArr3[i5] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
            double[] dArrCopyOf = Arrays.copyOf(dArr3, i5 + 1);
            int length = (dArrCopyOf.length * 3) - 2;
            int length2 = dArrCopyOf.length - 1;
            double d2 = 1.0d / ((double) length2);
            double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, length, 1);
            double[] dArr5 = new double[length];
            int i6 = 0;
            while (i6 < dArrCopyOf.length) {
                double d3 = dArrCopyOf[i6];
                int i7 = i6 + length2;
                dArr4[i7][0] = d3;
                double d4 = d2;
                double d5 = ((double) i6) * d4;
                dArr5[i7] = d5;
                if (i6 > 0) {
                    int i8 = (length2 * 2) + i6;
                    dArr4[i8][0] = d3 + 1.0d;
                    dArr5[i8] = d5 + 1.0d;
                    int i9 = i6 - 1;
                    dArr4[i9][0] = (d3 - 1.0d) - d4;
                    dArr5[i9] = (d5 - 1.0d) - d4;
                }
                i6++;
                d2 = d4;
            }
            zezVar.d = new kal(dArr5, dArr4);
        } else {
            i = 1;
            i2 = 0;
            d = 1.0d;
        }
        m45Var.c = new float[size];
        m45Var.d = new double[size];
        m45Var.e = new float[size];
        m45Var.f = new float[size];
        m45Var.g = new float[size];
        float[] fArr = new float[size];
        this.a = m45Var;
        int i10 = i2;
        for (hhh hhhVar : arrayList) {
            float f = hhhVar.d;
            dArr[i10] = ((double) f) * 0.01d;
            double[] dArr6 = dArr2[i10];
            float f2 = hhhVar.b;
            dArr6[i2] = f2;
            float f3 = hhhVar.c;
            dArr6[i] = f3;
            float f4 = hhhVar.e;
            dArr6[r4] = f4;
            m45 m45Var2 = this.a;
            ((double[]) m45Var2.d)[i10] = ((double) hhhVar.a) / 100.0d;
            ((float[]) m45Var2.e)[i10] = f;
            ((float[]) m45Var2.f)[i10] = f3;
            ((float[]) m45Var2.g)[i10] = f4;
            ((float[]) m45Var2.c)[i10] = f2;
            i10++;
        }
        m45 m45Var3 = this.a;
        float[] fArr2 = (float[]) m45Var3.e;
        zez zezVar2 = (zez) m45Var3.b;
        double[] dArr7 = (double[]) m45Var3.d;
        int length3 = dArr7.length;
        int[] iArr = new int[2];
        iArr[i] = 3;
        iArr[i2] = length3;
        double[][] dArr8 = (double[][]) Array.newInstance((Class<?>) cls, iArr);
        float[] fArr3 = (float[]) m45Var3.c;
        m45Var3.i = new double[fArr3.length + 2];
        double[] dArr9 = new double[fArr3.length + 2];
        double d6 = 0.0d;
        if (dArr7[i2] > 0.0d) {
            zezVar2.g(0.0d, fArr2[i2]);
        }
        int length4 = dArr7.length - 1;
        if (dArr7[length4] < d) {
            zezVar2.g(d, fArr2[length4]);
        }
        for (int i11 = i2; i11 < dArr8.length; i11++) {
            double[] dArr10 = dArr8[i11];
            dArr10[i2] = ((float[]) m45Var3.f)[i11];
            dArr10[i] = ((float[]) m45Var3.g)[i11];
            dArr10[2] = fArr3[i11];
            zezVar2.g(dArr7[i11], fArr2[i11]);
        }
        double d7 = 0.0d;
        int i12 = i2;
        while (true) {
            float[] fArr4 = (float[]) zezVar2.e;
            if (i12 >= fArr4.length) {
                break;
            }
            d7 += (double) fArr4[i12];
            i12++;
        }
        double d8 = 0.0d;
        int i13 = i;
        while (true) {
            float[] fArr5 = (float[]) zezVar2.e;
            if (i13 >= fArr5.length) {
                break;
            }
            int i14 = i13 - 1;
            float f5 = (fArr5[i14] + fArr5[i13]) / 2.0f;
            double[] dArr11 = (double[]) zezVar2.f;
            d8 = ((dArr11[i13] - dArr11[i14]) * ((double) f5)) + d8;
            i13++;
        }
        int i15 = i2;
        while (true) {
            float[] fArr6 = (float[]) zezVar2.e;
            if (i15 >= fArr6.length) {
                break;
            }
            fArr6[i15] = fArr6[i15] * ((float) (d7 / d8));
            i15++;
            d6 = d6;
        }
        ((double[]) zezVar2.g)[i2] = d6;
        int i16 = i;
        while (true) {
            float[] fArr7 = (float[]) zezVar2.e;
            if (i16 >= fArr7.length) {
                break;
            }
            int i17 = i16 - 1;
            float f6 = (fArr7[i17] + fArr7[i16]) / 2.0f;
            double[] dArr12 = (double[]) zezVar2.f;
            double d9 = dArr12[i16] - dArr12[i17];
            double[] dArr13 = (double[]) zezVar2.g;
            dArr13[i16] = (d9 * ((double) f6)) + dArr13[i17];
            i16++;
        }
        if (dArr7.length > i) {
            i3 = i2;
            m45Var3.h = k4q.K(i3, dArr7, dArr8);
        } else {
            i3 = i2;
            m45Var3.h = null;
        }
        k4q.K(i3, dArr, dArr2);
    }

    public final String toString() {
        String str = this.b;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (hhh hhhVar : this.f) {
            str = str + "[" + hhhVar.a + " , " + decimalFormat.format(hhhVar.b) + "] ";
        }
        return str;
    }

    public void c(l76 l76Var) {
    }

    public void d(View view, float f) {
    }
}
