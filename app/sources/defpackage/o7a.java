package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o7a extends nh60 {
    public final long g;
    public final long h;

    public o7a(long j, long j2) {
        this.g = j;
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o7a)) {
            return false;
        }
        o7a o7aVar = (o7a) obj;
        return this.g == o7aVar.g && this.h == o7aVar.h;
    }

    public final int hashCode() {
        return gsv.s.hashCode() + u.b(Long.hashCode(this.g) * 31, 31, this.h);
    }

    @Override // defpackage.nh60
    public final long o() {
        return this.g;
    }

    public final String toString() {
        gsv gsvVar = gsv.s;
        StringBuilder sbP = fbu.p(this.g, "Cancelled(startTimeMs=", ", endTimeMs=");
        sbP.append(this.h);
        sbP.append(", cancelReason=");
        sbP.append(gsvVar);
        sbP.append(")");
        return sbP.toString();
    }
}
