package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c50 {
    public final long a;
    public final b50 b;
    public final long c;
    public final String d;
    public final String e;
    public final String f;

    public c50(long j, b50 b50Var, long j2, String str, String str2, String str3) {
        this.a = j;
        this.b = b50Var;
        this.c = j2;
        this.d = str;
        this.e = str2;
        this.f = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c50)) {
            return false;
        }
        c50 c50Var = (c50) obj;
        return this.a == c50Var.a && Intrinsics.f(this.b, c50Var.b) && this.c == c50Var.c && this.d.equals(c50Var.d) && this.e.equals(c50Var.e) && this.f.equals(c50Var.f);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        b50 b50Var = this.b;
        return this.f.hashCode() + fbu.a(fbu.a(u.b((iHashCode + (b50Var == null ? 0 : b50Var.hashCode())) * 31, 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        String strJ = d6e.j(this.a, "UserRowId(id=", ")");
        String strJ2 = d6e.j(this.c, "UserRemoteId(id=", ")");
        String strB = d6e.B("UserFirstName(value=", this.d, ")");
        String strB2 = d6e.B("UserLastName(value=", this.e, ")");
        String strB3 = d6e.B("UserSlug(value=", this.f, ")");
        StringBuilder sb = new StringBuilder("User(localId=");
        sb.append(strJ);
        sb.append(", profilePhoto=");
        sb.append(this.b);
        sb.append(", remoteId=");
        rr4.B(sb, strJ2, ", firstName=", strB, ", lastName=");
        return rr4.r(sb, strB2, ", userSlug=", strB3, ")");
    }
}
