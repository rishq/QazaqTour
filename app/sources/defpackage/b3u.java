package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b3u implements d3u {
    public final long a;
    public final sgm b;

    public b3u(long j, sgm sgmVar) {
        sgmVar.getClass();
        this.a = j;
        this.b = sgmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b3u)) {
            return false;
        }
        b3u b3uVar = (b3u) obj;
        return r30.b(this.a, b3uVar.a) && this.b == b3uVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "CustomRoute(mapRemoteId=" + r30.c(this.a) + ", mapLoadSource=" + this.b + ")";
    }
}
