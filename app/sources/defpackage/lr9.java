package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Llr9;", "Lw7l;", "Lpr9;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class lr9 extends w7l {
    public static final ij k = new ij((byte) 26);
    public final qr9 c;
    public final lbo d;
    public final boolean e;
    public final lgl f;
    public final boolean g;
    public final y3e h;
    public final y3e i;
    public final boolean j;

    public lr9(qr9 qr9Var, lbo lboVar, boolean z, lgl lglVar, boolean z2, y3e y3eVar, y3e y3eVar2, boolean z3) {
        this.c = qr9Var;
        this.d = lboVar;
        this.e = z;
        this.f = lglVar;
        this.g = z2;
        this.h = y3eVar;
        this.i = y3eVar2;
        this.j = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lr9.class != obj.getClass()) {
            return false;
        }
        lr9 lr9Var = (lr9) obj;
        return Intrinsics.f(this.c, lr9Var.c) && this.d == lr9Var.d && this.e == lr9Var.e && Intrinsics.f(this.f, lr9Var.f) && this.g == lr9Var.g && Intrinsics.f(this.h, lr9Var.h) && Intrinsics.f(this.i, lr9Var.i) && this.j == lr9Var.j;
    }

    public final int hashCode() {
        int iB = jg3.b((this.d.hashCode() + (this.c.hashCode() * 31)) * 31, 31, this.e);
        lgl lglVar = this.f;
        return Boolean.hashCode(this.j) + ((this.i.hashCode() + ((this.h.hashCode() + jg3.b((iB + (lglVar != null ? lglVar.hashCode() : 0)) * 31, 31, this.g)) * 31)) * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        ij ijVar = k;
        boolean z = this.e;
        lgl lglVar = this.f;
        lbo lboVar = this.d;
        pr9 pr9Var = new pr9(ijVar, z, lglVar, lboVar);
        pr9Var.K = this.c;
        pr9Var.L = lboVar;
        pr9Var.M = this.g;
        pr9Var.N = this.h;
        pr9Var.O = this.i;
        pr9Var.P = this.j;
        return pr9Var;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("draggable");
        logVar.b().c(this.d, "orientation");
        logVar.b().c(Boolean.valueOf(this.e), "enabled");
        logVar.b().c(Boolean.valueOf(this.j), "reverseDirection");
        logVar.b().c(this.f, "interactionSource");
        logVar.b().c(Boolean.valueOf(this.g), "startDragImmediately");
        logVar.b().c(this.h, "onDragStarted");
        logVar.b().c(this.i, "onDragStopped");
        logVar.b().c(this.c, "state");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        boolean z;
        boolean z2;
        pr9 pr9Var = (pr9) n7lVar;
        qr9 qr9Var = pr9Var.K;
        qr9 qr9Var2 = this.c;
        if (Intrinsics.f(qr9Var, qr9Var2)) {
            z = false;
        } else {
            pr9Var.K = qr9Var2;
            z = true;
        }
        lbo lboVar = pr9Var.L;
        lbo lboVar2 = this.d;
        if (lboVar != lboVar2) {
            pr9Var.L = lboVar2;
            z = true;
        }
        boolean z3 = pr9Var.P;
        boolean z4 = this.j;
        if (z3 != z4) {
            pr9Var.P = z4;
            z2 = true;
        } else {
            z2 = z;
        }
        pr9Var.N = this.h;
        pr9Var.O = this.i;
        pr9Var.M = this.g;
        pr9Var.z1(k, this.e, this.f, lboVar2, z2);
    }
}
