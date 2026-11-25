package defpackage;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lnj3;", "Lw7l;", "Loj3;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class nj3 extends w7l {
    public final zy c;
    public final boolean d;

    public nj3(zy zyVar, boolean z) {
        this.c = zyVar;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        nj3 nj3Var = obj instanceof nj3 ? (nj3) obj : null;
        return nj3Var != null && Intrinsics.f(this.c, nj3Var.c) && this.d == nj3Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + (this.c.hashCode() * 31);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        oj3 oj3Var = new oj3();
        oj3Var.p = this.c;
        oj3Var.q = this.d;
        return oj3Var;
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        Unit unit = Unit.a;
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        oj3 oj3Var = (oj3) n7lVar;
        oj3Var.p = this.c;
        oj3Var.q = this.d;
    }
}
