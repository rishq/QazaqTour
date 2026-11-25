package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hzf implements qzf {
    public final rd a;

    public hzf(rd rdVar) {
        this.a = rdVar;
    }

    public final rd a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hzf) && this.a.equals(((hzf) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ActiveExploreLocationSelected(activeExploreLocation=" + this.a + ")";
    }
}
