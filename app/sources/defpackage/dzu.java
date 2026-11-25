package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ldzu;", "Lw7l;", "Lnzu;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class dzu extends w7l {
    public final ozu c;
    public final lbo d;
    public final boolean e;
    public final boolean f;
    public final nbd g;
    public final lgl h;

    public dzu(ozu ozuVar, lbo lboVar, boolean z, boolean z2, nbd nbdVar, lgl lglVar) {
        this.c = ozuVar;
        this.d = lboVar;
        this.e = z;
        this.f = z2;
        this.g = nbdVar;
        this.h = lglVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dzu)) {
            return false;
        }
        dzu dzuVar = (dzu) obj;
        return Intrinsics.f(this.c, dzuVar.c) && this.d == dzuVar.d && this.e == dzuVar.e && this.f == dzuVar.f && Intrinsics.f(this.g, dzuVar.g) && Intrinsics.f(this.h, dzuVar.h);
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b((this.d.hashCode() + (this.c.hashCode() * 31)) * 961, 31, this.e), 31, this.f);
        nbd nbdVar = this.g;
        int iHashCode = (iB + (nbdVar != null ? nbdVar.hashCode() : 0)) * 31;
        lgl lglVar = this.h;
        return (iHashCode + (lglVar != null ? lglVar.hashCode() : 0)) * 31;
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new nzu(null, null, this.g, this.h, this.d, this.c, this.e, this.f);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("scrollable");
        logVar.b().c(this.d, "orientation");
        logVar.b().c(this.c, "state");
        logVar.b().c(null, "overscrollEffect");
        logVar.b().c(Boolean.valueOf(this.e), "enabled");
        logVar.b().c(Boolean.valueOf(this.f), "reverseDirection");
        logVar.b().c(this.g, "flingBehavior");
        logVar.b().c(this.h, "interactionSource");
        logVar.b().c(null, "bringIntoViewSpec");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        ((nzu) n7lVar).A1(null, null, this.g, this.h, this.d, this.c, this.e, this.f);
    }
}
