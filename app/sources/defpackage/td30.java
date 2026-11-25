package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class td30 implements de30 {
    public final String a;
    public final ce30 b;
    public final cpy c;
    public final cpy d;
    public final tc30 e;
    public final cpy f;
    public final cpy g;
    public final tfg h;

    public td30(String str, ce30 ce30Var, apy apyVar, apy apyVar2, tc30 tc30Var, apy apyVar3, apy apyVar4, tfg tfgVar) {
        this.a = str;
        this.b = ce30Var;
        this.c = apyVar;
        this.d = apyVar2;
        this.e = tc30Var;
        this.f = apyVar3;
        this.g = apyVar4;
        this.h = tfgVar;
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
        if (!(obj instanceof td30)) {
            return false;
        }
        td30 td30Var = (td30) obj;
        return this.a.equals(td30Var.a) && this.b.equals(td30Var.b) && Intrinsics.f(this.c, td30Var.c) && Intrinsics.f(this.d, td30Var.d) && this.e.equals(td30Var.e) && Intrinsics.f(this.f, td30Var.f) && Intrinsics.f(this.g, td30Var.g) && this.h.equals(td30Var.h);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        cpy cpyVar = this.c;
        int iHashCode2 = (iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31;
        cpy cpyVar2 = this.d;
        int iHashCode3 = (this.e.hashCode() + ((iHashCode2 + (cpyVar2 == null ? 0 : cpyVar2.hashCode())) * 31)) * 31;
        cpy cpyVar3 = this.f;
        int iHashCode4 = (iHashCode3 + (cpyVar3 == null ? 0 : cpyVar3.hashCode())) * 31;
        cpy cpyVar4 = this.g;
        return this.h.b.hashCode() + ((iHashCode4 + (cpyVar4 != null ? cpyVar4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String strB = qd30.b(this.a);
        StringBuilder sb = new StringBuilder("PhotoHero(id=");
        sb.append(strB);
        sb.append(", theme=");
        sb.append(this.b);
        sb.append(", eyebrow=");
        sh5.w(sb, this.c, ", headline=", this.d, ", photo=");
        sb.append(this.e);
        sb.append(", title=");
        sb.append(this.f);
        sb.append(", subtitle=");
        sb.append(this.g);
        sb.append(", stats=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
