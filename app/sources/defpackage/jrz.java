package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jrz implements etz {
    public final long a;
    public final long b;

    public jrz(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jrz)) {
            return false;
        }
        jrz jrzVar = (jrz) obj;
        return v30.b(this.a, jrzVar.a) && this.b == jrzVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "SegmentDownloadClick(trailCanonicalId=", v30.d(this.a), ", mapRemoteId=");
        sbT.append(")");
        return sbT.toString();
    }
}
