package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lpzu;", "Lw7l;", "Lnyu;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class pzu extends w7l {
    public final zyu c;
    public final boolean d;

    public pzu(zyu zyuVar, boolean z) {
        this.c = zyuVar;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pzu)) {
            return false;
        }
        pzu pzuVar = (pzu) obj;
        return Intrinsics.f(this.c, pzuVar.c) && this.d == pzuVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.b(this.c.hashCode() * 31, 31, false);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new nyu(this.c, this.d);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("scroll");
        logVar.b().c(this.c, "state");
        logVar.b().c(Boolean.FALSE, "reverseScrolling");
        logVar.b().c(Boolean.valueOf(this.d), "isVertical");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        nyu nyuVar = (nyu) n7lVar;
        nyuVar.c1(this.c);
        nyuVar.d1(this.d);
    }
}
