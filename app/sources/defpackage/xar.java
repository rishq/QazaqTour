package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xar {
    public final int a;

    public xar(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xar) && this.a == ((xar) obj).a && Double.compare(1.0d, 1.0d) == 0 && Double.compare(1.0E-4d, 1.0E-4d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(1.0E-4d) + jg3.a(1.0d, d6e.a(3, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return d6e.h(this.a, "ProcessModelConstants(systemOrder=", ", systemDimensions=3, timeStep=1.0, initialDensity=1.0E-4)");
    }
}
