package defpackage;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lg0i;", "Lw7l;", "Lj0i;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class g0i extends w7l {
    public final Function0 c;
    public final d0i d;
    public final lbo e;
    public final boolean f;

    public g0i(Function0 function0, d0i d0iVar, lbo lboVar, boolean z) {
        this.c = function0;
        this.d = d0iVar;
        this.e = lboVar;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0i)) {
            return false;
        }
        g0i g0iVar = (g0i) obj;
        return this.c == g0iVar.c && Intrinsics.f(this.d, g0iVar.d) && this.e == g0iVar.e && this.f == g0iVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + jg3.b((this.e.hashCode() + ((this.d.hashCode() + (this.c.hashCode() * 31)) * 31)) * 31, 31, this.f);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new j0i(this.c, this.d, this.e, this.f);
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        j0i j0iVar = (j0i) n7lVar;
        j0iVar.p = this.c;
        j0iVar.q = this.d;
        lbo lboVar = j0iVar.r;
        lbo lboVar2 = this.e;
        if (lboVar != lboVar2) {
            j0iVar.r = lboVar2;
            cn3.a0(j0iVar);
        }
        boolean z = j0iVar.s;
        boolean z2 = this.f;
        if (z == z2) {
            return;
        }
        j0iVar.s = z2;
        j0iVar.c1();
        cn3.a0(j0iVar);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
    }
}
