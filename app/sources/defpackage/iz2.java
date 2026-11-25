package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class iz2 {
    public static final hz2 Companion = new hz2();
    public final String a;
    public final nm2 b;
    public final String c;
    public final long d;
    public final String e;
    public final long f;

    public /* synthetic */ iz2(int i, String str, nm2 nm2Var, String str2, ovy ovyVar, String str3, er10 er10Var) {
        if (63 != (i & 63)) {
            waj.j0(i, 63, gz2.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = nm2Var;
        this.c = str2;
        this.d = ovyVar.b;
        this.e = str3;
        this.f = er10Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof iz2) {
            iz2 iz2Var = (iz2) obj;
            return Intrinsics.f(this.a, iz2Var.a) && Intrinsics.f(this.b, iz2Var.b) && Intrinsics.f(this.c, iz2Var.c) && this.d == iz2Var.d && Intrinsics.f(this.e, iz2Var.e) && this.f == iz2Var.f;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        nm2 nm2Var = this.b;
        return Long.hashCode(this.f) + fbu.a(u.b(fbu.a((iHashCode + (nm2Var != null ? nm2Var.hashCode() : 0)) * 31, 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        String strA = br10.a(this.c);
        String strA2 = ovy.a(this.d);
        String strA3 = dpv.a(this.e);
        String strA4 = er10.a(this.f);
        StringBuilder sb = new StringBuilder("BackupUserAuth(authToken=");
        sb.append(this.a);
        sb.append(", authMethod=");
        sb.append(this.b);
        sb.append(", identityServiceAuthToken=");
        rr4.B(sb, strA, ", identityServiceAuthTokenExpiry=", strA2, ", identityServiceRefreshToken=");
        return rr4.r(sb, strA3, ", userRemoteId=", strA4, ")");
    }

    public iz2(String str, nm2 nm2Var, String str2, long j, String str3, long j2) {
        this.a = str;
        this.b = nm2Var;
        this.c = str2;
        this.d = j;
        this.e = str3;
        this.f = j2;
    }
}
