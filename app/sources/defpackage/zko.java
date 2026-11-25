package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zko {
    public final String a;
    public final t7k b;
    public final boolean c;
    public final ofy d;
    public final tfg e;
    public final mac f;
    public final Function1 g;
    public final Function1 h;
    public final Function1 i;
    public final Function2 j;

    public zko(String str, t7k t7kVar, boolean z, ofy ofyVar, tfg tfgVar, mac macVar, Function1 function1, Function1 function2, Function1 function3, Function2 function4) {
        str.getClass();
        t7kVar.getClass();
        ofyVar.getClass();
        tfgVar.getClass();
        function4.getClass();
        this.a = str;
        this.b = t7kVar;
        this.c = z;
        this.d = ofyVar;
        this.e = tfgVar;
        this.f = macVar;
        this.g = function1;
        this.h = function2;
        this.i = function3;
        this.j = function4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zko)) {
            return false;
        }
        zko zkoVar = (zko) obj;
        return Intrinsics.f(this.a, zkoVar.a) && Intrinsics.f(this.b, zkoVar.b) && this.c == zkoVar.c && Intrinsics.f(this.d, zkoVar.d) && Intrinsics.f(this.e, zkoVar.e) && this.f.equals(zkoVar.f) && Intrinsics.f(this.g, zkoVar.g) && Intrinsics.f(this.h, zkoVar.h) && Intrinsics.f(this.i, zkoVar.i) && Intrinsics.f(this.j, zkoVar.j);
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + fbu.b((this.d.hashCode() + jg3.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c)) * 31, 31, this.e.b)) * 31;
        Function1 function1 = this.g;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1 function2 = this.h;
        int iHashCode3 = (iHashCode2 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function1 function3 = this.i;
        return this.j.hashCode() + ((iHashCode3 + (function3 != null ? function3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "OverlayStackRenderContext(baseUrl=" + this.a + ", timeFactory=" + this.b + ", isSatelliteBaseLayer=" + this.c + ", telemetry=" + this.d + ", publicLandsManagerStyles=" + this.e + ", fallFoliage=" + this.f + ", onPublicLandFeatureClick=" + this.g + ", onPrivateLandFeatureClick=" + this.h + ", onWildfireDetailClick=" + this.i + ", onRasterSourceLoadingChange=" + this.j + ")";
    }
}
