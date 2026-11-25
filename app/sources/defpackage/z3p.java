package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z3p {
    public final long a;
    public final String b;
    public final String c;

    public z3p(long j, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z3p)) {
            return false;
        }
        z3p z3pVar = (z3p) obj;
        return v30.b(this.a, z3pVar.a) && Intrinsics.f(this.b, z3pVar.b) && Intrinsics.f(this.c, z3pVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        String strD = v30.d(this.a);
        String strV = eg4.V(this.b);
        return u.p(rr4.w("ParentTrail(id=", strD, ", slug=", strV, ", name="), sm30.H(this.c), ")");
    }
}
