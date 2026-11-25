package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x9b implements z9b {
    public final sm30 a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;

    public x9b(sm30 sm30Var, int i, int i2, boolean z, boolean z2) {
        this.a = sm30Var;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x9b)) {
            return false;
        }
        x9b x9bVar = (x9b) obj;
        return this.a.equals(x9bVar.a) && this.b == x9bVar.b && this.c == x9bVar.c && this.d == x9bVar.d && this.e == x9bVar.e;
    }

    public final int hashCode() {
        return jg3.b(jg3.b(d6e.a(this.c, d6e.a(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FullScreenMenuActionSelected(selectedAction=");
        sb.append(this.a);
        sb.append(", trailCount=");
        sb.append(this.b);
        sb.append(", poiCount=");
        sb.append(this.c);
        sb.append(", isOverlaysApplied=");
        sb.append(this.d);
        sb.append(", isHeatmapApplied=");
        return u.m(", newBadgeVisible=null)", sb, this.e);
    }
}
