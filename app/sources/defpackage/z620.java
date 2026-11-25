package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z620 implements d720 {
    public final long a;
    public final int b;
    public final String c;
    public final String d;

    public z620(long j, String str, String str2, int i) {
        this.a = j;
        this.b = i;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z620)) {
            return false;
        }
        z620 z620Var = (z620) obj;
        return this.a == z620Var.a && this.b == z620Var.b && this.c.equals(z620Var.c) && this.d.equals(z620Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(d6e.a(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbN = yjx.n(this.a, "FirstParty(activityCount=", ", distance=", this.b);
        rr4.B(sbN, ", distanceFormatted=", this.c, ", distanceFormattedWithUnit=", this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
