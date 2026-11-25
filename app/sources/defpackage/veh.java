package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class veh {
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final ArrayList e;

    public veh(double d, double d2, double d3, double d4, ArrayList arrayList) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof veh)) {
            return false;
        }
        veh vehVar = (veh) obj;
        return Double.compare(this.a, vehVar.a) == 0 && Double.compare(this.b, vehVar.b) == 0 && Double.compare(this.c, vehVar.c) == 0 && Double.compare(this.d, vehVar.d) == 0 && this.e.equals(vehVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + jg3.a(this.d, jg3.a(this.c, jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("Point(x=", this.a, ", y=");
        sbT.append(this.b);
        jg3.o(sbT, ", lat=", this.c, ", lon=");
        sbT.append(this.d);
        sbT.append(", segmentIndices=");
        sbT.append(this.e);
        sbT.append(")");
        return sbT.toString();
    }
}
