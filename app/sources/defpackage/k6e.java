package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k6e {
    public final dbr a;
    public final l3a b;

    static {
        yar yarVar = yar.Bell;
        new tgh(3, 2);
        new id20(3, new double[]{0.0d, 0.0d, 0.0d});
        new ArrayList();
        vcj vcjVar = vcj.Smoother;
        vcjVar.getClass();
        xgj xgjVar = scj.b;
        if (xgjVar == null) {
            xgjVar = xgj.c;
        }
        xgjVar.c(vcjVar.getTag());
    }

    public k6e(dbr dbrVar, l3a l3aVar) {
        this.a = dbrVar;
        this.b = l3aVar;
    }

    public final boolean equals(Object obj) {
        Object objValueOf = Double.valueOf(1.0d);
        if (this == obj) {
            return true;
        }
        if (obj instanceof k6e) {
            k6e k6eVar = (k6e) obj;
            if (Double.compare(1.0d, 1.0d) == 0 && this.a == k6eVar.a && Double.compare(1.0E-4d, 1.0E-4d) == 0 && objValueOf.equals(objValueOf) && Double.compare(3.0d, 3.0d) == 0 && Intrinsics.f(this.b, k6eVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iB = jg3.b(d6e.a(10, jg3.a(3.0d, jg3.b((Double.valueOf(1.0d).hashCode() + jg3.a(1.0E-4d, (this.a.hashCode() + jg3.a(1.0d, Boolean.hashCode(false) * 31, 961)) * 31, 31)) * 31, 31, false), 31), 31), 31, true);
        l3a l3aVar = this.b;
        return iB + (l3aVar != null ? l3aVar.hashCode() : 0);
    }

    public final String toString() {
        return "GPSFilterConfiguration(modelAcceleration=false, timeStep=1.0, gatingThreshold=null, processNoiseStrategy=" + this.a + ", initialProcessNoiseDensity=1.0E-4, initialVariance=" + Double.valueOf(1.0d) + ", logDiagnostics=false, distanceRejectionThreshold=3.0, locationsReceivedThreshold=10, useTrailContext=true, elevationMovingAverageConfig=" + this.b + ")";
    }
}
