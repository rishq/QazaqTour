package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rhb {
    public final String a;
    public final t7k b;
    public final ofy c;
    public final un8 d;
    public final acb e;
    public final acb f;
    public final ccb g;

    public rhb(String str, t7k t7kVar, ofy ofyVar, un8 un8Var, acb acbVar, acb acbVar2, ccb ccbVar) {
        ofyVar.getClass();
        this.a = str;
        this.b = t7kVar;
        this.c = ofyVar;
        this.d = un8Var;
        this.e = acbVar;
        this.f = acbVar2;
        this.g = ccbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rhb) {
            rhb rhbVar = (rhb) obj;
            return this.a.equals(rhbVar.a) && this.b == rhbVar.b && Intrinsics.f(this.c, rhbVar.c) && this.d == rhbVar.d && this.e == rhbVar.e && this.f == rhbVar.f && this.g == rhbVar.g;
        }
        return false;
    }

    public final int hashCode() {
        return this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31) + 683259363) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ExploreMapLayerDependencies(overlayBaseUrl=" + this.a + ", overlayTimeFactory=" + this.b + ", telemetry=" + this.c + ", endExploreInteractiveTraces=" + this.d + ", tag=ExploreFragment, navBarHeightProvider=" + this.e + ", currentZoomLevelProvider=" + this.f + ", bottomNavHeightProvider=" + this.g + ")";
    }
}
