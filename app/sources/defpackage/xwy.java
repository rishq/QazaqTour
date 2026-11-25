package defpackage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lxwy;", "Lw7l;", "Laxy;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class xwy extends w7l {
    public final boolean c;
    public final lgl d;
    public final xig e;
    public final boolean f;
    public final boolean g;
    public final put h;
    public final Function1 i;

    public xwy(boolean z, lgl lglVar, xig xigVar, boolean z2, boolean z3, put putVar, Function1 function1) {
        this.c = z;
        this.d = lglVar;
        this.e = xigVar;
        this.f = z2;
        this.g = z3;
        this.h = putVar;
        this.i = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xwy.class != obj.getClass()) {
            return false;
        }
        xwy xwyVar = (xwy) obj;
        return this.c == xwyVar.c && Intrinsics.f(this.d, xwyVar.d) && Intrinsics.f(this.e, xwyVar.e) && this.f == xwyVar.f && this.g == xwyVar.g && this.h.equals(xwyVar.h) && this.i == xwyVar.i;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.c) * 31;
        lgl lglVar = this.d;
        int iHashCode2 = (iHashCode + (lglVar != null ? lglVar.hashCode() : 0)) * 31;
        xig xigVar = this.e;
        return this.i.hashCode() + d6e.a(this.h.a, jg3.b(jg3.b((iHashCode2 + (xigVar != null ? xigVar.hashCode() : 0)) * 31, 31, this.f), 31, this.g), 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new axy(this.c, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "toggleable";
        v52 v52Var = logVar.c;
        v52Var.c(logVar.b, "value");
        v52Var.c(this.d, "interactionSource");
        v52Var.c(this.e, "indicationNodeFactory");
        v52Var.c(Boolean.valueOf(this.g), "enabled");
        v52Var.c(this.h, "role");
        v52Var.c(this.i, "onValueChange");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        axy axyVar = (axy) n7lVar;
        boolean z = axyVar.O;
        boolean z2 = this.c;
        if (z != z2) {
            axyVar.O = z2;
            cn3.a0(axyVar);
        }
        axyVar.P = this.i;
        axyVar.q1(this.d, this.e, this.f, this.g, null, this.h, axyVar.Q);
    }
}
