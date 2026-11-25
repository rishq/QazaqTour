package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vs20 {
    public final yr20 a;
    public final String b;
    public final String c;
    public final su20 d;

    public vs20(yr20 yr20Var, String str, String str2, su20 su20Var) {
        this.a = yr20Var;
        this.b = str;
        this.c = str2;
        this.d = su20Var;
    }

    public static vs20 a(vs20 vs20Var, su20 su20Var) {
        return new vs20(vs20Var.a, vs20Var.b, vs20Var.c, su20Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vs20)) {
            return false;
        }
        vs20 vs20Var = (vs20) obj;
        return this.a.equals(vs20Var.a) && this.b.equals(vs20Var.b) && this.c.equals(vs20Var.c) && this.d.equals(vs20Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + jg3.b(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, false);
    }

    public final String toString() {
        return "WaypointItemViewState(waypointIds=" + this.a + ", countLabel=" + this.b + ", coordinates=" + this.c + ", isEditable=false, textState=" + this.d + ")";
    }
}
