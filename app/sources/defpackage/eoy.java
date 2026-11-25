package defpackage;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Leoy;", "Lw7l;", "Lhoy;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class eoy extends w7l {
    public final String c;
    public final ioy d;
    public final fqd e;
    public final int f;
    public final boolean g;
    public final int h;
    public final int i;
    public final e05 j;

    public eoy(String str, ioy ioyVar, fqd fqdVar, int i, boolean z, int i2, int i3, e05 e05Var) {
        this.c = str;
        this.d = ioyVar;
        this.e = fqdVar;
        this.f = i;
        this.g = z;
        this.h = i2;
        this.i = i3;
        this.j = e05Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eoy)) {
            return false;
        }
        eoy eoyVar = (eoy) obj;
        return Intrinsics.f(this.j, eoyVar.j) && Intrinsics.f(this.c, eoyVar.c) && Intrinsics.f(this.d, eoyVar.d) && Intrinsics.f(this.e, eoyVar.e) && this.f == eoyVar.f && this.g == eoyVar.g && this.h == eoyVar.h && this.i == eoyVar.i;
    }

    public final int hashCode() {
        int iB = (((jg3.b(d6e.a(this.f, (this.e.hashCode() + jwo.b(this.d, this.c.hashCode() * 31, 31)) * 31, 31), 31, this.g) + this.h) * 31) + this.i) * 31;
        e05 e05Var = this.j;
        return iB + (e05Var != null ? e05Var.hashCode() : 0);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        hoy hoyVar = new hoy();
        hoyVar.p = this.c;
        hoyVar.q = this.d;
        hoyVar.r = this.e;
        hoyVar.s = this.f;
        hoyVar.t = this.g;
        hoyVar.u = this.h;
        hoyVar.v = this.i;
        hoyVar.w = this.j;
        return hoyVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
        boolean z;
        hoy hoyVar = (hoy) n7lVar;
        e05 e05Var = hoyVar.w;
        e05 e05Var2 = this.j;
        boolean zF = Intrinsics.f(e05Var2, e05Var);
        hoyVar.w = e05Var2;
        boolean z2 = false;
        boolean z3 = true;
        ioy ioyVar = this.d;
        if (zF) {
            ioy ioyVar2 = hoyVar.q;
            if (ioyVar == ioyVar2) {
                ioyVar.getClass();
            } else if (!ioyVar.a.b(ioyVar2.a)) {
                z = true;
            }
            z = false;
        } else {
            z = true;
        }
        String str = hoyVar.p;
        String str2 = this.c;
        if (!Intrinsics.f(str, str2)) {
            hoyVar.p = str2;
            hoyVar.B = null;
            z2 = true;
        }
        boolean z4 = !hoyVar.q.c(ioyVar);
        hoyVar.q = ioyVar;
        int i = hoyVar.v;
        int i2 = this.i;
        if (i != i2) {
            hoyVar.v = i2;
            z4 = true;
        }
        int i3 = hoyVar.u;
        int i4 = this.h;
        if (i3 != i4) {
            hoyVar.u = i4;
            z4 = true;
        }
        boolean z5 = hoyVar.t;
        boolean z6 = this.g;
        if (z5 != z6) {
            hoyVar.t = z6;
            z4 = true;
        }
        fqd fqdVar = hoyVar.r;
        fqd fqdVar2 = this.e;
        if (!Intrinsics.f(fqdVar, fqdVar2)) {
            hoyVar.r = fqdVar2;
            z4 = true;
        }
        int i5 = hoyVar.s;
        int i6 = this.f;
        if (i5 == i6) {
            z3 = z4;
        } else {
            hoyVar.s = i6;
        }
        if (z || z2 || z3) {
            hoyVar.z = null;
        }
        if (z2 || z3) {
            hoyVar.c1().f(hoyVar.p, hoyVar.q, hoyVar.r, hoyVar.s, hoyVar.t, hoyVar.u, hoyVar.v);
        }
        if (hoyVar.o) {
            if (z2 || (z && hoyVar.A != null)) {
                cn3.a0(hoyVar);
            }
            if (z2 || z3) {
                a930.H(hoyVar);
                hzg.y(hoyVar);
            }
            if (z) {
                hzg.y(hoyVar);
            }
        }
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
    }
}
