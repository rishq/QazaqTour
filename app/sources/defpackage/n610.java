package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class n610 extends b5r {
    public long[] a;
    public int b;

    public n610() {
        this(0, new long[10]);
    }

    @Override // defpackage.b5r
    public final Object a() {
        return new m610(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.b5r
    public final void b(int i) {
        long[] jArr = this.a;
        if (jArr.length < i) {
            int length = jArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(jArr, i);
        }
    }

    @Override // defpackage.b5r
    public final int d() {
        return this.b;
    }

    public final void e(long j) {
        b(d() + 1);
        long[] jArr = this.a;
        int i = this.b;
        this.b = i + 1;
        jArr[i] = j;
    }

    public n610(int i) {
        this(0, new long[i]);
    }

    public n610(int i, long[] jArr) {
        this.a = jArr;
        this.b = i;
    }
}
