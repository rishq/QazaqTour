package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class snw {
    public final m3a a;
    public final ArrayList b;

    public snw(m3a m3aVar, ArrayList arrayList) {
        this.a = m3aVar;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        Object objValueOf = Double.valueOf(1.0d);
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof snw)) {
            return false;
        }
        snw snwVar = (snw) obj;
        return Double.compare(1.0d, 1.0d) == 0 && Double.compare(1.0E-4d, 1.0E-4d) == 0 && objValueOf.equals(objValueOf) && Double.compare(3.0d, 3.0d) == 0 && Intrinsics.f(this.a, snwVar.a) && this.b.equals(snwVar.b) && Double.compare(0.5d, 0.5d) == 0 && Double.compare(6.0d, 6.0d) == 0 && Double.compare(0.002d, 0.002d) == 0;
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.a(3.0d, d6e.a(10, (Double.valueOf(1.0d).hashCode() + jg3.a(1.0E-4d, Double.hashCode(1.0d) * 31, 31)) * 31, 31), 31), 31, true);
        m3a m3aVar = this.a;
        return Integer.hashCode(15) + jg3.a(0.002d, jg3.a(6.0d, jg3.a(0.5d, jwo.c(this.b, (iB + (m3aVar == null ? 0 : m3aVar.hashCode())) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        Double dValueOf = Double.valueOf(1.0d);
        StringBuilder sb = new StringBuilder("SmootherConfiguration(timeStep=1.0, initialProcessNoiseDensity=1.0E-4, initialVariance=");
        sb.append(dValueOf);
        sb.append(", locationsReceivedThreshold=10, distanceRejectionThreshold=3.0, useTrailContext=true, elevationMovingAverageConfig=");
        sb.append(this.a);
        sb.append(", adaptiveConfigurations=");
        return jwo.k(", weightSmoothing=0.5, rayleighCoefficient=6.0, centroidCoefficient=0.002, stationarySampleWindowCapacity=15)", sb, this.b);
    }
}
