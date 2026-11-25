package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cci {
    public final cuq a;
    public final boolean b;
    public final cuq c;

    public cci(cuq cuqVar, boolean z, cuq cuqVar2) {
        cuqVar.getClass();
        this.a = cuqVar;
        this.b = z;
        this.c = cuqVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cci)) {
            return false;
        }
        cci cciVar = (cci) obj;
        return Intrinsics.f(this.a, cciVar.a) && this.b == cciVar.b && Intrinsics.f(this.c, cciVar.c);
    }

    public final int hashCode() {
        int iB = jg3.b(this.a.hashCode() * 31, 31, this.b);
        cuq cuqVar = this.c;
        return iB + (cuqVar == null ? 0 : cuqVar.hashCode());
    }

    public final String toString() {
        return "LineSegmentDomain(polylineData=" + this.a + ", isFreeDraw=" + this.b + ", elevationProfile=" + this.c + ")";
    }
}
