package defpackage;

import android.content.Context;
import android.graphics.Color;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ad2 implements mc20, p0s, g750, kx9 {
    public final /* synthetic */ byte b;
    public int c;

    public /* synthetic */ ad2(gu60 gu60Var, int i) {
        this.b = (byte) 11;
        this.c = i;
    }

    @Override // defpackage.g750
    /* JADX INFO: renamed from: a */
    public void mo635a(Object obj) {
        ku60 ku60Var = (ku60) obj;
        switch (this.b) {
            case 10:
                ku60Var.V(this.c);
                break;
            case 11:
                ku60Var.z(this.c);
                break;
            default:
                ku60Var.n(this.c);
                break;
        }
    }

    @Override // defpackage.kx9
    public int b(Context context, String str, boolean z) {
        return 0;
    }

    @Override // defpackage.kx9
    public int c(Context context, String str) {
        return this.c;
    }

    @Override // defpackage.p0s
    public Object getValue(Object obj, dgh dghVar) {
        t210 t210Var = (t210) obj;
        t210Var.getClass();
        dghVar.getClass();
        return t210Var.b.get(this.c);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d3  */
    @Override // defpackage.mc20
    public Object n(mah mahVar, float f) {
        int i;
        int iArgb;
        float f2;
        int iArgb2;
        float f3;
        float f4;
        ArrayList arrayList = new ArrayList();
        int i2 = 1;
        int i3 = 0;
        boolean z = mahVar.o() == lah.BEGIN_ARRAY;
        if (z) {
            mahVar.a();
        }
        while (mahVar.g()) {
            arrayList.add(Float.valueOf((float) mahVar.i()));
        }
        int i4 = 2;
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(0.0f));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.c = 2;
        }
        if (z) {
            mahVar.c();
        }
        int size = this.c;
        if (size == -1) {
            size = arrayList.size() / 4;
            this.c = size;
        }
        float[] fArr = new float[size];
        int[] iArr = new int[size];
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = this.c * 4;
            if (i5 >= i) {
                break;
            }
            int i8 = i5 / 4;
            double dFloatValue = ((Float) arrayList.get(i5)).floatValue();
            int i9 = i3;
            int i10 = i5 % 4;
            if (i10 != 0) {
                if (i10 == i2) {
                    i6 = (int) (dFloatValue * 255.0d);
                } else if (i10 == 2) {
                    i7 = (int) (dFloatValue * 255.0d);
                } else if (i10 == 3) {
                    iArr[i8] = Color.argb(255, i6, i7, (int) (dFloatValue * 255.0d));
                }
            } else if (i8 > 0) {
                float f5 = (float) dFloatValue;
                if (fArr[i8 - 1] >= f5) {
                    fArr[i8] = f5 + 0.01f;
                } else {
                    fArr[i8] = (float) dFloatValue;
                }
            } else {
                fArr[i8] = (float) dFloatValue;
            }
            i5++;
            i3 = i9;
            i2 = 1;
        }
        int i11 = i3;
        g3f g3fVar = new g3f(fArr, iArr);
        if (arrayList.size() <= i) {
            return g3fVar;
        }
        int size2 = (arrayList.size() - i) / 2;
        float[] fArr2 = new float[size2];
        float[] fArr3 = new float[size2];
        int i12 = i11;
        while (i < arrayList.size()) {
            if (i % 2 == 0) {
                fArr2[i12] = ((Float) arrayList.get(i)).floatValue();
            } else {
                fArr3[i12] = ((Float) arrayList.get(i)).floatValue();
                i12++;
            }
            i++;
        }
        float[] fArrCopyOf = g3fVar.a;
        if (fArrCopyOf.length == 0) {
            fArrCopyOf = fArr2;
        } else if (size2 != 0) {
            int length = fArrCopyOf.length + size2;
            float[] fArr4 = new float[length];
            int i13 = i11;
            int i14 = i13;
            int i15 = i14;
            int i16 = i15;
            while (i13 < length) {
                float f6 = i15 < fArrCopyOf.length ? fArrCopyOf[i15] : Float.NaN;
                float f7 = i16 < size2 ? fArr2[i16] : Float.NaN;
                if (Float.isNaN(f7) || f6 < f7) {
                    fArr4[i13] = f6;
                    i15++;
                } else if (Float.isNaN(f6) || f7 < f6) {
                    fArr4[i13] = f7;
                    i16++;
                } else {
                    fArr4[i13] = f6;
                    i15++;
                    i16++;
                    i14++;
                }
                i13++;
            }
            fArrCopyOf = i14 == 0 ? fArr4 : Arrays.copyOf(fArr4, length - i14);
        }
        int length2 = fArrCopyOf.length;
        int[] iArr2 = new int[length2];
        int i17 = i11;
        while (i17 < length2) {
            float f8 = fArrCopyOf[i17];
            int iBinarySearch = Arrays.binarySearch(fArr, f8);
            int iBinarySearch2 = Arrays.binarySearch(fArr2, f8);
            if (iBinarySearch < 0 || iBinarySearch2 > 0) {
                if (iBinarySearch2 < 0) {
                    iBinarySearch2 = -(iBinarySearch2 + 1);
                }
                float f9 = fArr3[iBinarySearch2];
                if (size < i4 || f8 == fArr[i11]) {
                    iArgb = iArr[i11];
                } else {
                    int i18 = 1;
                    while (true) {
                        if (i18 >= size) {
                            k530.l("Unreachable code.");
                            return null;
                        }
                        f2 = fArr[i18];
                        if (f2 >= f8 || i18 == size - 1) {
                            break;
                        }
                        i18++;
                    }
                    if (i18 != size - 1 || f8 < f2) {
                        int i19 = i18 - 1;
                        float f10 = fArr[i19];
                        int iP = ln1.P(iArr[i19], (f8 - f10) / (f2 - f10), iArr[i18]);
                        iArgb = Color.argb((int) (f9 * 255.0f), Color.red(iP), Color.green(iP), Color.blue(iP));
                    } else {
                        iArgb = Color.argb((int) (f9 * 255.0f), Color.red(iArr[i18]), Color.green(iArr[i18]), Color.blue(iArr[i18]));
                    }
                }
                iArr2[i17] = iArgb;
            } else {
                int i20 = iArr[iBinarySearch];
                if (size2 < i4 || f8 <= fArr2[i11]) {
                    iArgb2 = Color.argb((int) (fArr3[i11] * 255.0f), Color.red(i20), Color.green(i20), Color.blue(i20));
                } else {
                    int i21 = 1;
                    while (true) {
                        if (i21 >= size2) {
                            k530.l("Unreachable code.");
                            return null;
                        }
                        f3 = fArr2[i21];
                        if (f3 >= f8 || i21 == size2 - 1) {
                            break;
                        }
                        i21++;
                    }
                    if (f3 <= f8) {
                        f4 = fArr3[i21];
                    } else {
                        int i22 = i21 - 1;
                        float f11 = fArr2[i22];
                        f4 = t4l.f(fArr3[i22], fArr3[i21], (f8 - f11) / (f3 - f11));
                    }
                    iArgb2 = Color.argb((int) (f4 * 255.0f), Color.red(i20), Color.green(i20), Color.blue(i20));
                }
                iArr2[i17] = iArgb2;
            }
            i17++;
            i4 = 2;
        }
        return new g3f(fArrCopyOf, iArr2);
    }

    public /* synthetic */ ad2(int i, byte b) {
        this.b = b;
        this.c = i;
    }

    public /* synthetic */ ad2(byte b) {
        this.b = b;
    }

    public /* synthetic */ ad2(gu60 gu60Var, int i, long j) {
        this.b = (byte) 10;
        this.c = i;
    }

    public /* synthetic */ ad2(gu60 gu60Var, int i, ld40 ld40Var, ld40 ld40Var2) {
        this.b = (byte) 12;
        this.c = i;
    }
}
