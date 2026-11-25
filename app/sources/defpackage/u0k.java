package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u0k {
    public final long a;
    public final long b;
    public final String c;
    public final t0k d;
    public final float e;
    public final Long f;

    public u0k(long j, long j2, String str, t0k t0kVar, float f, Long l) {
        str.getClass();
        t0kVar.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = t0kVar;
        this.e = f;
        this.f = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0k)) {
            return false;
        }
        u0k u0kVar = (u0k) obj;
        return this.a == u0kVar.a && this.b == u0kVar.b && Intrinsics.f(this.c, u0kVar.c) && this.d == u0kVar.d && Float.compare(this.e, u0kVar.e) == 0 && Intrinsics.f(this.f, u0kVar.f);
    }

    public final int hashCode() {
        int iB = h18.b((this.d.hashCode() + fbu.a(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31, this.e, 31);
        Long l = this.f;
        return iB + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "MapLayerDownloadBundle(localId=", ", mapLayerDownloadId=");
        jg3.j(this.b, ", mapBundleKey=", this.c, sbP);
        sbP.append(", status=");
        sbP.append(this.d);
        sbP.append(", completionFraction=");
        sbP.append(this.e);
        sbP.append(", size=");
        sbP.append(this.f);
        sbP.append(")");
        return sbP.toString();
    }
}
