package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r8b implements t8b {
    public final yd0 a;
    public final long b;
    public final ce0 c;
    public final Integer d;
    public final boolean e;

    public r8b(yd0 yd0Var, long j, ce0 ce0Var, Integer num, boolean z) {
        yd0Var.getClass();
        ce0Var.getClass();
        this.a = yd0Var;
        this.b = j;
        this.c = ce0Var;
        this.d = num;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r8b)) {
            return false;
        }
        r8b r8bVar = (r8b) obj;
        return this.a == r8bVar.a && this.b == r8bVar.b && this.c == r8bVar.c && Intrinsics.f(this.d, r8bVar.d) && this.e == r8bVar.e;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + u.b(this.a.hashCode() * 31, 31, this.b)) * 31;
        Integer num = this.d;
        return Boolean.hashCode(this.e) + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Clicked(action=");
        sb.append(this.a);
        sb.append(", cardId=");
        sb.append(this.b);
        sb.append(", cardType=");
        sb.append(this.c);
        sb.append(", position=");
        sb.append(this.d);
        return coi.m(sb, ", isRecommendedCard=", this.e, ")");
    }
}
