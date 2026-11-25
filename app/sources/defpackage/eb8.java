package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eb8 {
    public final long a;
    public final int b;
    public final int c;
    public final double d;
    public final int e;

    public eb8(long j, int i, int i2, double d, int i3) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = d;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eb8)) {
            return false;
        }
        eb8 eb8Var = (eb8) obj;
        return this.a == eb8Var.a && this.b == eb8Var.b && this.c == eb8Var.c && Double.compare(this.d, eb8Var.d) == 0 && this.e == eb8Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + jg3.a(this.d, d6e.a(this.c, d6e.a(this.b, Long.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbN = yjx.n(this.a, "EntityTrailVisitationsDailyEntry(canonicalTrailId=", ", dayOfWeek=", this.b);
        sbN.append(", hourOfDay=");
        sbN.append(this.c);
        sbN.append(", normalizedValue=");
        sbN.append(this.d);
        sbN.append(", busyLabelIndex=");
        sbN.append(this.e);
        sbN.append(")");
        return sbN.toString();
    }
}
