package defpackage;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ufg implements Serializable {
    public static final ufg d = new ufg(0, new long[0]);
    public final long[] b;
    public final int c;

    public ufg(int i, long[] jArr) {
        this.b = jArr;
        this.c = i;
    }

    public final long a(int i) {
        ln1.z(i, this.c);
        return this.b[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ufg) {
            ufg ufgVar = (ufg) obj;
            int i = ufgVar.c;
            int i2 = this.c;
            if (i2 == i) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (a(i3) == ufgVar.a(i3)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iA0 = 1;
        for (int i = 0; i < this.c; i++) {
            iA0 = (iA0 * 31) + lwi.a0(this.b[i]);
        }
        return iA0;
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
        long[] jArr = this.b;
        sb.append(jArr[0]);
        for (int i2 = 1; i2 < i; i2++) {
            sb.append(", ");
            sb.append(jArr[i2]);
        }
        sb.append(']');
        return sb.toString();
    }

    public Object writeReplace() {
        long[] jArr = this.b;
        int length = jArr.length;
        int i = this.c;
        if (i >= length) {
            return this;
        }
        long[] jArrCopyOfRange = Arrays.copyOfRange(jArr, 0, i);
        return new ufg(jArrCopyOfRange.length, jArrCopyOfRange);
    }
}
