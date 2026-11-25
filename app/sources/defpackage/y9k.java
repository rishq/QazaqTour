package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y9k {
    public final long a;
    public final long b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final String f;

    public y9k(long j, long j2, String str, boolean z, boolean z2, String str2) {
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = z;
        this.e = z2;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y9k)) {
            return false;
        }
        y9k y9kVar = (y9k) obj;
        return this.a == y9kVar.a && this.b == y9kVar.b && Intrinsics.f(this.c, y9kVar.c) && this.d == y9kVar.d && this.e == y9kVar.e && Intrinsics.f(this.f, y9kVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + jg3.b(jg3.b(fbu.a(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "MapSearchData(localId=", ", remoteId=");
        jg3.j(this.b, ", name=", this.c, sbP);
        hza.k(", isRecording=", ", hasRoutes=", sbP, this.d, this.e);
        return u.q(sbP, ", location=", this.f, ")");
    }
}
