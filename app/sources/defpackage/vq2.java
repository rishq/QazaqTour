package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vq2 {
    public final fy2 a;
    public final long b;

    public vq2(fy2 fy2Var, long j) {
        if (fy2Var == null) {
            k530.j("Null status");
            throw null;
        }
        this.a = fy2Var;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vq2) {
            vq2 vq2Var = (vq2) obj;
            if (this.a.equals(vq2Var.a) && this.b == vq2Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        long j = this.b;
        return ((int) ((j >>> 32) ^ j)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        sb.append(this.a);
        sb.append(", nextRequestWaitMillis=");
        return d6e.r(sb, "}", this.b);
    }
}
