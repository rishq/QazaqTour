package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p32 implements w32 {
    public final long a;
    public final b40.c b;
    public final b40.a c;

    public p32(long j, b40.c cVar, b40.a aVar) {
        this.a = j;
        this.b = cVar;
        this.c = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p32)) {
            return false;
        }
        p32 p32Var = (p32) obj;
        return v30.b(this.a, p32Var.a) && Intrinsics.f(this.b, p32Var.b) && Intrinsics.f(this.c, p32Var.c);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        b40.c cVar = this.b;
        int iM33hashCodeimpl = (iHashCode + (cVar == null ? 0 : b40.c.m33hashCodeimpl(cVar.m35unboximpl()))) * 31;
        b40.a aVar = this.c;
        return iM33hashCodeimpl + (aVar != null ? b40.a.m26hashCodeimpl(aVar.m28unboximpl()) : 0);
    }

    public final String toString() {
        return "ClickedDownloadIcon(trailId=" + v30.d(this.a) + ", mapLocalId=" + this.b + ", mapCanonicalId=" + this.c + ")";
    }
}
