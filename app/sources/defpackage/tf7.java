package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tf7 implements wf7 {
    public final long a;
    public final my0 b;

    public tf7(long j, my0 my0Var) {
        my0Var.getClass();
        this.a = j;
        this.b = my0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tf7)) {
            return false;
        }
        tf7 tf7Var = (tf7) obj;
        return d50.b(this.a, tf7Var.a) && this.b == tf7Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "DeleteWaypoint(waypointId=" + d50.c(this.a) + ", sourceView=" + this.b + ")";
    }
}
