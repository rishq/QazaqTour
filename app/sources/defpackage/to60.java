package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class to60 extends yo60 {
    public final int f;
    public final int g;

    public to60(byte[] bArr, int i, int i2) {
        super(bArr);
        yo60.f(i, i + i2, bArr.length);
        this.f = i;
        this.g = i2;
    }

    @Override // defpackage.yo60
    public final byte d(int i) {
        int i2 = this.g;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.c[this.f + i];
        }
        if (i < 0) {
            pt3.v(fbu.f(i, "Index < 0: "));
            return (byte) 0;
        }
        pt3.v(d6e.l("Index > length: ", i, i2, ", "));
        return (byte) 0;
    }

    @Override // defpackage.yo60
    public final byte l(int i) {
        return this.c[this.f + i];
    }

    @Override // defpackage.yo60
    public final int n() {
        return this.g;
    }

    @Override // defpackage.yo60
    public final int p() {
        return this.f;
    }
}
