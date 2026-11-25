package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s920 {
    public final double a = 1.25d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s920) && Double.compare(0.3d, 0.3d) == 0 && Double.compare(0.25d, 0.25d) == 0 && Double.compare(0.5d, 0.5d) == 0 && Double.compare(3.5d, 3.5d) == 0 && Double.compare(15.0d, 15.0d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(15.0d) + jg3.a(3.5d, d6e.a(5, jg3.a(0.5d, jg3.a(0.25d, Double.hashCode(0.3d) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "UserTrajectoryConfiguration(indexPenalty=0.3, displacementStepThresholdMeters=0.25, reverseDirectionPenalty=0.5, directionBufferSize=5, directionStepChangeThresholdMeters=3.5, distanceDecayMeters=15.0)";
    }
}
