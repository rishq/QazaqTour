package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m9g implements e2l {
    public final byte[] a;
    public final String b;
    public final String c;

    public m9g(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override // defpackage.e2l
    public final void b(s18 s18Var) {
        String str = this.b;
        if (str != null) {
            s18Var.c = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m9g.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.a, ((m9g) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return d6e.q(rr4.w("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), "\"", this.a.length);
    }
}
