package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ozb implements rzb {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;

    public ozb(long j, long j2, long j3, long j4, long j5) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ozb)) {
            return false;
        }
        ozb ozbVar = (ozb) obj;
        return this.a == ozbVar.a && this.b == ozbVar.b && this.c == ozbVar.c && this.d == ozbVar.d && this.e == ozbVar.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + u.b(u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "LogMapViewViewed(searchResultsCount=", ", searchResultsPoiCount=");
        sbP.append(this.b);
        u.B(this.c, ", numSavedPinsViewed=", ", numCompletedPinsViewed=", sbP);
        sbP.append(this.d);
        return hza.c(this.e, ", numClosedPinsViewed=", ")", sbP);
    }
}
