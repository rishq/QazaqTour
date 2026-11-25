package defpackage;

import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ajr {
    public static final double a = Math.log(2.0d);
    public static final /* synthetic */ int b = 0;

    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    public static ArrayList a(lop lopVar) {
        char c;
        ArrayList arrayList;
        byte b2;
        Object xirVar;
        lop lopVar2 = lopVar;
        ArrayList arrayList2 = null;
        if (lopVar2.z() == 0) {
            char c2 = 7;
            lopVar2.N(7);
            int iM = lopVar2.m();
            byte b3 = 1;
            if (iM == 1684433976) {
                lop lopVar3 = new lop();
                Inflater inflater = new Inflater(true);
                try {
                    if (!va20.K(lopVar2, lopVar3, inflater)) {
                        inflater.end();
                        return null;
                    }
                    inflater.end();
                    lopVar2 = lopVar3;
                } catch (Throwable th) {
                    inflater.end();
                    throw th;
                }
            } else if (iM == 1918990112) {
            }
            ArrayList arrayList3 = new ArrayList();
            int i = lopVar2.b;
            int i2 = lopVar2.c;
            while (i < i2) {
                int iM2 = lopVar2.m() + i;
                if (iM2 > i && iM2 <= i2) {
                    if (lopVar2.m() == 1835365224) {
                        int iM3 = lopVar2.m();
                        if (iM3 <= 0 || iM3 > 10000) {
                            c = c2;
                            arrayList = arrayList2;
                            b2 = b3;
                            xirVar = arrayList;
                            break;
                        }
                        float[] fArr = new float[iM3];
                        for (int i3 = 0; i3 < iM3; i3++) {
                            fArr[i3] = Float.intBitsToFloat(lopVar2.m());
                        }
                        int iM4 = lopVar2.m();
                        if (iM4 > 0 && iM4 <= 32000) {
                            double dLog = Math.log(((double) iM3) * 2.0d);
                            double d = a;
                            int iCeil = (int) Math.ceil(dLog / d);
                            c = c2;
                            byte[] bArr = lopVar2.a;
                            arrayList = arrayList2;
                            xb4 xb4Var = new xb4(bArr, bArr.length, b3);
                            xb4Var.m(lopVar2.b * 8);
                            float[] fArr2 = new float[iM4 * 5];
                            b2 = b3;
                            int i4 = 5;
                            int[] iArr = new int[5];
                            int i5 = 0;
                            int i6 = 0;
                            while (true) {
                                if (i5 >= iM4) {
                                    xb4Var.m((xb4Var.e() + 7) & (-8));
                                    int i7 = 32;
                                    int iG = xb4Var.g(32);
                                    if (iG <= 0) {
                                        break;
                                    }
                                    bq8[] bq8VarArr = new bq8[iG];
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 >= iG) {
                                            xirVar = new xir(bq8VarArr);
                                            break;
                                        }
                                        int iG2 = xb4Var.g(8);
                                        int iG3 = xb4Var.g(8);
                                        int iG4 = xb4Var.g(i7);
                                        if (iG4 > 0 && iG4 <= 128000) {
                                            float[] fArr3 = fArr2;
                                            int iCeil2 = (int) Math.ceil(Math.log(((double) iM4) * 2.0d) / d);
                                            float[] fArr4 = new float[iG4 * 3];
                                            float[] fArr5 = new float[iG4 * 2];
                                            int i9 = iG;
                                            int i10 = 0;
                                            int i11 = 0;
                                            while (true) {
                                                if (i10 < iG4) {
                                                    int iG5 = xb4Var.g(iCeil2);
                                                    int i12 = iCeil2;
                                                    int i13 = ((iG5 >> 1) ^ (-(iG5 & 1))) + i11;
                                                    if (i13 >= 0 && i13 < iM4) {
                                                        int i14 = i10 * 3;
                                                        int i15 = i13 * 5;
                                                        fArr4[i14] = fArr3[i15];
                                                        fArr4[i14 + 1] = fArr3[i15 + 1];
                                                        fArr4[i14 + 2] = fArr3[i15 + 2];
                                                        int i16 = i10 * 2;
                                                        fArr5[i16] = fArr3[i15 + 3];
                                                        fArr5[i16 + 1] = fArr3[i15 + 4];
                                                        i10++;
                                                        i11 = i13;
                                                        iCeil2 = i12;
                                                    }
                                                } else {
                                                    bq8VarArr[i8] = new bq8(iG2, iG3, fArr4, fArr5);
                                                    i8++;
                                                    fArr2 = fArr3;
                                                    iG = i9;
                                                    i7 = 32;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    int i17 = 0;
                                    while (true) {
                                        if (i17 < i4) {
                                            int i18 = iArr[i17];
                                            int iG6 = xb4Var.g(iCeil);
                                            int i19 = ((iG6 >> 1) ^ (-(iG6 & 1))) + i18;
                                            if (i19 < iM3 && i19 >= 0) {
                                                fArr2[i6] = fArr[i19];
                                                iArr[i17] = i19;
                                                i17++;
                                                i6++;
                                                i4 = 5;
                                            }
                                        } else {
                                            i5++;
                                            i4 = 5;
                                        }
                                    }
                                }
                            }
                        } else {
                            c = c2;
                            arrayList = arrayList2;
                            b2 = b3;
                        }
                        xirVar = arrayList;
                        break;
                        if (xirVar == null) {
                            return arrayList;
                        }
                        arrayList3.add(xirVar);
                    } else {
                        c = c2;
                        arrayList = arrayList2;
                        b2 = b3;
                    }
                    lopVar2.M(iM2);
                    i = iM2;
                    c2 = c;
                    arrayList2 = arrayList;
                    b3 = b2;
                }
            }
            return arrayList3;
        }
        return arrayList2;
    }
}
