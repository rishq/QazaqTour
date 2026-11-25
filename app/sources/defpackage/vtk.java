package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vtk {
    public final onx a;
    public final apy b;

    public vtk(onx onxVar, apy apyVar, waj wajVar) {
        onxVar.getClass();
        this.a = onxVar;
        this.b = apyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vtk)) {
            return false;
        }
        vtk vtkVar = (vtk) obj;
        return Intrinsics.f(this.a, vtkVar.a) && this.b.equals(vtkVar.b) && Intrinsics.f(null, null);
    }

    public final int hashCode() {
        return cy3.b(this.a.hashCode() * 31, 31, this.b.a) + 0;
    }

    public final String toString() {
        return "MemberBenefitsViewState(tier=" + this.a + ", membershipText=" + this.b + ", reminderText=" + ((Object) null) + ")";
    }
}
