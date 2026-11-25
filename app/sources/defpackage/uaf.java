package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uaf implements yaf {
    public final long a;
    public final int b;
    public final gj0 c;

    public uaf(long j, int i, gj0 gj0Var) {
        gj0Var.getClass();
        this.a = j;
        this.b = i;
        this.c = gj0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uaf)) {
            return false;
        }
        uaf uafVar = (uaf) obj;
        return this.a == uafVar.a && this.b == uafVar.b && this.c == uafVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + d6e.a(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbN = yjx.n(this.a, "GuideTrailClicked(trailId=", ", trailIndex=", this.b);
        sbN.append(", actionType=");
        sbN.append(this.c);
        sbN.append(")");
        return sbN.toString();
    }
}
