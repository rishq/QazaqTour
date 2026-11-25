package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c1k {
    public final long a;
    public final long b;
    public final long c;
    public final String d;

    public c1k(long j, long j2, long j3, String str) {
        str.getClass();
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1k)) {
            return false;
        }
        c1k c1kVar = (c1k) obj;
        return this.a == c1kVar.a && this.b == c1kVar.b && this.c == c1kVar.c && Intrinsics.f(this.d, c1kVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "MapLayerDownloadMetadata(mapLocalId=", ", mapDownloadedTimestamp=");
        sbP.append(this.b);
        u.B(this.c, ", lastViewedTimestamp=", ", styleUID=", sbP);
        return u.p(sbP, this.d, ")");
    }
}
