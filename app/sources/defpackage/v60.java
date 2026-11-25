package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v60 {
    public final long a;
    public final long b;
    public final u60 c;

    public v60(long j, long j2, u60 u60Var) {
        this.a = j;
        this.b = j2;
        this.c = u60Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v60)) {
            return false;
        }
        v60 v60Var = (v60) obj;
        return this.a == v60Var.a && this.b == v60Var.b && Intrinsics.f(this.c, v60Var.c);
    }

    public final int hashCode() {
        int iB = u.b(Long.hashCode(this.a) * 31, 31, this.b);
        u60 u60Var = this.c;
        return iB + (u60Var == null ? 0 : Long.hashCode(u60Var.a));
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Expiration(timeCreated=", d6e.j(this.a, "ExpirationTimeCreated(created=", ")"), ", timeUpdated=", d6e.j(this.b, "ExpirationTimeUpdated(updated=", ")"), ", expiryInSeconds=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
