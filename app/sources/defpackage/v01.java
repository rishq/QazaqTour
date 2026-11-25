package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002¨\u0006\u0004"}, d2 = {"Lv01;", "T", "Lw7l;", "Lq11;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class v01<T> extends w7l {
    public final e21 c;
    public final lbo d;
    public final boolean e;
    public final lgl f;
    public final nbd g;

    public v01(e21 e21Var, lbo lboVar, boolean z, lgl lglVar, nbd nbdVar) {
        this.c = e21Var;
        this.d = lboVar;
        this.e = z;
        this.f = lglVar;
        this.g = nbdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v01)) {
            return false;
        }
        v01 v01Var = (v01) obj;
        return Intrinsics.f(this.c, v01Var.c) && this.d == v01Var.d && this.e == v01Var.e && Intrinsics.f(this.f, v01Var.f) && Intrinsics.f(this.g, v01Var.g);
    }

    public final int hashCode() {
        int iB = jg3.b((this.d.hashCode() + (this.c.hashCode() * 31)) * 31, 961, this.e);
        lgl lglVar = this.f;
        int iHashCode = (iB + (lglVar != null ? lglVar.hashCode() : 0)) * 29791;
        nbd nbdVar = this.g;
        return iHashCode + (nbdVar != null ? nbdVar.hashCode() : 0);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        z9 z9Var = j62.a;
        boolean z = this.e;
        lgl lglVar = this.f;
        lbo lboVar = this.d;
        q11 q11Var = new q11(z9Var, z, lglVar, lboVar);
        q11Var.K = this.c;
        q11Var.L = lboVar;
        q11Var.M = this.g;
        return q11Var;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "anchoredDraggable";
        v52 v52Var = logVar.c;
        v52Var.c(this.c, "state");
        v52Var.c(this.d, "orientation");
        v52Var.c(Boolean.valueOf(this.e), "enabled");
        v52Var.c(null, "reverseDirection");
        v52Var.c(this.f, "interactionSource");
        v52Var.c(null, "startDragImmediately");
        v52Var.c(null, "overscrollEffect");
        v52Var.c(this.g, "flingBehavior");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        boolean z;
        boolean z2;
        q11 q11Var = (q11) n7lVar;
        nbd nbdVar = this.g;
        q11Var.M = nbdVar;
        e21 e21Var = q11Var.K;
        e21 e21Var2 = this.c;
        if (Intrinsics.f(e21Var, e21Var2)) {
            z = false;
        } else {
            q11Var.K = e21Var2;
            q11Var.C1(nbdVar);
            z = true;
        }
        lbo lboVar = q11Var.L;
        lbo lboVar2 = this.d;
        if (lboVar != lboVar2) {
            q11Var.L = lboVar2;
            z2 = true;
        } else {
            z2 = z;
        }
        q11Var.z1(q11Var.s, this.e, this.f, lboVar2, z2);
    }
}
