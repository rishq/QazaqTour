package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lqly;", "Lw7l;", "Lrly;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class qly extends w7l {
    public final ioy c;

    public qly(ioy ioyVar) {
        this.c = ioyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qly)) {
            return false;
        }
        return Intrinsics.f(this.c, ((qly) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new rly(this.c);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "textFieldMinSize";
        logVar.c.c(this.c, "style");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        rly rlyVar = (rly) n7lVar;
        rlyVar.getClass();
        ioy ioyVarE = koy.e(this.c, ln1.y0(rlyVar).A);
        rlyVar.c1(ioyVarE, (fqd) yg8.u(rlyVar, lm5.k));
        ply plyVar = rlyVar.r;
        if (plyVar == null) {
            throw d6e.x("Min size state is not set.");
        }
        ply.a(plyVar, null, null, ioyVarE, 23);
        a930.H(rlyVar);
    }
}
