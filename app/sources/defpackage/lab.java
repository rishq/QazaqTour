package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lab implements rab {
    public final eab a;

    public lab(eab eabVar) {
        eabVar.getClass();
        this.a = eabVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lab) && this.a == ((lab) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DistanceAwaySliderTapped(searchOrigin=" + this.a + ")";
    }
}
