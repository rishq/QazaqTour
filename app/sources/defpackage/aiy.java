package defpackage;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Laiy;", "Lw7l;", "Ldiy;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class aiy extends w7l {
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
    public final e05 m;
    public final Function1 n;

    public aiy(vf1 vf1Var, ioy ioyVar, fqd fqdVar, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function2, e05 e05Var, Function1 function3) {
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
        this.m = e05Var;
        this.n = function3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aiy)) {
            return false;
        }
        aiy aiyVar = (aiy) obj;
        return Intrinsics.f(this.m, aiyVar.m) && Intrinsics.f(this.c, aiyVar.c) && Intrinsics.f(this.d, aiyVar.d) && Intrinsics.f(this.k, aiyVar.k) && Intrinsics.f(this.e, aiyVar.e) && this.f == aiyVar.f && this.n == aiyVar.n && this.g == aiyVar.g && this.h == aiyVar.h && this.i == aiyVar.i && this.j == aiyVar.j && this.l == aiyVar.l;
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + jwo.b(this.d, this.c.hashCode() * 31, 31)) * 31;
        Function1 function1 = this.f;
        int iB = (((jg3.b(d6e.a(this.g, (iHashCode + (function1 != null ? function1.hashCode() : 0)) * 31, 31), 31, this.h) + this.i) * 31) + this.j) * 31;
        List list = this.k;
        int iHashCode2 = (iB + (list != null ? list.hashCode() : 0)) * 31;
        Function1 function2 = this.l;
        int iHashCode3 = (iHashCode2 + (function2 != null ? function2.hashCode() : 0)) * 961;
        e05 e05Var = this.m;
        int iHashCode4 = (iHashCode3 + (e05Var != null ? e05Var.hashCode() : 0)) * 31;
        Function1 function3 = this.n;
        return iHashCode4 + (function3 != null ? function3.hashCode() : 0);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new diy(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, null, this.m, this.n);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        boolean z;
        diy diyVar = (diy) n7lVar;
        e05 e05Var = diyVar.A;
        e05 e05Var2 = this.m;
        boolean zF = Intrinsics.f(e05Var2, e05Var);
        diyVar.A = e05Var2;
        if (zF) {
            ioy ioyVar = diyVar.q;
            ioy ioyVar2 = this.d;
            if (ioyVar2 == ioyVar) {
                ioyVar2.getClass();
            } else if (!ioyVar2.a.b(ioyVar.a)) {
                z = true;
            }
            z = false;
        } else {
            z = true;
        }
        diyVar.c1(z, diyVar.h1(this.c), diyVar.g1(this.d, this.k, this.j, this.i, this.h, this.e, this.g), diyVar.f1(this.f, this.l, null, this.n));
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
    }
}
