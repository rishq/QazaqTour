package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xj1 extends r9g {
    public final String b;
    public final String c;
    public final int d;
    public final byte[] e;

    public xj1(int i, String str, String str2, byte[] bArr) {
        super("APIC");
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = bArr;
    }

    @Override // defpackage.e2l
    public final void b(s18 s18Var) {
        s18Var.a(this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xj1.class != obj.getClass()) {
            return false;
        }
        xj1 xj1Var = (xj1) obj;
        return this.d == xj1Var.d && this.b.equals(xj1Var.b) && Objects.equals(this.c, xj1Var.c) && Arrays.equals(this.e, xj1Var.e);
    }

    public final int hashCode() {
        int iA = fbu.a((527 + this.d) * 31, 31, this.b);
        String str = this.c;
        return Arrays.hashCode(this.e) + ((iA + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // defpackage.r9g
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", description=" + this.c;
    }
}
