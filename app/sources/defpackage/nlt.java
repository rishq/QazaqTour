package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nlt implements vlt {
    public final long a;
    public final long b;
    public final long c;
    public final pjt d;

    public nlt(long j, long j2, long j3, pjt pjtVar) {
        pjtVar.getClass();
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = pjtVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nlt)) {
            return false;
        }
        nlt nltVar = (nlt) obj;
        return this.a == nltVar.a && this.b == nltVar.b && this.c == nltVar.c && this.d == nltVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "NavigateToEditReview(trailId=", ", reviewLocalId=");
        sbP.append(this.b);
        u.B(this.c, ", reviewRemoteId=", ", source=", sbP);
        sbP.append(this.d);
        sbP.append(")");
        return sbP.toString();
    }
}
