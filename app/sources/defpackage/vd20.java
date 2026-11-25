package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vd20 {
    public final String a;
    public final String b;
    public final byte c;
    public final long d;

    /* JADX WARN: Type inference failed for: r1v1, types: [byte, int] */
    public vd20(long j, long j2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = (int) j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vd20)) {
            return false;
        }
        vd20 vd20Var = (vd20) obj;
        return this.a.equals(vd20Var.a) && this.b.equals(vd20Var.b) && ((long) this.c) == ((long) vd20Var.c) && this.d == vd20Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + u.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        long j = this.c;
        StringBuilder sbW = rr4.w("VectorTileSource(url=", this.a, ", sourceId=", this.b, ", minZoom=");
        sbW.append(j);
        return hza.c(this.d, ", maxZoom=", ")", sbW);
    }
}
