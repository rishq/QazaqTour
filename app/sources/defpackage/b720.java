package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b720 implements d720 {
    public final long a;
    public final int b;
    public final int c;

    public b720(int i, int i2, long j) {
        this.a = j;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b720)) {
            return false;
        }
        b720 b720Var = (b720) obj;
        return this.a == b720Var.a && this.b == b720Var.b && this.c == b720Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + d6e.a(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbN = yjx.n(this.a, "ThirdParty(activityCount=", ", listCount=", this.b);
        sbN.append(", mapCount=");
        sbN.append(this.c);
        sbN.append(")");
        return sbN.toString();
    }
}
