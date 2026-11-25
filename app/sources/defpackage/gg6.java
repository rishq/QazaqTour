package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gg6 extends kg6 {
    public final long b;

    public gg6(long j) {
        super(j);
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gg6) && this.b == ((gg6) obj).b;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        return d6e.j(this.b, "TrailCardShimmer(id=", ", forExploreListPage=false)");
    }
}
