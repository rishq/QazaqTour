package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class be30 implements de30 {
    public final String a;
    public final ce30 b;
    public final cpy c;
    public final cpy d;
    public final cpy e;

    public be30(String str, ce30 ce30Var, apy apyVar, apy apyVar2, apy apyVar3) {
        this.a = str;
        this.b = ce30Var;
        this.c = apyVar;
        this.d = apyVar2;
        this.e = apyVar3;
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
        if (!(obj instanceof be30)) {
            return false;
        }
        be30 be30Var = (be30) obj;
        return this.a.equals(be30Var.a) && this.b.equals(be30Var.b) && Intrinsics.f(this.c, be30Var.c) && Intrinsics.f(this.d, be30Var.d) && Intrinsics.f(this.e, be30Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        cpy cpyVar = this.c;
        int iHashCode2 = (iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31;
        cpy cpyVar2 = this.d;
        int iHashCode3 = (iHashCode2 + (cpyVar2 == null ? 0 : cpyVar2.hashCode())) * 31;
        cpy cpyVar3 = this.e;
        return iHashCode3 + (cpyVar3 != null ? cpyVar3.hashCode() : 0);
    }

    public final String toString() {
        String strB = qd30.b(this.a);
        StringBuilder sb = new StringBuilder("Statement(id=");
        sb.append(strB);
        sb.append(", theme=");
        sb.append(this.b);
        sb.append(", eyebrow=");
        sh5.w(sb, this.c, ", headline=", this.d, ", body=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
