package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class if20 {
    public List a;
    public int b;
    public double c;
    public boolean d;

    public final double a() {
        return this.c;
    }

    public final List b() {
        return this.a;
    }

    public final boolean c() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof if20)) {
            return false;
        }
        if20 if20Var = (if20) obj;
        return this.a.equals(if20Var.a) && this.b == if20Var.b && Double.compare(this.c, if20Var.c) == 0 && this.d == if20Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.a(this.c, d6e.a(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "VerifierStats(vPts=" + this.a + ", numVPts=" + this.b + ", percentVerified=" + this.c + ", isVerified=" + this.d + ")";
    }
}
