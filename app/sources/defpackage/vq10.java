package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vq10 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final mb20 e;

    public vq10(long j, String str, String str2, String str3, mb20 mb20Var) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = mb20Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0040  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj instanceof vq10) {
                vq10 vq10Var = (vq10) obj;
                if (this.a == vq10Var.a && this.b.equals(vq10Var.b) && this.c.equals(vq10Var.c) && this.d.equals(vq10Var.d)) {
                    mb20 mb20Var = vq10Var.e;
                    mb20 mb20Var2 = this.e;
                    if (mb20Var2 == null) {
                        if (mb20Var == null) {
                            zEquals = true;
                        } else {
                            zEquals = false;
                        }
                    } else if (mb20Var == null) {
                        zEquals = false;
                    } else {
                        zEquals = mb20Var2.equals(mb20Var);
                    }
                    if (!zEquals) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
        mb20 mb20Var = this.e;
        return iA + (mb20Var == null ? 0 : mb20Var.hashCode());
    }

    public final String toString() {
        mb20 mb20Var = this.e;
        String strA = mb20Var == null ? "null" : z30.a(mb20Var);
        StringBuilder sbS = rr4.s(this.a, "User(remoteId=", ", username=", this.b);
        rr4.B(sbS, ", firstName=", this.c, ", lastName=", this.d);
        return u.q(sbS, ", uuid=", strA, ")");
    }
}
