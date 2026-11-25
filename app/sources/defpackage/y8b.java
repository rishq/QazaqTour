package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y8b {
    public final long a;
    public final int b;
    public final ce0 c;
    public final boolean d;

    public y8b(long j, int i, ce0 ce0Var, boolean z) {
        ce0Var.getClass();
        this.a = j;
        this.b = i;
        this.c = ce0Var;
        this.d = z;
    }

    public final long a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y8b)) {
            return false;
        }
        y8b y8bVar = (y8b) obj;
        return this.a == y8bVar.a && this.b == y8bVar.b && this.c == y8bVar.c && this.d == y8bVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + d6e.a(this.b, Long.hashCode(this.a) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbN = yjx.n(this.a, "ExploreCardViewedData(cardId=", ", position=", this.b);
        sbN.append(", cardType=");
        sbN.append(this.c);
        sbN.append(", isRecommendedCard=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
