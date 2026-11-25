package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sa40 extends rc40 {
    public final int e;

    public sa40(byte[] bArr, int i) {
        super(bArr);
        re40.l(i, bArr.length);
        this.e = i;
    }

    @Override // defpackage.rc40, defpackage.re40
    public final byte d(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.d[i];
        }
        if (i < 0) {
            pt3.v(fbu.f(i, "Index < 0: "));
            return (byte) 0;
        }
        pt3.v(d6e.l("Index > length: ", i, i2, ", "));
        return (byte) 0;
    }

    @Override // defpackage.rc40, defpackage.re40
    public final byte f(int i) {
        return this.d[i];
    }

    @Override // defpackage.rc40, defpackage.re40
    public final int k() {
        return this.e;
    }
}
