package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qux {
    public final apy a;
    public final long b;
    public final pux c;
    public final cpy d;

    public qux(apy apyVar, long j, pux puxVar, cpy cpyVar) {
        this.a = apyVar;
        this.b = j;
        this.c = puxVar;
        this.d = cpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qux)) {
            return false;
        }
        qux quxVar = (qux) obj;
        if (!this.a.equals(quxVar.a)) {
            return false;
        }
        long j = quxVar.b;
        int i = vz4.k;
        return l610.a(this.b, j) && this.c.equals(quxVar.c) && this.d.equals(quxVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.a.hashCode() * 31;
        int i = vz4.k;
        k610 k610Var = l610.c;
        return this.d.hashCode() + ((this.c.hashCode() + u.b(iHashCode, 31, this.b)) * 31);
    }

    public final String toString() {
        return "SurfaceType(name=" + this.a + ", color=" + vz4.i(this.b) + ", percentage=" + this.c + ", distanceText=" + this.d + ")";
    }
}
