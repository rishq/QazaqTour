package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qxl extends f0m {
    public final long b;
    public final my0 c;

    public qxl(long j, my0 my0Var) {
        my0Var.getClass();
        this.b = j;
        this.c = my0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qxl)) {
            return false;
        }
        qxl qxlVar = (qxl) obj;
        return d50.b(this.b, qxlVar.b) && this.c == qxlVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        return "OnDeleteWaypointClick(waypointId=" + d50.c(this.b) + ", sourceView=" + this.c + ")";
    }
}
