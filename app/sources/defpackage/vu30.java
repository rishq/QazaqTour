package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vu30 extends pu30 {
    public final String b;
    public final String c;

    public vu30(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vu30.class != obj.getClass()) {
            return false;
        }
        vu30 vu30Var = (vu30) obj;
        if (!this.a.equals(vu30Var.a)) {
            return false;
        }
        String str = vu30Var.b;
        int i = vi50.a;
        return Objects.equals(this.b, str) && this.c.equals(vu30Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() + 527;
        String str = this.b;
        return this.c.hashCode() + (((iHashCode * 31) + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // defpackage.pu30
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
