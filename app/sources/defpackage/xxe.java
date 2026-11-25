package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xxe {
    public final b40.a a;
    public final b40.c b;

    public xxe(b40.a aVar, b40.c cVar) {
        this.a = aVar;
        this.b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xxe)) {
            return false;
        }
        xxe xxeVar = (xxe) obj;
        return Intrinsics.f(this.a, xxeVar.a) && Intrinsics.f(this.b, xxeVar.b);
    }

    public final int hashCode() {
        b40.a aVar = this.a;
        int iM26hashCodeimpl = (aVar == null ? 0 : b40.a.m26hashCodeimpl(aVar.m28unboximpl())) * 31;
        b40.c cVar = this.b;
        return iM26hashCodeimpl + (cVar != null ? b40.c.m33hashCodeimpl(cVar.m35unboximpl()) : 0);
    }

    public final String toString() {
        return "QazaqTourMapCanonicalAndRowIds(canonicalId=" + this.a + ", rowId=" + this.b + ")";
    }
}
