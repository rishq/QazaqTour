package defpackage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lwr00;", "Lw7l;", "Lxr00;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class wr00 extends w7l {
    public final bxy c;
    public final lgl d;
    public final xig e;
    public final boolean f;
    public final put g;
    public final Function0 h;

    public wr00(bxy bxyVar, lgl lglVar, lut lutVar, boolean z, put putVar, Function0 function0) {
        this.c = bxyVar;
        this.d = lglVar;
        this.e = lutVar;
        this.f = z;
        this.g = putVar;
        this.h = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wr00.class != obj.getClass()) {
            return false;
        }
        wr00 wr00Var = (wr00) obj;
        return this.c == wr00Var.c && Intrinsics.f(this.d, wr00Var.d) && Intrinsics.f(this.e, wr00Var.e) && this.f == wr00Var.f && this.g.equals(wr00Var.g) && this.h == wr00Var.h;
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        lgl lglVar = this.d;
        int iHashCode2 = (iHashCode + (lglVar != null ? lglVar.hashCode() : 0)) * 31;
        xig xigVar = this.e;
        return this.h.hashCode() + d6e.a(this.g.a, jg3.b(jg3.b((iHashCode2 + (xigVar != null ? xigVar.hashCode() : 0)) * 31, 31, false), 31, this.f), 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        xr00 xr00Var = new xr00(this.d, this.e, false, this.f, null, this.g, this.h);
        xr00Var.O = this.c;
        return xr00Var;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "triStateToggleable";
        v52 v52Var = logVar.c;
        v52Var.c(this.c, "state");
        v52Var.c(this.d, "interactionSource");
        v52Var.c(this.e, "indicationNodeFactory");
        v52Var.c(Boolean.valueOf(this.f), "enabled");
        v52Var.c(this.g, "role");
        v52Var.c(this.h, "onClick");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        xr00 xr00Var = (xr00) n7lVar;
        bxy bxyVar = xr00Var.O;
        bxy bxyVar2 = this.c;
        if (bxyVar != bxyVar2) {
            xr00Var.O = bxyVar2;
            cn3.a0(xr00Var);
        }
        xr00Var.q1(this.d, this.e, false, this.f, null, this.g, this.h);
    }
}
