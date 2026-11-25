package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class lw20 {
    public static final kw20 Companion = new kw20();
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final Long e;

    public /* synthetic */ lw20(int i, long j, long j2, Long l, String str, String str2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, jw20.a.getDescriptor());
            throw null;
        }
        this.a = j;
        this.b = j2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = l;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lw20)) {
            return false;
        }
        lw20 lw20Var = (lw20) obj;
        return this.a == lw20Var.a && this.b == lw20Var.b && Intrinsics.f(this.c, lw20Var.c) && Intrinsics.f(this.d, lw20Var.d) && Intrinsics.f(this.e, lw20Var.e);
    }

    public final int hashCode() {
        int iB = u.b(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.e;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "WearSchemaMapIdentity(canonicalId=", ", localId=");
        jg3.j(this.b, ", clientUniqueId=", this.c, sbP);
        sbP.append(", mapSlug=");
        sbP.append(this.d);
        sbP.append(", trailRemoteId=");
        sbP.append(this.e);
        sbP.append(")");
        return sbP.toString();
    }

    public lw20(long j, long j2, String str, String str2, Long l) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = l;
    }
}
