package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x5r extends r9g {
    public final String b;
    public final byte[] c;

    public x5r(String str, byte[] bArr) {
        super("PRIV");
        this.b = str;
        this.c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x5r.class != obj.getClass()) {
            return false;
        }
        x5r x5rVar = (x5r) obj;
        return this.b.equals(x5rVar.b) && Arrays.equals(this.c, x5rVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.c) + fbu.a(527, 31, this.b);
    }

    @Override // defpackage.r9g
    public final String toString() {
        return this.a + ": owner=" + this.b;
    }
}
