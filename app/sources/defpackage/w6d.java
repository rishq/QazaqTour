package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w6d {
    public static final /* synthetic */ int e = 0;
    public final tfg a;
    public final cuq b;
    public final ouq c;
    public final boolean d;

    static {
        new w6d(isg.H(new cuq[0]), null, ouq.ROUTE_LINE, false);
    }

    public w6d(tfg tfgVar, cuq cuqVar, ouq ouqVar, boolean z) {
        ouqVar.getClass();
        this.a = tfgVar;
        this.b = cuqVar;
        this.c = ouqVar;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w6d)) {
            return false;
        }
        w6d w6dVar = (w6d) obj;
        return this.a.equals(w6dVar.a) && Intrinsics.f(this.b, w6dVar.b) && this.c == w6dVar.c && this.d == w6dVar.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.b.hashCode() * 31;
        cuq cuqVar = this.b;
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + ((iHashCode + (cuqVar == null ? 0 : cuqVar.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "FlexMapExplorePolylineViewState(polylines=" + this.a + ", selectedPolyline=" + this.b + ", polylineVariant=" + this.c + ", shouldShowDirectionChevrons=" + this.d + ")";
    }
}
