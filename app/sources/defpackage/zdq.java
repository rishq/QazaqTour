package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zdq {
    public final bpy a;
    public final oa3 b;
    public final cpy c;

    public zdq(bpy bpyVar, oa3 oa3Var, cpy cpyVar) {
        oa3Var.getClass();
        this.a = bpyVar;
        this.b = oa3Var;
        this.c = cpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zdq)) {
            return false;
        }
        zdq zdqVar = (zdq) obj;
        return this.a.equals(zdqVar.a) && Intrinsics.f(this.b, zdqVar.b) && Intrinsics.f(this.c, zdqVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Integer.hashCode(this.a.a) * 31)) * 31;
        cpy cpyVar = this.c;
        return iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode());
    }

    public final String toString() {
        return "PlanCardHeader(planText=" + this.a + ", billDate=" + this.b + ", source=" + this.c + ")";
    }
}
