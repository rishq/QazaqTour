package defpackage;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sr3 extends yr3 {
    public final int f;
    public final int g;

    public sr3(byte[] bArr, int i, int i2) {
        super(bArr);
        yr3.f(i, i + i2, bArr.length);
        this.f = i;
        this.g = i2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
    }

    @Override // defpackage.yr3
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

    @Override // defpackage.yr3
    public final void l(int i, byte[] bArr) {
        System.arraycopy(this.c, this.f, bArr, 0, i);
    }

    @Override // defpackage.yr3
    public final int n() {
        return this.f;
    }

    @Override // defpackage.yr3
    public final byte p(int i) {
        return this.c[this.f + i];
    }

    @Override // defpackage.yr3
    public final int size() {
        return this.g;
    }

    public Object writeReplace() {
        byte[] bArr;
        int size = size();
        if (size == 0) {
            bArr = fwg.b;
        } else {
            byte[] bArr2 = new byte[size];
            l(size, bArr2);
            bArr = bArr2;
        }
        return new yr3(bArr);
    }
}
