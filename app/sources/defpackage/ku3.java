package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ku3 {
    public final dny a;

    public ku3(dny dnyVar) {
        this.a = dnyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ku3)) {
            return false;
        }
        dny dnyVar = this.a;
        vf1 vf1Var = dnyVar.a;
        dny dnyVar2 = ((ku3) obj).a;
        return Intrinsics.f(vf1Var, dnyVar2.a) && dnyVar.b.c(dnyVar2.b) && Intrinsics.f(dnyVar.c, dnyVar2.c) && dnyVar.d == dnyVar2.d && dnyVar.e == dnyVar2.e && dnyVar.f == dnyVar2.f && Intrinsics.f(dnyVar.g, dnyVar2.g) && dnyVar.h == dnyVar2.h && dnyVar.i == dnyVar2.i && b96.b(dnyVar.j, dnyVar2.j);
    }

    public final int hashCode() {
        dny dnyVar = this.a;
        int iHashCode = dnyVar.a.hashCode() * 31;
        ioy ioyVar = dnyVar.b;
        nvw nvwVar = ioyVar.a;
        long j = nvwVar.b;
        soy[] soyVarArr = qoy.b;
        int iHashCode2 = Long.hashCode(j) * 31;
        grd grdVar = nvwVar.c;
        int i = (iHashCode2 + (grdVar != null ? grdVar.b : 0)) * 31;
        crd crdVar = nvwVar.d;
        int iHashCode3 = (i + (crdVar != null ? Integer.hashCode(crdVar.a) : 0)) * 31;
        drd drdVar = nvwVar.e;
        int iHashCode4 = (iHashCode3 + (drdVar != null ? Integer.hashCode(drdVar.a) : 0)) * 31;
        gqd gqdVar = nvwVar.f;
        int iHashCode5 = (iHashCode4 + (gqdVar != null ? gqdVar.hashCode() : 0)) * 31;
        String str = nvwVar.g;
        int iB = u.b((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, nvwVar.h);
        s73 s73Var = nvwVar.i;
        int iHashCode6 = (iB + (s73Var != null ? Float.hashCode(s73Var.a) : 0)) * 31;
        xly xlyVar = nvwVar.j;
        int iHashCode7 = (iHashCode6 + (xlyVar != null ? xlyVar.hashCode() : 0)) * 31;
        w7j w7jVar = nvwVar.k;
        int iHashCode8 = w7jVar != null ? w7jVar.b.hashCode() : 0;
        long j2 = nvwVar.l;
        int i2 = vz4.k;
        k610 k610Var = l610.c;
        int iHashCode9 = (ioyVar.b.hashCode() + ((u.b((iHashCode7 + iHashCode8) * 31, 31, j2) + 0) * 31)) * 31;
        xfq xfqVar = ioyVar.c;
        return Long.hashCode(dnyVar.j) + ((dnyVar.i.hashCode() + ((dnyVar.h.hashCode() + ((dnyVar.g.hashCode() + d6e.a(dnyVar.f, jg3.b((fbu.b((iHashCode9 + (xfqVar != null ? xfqVar.hashCode() : 0) + iHashCode) * 31, 31, dnyVar.c) + dnyVar.d) * 31, 31, dnyVar.e), 31)) * 31)) * 31)) * 31);
    }
}
