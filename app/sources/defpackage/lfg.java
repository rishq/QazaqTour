package defpackage;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lfg implements Serializable {
    public static final lfg d = new lfg(0, new int[0]);
    public final int[] b;
    public final int c;

    public lfg(int i, int[] iArr) {
        this.b = iArr;
        this.c = i;
    }

    public static lfg b(int... iArr) {
        ln1.v("the total number of elements must fit in an int", iArr.length <= 2147483646);
        int length = iArr.length + 1;
        int[] iArr2 = new int[length];
        iArr2[0] = 0;
        System.arraycopy(iArr, 0, iArr2, 1, iArr.length);
        return new lfg(length, iArr2);
    }

    public final int a(int i) {
        ln1.z(i, this.c);
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lfg) {
            lfg lfgVar = (lfg) obj;
            int i = lfgVar.c;
            int i2 = this.c;
            if (i2 == i) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (a(i3) == lfgVar.a(i3)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.c; i2++) {
            i = (i * 31) + this.b[i2];
        }
        return i;
    }

    public Object readResolve() {
        return this.c == 0 ? d : this;
    }

    public final String toString() {
        int i = this.c;
        if (i == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder(i * 5);
        sb.append('[');
        int[] iArr = this.b;
        sb.append(iArr[0]);
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(", ");
            sb.append(iArr[i2]);
        }
        sb.append(']');
        return sb.toString();
    }

    public Object writeReplace() {
        int[] iArr = this.b;
        int length = iArr.length;
        int i = this.c;
        if (i >= length) {
            return this;
        }
        int[] iArrCopyOfRange = Arrays.copyOfRange(iArr, 0, i);
        return new lfg(iArrCopyOfRange.length, iArrCopyOfRange);
    }
}
