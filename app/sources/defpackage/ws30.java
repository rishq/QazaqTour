package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ws30 {
    public final int a;
    public final byte[] b;
    public final int c;
    public final int d;

    public ws30(int i, int i2, int i3, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ws30.class != obj.getClass()) {
            return false;
        }
        ws30 ws30Var = (ws30) obj;
        return this.a == ws30Var.a && this.c == ws30Var.c && this.d == ws30Var.d && Arrays.equals(this.b, ws30Var.b);
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + (this.a * 31)) * 31) + this.c) * 31) + this.d;
    }
}
