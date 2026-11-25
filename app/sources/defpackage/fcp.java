package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fcp {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public fcp(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fcp)) {
            return false;
        }
        fcp fcpVar = (fcp) obj;
        return this.a == fcpVar.a && this.b == fcpVar.b && this.c == fcpVar.c && this.d == fcpVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "DownloadSize(totalBytes=", ", metadataBytes=");
        sbP.append(this.b);
        u.B(this.c, ", imagesBytes=", ", tileBytes=", sbP);
        return d6e.r(sbP, ")", this.d);
    }
}
