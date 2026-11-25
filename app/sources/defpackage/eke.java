package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eke {
    public final double a;
    public final double b;

    public eke(double d, double d2) {
        this.a = d;
        this.b = d2;
    }

    public static dke a(rie rieVar) {
        rieVar.getClass();
        vie vieVarC = sm30.C(rieVar);
        double dB = b(vieVarC, rieVar);
        double dB2 = ixr.b(vieVarC.c(dB, 0.0d).b, -90.0d, 90.0d);
        double dB3 = ixr.b(vieVarC.c(dB, 270.0d).c, -180.0d, 180.0d);
        vie vieVar = new vie(dB2, dB3, (n3l) null);
        double dB4 = ixr.b(vieVarC.c(dB, 180.0d).b, -90.0d, 90.0d);
        double dB5 = ixr.b(vieVarC.c(dB, 90.0d).c, -180.0d, 180.0d);
        return new dke(vieVarC, dB, new rie(vieVar, new vie(dB2, dB5, (n3l) null), new vie(dB4, dB3, (n3l) null), new vie(dB4, dB5, (n3l) null)));
    }

    public static double b(vie vieVar, rie rieVar) {
        Iterator it = rieVar.a().iterator();
        if (!it.hasNext()) {
            ea20.f();
            return 0.0d;
        }
        double dB = vieVar.b((vie) it.next()) / 0.001d;
        while (it.hasNext()) {
            dB = Math.max(dB, vieVar.b((vie) it.next()) / 0.001d);
        }
        return Math.max(dB, Math.min(3.0d * dB, 80467.22489462816d));
    }

    public final boolean c(dke dkeVar, rie rieVar) {
        boolean z;
        rieVar.getClass();
        if (dkeVar != null) {
            double d = dkeVar.b;
            vie vieVarC = sm30.C(rieVar);
            double dB = b(vieVarC, rieVar);
            boolean z2 = Double.compare(vieVarC.b(dkeVar.a) / 0.001d, 0.75d * d) >= 0;
            boolean z3 = Double.compare(dB, this.b * d) > 0;
            boolean z4 = Double.compare(d, dB * this.a) > 0;
            List listA = rieVar.a();
            if (!(listA instanceof Collection) || !listA.isEmpty()) {
                Iterator it = listA.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    vie vieVar = (vie) it.next();
                    rie rieVar2 = dkeVar.c;
                    double d2 = vieVarC.c;
                    if (!rieVar2.b(vie.a(vieVar, 0.0d, ixr.b(sm30.L(vieVar.c - d2) + d2, -180.0d, 180.0d), 5))) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            if (!z2 && !z3 && !z4 && !z) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eke)) {
            return false;
        }
        eke ekeVar = (eke) obj;
        return Double.compare(3.0d, 3.0d) == 0 && n3l.g(80467.22489462816d, 80467.22489462816d) && Double.compare(0.75d, 0.75d) == 0 && Double.compare(this.a, ekeVar.a) == 0 && Double.compare(this.b, ekeVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + jg3.a(this.a, jg3.a(0.75d, jg3.a(80467.22489462816d, Double.hashCode(3.0d) * 31, 31), 31), 31);
    }

    public final String toString() {
        String strK = n3l.k(80467.22489462816d);
        StringBuilder sb = new StringBuilder("GeoSearchAreaPolicy(radiusMultiplier=3.0, maxRadius=");
        sb.append(strK);
        sb.append(", refreshDistanceFraction=0.75, zoomInRefreshRatio=");
        sb.append(this.a);
        return coi.l(sb, ", zoomOutRefreshRatio=", this.b, ")");
    }
}
