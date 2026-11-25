package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y110 extends z110 {
    public final m17 f;
    public final cpy g;
    public final cpy h;
    public final boolean i;
    public final n03 j;

    public y110(m17 m17Var, cpy cpyVar, apy apyVar, boolean z, n03 n03Var) {
        super(m17Var, cpyVar, apyVar, z, n03Var);
        this.f = m17Var;
        this.g = cpyVar;
        this.h = apyVar;
        this.i = z;
        this.j = n03Var;
    }

    @Override // defpackage.z110
    public final cpy b() {
        return this.h;
    }

    @Override // defpackage.z110
    public final cpy c() {
        return this.g;
    }

    @Override // defpackage.z110
    public final m17 d() {
        return this.f;
    }

    @Override // defpackage.z110
    public final boolean e() {
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y110)) {
            return false;
        }
        y110 y110Var = (y110) obj;
        return this.f.equals(y110Var.f) && Intrinsics.f(this.g, y110Var.g) && Intrinsics.f(this.h, y110Var.h) && this.i == y110Var.i && Intrinsics.f(this.j, y110Var.j);
    }

    @Override // defpackage.z110, defpackage.f210
    public final n03 getKey() {
        return this.j;
    }

    public final int hashCode() {
        int iHashCode = this.f.hashCode() * 31;
        cpy cpyVar = this.g;
        int iHashCode2 = (iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31;
        cpy cpyVar2 = this.h;
        int iB = jg3.b((iHashCode2 + (cpyVar2 == null ? 0 : cpyVar2.hashCode())) * 31, 31, this.i);
        n03 n03Var = this.j;
        return iB + (n03Var != null ? n03Var.hashCode() : 0);
    }

    public final String toString() {
        return "Default(icon=" + this.f + ", distanceRemaining=" + this.g + ", description=" + this.h + ", shouldVibrateForTurn=" + this.i + ", key=" + this.j + ")";
    }
}
