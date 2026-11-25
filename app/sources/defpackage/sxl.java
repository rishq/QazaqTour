package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sxl extends f0m {
    public final h50 b;
    public final or20 c;

    public sxl(h50 h50Var, or20 or20Var) {
        or20Var.getClass();
        this.b = h50Var;
        this.c = or20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sxl)) {
            return false;
        }
        sxl sxlVar = (sxl) obj;
        return this.b.equals(sxlVar.b) && this.c == sxlVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "OnEditWaypointClick(waypoint=" + this.b + ", editMode=" + this.c + ")";
    }
}
