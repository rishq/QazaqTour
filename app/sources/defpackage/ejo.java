package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ejo {
    public final bgg a;
    public final boolean b;
    public final ofy c;
    public final String d;
    public final t7k e;
    public final tfg f;
    public final mac g;
    public final cmf h;

    public ejo(bgg bggVar, boolean z, ofy ofyVar, String str, t7k t7kVar, tfg tfgVar, mac macVar, cmf cmfVar) {
        ofyVar.getClass();
        str.getClass();
        t7kVar.getClass();
        cmfVar.getClass();
        this.a = bggVar;
        this.b = z;
        this.c = ofyVar;
        this.d = str;
        this.e = t7kVar;
        this.f = tfgVar;
        this.g = macVar;
        this.h = cmfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ejo)) {
            return false;
        }
        ejo ejoVar = (ejo) obj;
        return this.a.equals(ejoVar.a) && this.b == ejoVar.b && Intrinsics.f(this.c, ejoVar.c) && Intrinsics.f(this.d, ejoVar.d) && Intrinsics.f(this.e, ejoVar.e) && this.f.equals(ejoVar.f) && this.g.equals(ejoVar.g) && Intrinsics.f(this.h, ejoVar.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + fbu.b((this.e.hashCode() + fbu.a((this.c.hashCode() + jg3.b(this.a.b.hashCode() * 31, 31, this.b)) * 31, 31, this.d)) * 31, 31, this.f.b)) * 31);
    }

    public final String toString() {
        return "OverlayParams(appliedOverlays=" + this.a + ", isSatelliteBaseLayer=" + this.b + ", telemetry=" + this.c + ", overlayBaseUrl=" + this.d + ", overlayTimeFactory=" + this.e + ", publicLandsSelectedManagers=" + this.f + ", fallFoliage=" + this.g + ", heatmapFilter=" + this.h + ")";
    }
}
