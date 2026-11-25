package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rqb implements sqb {
    public final ArrayList b;
    public final pqb c;
    public final pqb d;
    public final pqb e;
    public final pqb f;
    public final kb10 g;

    public rqb(ArrayList arrayList, pqb pqbVar, pqb pqbVar2, pqb pqbVar3, pqb pqbVar4, kb10 kb10Var) {
        pqbVar.getClass();
        pqbVar3.getClass();
        kb10Var.getClass();
        this.b = arrayList;
        this.c = pqbVar;
        this.d = pqbVar2;
        this.e = pqbVar3;
        this.f = pqbVar4;
        this.g = kb10Var;
    }

    public final pqb a() {
        return this.e;
    }

    public final pqb b() {
        return this.f;
    }

    public final kb10 c() {
        return this.g;
    }

    @Override // defpackage.sqb
    public final boolean d() {
        return false;
    }

    public final List e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rqb)) {
            return false;
        }
        rqb rqbVar = (rqb) obj;
        return this.b.equals(rqbVar.b) && Intrinsics.f(this.c, rqbVar.c) && Intrinsics.f(this.d, rqbVar.d) && Intrinsics.f(this.e, rqbVar.e) && Intrinsics.f(this.f, rqbVar.f) && Intrinsics.f(this.g, rqbVar.g);
    }

    @Override // defpackage.sqb
    public final boolean f() {
        return false;
    }

    public final pqb g() {
        return this.d;
    }

    public final pqb h() {
        return this.c;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + (this.b.hashCode() * 31)) * 31;
        pqb pqbVar = this.d;
        int iHashCode2 = (this.e.hashCode() + ((iHashCode + (pqbVar == null ? 0 : pqbVar.hashCode())) * 31)) * 31;
        pqb pqbVar2 = this.f;
        return Boolean.hashCode(false) + jg3.b((this.g.hashCode() + ((iHashCode2 + (pqbVar2 == null ? 0 : pqbVar2.hashCode())) * 31)) * 31, 31, false);
    }

    public final String toString() {
        return "PolygonsWithBounds(polygons=" + this.b + ", topRightPoint=" + this.c + ", topLeftPoint=" + this.d + ", bottomLeftPoint=" + this.e + ", bottomRightPoint=" + this.f + ", mapRotation=" + this.g + ", expectsBoundingBoxResponse=false, shouldSendViewportContext=false)";
    }
}
