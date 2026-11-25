package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ah50 extends li50 {
    public final int e;

    public ah50(byte[] bArr, int i) {
        super(bArr);
        li50.l(0, i, bArr.length);
        this.e = i;
    }

    @Override // defpackage.li50
    public final byte d(int i) {
        int i2 = this.e;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.c[i];
        }
        if (i < 0) {
            pt3.v(fbu.f(i, "Index < 0: "));
            return (byte) 0;
        }
        pt3.v(d6e.l("Index > length: ", i, i2, ", "));
        return (byte) 0;
    }

    @Override // defpackage.li50
    public final byte f(int i) {
        return this.c[i];
    }

    @Override // defpackage.li50
    public final int k() {
        return this.e;
    }
}
