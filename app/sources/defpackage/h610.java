package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class h610 extends b5r {
    public int[] a;
    public int b;

    public h610() {
        this(0, new int[10]);
    }

    @Override // defpackage.b5r
    public final Object a() {
        return new g610(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.b5r
    public final void b(int i) {
        int[] iArr = this.a;
        if (iArr.length < i) {
            int length = iArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(iArr, i);
        }
    }

    @Override // defpackage.b5r
    public final int d() {
        return this.b;
    }

    public final void e(int i) {
        b(d() + 1);
        int[] iArr = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        iArr[i2] = i;
    }

    public h610(int i) {
        this(0, new int[i]);
    }

    public h610(int i, int[] iArr) {
        this.a = iArr;
        this.b = i;
    }
}
