package defpackage;

import java.util.Arrays;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class igl {
    public int[] a;
    public int b;

    public igl(int i) {
        this.a = i == 0 ? tug.a : new int[i];
    }

    public static int c(igl iglVar, int i) {
        int i2 = iglVar.b;
        int i3 = 0;
        if (i2 <= 0) {
            wg3.m("");
            return 0;
        }
        int i4 = i2 - 1;
        while (i3 <= i4) {
            int i5 = (i3 + i4) >>> 1;
            int i6 = iglVar.a[i5];
            if (i6 < i) {
                i3 = i5 + 1;
            } else {
                if (i6 <= i) {
                    return i5;
                }
                i4 = i5 - 1;
            }
        }
        return -(i3 + 1);
    }

    public final void a() {
        int i = this.b;
        if (i < 0) {
            wg3.m("Index must be between 0 and size");
            return;
        }
        d(i + 1);
        int[] iArr = this.a;
        int i2 = this.b;
        if (i2 != 0) {
            t52.f(iArr, 1, 0, iArr, i2);
        }
        iArr[0] = 0;
        this.b++;
    }

    public final void b(int i) {
        d(this.b + 1);
        int[] iArr = this.a;
        int i2 = this.b;
        iArr[i2] = i;
        this.b = i2 + 1;
    }

    public final void d(int i) {
        int[] iArr = this.a;
        if (iArr.length < i) {
            this.a = Arrays.copyOf(iArr, Math.max(i, (iArr.length * 3) / 2));
        }
    }

    public final int e(int i) {
        if (i >= 0 && i < this.b) {
            return this.a[i];
        }
        wg3.m("Index must be between 0 and size");
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof igl) {
            igl iglVar = (igl) obj;
            int i = iglVar.b;
            int i2 = this.b;
            if (i == i2) {
                int[] iArr = this.a;
                int[] iArr2 = iglVar.a;
                IntRange intRangeL = ixr.l(0, i2);
                int i3 = intRangeL.b;
                int i4 = intRangeL.c;
                if (i3 > i4) {
                    return true;
                }
                while (iArr[i3] == iArr2[i3]) {
                    if (i3 == i4) {
                        return true;
                    }
                    i3++;
                }
                return false;
            }
        }
        return false;
    }

    public final int f() {
        int i = this.b;
        if (i != 0) {
            return this.a[i - 1];
        }
        wg3.r("IntList is empty.");
        return 0;
    }

    public final void g(int i) {
        int[] iArr = this.a;
        int i2 = this.b;
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                i3 = -1;
                break;
            } else if (i == iArr[i3]) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            h(i3);
        }
    }

    public final void h(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.b)) {
            wg3.m("Index must be between 0 and size");
            return;
        }
        int[] iArr = this.a;
        int i3 = iArr[i];
        if (i != i2 - 1) {
            t52.f(iArr, i, i + 1, iArr, i2);
        }
        this.b--;
    }

    public final int hashCode() {
        int[] iArr = this.a;
        int i = this.b;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += Integer.hashCode(iArr[i2]) * 31;
        }
        return iHashCode;
    }

    public final void i(int i, int i2) {
        if (i < 0 || i >= this.b) {
            wg3.m("Index must be between 0 and size");
            return;
        }
        int[] iArr = this.a;
        int i3 = iArr[i];
        iArr[i] = i2;
    }

    public final void j() {
        int i = this.b;
        if (i == 0) {
            return;
        }
        int[] iArr = this.a;
        iArr.getClass();
        Arrays.sort(iArr, 0, i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        int[] iArr = this.a;
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                return sb.toString();
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(i3);
        }
        sb.append((CharSequence) "]");
        return sb.toString();
    }

    public /* synthetic */ igl() {
        this(16);
    }
}
