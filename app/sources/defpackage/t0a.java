package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t0a {
    public final double a;
    public final double b;

    public t0a(double d, double d2) {
        this.a = d;
        this.b = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0a)) {
            return false;
        }
        t0a t0aVar = (t0a) obj;
        return Double.compare(this.a, t0aVar.a) == 0 && Double.compare(this.b, t0aVar.b) == 0;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + jg3.a(this.b, Double.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return d6e.f(this.b, ", showPlannedElevationStats=true)", rr4.t("ElevationGraphBottomSheetViewState(elevationGain=", this.a, ", elevationLoss="));
    }
}
