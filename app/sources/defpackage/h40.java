package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h40 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final g40 e;
    public final boolean f;
    public final boolean g;

    public h40(long j, long j2, String str, String str2, g40 g40Var) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = g40Var;
        this.f = j2 != 0;
        this.g = j != 0;
    }

    public static h40 a(h40 h40Var, long j) {
        long j2 = h40Var.b;
        String str = h40Var.c;
        String str2 = h40Var.d;
        g40 g40Var = h40Var.e;
        h40Var.getClass();
        return new h40(j, j2, str, str2, g40Var);
    }

    public final long b() {
        return this.a;
    }

    public final long c() {
        return this.b;
    }

    public final String d() {
        return this.d;
    }

    public final g40 e() {
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h40)) {
            return false;
        }
        h40 h40Var = (h40) obj;
        if (!r30.b(this.a, h40Var.a) || !f40.a(this.b, h40Var.b) || !Intrinsics.f(this.c, h40Var.c)) {
            return false;
        }
        String str = h40Var.d;
        String str2 = this.d;
        if (str2 == null) {
            if (str == null) {
                zEquals = true;
            } else {
                zEquals = false;
            }
        } else if (str == null) {
            zEquals = false;
        } else {
            zEquals = str2.equals(str);
        }
        return zEquals && Intrinsics.f(this.e, h40Var.e);
    }

    public final int hashCode() {
        int iB = u.b(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + iB) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        g40 g40Var = this.e;
        return iHashCode2 + (g40Var != null ? Long.hashCode(g40Var.a) : 0);
    }

    public final String toString() {
        String strC = r30.c(this.a);
        String strB = f40.b(this.b);
        String strB2 = d6e.B("ClientUniqueId(id=", this.c, ")");
        String str = this.d;
        String strB3 = str == null ? "null" : d6e.B("MapSlug(value=", str, ")");
        StringBuilder sbW = rr4.w("Identity(canonicalId=", strC, ", localId=", strB, ", clientUniqueId=");
        rr4.B(sbW, strB2, ", mapSlug=", strB3, ", trailRemoteId=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
