package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wg60 extends xg60 {
    public final int e;
    public final int f;

    public wg60(byte[] bArr, int i, int i2) {
        super(bArr);
        bh60.x(i, i + i2, bArr.length);
        this.e = i;
        this.f = i2;
    }

    @Override // defpackage.xg60
    public final int C() {
        return this.e;
    }

    @Override // defpackage.xg60, defpackage.bh60
    public final byte f(int i) {
        bh60.B(i, this.f);
        return this.d[this.e + i];
    }

    @Override // defpackage.xg60, defpackage.bh60
    public final byte k(int i) {
        return this.d[this.e + i];
    }

    @Override // defpackage.xg60, defpackage.bh60
    public final int n() {
        return this.f;
    }

    @Override // defpackage.xg60, defpackage.bh60
    public final void p(int i, int i2, int i3, byte[] bArr) {
        System.arraycopy(this.d, this.e + i, bArr, i2, i3);
    }
}
