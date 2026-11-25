package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zih {
    public final bjh a;
    public final dbr b;

    public zih(bjh bjhVar, dbr dbrVar) {
        bjhVar.getClass();
        this.a = bjhVar;
        this.b = dbrVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zih) {
            zih zihVar = (zih) obj;
            if (this.a == zihVar.a && this.b == zihVar.b && Double.compare(1.0E-4d, 1.0E-4d) == 0 && Double.compare(1.0d, 1.0d) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return jg3.a(1.0d, jg3.a(1.0E-4d, (this.b.hashCode() + d6e.a(3, this.a.hashCode() * 31, 31)) * 31, 961), 31);
    }

    public final String toString() {
        return "KinematicFilterConfiguration(systemOrder=" + this.a + ", spatialDimensions=3, processNoiseStrategy=" + this.b + ", initialProcessNoiseDensity=1.0E-4, measurementMatrix=null, timeStep=1.0, gatingThreshold=null)";
    }
}
