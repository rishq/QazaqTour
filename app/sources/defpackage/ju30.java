package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ju30 extends pu30 {
    public final String b;
    public final String c;
    public final int d;
    public final byte[] e;

    public ju30(int i, String str, String str2, byte[] bArr) {
        super("APIC");
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = bArr;
    }

    @Override // defpackage.pu30, defpackage.s340
    public final void a(p18 p18Var) {
        p18Var.a(this.d, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ju30.class != obj.getClass()) {
            return false;
        }
        ju30 ju30Var = (ju30) obj;
        if (this.d != ju30Var.d) {
            return false;
        }
        String str = ju30Var.b;
        int i = vi50.a;
        return this.b.equals(str) && Objects.equals(this.c, ju30Var.c) && Arrays.equals(this.e, ju30Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode();
        String str = this.c;
        return Arrays.hashCode(this.e) + ((((((this.d + 527) * 31) + iHashCode) * 31) + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // defpackage.pu30
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", description=" + this.c;
    }
}
