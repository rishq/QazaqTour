package defpackage;

import android.content.res.Resources;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ylb {
    public final ygz a;
    public final acb b;
    public final lse c;
    public final k1d d;
    public final Resources e;
    public final n8b f;

    public ylb(zgz zgzVar, acb acbVar, lse lseVar, k1d k1dVar, Resources resources, n8b n8bVar) {
        zgzVar.getClass();
        lseVar.getClass();
        k1dVar.getClass();
        resources.getClass();
        this.a = zgzVar;
        this.b = acbVar;
        this.c = lseVar;
        this.d = k1dVar;
        this.e = resources;
        this.f = n8bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ylb) {
            ylb ylbVar = (ylb) obj;
            return Intrinsics.f(this.a, ylbVar.a) && this.b == ylbVar.b && Intrinsics.f(this.c, ylbVar.c) && Intrinsics.f(this.d, ylbVar.d) && Intrinsics.f(this.e, ylbVar.e) && this.f == ylbVar.f;
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ExploreResultsSheetDependencies(trailCardClickListener=" + this.a + ", tileDownloadStatusResourceProvider=" + this.b + ", getParkHighlightPhotosUseCase=" + this.c + ", filterWorker=" + this.d + ", resources=" + this.e + ", bannerSlotResolver=" + this.f + ")";
    }
}
