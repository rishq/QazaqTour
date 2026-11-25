package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ora {
    public final long a;
    public final long b;
    public final long c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public ora(long j, long j2, long j3, String str, String str2, String str3, String str4) {
        d6e.y(str, str2, str3);
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ora)) {
            return false;
        }
        ora oraVar = (ora) obj;
        return this.a == oraVar.a && this.b == oraVar.b && this.c == oraVar.c && Intrinsics.f(this.d, oraVar.d) && Intrinsics.f(this.e, oraVar.e) && Intrinsics.f(this.f, oraVar.f) && Intrinsics.f(this.g, oraVar.g);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(fbu.a(u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
        String str = this.g;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityWelcomeToParkViews(localId=", ", parkCanonicalId=");
        sbP.append(this.b);
        u.B(this.c, ", viewedOnMillis=", ", name=", sbP);
        rr4.B(sbP, this.d, ", welcomeTitle=", this.e, ", welcomeSubTitle=");
        return rr4.r(sbP, this.f, ", assetName=", this.g, ")");
    }
}
