package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pd30 implements de30 {
    public final String a;
    public final ce30 b;
    public final cpy c;
    public final cpy d;
    public final tc30 e;

    public pd30(String str, ce30 ce30Var, apy apyVar, apy apyVar2, tc30 tc30Var) {
        this.a = str;
        this.b = ce30Var;
        this.c = apyVar;
        this.d = apyVar2;
        this.e = tc30Var;
    }

    @Override // defpackage.de30
    public final boolean a() {
        return false;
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
        if (!(obj instanceof pd30)) {
            return false;
        }
        pd30 pd30Var = (pd30) obj;
        return this.a.equals(pd30Var.a) && this.b.equals(pd30Var.b) && Intrinsics.f(this.c, pd30Var.c) && Intrinsics.f(this.d, pd30Var.d) && this.e.equals(pd30Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        cpy cpyVar = this.c;
        int iHashCode2 = (iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31;
        cpy cpyVar2 = this.d;
        return this.e.hashCode() + ((iHashCode2 + (cpyVar2 != null ? cpyVar2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String strB = qd30.b(this.a);
        StringBuilder sb = new StringBuilder("Cover(id=");
        sb.append(strB);
        sb.append(", theme=");
        sb.append(this.b);
        sb.append(", eyebrow=");
        sh5.w(sb, this.c, ", title=", this.d, ", artwork=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
