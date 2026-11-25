package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ibz {
    public final int a;
    public final byte[] b;
    public final int c;
    public final int d;

    public ibz(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ibz.class != obj.getClass()) {
            return false;
        }
        ibz ibzVar = (ibz) obj;
        return this.a == ibzVar.a && this.c == ibzVar.c && this.d == ibzVar.d && Arrays.equals(this.b, ibzVar.b);
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + (this.a * 31)) * 31) + this.c) * 31) + this.d;
    }
}
