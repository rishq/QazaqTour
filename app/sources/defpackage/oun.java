package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class oun {
    public static final nun Companion = new nun();
    public final int a;
    public final int b;

    public /* synthetic */ oun(int i, int i2, int i3) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, mun.a.getDescriptor());
            throw null;
        }
        this.a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oun)) {
            return false;
        }
        oun ounVar = (oun) obj;
        return this.a == ounVar.a && this.b == ounVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return fbu.e(this.a, this.b, "ObservationStatsDataApiResponse(sightings=", ", species=", ")");
    }
}
