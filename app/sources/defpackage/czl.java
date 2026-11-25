package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class czl extends f0m {
    public final long b;
    public final or20 c;

    public czl(long j, or20 or20Var) {
        or20Var.getClass();
        this.b = j;
        this.c = or20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof czl)) {
            return false;
        }
        czl czlVar = (czl) obj;
        return d50.b(this.b, czlVar.b) && this.c == czlVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        return "OnWaypointCategoryChangeClicked(waypointId=" + d50.c(this.b) + ", editorMode=" + this.c + ")";
    }
}
