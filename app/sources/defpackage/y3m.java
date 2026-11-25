package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y3m implements h4m {
    public final Double b;
    public final um0 c;
    public final wm0 d;

    public y3m(Double d, um0 um0Var, wm0 wm0Var) {
        um0Var.getClass();
        wm0Var.getClass();
        this.b = d;
        this.c = um0Var;
        this.d = wm0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y3m)) {
            return false;
        }
        y3m y3mVar = (y3m) obj;
        return Intrinsics.f(this.b, y3mVar.b) && this.c == y3mVar.c && this.d == y3mVar.d;
    }

    public final int hashCode() {
        Double d = this.b;
        int iHashCode = d == null ? 0 : d.hashCode();
        return this.d.hashCode() + ((this.c.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "NavigatorFooterViewedEvent(distanceFromTrailhead=" + this.b + ", primaryCtaReason=" + this.c + ", primaryCtaText=" + this.d + ")";
    }
}
