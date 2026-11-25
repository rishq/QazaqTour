package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nx10 {
    public final long a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;
    public final mb20 f;

    public nx10(long j, String str, String str2, boolean z, String str3, mb20 mb20Var) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = str3;
        this.f = mb20Var;
    }

    public final long a() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj instanceof nx10) {
                nx10 nx10Var = (nx10) obj;
                if (h0t.a(this.a, nx10Var.a) && this.b.equals(nx10Var.b) && this.c.equals(nx10Var.c) && this.d == nx10Var.d && this.e.equals(nx10Var.e)) {
                    mb20 mb20Var = nx10Var.f;
                    mb20 mb20Var2 = this.f;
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
        int iA = fbu.a(jg3.b(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
        mb20 mb20Var = this.f;
        return iA + (mb20Var == null ? 0 : mb20Var.hashCode());
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        mb20 mb20Var = this.f;
        String strA = mb20Var == null ? "null" : z30.a(mb20Var);
        StringBuilder sbW = rr4.w("UserDomain(remoteId=", strValueOf, ", firstName=", this.b, ", lastName=");
        hza.j(this.c, ", plus=", ", slug=", sbW, this.d);
        return rr4.r(sbW, this.e, ", uuid=", strA, ")");
    }
}
