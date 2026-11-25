package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yd30 implements de30 {
    public final String a;
    public final ce30 b;
    public final cpy c;
    public final cpy d;
    public final xd30 e;

    public yd30(String str, ce30 ce30Var, apy apyVar, apy apyVar2, xd30 xd30Var) {
        this.a = str;
        this.b = ce30Var;
        this.c = apyVar;
        this.d = apyVar2;
        this.e = xd30Var;
    }

    @Override // defpackage.de30
    public final ce30 b() {
        return this.b;
    }

    @Override // defpackage.de30
    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yd30)) {
            return false;
        }
        yd30 yd30Var = (yd30) obj;
        return this.a.equals(yd30Var.a) && this.b.equals(yd30Var.b) && Intrinsics.f(this.c, yd30Var.c) && Intrinsics.f(this.d, yd30Var.d) && Intrinsics.f(this.e, yd30Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        cpy cpyVar = this.c;
        int iHashCode2 = (iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31;
        cpy cpyVar2 = this.d;
        int iHashCode3 = (iHashCode2 + (cpyVar2 == null ? 0 : cpyVar2.hashCode())) * 31;
        xd30 xd30Var = this.e;
        return iHashCode3 + (xd30Var != null ? xd30Var.hashCode() : 0);
    }

    public final String toString() {
        String strB = qd30.b(this.a);
        StringBuilder sb = new StringBuilder("StampGrid(id=");
        sb.append(strB);
        sb.append(", theme=");
        sb.append(this.b);
        sb.append(", eyebrow=");
        sh5.w(sb, this.c, ", headline=", this.d, ", arrangement=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
