package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d00 {
    public final long a;
    public final String b;
    public final int c;
    public final String d;
    public final long e;

    public d00(String str, long j, long j2, String str2, int i) {
        this.a = j;
        this.b = str;
        this.c = i;
        this.d = str2;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d00)) {
            return false;
        }
        d00 d00Var = (d00) obj;
        if (!q6p.b(this.a, d00Var.a) || !this.b.equals(d00Var.b) || this.c != d00Var.c || !this.d.equals(d00Var.d)) {
            return false;
        }
        long j = d00Var.e;
        int i = xty.b;
        return wu9.d(this.e, j);
    }

    public final int hashCode() {
        int iA = fbu.a(d6e.a(this.c, fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31), 31, this.d);
        int i = xty.b;
        vu9 vu9Var = wu9.c;
        return Long.hashCode(this.e) + iA;
    }

    public final String toString() {
        String strD = q6p.d(this.a);
        String strB = xty.b(this.e);
        StringBuilder sbW = rr4.w("AllTrailsParkSummary(parkCanonicalId=", strD, ", parkNameText=", this.b, ", trailCount=");
        jwo.n(this.c, ", locationText=", this.d, ", updatedAtTime=", sbW);
        return u.p(sbW, strB, ")");
    }
}
