package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xa8 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final int e;

    public xa8(String str, long j, long j2, String str2, int i) {
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xa8)) {
            return false;
        }
        xa8 xa8Var = (xa8) obj;
        return this.a == xa8Var.a && this.b == xa8Var.b && Intrinsics.f(this.c, xa8Var.c) && Intrinsics.f(this.d, xa8Var.d) && this.e == xa8Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + fbu.a(fbu.a(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityTrailParent(canonicalTrailId=", ", parentCanonicalTrailId=");
        jg3.j(this.b, ", name=", this.c, sbP);
        sbP.append(", slug=");
        sbP.append(this.d);
        sbP.append(", position=");
        sbP.append(this.e);
        sbP.append(")");
        return sbP.toString();
    }
}
