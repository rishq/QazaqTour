package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s3u implements fhm {
    public final long b;
    public final sgm c;

    public s3u(long j, sgm sgmVar) {
        sgmVar.getClass();
        this.b = j;
        this.c = sgmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s3u)) {
            return false;
        }
        s3u s3uVar = (s3u) obj;
        return v30.b(this.b, s3uVar.b) && this.c == s3uVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        return "PreviewTrail(trailRemoteId=" + v30.d(this.b) + ", mapLoadSource=" + this.c + ")";
    }
}
