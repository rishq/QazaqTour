package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ou20 implements pu20 {
    public final or20 a;
    public final g50 b;
    public final long c;

    public ou20(long j, g50 g50Var, or20 or20Var) {
        or20Var.getClass();
        this.a = or20Var;
        this.b = g50Var;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ou20)) {
            return false;
        }
        ou20 ou20Var = (ou20) obj;
        return this.a == ou20Var.a && this.b == ou20Var.b && d50.b(this.c, ou20Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        g50 g50Var = this.b;
        return Long.hashCode(this.c) + ((iHashCode + (g50Var == null ? 0 : g50Var.hashCode())) * 31);
    }

    public final String toString() {
        String strC = d50.c(this.c);
        StringBuilder sb = new StringBuilder("Selecting(mode=");
        sb.append(this.a);
        sb.append(", selectedCategory=");
        sb.append(this.b);
        sb.append(", waypointId=");
        return u.p(sb, strC, ")");
    }
}
