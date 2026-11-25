package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vw30 {
    public final tw30 a;
    public final int b;
    public final long[] c;
    public final int[] d;
    public final int e;
    public final long[] f;
    public final int[] g;
    public final long h;

    public vw30(tw30 tw30Var, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        int length = iArr.length;
        int length2 = jArr2.length;
        i150.d(length == length2);
        int length3 = jArr.length;
        i150.d(length3 == length2);
        int length4 = iArr2.length;
        i150.d(length4 == length2);
        this.a = tw30Var;
        this.c = jArr;
        this.d = iArr;
        this.e = i;
        this.f = jArr2;
        this.g = iArr2;
        this.h = j;
        this.b = length3;
        if (length4 > 0) {
            int i2 = length4 - 1;
            iArr2[i2] = iArr2[i2] | 536870912;
        }
    }

    public final int a(long j) {
        int i;
        int i2 = vi50.a;
        long[] jArr = this.f;
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch < 0) {
            i = ~iBinarySearch;
        } else {
            while (true) {
                int i3 = iBinarySearch + 1;
                if (i3 >= jArr.length || jArr[i3] != j) {
                    break;
                }
                iBinarySearch = i3;
            }
            i = iBinarySearch;
        }
        while (i < jArr.length) {
            if ((this.g[i] & 1) != 0) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
