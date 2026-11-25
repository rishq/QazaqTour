package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rd30 implements de30 {
    public final String a;
    public final ce30 b;
    public final tc30 c;
    public final cpy d;
    public final cpy e;
    public final cpy f;

    public rd30(String str, ce30 ce30Var, tc30 tc30Var, apy apyVar, apy apyVar2, apy apyVar3) {
        this.a = str;
        this.b = ce30Var;
        this.c = tc30Var;
        this.d = apyVar;
        this.e = apyVar2;
        this.f = apyVar3;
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
        if (!(obj instanceof rd30)) {
            return false;
        }
        rd30 rd30Var = (rd30) obj;
        return this.a.equals(rd30Var.a) && this.b.equals(rd30Var.b) && this.c.equals(rd30Var.c) && Intrinsics.f(this.d, rd30Var.d) && Intrinsics.f(this.e, rd30Var.e) && Intrinsics.f(this.f, rd30Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        cpy cpyVar = this.d;
        int iHashCode2 = (iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31;
        cpy cpyVar2 = this.e;
        int iHashCode3 = (iHashCode2 + (cpyVar2 == null ? 0 : cpyVar2.hashCode())) * 31;
        cpy cpyVar3 = this.f;
        return iHashCode3 + (cpyVar3 != null ? cpyVar3.hashCode() : 0);
    }

    public final String toString() {
        return "Illustrated(id=" + qd30.b(this.a) + ", theme=" + this.b + ", illustration=" + this.c + ", eyebrow=" + this.d + ", headline=" + this.e + ", body=" + this.f + ")";
    }
}
