package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wa8 {
    public final long a;
    public final long b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final boolean h;

    public wa8(long j, long j2, int i, String str, String str2, String str3, String str4, boolean z) {
        d6e.z(str, str2, str3, str4);
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wa8)) {
            return false;
        }
        wa8 wa8Var = (wa8) obj;
        return this.a == wa8Var.a && this.b == wa8Var.b && this.c == wa8Var.c && Intrinsics.f(this.d, wa8Var.d) && Intrinsics.f(this.e, wa8Var.e) && Intrinsics.f(this.f, wa8Var.f) && Intrinsics.f(this.g, wa8Var.g) && this.h == wa8Var.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + fbu.a(fbu.a(fbu.a(fbu.a(d6e.a(this.c, u.b(Long.hashCode(this.a) * 31, 31, this.b), 31), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityTrailMetadata(_metadataId=", ", canonicalTrailId=");
        sbP.append(this.b);
        sbP.append(", detailLevel=");
        sbP.append(this.c);
        rr4.B(sbP, ", createdAt=", this.d, ", retrievedAt=", this.e);
        rr4.B(sbP, ", updatedAt=", this.f, ", status=", this.g);
        return coi.m(sbP, ", hideSummary=", this.h, ")");
    }
}
