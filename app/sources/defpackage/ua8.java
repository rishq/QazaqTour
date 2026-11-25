package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ua8 {
    public final long a;
    public final long b;
    public final String c;
    public final Long d;
    public final int e;

    public ua8(int i, long j, long j2, Long l, String str) {
        str.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = l;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ua8)) {
            return false;
        }
        ua8 ua8Var = (ua8) obj;
        return this.a == ua8Var.a && this.b == ua8Var.b && Intrinsics.f(this.c, ua8Var.c) && Intrinsics.f(this.d, ua8Var.d) && this.e == ua8Var.e;
    }

    public final int hashCode() {
        int iA = fbu.a(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        Long l = this.d;
        return Integer.hashCode(this.e) + ((iA + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityTrailChild(canonicalTrailId=", ", childCanonicalTrailId=");
        jg3.j(this.b, ", slug=", this.c, sbP);
        sbP.append(", verifiedMapId=");
        sbP.append(this.d);
        sbP.append(", position=");
        sbP.append(this.e);
        sbP.append(")");
        return sbP.toString();
    }
}
