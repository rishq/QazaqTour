package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ex4 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final boolean e;
    public final boolean f;
    public final mb20 g;

    public ex4(String str, String str2, String str3, long j, boolean z, boolean z2, mb20 mb20Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = z;
        this.f = z2;
        this.g = mb20Var;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this != obj) {
            if (obj instanceof ex4) {
                ex4 ex4Var = (ex4) obj;
                if (this.a.equals(ex4Var.a) && this.b.equals(ex4Var.b) && this.c.equals(ex4Var.c) && h0t.a(this.d, ex4Var.d) && this.e == ex4Var.e && this.f == ex4Var.f) {
                    mb20 mb20Var = ex4Var.g;
                    mb20 mb20Var2 = this.g;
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
        int iB = jg3.b(jg3.b(u.b(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
        mb20 mb20Var = this.g;
        return iB + (mb20Var == null ? 0 : mb20Var.hashCode());
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.d);
        mb20 mb20Var = this.g;
        String strA = mb20Var == null ? "null" : z30.a(mb20Var);
        StringBuilder sbW = rr4.w("CollaboratorUiModel(firstName=", this.a, ", lastName=", this.b, ", label=");
        rr4.B(sbW, this.c, ", userId=", strValueOf, ", isPlus=");
        cy3.r(", isSelfUser=", ", userUuid=", sbW, this.e, this.f);
        return u.p(sbW, strA, ")");
    }
}
