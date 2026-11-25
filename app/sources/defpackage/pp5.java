package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pp5 {
    public final x8g a;
    public final op5 b;
    public final cpy c;
    public final cpy d;
    public final rvp e;

    public pp5(x8g x8gVar, op5 op5Var, cpy cpyVar, cpy cpyVar2, rvp rvpVar) {
        cpyVar.getClass();
        this.a = x8gVar;
        this.b = op5Var;
        this.c = cpyVar;
        this.d = cpyVar2;
        this.e = rvpVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pp5)) {
            return false;
        }
        pp5 pp5Var = (pp5) obj;
        return Intrinsics.f(this.a, pp5Var.a) && this.b.equals(pp5Var.b) && Intrinsics.f(this.c, pp5Var.c) && this.d.equals(pp5Var.d) && Intrinsics.f(this.e, pp5Var.e);
    }

    public final int hashCode() {
        x8g x8gVar = this.a;
        int iB = rr4.b(this.d, rr4.b(this.c, (this.b.hashCode() + ((x8gVar == null ? 0 : x8gVar.hashCode()) * 31)) * 31, 31), 31);
        rvp rvpVar = this.e;
        return iB + (rvpVar != null ? rvpVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConditionsHeaderViewState(icon=");
        sb.append(this.a);
        sb.append(", conditionValue=");
        sb.append(this.b);
        sb.append(", conditionDescription=");
        sh5.w(sb, this.c, ", distanceAndElevation=", this.d, ", periodMenuViewState=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
