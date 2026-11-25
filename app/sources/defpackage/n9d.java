package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n9d extends o9d {
    public final d9d b;
    public final boolean c;

    public n9d(d9d d9dVar, boolean z) {
        this.b = d9dVar;
        this.c = z;
    }

    public final d9d b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n9d)) {
            return false;
        }
        n9d n9dVar = (n9d) obj;
        return this.b.equals(n9dVar.b) && this.c == n9dVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "ScaleBar(padding=" + this.b + ", isMetric=" + this.c + ")";
    }
}
