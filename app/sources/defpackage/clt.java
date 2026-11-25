package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class clt implements elt {
    public final long a;
    public final long b;
    public final long c;
    public final pjt d;

    public clt(long j, long j2, long j3, pjt pjtVar) {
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
        if (!(obj instanceof clt)) {
            return false;
        }
        clt cltVar = (clt) obj;
        return this.a == cltVar.a && this.b == cltVar.b && this.c == cltVar.c && this.d == cltVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "Edit(trailId=", ", reviewLocalId=");
        sbP.append(this.b);
        u.B(this.c, ", reviewRemoteId=", ", source=", sbP);
        sbP.append(this.d);
        sbP.append(")");
        return sbP.toString();
    }
}
