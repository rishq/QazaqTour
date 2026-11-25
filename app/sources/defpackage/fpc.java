package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fpc extends xpc {
    public final long b;
    public final boolean c;

    public fpc(long j, boolean z) {
        super(j);
        this.b = j;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fpc)) {
            return false;
        }
        fpc fpcVar = (fpc) obj;
        return this.b == fpcVar.b && this.c == fpcVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sbV = rr4.v("NoFeedContentState(id=", this.b, ", dismissible=", this.c);
        sbV.append(")");
        return sbV.toString();
    }
}
