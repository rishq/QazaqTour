package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p7a extends nh60 {
    public final long g;
    public final long h;

    public p7a(long j, long j2) {
        this.g = j;
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p7a)) {
            return false;
        }
        p7a p7aVar = (p7a) obj;
        return this.g == p7aVar.g && this.h == p7aVar.h;
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + (Long.hashCode(this.g) * 31);
    }

    @Override // defpackage.nh60
    public final long o() {
        return this.g;
    }

    public final String toString() {
        return d6e.r(fbu.p(this.g, "Ended(startTimeMs=", ", endTimeMs="), ")", this.h);
    }
}
