package defpackage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lsoa;", "Lw7l;", "Lhpa;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class soa extends w7l {
    public final pp00 c;
    public final cp00 d;
    public final cp00 e;
    public final cp00 f;
    public final ipa g;
    public final w1b h;
    public final Function0 i;
    public final toa j;

    public soa(pp00 pp00Var, cp00 cp00Var, cp00 cp00Var2, cp00 cp00Var3, ipa ipaVar, w1b w1bVar, Function0 function0, toa toaVar) {
        this.c = pp00Var;
        this.d = cp00Var;
        this.e = cp00Var2;
        this.f = cp00Var3;
        this.g = ipaVar;
        this.h = w1bVar;
        this.i = function0;
        this.j = toaVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof soa)) {
            return false;
        }
        soa soaVar = (soa) obj;
        return Intrinsics.f(soaVar.c, this.c) && Intrinsics.f(soaVar.d, this.d) && Intrinsics.f(soaVar.e, this.e) && Intrinsics.f(soaVar.f, this.f) && soaVar.g.equals(this.g) && Intrinsics.f(soaVar.h, this.h) && soaVar.i == this.i && Intrinsics.f(soaVar.j, this.j);
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        cp00 cp00Var = this.d;
        int iHashCode2 = (iHashCode + (cp00Var != null ? cp00Var.hashCode() : 0)) * 31;
        cp00 cp00Var2 = this.e;
        int iHashCode3 = (iHashCode2 + (cp00Var2 != null ? cp00Var2.hashCode() : 0)) * 31;
        cp00 cp00Var3 = this.f;
        return this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((iHashCode3 + (cp00Var3 != null ? cp00Var3.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new hpa(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("enterExitTransition");
        logVar.b().c(this.c, "transition");
        logVar.b().c(this.d, "sizeAnimation");
        logVar.b().c(this.e, "offsetAnimation");
        logVar.b().c(this.f, "slideAnimation");
        logVar.b().c(this.g, "enter");
        logVar.b().c(this.h, "exit");
        logVar.b().c(this.j, "graphicsLayerBlock");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        hpa hpaVar = (hpa) n7lVar;
        hpaVar.q = this.c;
        hpaVar.r = this.d;
        hpaVar.s = this.e;
        hpaVar.t = this.f;
        hpaVar.u = this.g;
        hpaVar.v = this.h;
        hpaVar.w = this.i;
        hpaVar.x = this.j;
    }
}
