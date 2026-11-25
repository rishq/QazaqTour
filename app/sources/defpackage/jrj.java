package defpackage;

import com.mapbox.maps.CoordinateBounds;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jrj {
    public final Double a;
    public final Double b;
    public final Double c;
    public final Double d;
    public final Double e;
    public final Double f;
    public final Double g;
    public final Double h;
    public final u7k i;
    public final CoordinateBounds j;
    public final f44 k;
    public final f44 l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;

    public jrj(Double d, Double d2, Double d3, Double d4, Double d5, Double d6, Double d7, Double d8, u7k u7kVar, CoordinateBounds coordinateBounds, f44 f44Var, f44 f44Var2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        f44Var.getClass();
        f44Var2.getClass();
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
        this.f = d6;
        this.g = d7;
        this.h = d8;
        this.i = u7kVar;
        this.j = coordinateBounds;
        this.k = f44Var;
        this.l = f44Var2;
        this.m = z;
        this.n = z2;
        this.o = z3;
        this.p = z4;
        this.q = z5;
    }

    public static jrj a(jrj jrjVar, Double d, Double d2, Double d3, Double d4, Double d5, Double d6, Double d7, Double d8, u7k u7kVar, CoordinateBounds coordinateBounds, f44 f44Var, f44 f44Var2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i) {
        Double d9 = (i & 1) != 0 ? jrjVar.a : d;
        Double d10 = (i & 2) != 0 ? jrjVar.b : d2;
        Double d11 = (i & 4) != 0 ? jrjVar.c : d3;
        Double d12 = (i & 8) != 0 ? jrjVar.d : d4;
        Double d13 = (i & 16) != 0 ? jrjVar.e : d5;
        Double d14 = (i & 32) != 0 ? jrjVar.f : d6;
        Double d15 = (i & 64) != 0 ? jrjVar.g : d7;
        Double d16 = (i & 128) != 0 ? jrjVar.h : d8;
        u7k u7kVar2 = (i & 256) != 0 ? jrjVar.i : u7kVar;
        CoordinateBounds coordinateBounds2 = (i & 512) != 0 ? jrjVar.j : coordinateBounds;
        f44 f44Var3 = (i & 1024) != 0 ? jrjVar.k : f44Var;
        f44 f44Var4 = (i & 2048) != 0 ? jrjVar.l : f44Var2;
        boolean z6 = (i & 4096) != 0 ? jrjVar.m : z;
        jrjVar.getClass();
        boolean z7 = (i & 16384) != 0 ? jrjVar.n : z2;
        boolean z8 = (i & 32768) != 0 ? jrjVar.o : z3;
        jrjVar.getClass();
        boolean z9 = z8;
        boolean z10 = (i & 131072) != 0 ? jrjVar.p : z4;
        boolean z11 = (i & 262144) != 0 ? jrjVar.q : z5;
        jrjVar.getClass();
        f44Var3.getClass();
        f44Var4.getClass();
        return new jrj(d9, d10, d11, d12, d13, d14, d15, d16, u7kVar2, coordinateBounds2, f44Var3, f44Var4, z6, z7, z9, z10, z11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jrj)) {
            return false;
        }
        jrj jrjVar = (jrj) obj;
        return Intrinsics.f(this.a, jrjVar.a) && Intrinsics.f(this.b, jrjVar.b) && Intrinsics.f(this.c, jrjVar.c) && Intrinsics.f(this.d, jrjVar.d) && Intrinsics.f(this.e, jrjVar.e) && Intrinsics.f(this.f, jrjVar.f) && Intrinsics.f(this.g, jrjVar.g) && Intrinsics.f(this.h, jrjVar.h) && Intrinsics.f(this.i, jrjVar.i) && Intrinsics.f(this.j, jrjVar.j) && Intrinsics.f(this.k, jrjVar.k) && Intrinsics.f(this.l, jrjVar.l) && this.m == jrjVar.m && this.n == jrjVar.n && this.o == jrjVar.o && this.p == jrjVar.p && this.q == jrjVar.q;
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.b;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.c;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.d;
        int iHashCode4 = (iHashCode3 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.e;
        int iHashCode5 = (iHashCode4 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Double d6 = this.f;
        int iHashCode6 = (iHashCode5 + (d6 == null ? 0 : d6.hashCode())) * 31;
        Double d7 = this.g;
        int iHashCode7 = (iHashCode6 + (d7 == null ? 0 : d7.hashCode())) * 31;
        Double d8 = this.h;
        int iHashCode8 = (iHashCode7 + (d8 == null ? 0 : d8.hashCode())) * 31;
        u7k u7kVar = this.i;
        int iHashCode9 = (iHashCode8 + (u7kVar == null ? 0 : u7kVar.hashCode())) * 31;
        CoordinateBounds coordinateBounds = this.j;
        return Boolean.hashCode(this.q) + jg3.b(jg3.b(jg3.b(jg3.b(jg3.b(jg3.b((this.l.hashCode() + ((this.k.hashCode() + ((iHashCode9 + (coordinateBounds != null ? coordinateBounds.hashCode() : 0)) * 31)) * 31)) * 31, 31, this.m), 31, true), 31, this.n), 31, this.o), 31, true), 31, this.p);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapCameraState(deviceLat=");
        sb.append(this.a);
        sb.append(", deviceLng=");
        sb.append(this.b);
        sb.append(", deviceBearing=");
        phd.n(sb, this.c, ", centerLat=", this.d, ", centerLon=");
        phd.n(sb, this.e, ", zoom=", this.f, ", bearing=");
        phd.n(sb, this.g, ", pitch=", this.h, ", padding=");
        sb.append(this.i);
        sb.append(", bounds=");
        sb.append(this.j);
        sb.append(", orientationState=");
        sb.append(this.k);
        sb.append(", lastTrackingState=");
        sb.append(this.l);
        sb.append(", isRecenterTextButtonEnabled=");
        cy3.r(", isRecenterButtonEnabled=true, hideableCompass=", ", navigatorIsRecording=", sb, this.m, this.n);
        cy3.r(", isLocationEnabled=true, is3dFeatureEnabledOnCurrentPage=", ", userPrefersTiltAndPerspective=", sb, this.o, this.p);
        return u.m(")", sb, this.q);
    }
}
