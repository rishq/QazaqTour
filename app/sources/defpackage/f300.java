package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f300 implements m300 {
    public final long a;
    public final boolean b;

    public f300(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f300)) {
            return false;
        }
        f300 f300Var = (f300) obj;
        return v30.b(this.a, f300Var.a) && this.b == f300Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "StandardTrail(trailRemoteId=" + v30.d(this.a) + ", openRouteAssistantMenu=" + this.b + ")";
    }
}
