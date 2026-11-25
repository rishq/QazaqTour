package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rjr implements vjr {
    public final long a;
    public final String b;
    public final long c;

    public rjr(long j, long j2, String str) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rjr)) {
            return false;
        }
        rjr rjrVar = (rjr) obj;
        return this.a == rjrVar.a && Intrinsics.f(this.b, rjrVar.b) && this.c == rjrVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return hza.c(this.c, ", mapLayerDownloadSizeBytes=", ")", rr4.s(this.a, "MapLayerDownloaded(mapLocalId=", ", mapLayerUid=", this.b));
    }
}
