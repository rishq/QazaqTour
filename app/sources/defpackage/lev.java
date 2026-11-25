package defpackage;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Llev;", "Lw7l;", "Lmev;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class lev extends w7l {
    public final vf1 c;
    public final ioy d;
    public final fqd e;
    public final Function1 f;
    public final int g;
    public final boolean h;
    public final int i;
    public final int j;
    public final List k;
    public final Function1 l;
    public final ufv m;
    public final e05 n;

    public lev(vf1 vf1Var, ioy ioyVar, fqd fqdVar, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function2, ufv ufvVar, e05 e05Var) {
        this.c = vf1Var;
        this.d = ioyVar;
        this.e = fqdVar;
        this.f = function1;
        this.g = i;
        this.h = z;
        this.i = i2;
        this.j = i3;
        this.k = list;
        this.l = function2;
        this.m = ufvVar;
        this.n = e05Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lev)) {
            return false;
        }
        lev levVar = (lev) obj;
        return Intrinsics.f(this.n, levVar.n) && Intrinsics.f(this.c, levVar.c) && Intrinsics.f(this.d, levVar.d) && Intrinsics.f(this.k, levVar.k) && Intrinsics.f(this.e, levVar.e) && this.f == levVar.f && this.g == levVar.g && this.h == levVar.h && this.i == levVar.i && this.j == levVar.j && this.l == levVar.l && Intrinsics.f(this.m, levVar.m);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + jwo.b(this.d, this.c.hashCode() * 31, 31)) * 31;
        Function1 function1 = this.f;
        int iB = (((jg3.b(d6e.a(this.g, (iHashCode + (function1 != null ? function1.hashCode() : 0)) * 31, 31), 31, this.h) + this.i) * 31) + this.j) * 31;
        List list = this.k;
        int iHashCode2 = (iB + (list != null ? list.hashCode() : 0)) * 31;
        Function1 function2 = this.l;
        int iHashCode3 = (iHashCode2 + (function2 != null ? function2.hashCode() : 0)) * 31;
        ufv ufvVar = this.m;
        int iHashCode4 = (iHashCode3 + (ufvVar != null ? ufvVar.hashCode() : 0)) * 961;
        e05 e05Var = this.n;
        return iHashCode4 + (e05Var != null ? e05Var.hashCode() : 0);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new mev(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        boolean z;
        mev mevVar = (mev) n7lVar;
        diy diyVar = mevVar.s;
        e05 e05Var = diyVar.A;
        e05 e05Var2 = this.n;
        boolean zF = Intrinsics.f(e05Var2, e05Var);
        diyVar.A = e05Var2;
        ioy ioyVar = this.d;
        if (zF) {
            ioy ioyVar2 = diyVar.q;
            if (ioyVar == ioyVar2) {
                ioyVar.getClass();
            } else if (!ioyVar.a.b(ioyVar2.a)) {
                z = true;
            }
            z = false;
        } else {
            z = true;
        }
        boolean zH1 = diyVar.h1(this.c);
        boolean zG1 = mevVar.s.g1(ioyVar, this.k, this.j, this.i, this.h, this.e, this.g);
        Function1 function1 = this.f;
        Function1 function2 = this.l;
        ufv ufvVar = this.m;
        diyVar.c1(z, zH1, zG1, diyVar.f1(function1, function2, ufvVar, null));
        mevVar.r = ufvVar;
        a930.H(mevVar);
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
    }
}
