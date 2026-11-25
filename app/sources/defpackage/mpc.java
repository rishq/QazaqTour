package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mpc extends xpc {
    public final long b;
    public final int c;

    public mpc(long j, int i) {
        super(j);
        this.b = j;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mpc)) {
            return false;
        }
        mpc mpcVar = (mpc) obj;
        return this.b == mpcVar.b && this.c == mpcVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sbN = yjx.n(this.b, "RecommendedContentHeaderModel(id=", ", size=", this.c);
        sbN.append(")");
        return sbN.toString();
    }
}
