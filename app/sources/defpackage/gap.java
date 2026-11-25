package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gap implements iap {
    public final long a;
    public final double b;

    public gap(long j, double d) {
        this.a = j;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gap) {
            gap gapVar = (gap) obj;
            return q6p.b(this.a, gapVar.a) && Double.compare(this.b, gapVar.b) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return u.k("RemoveParkDownload(parkId=", q6p.d(this.a), ", downloadSizeMb=", f6j.e0(this.b), ")");
    }
}
