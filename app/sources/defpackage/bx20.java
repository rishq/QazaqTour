package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class bx20 {
    public static final ax20 Companion = new ax20();
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;
    public final double f;
    public final double g;

    public /* synthetic */ bx20(int i, double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        if (127 != (i & ModuleDescriptor.MODULE_VERSION)) {
            waj.j0(i, ModuleDescriptor.MODULE_VERSION, zw20.a.getDescriptor());
            throw null;
        }
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
        this.f = d6;
        this.g = d7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bx20)) {
            return false;
        }
        bx20 bx20Var = (bx20) obj;
        return Double.compare(this.a, bx20Var.a) == 0 && Double.compare(this.b, bx20Var.b) == 0 && Double.compare(this.c, bx20Var.c) == 0 && Double.compare(this.d, bx20Var.d) == 0 && Double.compare(this.e, bx20Var.e) == 0 && Double.compare(this.f, bx20Var.f) == 0 && Double.compare(this.g, bx20Var.g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.g) + jg3.a(this.f, jg3.a(this.e, jg3.a(this.d, jg3.a(this.c, jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("WearSchemaTrackRecorderGeoStats(distanceTotalMeters=", this.a, ", timeTotalSeconds=");
        sbT.append(this.b);
        jg3.o(sbT, ", timeMovingSeconds=", this.c, ", speedAverageMetersPerSecond=");
        sbT.append(this.d);
        jg3.o(sbT, ", speedMaxMetersPerSecond=", this.e, ", elevationGainMeters=");
        sbT.append(this.f);
        return coi.l(sbT, ", elevationLossMeters=", this.g, ")");
    }

    public bx20(double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
        this.f = d6;
        this.g = d7;
    }
}
