package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fq {
    public final double a;

    public fq(double d) {
        this.a = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fq) && Double.compare(this.a, ((fq) obj).a) == 0 && Double.compare(0.3d, 0.3d) == 0 && Double.compare(8.0d, 8.0d) == 0 && Double.compare(0.8d, 0.8d) == 0 && Double.compare(0.8d, 0.8d) == 0 && Double.compare(2.0d, 2.0d) == 0 && Double.compare(4.0d, 4.0d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(4.0d) + jg3.a(2.0d, jg3.b(jg3.a(0.8d, jg3.a(0.8d, jg3.a(8.0d, d6e.a(5, jg3.a(0.3d, d6e.a(10, Double.hashCode(this.a) * 961, 31), 31), 31), 31), 31), 31), 31, true), 31);
    }

    public final String toString() {
        return u.h("AdaptiveKalmanConfiguration(qBase=", this.a, ", initialVariance=null, locationsReceivedThreshold=10, stopSpeedThreshold=0.3, stopEntryCount=5, stopExitDistance=8.0, speedAccuracyMaxToTrust=0.8, courseAccuracyMaxToTrust=0.8, trailPriorEnabled=true, trailPriorPerpendicularSigma=2.0, trailPriorHuberK=4.0)");
    }
}
