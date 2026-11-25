package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gc8 {
    public final long a;
    public final long b;
    public final long c;

    public gc8(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gc8)) {
            return false;
        }
        gc8 gc8Var = (gc8) obj;
        return this.a == gc8Var.a && this.b == gc8Var.b && this.c == gc8Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + u.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityAreaDownloadRequestTrails(_rowId=", ", canonicalTrailId=");
        sbP.append(this.b);
        return hza.c(this.c, ", areaDownloadRequestId=", ")", sbP);
    }

    public /* synthetic */ gc8(long j, long j2) {
        this(0L, j, j2);
    }
}
