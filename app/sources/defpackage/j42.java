package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j42 implements i42, l42 {
    public final float b;
    public final boolean c;
    public final k42 d;
    public final float e;

    public j42(float f, boolean z, k42 k42Var) {
        this.b = f;
        this.c = z;
        this.d = k42Var;
        this.e = f;
    }

    @Override // defpackage.i42, defpackage.l42
    public final float c() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j42)) {
            return false;
        }
        j42 j42Var = (j42) obj;
        return fp9.b(this.b, j42Var.b) && this.c == j42Var.c && Intrinsics.f(this.d, j42Var.d);
    }

    @Override // defpackage.i42
    public final void f(j39 j39Var, int i, int[] iArr, huh huhVar, int[] iArr2) {
        int i2;
        if (iArr.length == 0) {
            return;
        }
        int iN = j39Var.N(this.b);
        boolean z = this.c && huhVar == huh.Rtl;
        if (z) {
            int length = iArr.length;
            int i3 = 0;
            int iMin = 0;
            int i4 = 0;
            while (i3 < length) {
                int iMax = Math.max(0, i - iArr[i3]);
                iArr2[i4] = iMax;
                iMin = Math.min(iN, iMax);
                i = iArr2[i4] - iMin;
                i3++;
                i4++;
            }
            i2 = i + iMin;
        } else {
            int length2 = iArr.length;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (i5 < length2) {
                int i9 = iArr[i5];
                int iMin2 = Math.min(i6, i - i9);
                iArr2[i8] = iMin2;
                int iMin3 = Math.min(iN, (i - iMin2) - i9);
                int i10 = iArr2[i8] + i9 + iMin3;
                i5++;
                i7 = iMin3;
                i6 = i10;
                i8++;
            }
            i2 = i - (i6 - i7);
        }
        k42 k42Var = this.d;
        if (k42Var == null || i2 <= 0) {
            return;
        }
        int iD = k42Var.d(i2, huhVar);
        if (z) {
            iD -= i2;
        }
        if (iD != 0) {
            int length3 = iArr2.length;
            for (int i11 = 0; i11 < length3; i11++) {
                iArr2[i11] = iArr2[i11] + iD;
            }
        }
    }

    public final int hashCode() {
        int iB = jg3.b(Float.hashCode(this.b) * 31, 31, this.c);
        k42 k42Var = this.d;
        return iB + (k42Var == null ? 0 : k42Var.hashCode());
    }

    @Override // defpackage.l42
    public final void m(j39 j39Var, int i, int[] iArr, int[] iArr2) {
        f(j39Var, i, iArr, huh.Ltr, iArr2);
    }

    public final String toString() {
        return (this.c ? "" : "Absolute") + "Arrangement#spacedAligned(" + ((Object) fp9.c(this.b)) + ", " + this.d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
