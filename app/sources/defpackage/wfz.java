package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wfz {
    public final long a;
    public final long b;
    public final long c;
    public final pjt d;

    public wfz(long j, long j2, long j3, pjt pjtVar) {
        pjtVar.getClass();
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = pjtVar;
    }

    public final long a() {
        return this.c;
    }

    public final pjt b() {
        return this.d;
    }

    public final long c() {
        return this.a;
    }

    public final long d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wfz)) {
            return false;
        }
        wfz wfzVar = (wfz) obj;
        return this.a == wfzVar.a && this.b == wfzVar.b && this.c == wfzVar.c && this.d == wfzVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "Params(trailId=", ", trailReviewLocalId=");
        sbP.append(this.b);
        u.B(this.c, ", reviewRemoteId=", ", source=", sbP);
        sbP.append(this.d);
        sbP.append(")");
        return sbP.toString();
    }
}
