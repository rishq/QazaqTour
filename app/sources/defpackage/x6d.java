package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class x6d {
    public final String a;
    public final int b;
    public final s7g c;
    public final Boolean d;
    public final Boolean e;
    public final tfg f;
    public final f9g g;
    public final g9g h;

    public x6d(String str, int i, s7g s7gVar, Boolean bool, tfg tfgVar, f9g f9gVar, int i2) {
        Boolean bool2 = Boolean.TRUE;
        bool = (i2 & 8) != 0 ? null : bool;
        bool2 = (i2 & 16) != 0 ? null : bool2;
        tfgVar = (i2 & 32) != 0 ? null : tfgVar;
        f9gVar = (i2 & 64) != 0 ? f9g.NONE : f9gVar;
        str.getClass();
        f9gVar.getClass();
        this.a = str;
        this.b = i;
        this.c = s7gVar;
        this.d = bool;
        this.e = bool2;
        this.f = tfgVar;
        this.g = f9gVar;
        this.h = g9g.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x6d)) {
            return false;
        }
        x6d x6dVar = (x6d) obj;
        return Intrinsics.f(this.a, x6dVar.a) && this.b == x6dVar.b && this.c == x6dVar.c && Intrinsics.f(this.d, x6dVar.d) && Intrinsics.f(this.e, x6dVar.e) && Intrinsics.f(this.f, x6dVar.f) && this.g == x6dVar.g && this.h.equals(x6dVar.h);
    }

    public final int hashCode() {
        int iA = d6e.a(this.b, this.a.hashCode() * 31, 31);
        s7g s7gVar = this.c;
        int iHashCode = (iA + (s7gVar == null ? 0 : s7gVar.hashCode())) * 31;
        Boolean bool = this.d;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.e;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        tfg tfgVar = this.f;
        return (this.h.hashCode() + ((this.g.hashCode() + ((iHashCode3 + (tfgVar != null ? tfgVar.b.hashCode() : 0)) * 31)) * 31)) * 31;
    }

    public final String toString() {
        StringBuilder sbS = u.s(this.b, "FlexMapIconProperties(imageId=", this.a, ", imageResId=", ", iconAnchor=");
        sbS.append(this.c);
        sbS.append(", iconAllowOverlap=");
        sbS.append(this.d);
        sbS.append(", iconIgnorePlacement=");
        sbS.append(this.e);
        sbS.append(", iconOffset=");
        sbS.append(this.f);
        sbS.append(", iconTextFit=");
        sbS.append(this.g);
        sbS.append(", iconTextFitPadding=");
        sbS.append(this.h);
        sbS.append(", iconSize=null)");
        return sbS.toString();
    }
}
