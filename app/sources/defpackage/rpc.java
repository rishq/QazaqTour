package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rpc extends xpc {
    public final long b;
    public final float c;

    public rpc(long j, float f) {
        super(j);
        this.b = j;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rpc)) {
            return false;
        }
        rpc rpcVar = (rpc) obj;
        return this.b == rpcVar.b && Float.compare(this.c, rpcVar.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        return "StarRatingModel(id=" + this.b + ", rating=" + this.c + ")";
    }
}
