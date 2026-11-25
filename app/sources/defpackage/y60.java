package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y60 {
    public static final y60 e = new y60(0, 0, new x60(null, null), 0);
    public final long a;
    public final long b;
    public final x60 c;
    public final long d;

    public y60(long j, long j2, x60 x60Var, long j3) {
        this.a = j;
        this.b = j2;
        this.c = x60Var;
        this.d = j3;
    }

    public static y60 a(y60 y60Var, long j, long j2, int i) {
        long j3 = y60Var.a;
        if ((i & 2) != 0) {
            j = y60Var.b;
        }
        long j4 = j;
        x60 x60Var = y60Var.c;
        if ((i & 8) != 0) {
            j2 = y60Var.d;
        }
        y60Var.getClass();
        x60Var.getClass();
        return new y60(j3, j4, x60Var, j2);
    }

    public final long b() {
        return this.b;
    }

    public final long c() {
        return this.a;
    }

    public final long d() {
        return this.d;
    }

    public final x60 e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y60) {
            y60 y60Var = (y60) obj;
            if (this.a == y60Var.a && v30.b(this.b, y60Var.b) && Intrinsics.f(this.c, y60Var.c) && r30.b(this.d, y60Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + ((this.c.hashCode() + u.b(Long.hashCode(this.a) * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        String strJ = d6e.j(this.a, "RowId(id=", ")");
        String strD = v30.d(this.b);
        String strC = r30.c(this.d);
        StringBuilder sbW = rr4.w("Identity(localId=", strJ, ", canonicalId=", strD, ", searchIdentifiers=");
        sbW.append(this.c);
        sbW.append(", mapId=");
        sbW.append(strC);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ y60(long j, x60 x60Var, long j2) {
        this(0L, j, x60Var, j2);
    }
}
