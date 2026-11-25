package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z2u implements d3u {
    public final long a;
    public final sgm b;

    public z2u(long j, sgm sgmVar) {
        sgmVar.getClass();
        this.a = j;
        this.b = sgmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z2u)) {
            return false;
        }
        z2u z2uVar = (z2u) obj;
        return f40.a(this.a, z2uVar.a) && this.b == z2uVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "CalculatedRoute(rowId=" + f40.b(this.a) + ", mapLoadSource=" + this.b + ")";
    }
}
