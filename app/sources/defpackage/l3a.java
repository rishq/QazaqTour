package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l3a {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l3a) && Float.compare(1.5f, 1.5f) == 0 && Float.compare(1.5f, 1.5f) == 0 && Double.compare(5.0d, 5.0d) == 0 && Double.compare(10.0d, 10.0d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(10.0d) + jg3.a(5.0d, h18.b(h18.b(Integer.hashCode(20) * 31, 1.5f, 31), 1.5f, 31), 31);
    }

    public final String toString() {
        return "ElevationWeightedMovingAverageConfig(windowSize=20, accuracyWeightingStrength=1.5, recencyWeightingStrength=1.5, elevationChangeThreshold=5.0, distanceThreshold=10.0)";
    }
}
