package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i400 {
    public final long a;
    public final double b;
    public final int c;

    public i400(long j, double d, int i) {
        this.a = j;
        this.b = d;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i400)) {
            return false;
        }
        i400 i400Var = (i400) obj;
        return this.a == i400Var.a && n3l.g(this.b, i400Var.b) && this.c == i400Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + jg3.a(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "TrailGalleryInfo(localTrailId=", ", trailLengthMeters=", n3l.k(this.b));
        sbS.append(", totalPhotos=");
        sbS.append(this.c);
        sbS.append(")");
        return sbS.toString();
    }
}
