package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u15 extends r9g {
    public final String b;
    public final String c;
    public final String d;

    public u15(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u15.class != obj.getClass()) {
            return false;
        }
        u15 u15Var = (u15) obj;
        return this.c.equals(u15Var.c) && this.b.equals(u15Var.b) && Objects.equals(this.d, u15Var.d);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(527, 31, this.b), 31, this.c);
        String str = this.d;
        return iA + (str != null ? str.hashCode() : 0);
    }

    @Override // defpackage.r9g
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
