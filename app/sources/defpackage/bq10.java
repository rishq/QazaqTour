package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bq10 extends r9g {
    public final String b;
    public final String c;

    public bq10(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bq10.class != obj.getClass()) {
            return false;
        }
        bq10 bq10Var = (bq10) obj;
        return this.a.equals(bq10Var.a) && Objects.equals(this.b, bq10Var.b) && this.c.equals(bq10Var.c);
    }

    public final int hashCode() {
        int iA = fbu.a(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((iA + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // defpackage.r9g
    public final String toString() {
        return this.a + ": url=" + this.c;
    }
}
