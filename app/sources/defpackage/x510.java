package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class x510 extends b5r {
    public byte[] a;
    public int b;

    public x510() {
        this(new byte[10], 0);
    }

    @Override // defpackage.b5r
    public final Object a() {
        return new w510(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.b5r
    public final void b(int i) {
        byte[] bArr = this.a;
        if (bArr.length < i) {
            int length = bArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(bArr, i);
        }
    }

    @Override // defpackage.b5r
    public final int d() {
        return this.b;
    }

    public final void e(byte b) {
        b(d() + 1);
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        bArr[i] = b;
    }

    public x510(int i) {
        this(new byte[i], 0);
    }

    public x510(byte[] bArr, int i) {
        this.a = bArr;
        this.b = i;
    }
}
