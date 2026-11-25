package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b2m implements e2m {
    public final long a;
    public final my0 b;

    public b2m(long j, my0 my0Var) {
        my0Var.getClass();
        this.a = j;
        this.b = my0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b2m)) {
            return false;
        }
        b2m b2mVar = (b2m) obj;
        return d50.b(this.a, b2mVar.a) && this.b == b2mVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "DeleteWaypointConfirmationDialog(waypointId=" + d50.c(this.a) + ", sourceView=" + this.b + ")";
    }
}
