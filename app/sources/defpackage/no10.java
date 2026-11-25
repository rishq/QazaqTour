package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class no10 implements uo10 {
    public final ccc a;

    public no10(ccc cccVar) {
        cccVar.getClass();
        this.a = cccVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof no10) && this.a == ((no10) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OpenFeatureBenefits(variant=" + this.a + ")";
    }
}
