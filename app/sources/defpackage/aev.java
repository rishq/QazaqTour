package defpackage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Laev;", "Lw7l;", "Liev;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class aev extends w7l {
    public final boolean c;
    public final lgl d;
    public final xig e;
    public final boolean f;
    public final boolean g;
    public final put h;
    public final Function0 i;

    public aev(boolean z, lgl lglVar, lut lutVar, boolean z2, boolean z3, put putVar, Function0 function0) {
        this.c = z;
        this.d = lglVar;
        this.e = lutVar;
        this.f = z2;
        this.g = z3;
        this.h = putVar;
        this.i = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || aev.class != obj.getClass()) {
            return false;
        }
        aev aevVar = (aev) obj;
        return this.c == aevVar.c && Intrinsics.f(this.d, aevVar.d) && Intrinsics.f(this.e, aevVar.e) && this.f == aevVar.f && this.g == aevVar.g && Intrinsics.f(this.h, aevVar.h) && this.i == aevVar.i;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.c) * 31;
        lgl lglVar = this.d;
        int iHashCode2 = (iHashCode + (lglVar != null ? lglVar.hashCode() : 0)) * 31;
        xig xigVar = this.e;
        int iB = jg3.b(jg3.b((iHashCode2 + (xigVar != null ? xigVar.hashCode() : 0)) * 31, 31, this.f), 31, this.g);
        put putVar = this.h;
        return this.i.hashCode() + ((iB + (putVar != null ? Integer.hashCode(putVar.a) : 0)) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        iev ievVar = new iev(this.d, this.e, this.f, this.g, null, this.h, this.i);
        ievVar.O = this.c;
        return ievVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "selectable";
        v52 v52Var = logVar.c;
        v52Var.c(Boolean.valueOf(this.c), "selected");
        v52Var.c(this.d, "interactionSource");
        v52Var.c(this.e, "indicationNodeFactory");
        v52Var.c(Boolean.valueOf(this.g), "enabled");
        v52Var.c(this.h, "role");
        v52Var.c(this.i, "onClick");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        iev ievVar = (iev) n7lVar;
        boolean z = ievVar.O;
        boolean z2 = this.c;
        if (z != z2) {
            ievVar.O = z2;
            cn3.a0(ievVar);
        }
        ievVar.q1(this.d, this.e, this.f, this.g, null, this.h, this.i);
    }
}
