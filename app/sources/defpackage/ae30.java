package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ae30 implements de30 {
    public final String a;
    public final ce30 b;
    public final cpy c;
    public final tfg d;

    public ae30(String str, ce30 ce30Var, apy apyVar, tfg tfgVar) {
        this.a = str;
        this.b = ce30Var;
        this.c = apyVar;
        this.d = tfgVar;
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
        if (!(obj instanceof ae30)) {
            return false;
        }
        ae30 ae30Var = (ae30) obj;
        return this.a.equals(ae30Var.a) && this.b.equals(ae30Var.b) && Intrinsics.f(this.c, ae30Var.c) && this.d.equals(ae30Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        cpy cpyVar = this.c;
        return this.d.b.hashCode() + ((iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31);
    }

    public final String toString() {
        return "StatList(id=" + qd30.b(this.a) + ", theme=" + this.b + ", title=" + this.c + ", stats=" + this.d + ")";
    }
}
