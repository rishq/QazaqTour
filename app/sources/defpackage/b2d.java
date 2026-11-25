package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b2d {
    public final a2d a;
    public final y1d b;
    public final z1d c;

    public b2d(a2d a2dVar, y1d y1dVar, z1d z1dVar) {
        this.a = a2dVar;
        this.b = y1dVar;
        this.c = z1dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b2d)) {
            return false;
        }
        b2d b2dVar = (b2d) obj;
        return Intrinsics.f(this.a, b2dVar.a) && Intrinsics.f(this.b, b2dVar.b) && Intrinsics.f(this.c, b2dVar.c);
    }

    public final int hashCode() {
        a2d a2dVar = this.a;
        int iHashCode = (a2dVar == null ? 0 : a2dVar.hashCode()) * 31;
        y1d y1dVar = this.b;
        int iHashCode2 = (iHashCode + (y1dVar == null ? 0 : y1dVar.hashCode())) * 31;
        z1d z1dVar = this.c;
        return iHashCode2 + (z1dVar != null ? z1dVar.a.hashCode() : 0);
    }

    public final String toString() {
        return "DownloadSourceResult(parkDownloadInfo=" + this.a + ", areaDownloadInfo=" + this.b + ", trailDownloadInfo=" + this.c + ")";
    }
}
