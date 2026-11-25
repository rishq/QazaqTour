package defpackage;

import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class edx {
    public final byte[] a;

    public edx(byte[] bArr) {
        this.a = new byte[256];
        for (int i = 0; i < 256; i++) {
            this.a[i] = (byte) i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            byte[] bArr2 = this.a;
            byte b = bArr2[i3];
            i2 = (i2 + b + bArr[i3 % bArr.length]) & 255;
            bArr2[i3] = bArr2[i2];
            bArr2[i2] = b;
        }
    }

    public edx() {
        byte[] bytes = "aGFsY3lvbi1kYXlzLWV0aGVyZWFsLXdoaXNwZXItb2JsaXZpb24tZ2F0ZQo".getBytes(Charsets.UTF_8);
        bytes.getClass();
        this.a = bytes;
    }
}
