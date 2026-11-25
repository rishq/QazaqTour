package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g3f {
    public final float[] a;
    public final int[] b;

    public g3f(float[] fArr, int[] iArr) {
        this.a = fArr;
        this.b = iArr;
    }

    public final void a(g3f g3fVar) {
        int i = 0;
        while (true) {
            int[] iArr = g3fVar.b;
            if (i >= iArr.length) {
                return;
            }
            this.a[i] = g3fVar.a[i];
            this.b[i] = iArr[i];
            i++;
        }
    }

    public final g3f b(float[] fArr) {
        int iP;
        int[] iArr = new int[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            float f = fArr[i];
            float[] fArr2 = this.a;
            int iBinarySearch = Arrays.binarySearch(fArr2, f);
            int[] iArr2 = this.b;
            if (iBinarySearch >= 0) {
                iP = iArr2[iBinarySearch];
            } else {
                int i2 = -(iBinarySearch + 1);
                if (i2 == 0) {
                    iP = iArr2[0];
                } else if (i2 == iArr2.length - 1) {
                    iP = iArr2[iArr2.length - 1];
                } else {
                    int i3 = i2 - 1;
                    float f2 = fArr2[i3];
                    iP = ln1.P(iArr2[i3], (f - f2) / (fArr2[i2] - f2), iArr2[i2]);
                }
            }
            iArr[i] = iP;
        }
        return new g3f(fArr, iArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g3f.class != obj.getClass()) {
            return false;
        }
        g3f g3fVar = (g3f) obj;
        return Arrays.equals(this.a, g3fVar.a) && Arrays.equals(this.b, g3fVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Arrays.hashCode(this.a) * 31);
    }
}
