package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class c3u implements d3u {
    public final long a;
    public final sgm b;

    public c3u(long j, sgm sgmVar) {
        sgmVar.getClass();
        this.a = j;
        this.b = sgmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c3u)) {
            return false;
        }
        c3u c3uVar = (c3u) obj;
        return v30.b(this.a, c3uVar.a) && this.b == c3uVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Trail(trailRemoteId=" + v30.d(this.a) + ", mapLoadSource=" + this.b + ")";
    }
}
