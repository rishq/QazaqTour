package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcnf;", "Lw7l;", "Lenf;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class cnf extends w7l {
    public final ioy c;
    public final byte d;
    public final int e;

    /* JADX WARN: Multi-variable type inference failed */
    public cnf(ioy ioyVar, int i, int i2) {
        this.c = ioyVar;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cnf)) {
            return false;
        }
        cnf cnfVar = (cnf) obj;
        return Intrinsics.f(this.c, cnfVar.c) && this.d == cnfVar.d && this.e == cnfVar.e;
    }

    public final int hashCode() {
        return (((this.c.hashCode() * 31) + this.d) * 31) + this.e;
    }

    @Override // defpackage.w7l
    public final n7l k() {
        enf enfVar = new enf();
        enfVar.p = this.c;
        enfVar.q = this.d;
        enfVar.r = this.e;
        enfVar.t = -1;
        enfVar.u = -1;
        return enfVar;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.a = "heightInLines";
        v52 v52Var = logVar.c;
        v52Var.c(Integer.valueOf(this.d), "minLines");
        v52Var.c(Integer.valueOf(this.e), "maxLines");
        v52Var.c(this.c, "textStyle");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        enf enfVar = (enf) n7lVar;
        ioy ioyVar = enfVar.p;
        ioy ioyVar2 = this.c;
        boolean zF = Intrinsics.f(ioyVar, ioyVar2);
        byte b = this.d;
        int i = this.e;
        if (zF && enfVar.q == b && enfVar.r == i) {
            return;
        }
        enfVar.p = ioyVar2;
        enfVar.q = b;
        enfVar.r = i;
        enfVar.v = koy.e(ioyVar2, ln1.y0(enfVar).A);
        enfVar.s = true;
        a930.H(enfVar);
    }
}
