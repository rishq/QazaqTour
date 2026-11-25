package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class upa {
    public final xpa a;
    public final String b;
    public final double c;
    public final vpa d;

    public upa(xpa xpaVar, String str, double d, vpa vpaVar) {
        this.a = xpaVar;
        this.b = str;
        this.c = d;
        this.d = vpaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof upa)) {
            return false;
        }
        upa upaVar = (upa) obj;
        return this.a.equals(upaVar.a) && Intrinsics.f(this.b, upaVar.b) && Double.compare(this.c, upaVar.c) == 0 && this.d.equals(upaVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.d.hashCode() + jg3.a(this.c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        return "EntityCue(geoCoordinate=" + this.a + ", navigationDescription=" + this.b + ", distanceFromStart=" + this.c + ", cueType=" + this.d + ")";
    }
}
