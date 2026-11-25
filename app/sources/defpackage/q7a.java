package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q7a extends nh60 {
    public final long g;

    public q7a(long j) {
        this.g = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q7a) && this.g == ((q7a) obj).g;
    }

    public final int hashCode() {
        return Long.hashCode(this.g);
    }

    @Override // defpackage.nh60
    public final long o() {
        return this.g;
    }

    public final String toString() {
        return d6e.j(this.g, "Started(startTimeMs=", ")");
    }
}
