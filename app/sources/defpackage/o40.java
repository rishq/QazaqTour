package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o40 {
    public final long a;
    public final long b;
    public final l40 c;
    public final m40 d;
    public final k40 e;

    public o40(long j, long j2, l40 l40Var, m40 m40Var, k40 k40Var) {
        this.a = j;
        this.b = j2;
        this.c = l40Var;
        this.d = m40Var;
        this.e = k40Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o40)) {
            return false;
        }
        o40 o40Var = (o40) obj;
        return this.a == o40Var.a && this.b == o40Var.b && this.c.equals(o40Var.c) && this.d.equals(o40Var.d) && Intrinsics.f(this.e, o40Var.e);
    }

    public final int hashCode() {
        int iB = u.b(u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c.a), 31, this.d.a);
        k40 k40Var = this.e;
        return iB + (k40Var == null ? 0 : k40Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Photo(localId=", d6e.j(this.a, "PhotoRowId(id=", ")"), ", remoteId=", d6e.j(this.b, "PhotoRemoteId(id=", ")"), ", mapLocalId=");
        sbW.append(this.c);
        sbW.append(", mapRemoteId=");
        sbW.append(this.d);
        sbW.append(", location=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
