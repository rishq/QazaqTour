package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j5u {
    public final List a;
    public final ArrayList b;
    public final q0u c;
    public final List d;
    public final br7 e;
    public final uz f;

    public j5u(List list, ArrayList arrayList, q0u q0uVar, List list2, br7 br7Var, uz uzVar) {
        list.getClass();
        list2.getClass();
        br7Var.getClass();
        uzVar.getClass();
        this.a = list;
        this.b = arrayList;
        this.c = q0uVar;
        this.d = list2;
        this.e = br7Var;
        this.f = uzVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j5u)) {
            return false;
        }
        j5u j5uVar = (j5u) obj;
        return Intrinsics.f(this.a, j5uVar.a) && this.b.equals(j5uVar.b) && Intrinsics.f(this.c, j5uVar.c) && Intrinsics.f(this.d, j5uVar.d) && Intrinsics.f(this.e, j5uVar.e) && this.f == j5uVar.f;
    }

    public final int hashCode() {
        int iC = jwo.c(this.b, this.a.hashCode() * 31, 31);
        q0u q0uVar = this.c;
        return this.f.hashCode() + ((this.e.hashCode() + fbu.b((iC + (q0uVar == null ? 0 : Long.hashCode(q0uVar.a))) * 31, 31, this.d)) * 31);
    }

    public final String toString() {
        return "SplitSnapshot(previousVisibleRoutes=" + this.a + ", previousRoutesMarkedForDelete=" + this.b + ", previousSelectedRouteId=" + this.c + ", previousLineSegments=" + this.d + ", previousEditorState=" + this.e + ", previousActivityType=" + this.f + ")";
    }
}
