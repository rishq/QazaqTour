package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s8p implements v8p {
    public final long a;
    public final b40.c b;
    public final b40.a c;

    public s8p(long j, b40.c cVar, b40.a aVar) {
        this.a = j;
        this.b = cVar;
        this.c = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s8p)) {
            return false;
        }
        s8p s8pVar = (s8p) obj;
        return v30.b(this.a, s8pVar.a) && Intrinsics.f(this.b, s8pVar.b) && Intrinsics.f(this.c, s8pVar.c);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        b40.c cVar = this.b;
        int iM33hashCodeimpl = (iHashCode + (cVar == null ? 0 : b40.c.m33hashCodeimpl(cVar.m35unboximpl()))) * 31;
        b40.a aVar = this.c;
        return iM33hashCodeimpl + (aVar != null ? b40.a.m26hashCodeimpl(aVar.m28unboximpl()) : 0);
    }

    public final String toString() {
        return "ShowMapDownloadDialog(trailId=" + v30.d(this.a) + ", mapLocalId=" + this.b + ", mapCanonicalId=" + this.c + ")";
    }
}
