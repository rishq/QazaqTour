package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ta8 {
    public final long a;
    public final long b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public ta8(long j, int i, int i2, int i3, long j2, int i4) {
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ta8)) {
            return false;
        }
        ta8 ta8Var = (ta8) obj;
        return this.a == ta8Var.a && this.b == ta8Var.b && this.c == ta8Var.c && this.d == ta8Var.d && this.e == ta8Var.e && this.f == ta8Var.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + d6e.a(this.e, d6e.a(this.d, d6e.a(this.c, u.b(Long.hashCode(this.a) * 31, 31, this.b), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityTrailAspectCounts(_countsId=", ", canonicalTrailId=");
        sbP.append(this.b);
        sbP.append(", completed=");
        sbP.append(this.c);
        fbu.r(this.d, this.e, ", photo=", ", review=", sbP);
        sbP.append(", track=");
        sbP.append(this.f);
        sbP.append(")");
        return sbP.toString();
    }
}
