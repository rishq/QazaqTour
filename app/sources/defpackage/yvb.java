package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yvb {
    public final p8o a;
    public final ygz b;
    public final acb c;

    public yvb(p8o p8oVar, zgz zgzVar, acb acbVar) {
        p8oVar.getClass();
        zgzVar.getClass();
        this.a = p8oVar;
        this.b = zgzVar;
        this.c = acbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yvb) {
            yvb yvbVar = (yvb) obj;
            return Intrinsics.f(this.a, yvbVar.a) && Intrinsics.f(this.b, yvbVar.b) && this.c == yvbVar.c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ExploreStickyContentDependencies(onlineOnlyTrailCardClickListener=" + this.a + ", trailCardClickListener=" + this.b + ", tileDownloadStatusResourceProvider=" + this.c + ")";
    }
}
