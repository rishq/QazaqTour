package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n9y {
    public final tyt a;
    public final m9y b;
    public final cuq c;

    public n9y(tyt tytVar, m9y m9yVar, cuq cuqVar) {
        this.a = tytVar;
        this.b = m9yVar;
        this.c = cuqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n9y)) {
            return false;
        }
        n9y n9yVar = (n9y) obj;
        return this.a.equals(n9yVar.a) && Intrinsics.f(this.b, n9yVar.b) && Intrinsics.f(this.c, n9yVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        m9y m9yVar = this.b;
        int iHashCode2 = (iHashCode + (m9yVar == null ? 0 : m9yVar.hashCode())) * 31;
        cuq cuqVar = this.c;
        return iHashCode2 + (cuqVar != null ? cuqVar.hashCode() : 0);
    }

    public final String toString() {
        return "TakeMeThereRouteData(route=" + this.a + ", metadata=" + this.b + ", elevationProfile=" + this.c + ")";
    }
}
