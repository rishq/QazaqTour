package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cc3 implements Cloneable {
    public final int b;
    public final int c;
    public final int d;
    public final int[] e;

    public cc3(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            k530.l("Both dimensions must be greater than 0");
            throw null;
        }
        this.b = i;
        this.c = i2;
        int i3 = (i + 31) / 32;
        this.d = i3;
        this.e = new int[i3 * i2];
    }

    public final boolean a(int i, int i2) {
        return ((this.e[(i / 32) + (i2 * this.d)] >>> (i & 31)) & 1) != 0;
    }

    public final void b(int i, int i2) {
        int i3 = (i / 32) + (i2 * this.d);
        int[] iArr = this.e;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    public final void c(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            k530.l("Left and top must be nonnegative");
            return;
        }
        if (i4 <= 0 || i3 <= 0) {
            k530.l("Height and width must be at least 1");
            return;
        }
        int i5 = i3 + i;
        int i6 = i4 + i2;
        if (i6 > this.c || i5 > this.b) {
            k530.l("The region must fit inside the matrix");
            return;
        }
        while (i2 < i6) {
            int i7 = this.d * i2;
            for (int i8 = i; i8 < i5; i8++) {
                int i9 = (i8 / 32) + i7;
                int[] iArr = this.e;
                iArr[i9] = iArr[i9] | (1 << (i8 & 31));
            }
            i2++;
        }
    }

    public final Object clone() {
        return new cc3(this.b, this.c, this.d, (int[]) this.e.clone());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cc3)) {
            return false;
        }
        cc3 cc3Var = (cc3) obj;
        return this.b == cc3Var.b && this.c == cc3Var.c && this.d == cc3Var.d && Arrays.equals(this.e, cc3Var.e);
    }

    public final int hashCode() {
        int i = this.b;
        return Arrays.hashCode(this.e) + (((((((i * 31) + i) * 31) + this.c) * 31) + this.d) * 31);
    }

    public final String toString() {
        int i = this.b;
        int i2 = this.c;
        StringBuilder sb = new StringBuilder((i + 1) * i2);
        for (int i3 = 0; i3 < i2; i3++) {
            for (int i4 = 0; i4 < i; i4++) {
                sb.append(a(i4, i3) ? "X " : "  ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public cc3(int i, int i2, int i3, int[] iArr) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = iArr;
    }
}
