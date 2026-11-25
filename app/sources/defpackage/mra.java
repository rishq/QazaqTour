package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mra {
    public final long a;
    public final lra b;

    public mra(long j, lra lraVar) {
        this.a = j;
        this.b = lraVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mra)) {
            return false;
        }
        mra mraVar = (mra) obj;
        return this.a == mraVar.a && this.b.equals(mraVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "EntityTrailPoisDisplayHints(canonicalTrailId=" + this.a + ", displayHints=" + this.b + ")";
    }
}
