package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qjb {
    public final gdb a;
    public final ahz b;
    public final r6p c;
    public final pz1 d;
    public final lse e;
    public final acb f;

    public qjb(gdb gdbVar, bhz bhzVar, r6p r6pVar, pz1 pz1Var, lse lseVar, acb acbVar) {
        gdbVar.getClass();
        bhzVar.getClass();
        r6pVar.getClass();
        pz1Var.getClass();
        lseVar.getClass();
        this.a = gdbVar;
        this.b = bhzVar;
        this.c = r6pVar;
        this.d = pz1Var;
        this.e = lseVar;
        this.f = acbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qjb) {
            qjb qjbVar = (qjb) obj;
            return Intrinsics.f(this.a, qjbVar.a) && Intrinsics.f(this.b, qjbVar.b) && Intrinsics.f(this.c, qjbVar.c) && Intrinsics.f(this.d, qjbVar.d) && Intrinsics.f(this.e, qjbVar.e) && this.f == qjbVar.f;
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ExploreOfflineSheetDependencies(smartDownloadSectionCallbacks=" + this.a + ", trailCallbacks=" + this.b + ", parkCallbacks=" + this.c + ", areaCallbacks=" + this.d + ", getParkHighlightPhotosUseCase=" + this.e + ", hasLocationPermission=" + this.f + ")";
    }
}
