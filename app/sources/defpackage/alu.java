package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class alu {
    public final oo5 a;
    public final ArrayList b;
    public final vie c;
    public final n3l d;
    public final k7f e;
    public final po5 f;

    public alu(oo5 oo5Var, ArrayList arrayList, vie vieVar, n3l n3lVar, k7f k7fVar, po5 po5Var) {
        oo5Var.getClass();
        po5Var.getClass();
        this.a = oo5Var;
        this.b = arrayList;
        this.c = vieVar;
        this.d = n3lVar;
        this.e = k7fVar;
        this.f = po5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof alu)) {
            return false;
        }
        alu aluVar = (alu) obj;
        return this.a == aluVar.a && this.b.equals(aluVar.b) && Intrinsics.f(this.c, aluVar.c) && Intrinsics.f(this.d, aluVar.d) && Intrinsics.f(this.e, aluVar.e) && Intrinsics.f(this.f, aluVar.f);
    }

    public final int hashCode() {
        int iC = jwo.c(this.b, this.a.hashCode() * 31, 31);
        vie vieVar = this.c;
        int iHashCode = (iC + (vieVar == null ? 0 : vieVar.hashCode())) * 31;
        n3l n3lVar = this.d;
        int iHashCode2 = (iHashCode + (n3lVar == null ? 0 : Double.hashCode(n3lVar.a))) * 31;
        k7f k7fVar = this.e;
        return this.f.hashCode() + ((iHashCode2 + (k7fVar != null ? Long.hashCode(k7fVar.a) : 0)) * 31);
    }

    public final String toString() {
        return "SavedConditionReportDetails(entryPoint=" + this.a + ", chipsDisplayed=" + this.b + ", coordinates=" + this.c + ", distanceFromUser=" + this.d + ", sourceRemoteId=" + this.e + ", navigatorContext=" + this.f + ")";
    }
}
