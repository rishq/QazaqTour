package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class w610 extends b5r {
    public short[] a;
    public int b;

    public w610() {
        this(new short[10], 0);
    }

    @Override // defpackage.b5r
    public final Object a() {
        return new v610(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.b5r
    public final void b(int i) {
        short[] sArr = this.a;
        if (sArr.length < i) {
            int length = sArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(sArr, i);
        }
    }

    @Override // defpackage.b5r
    public final int d() {
        return this.b;
    }

    public final void e(short s) {
        b(d() + 1);
        short[] sArr = this.a;
        int i = this.b;
        this.b = i + 1;
        sArr[i] = s;
    }

    public w610(int i) {
        this(new short[i], 0);
    }

    public w610(short[] sArr, int i) {
        this.a = sArr;
        this.b = i;
    }
}
