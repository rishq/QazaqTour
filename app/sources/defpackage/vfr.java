package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vfr {
    public final ufr a;
    public final ofr b;

    public vfr(ufr ufrVar, ofr ofrVar) {
        this.a = ufrVar;
        this.b = ofrVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vfr)) {
            return false;
        }
        vfr vfrVar = (vfr) obj;
        return this.a.equals(vfrVar.a) && this.b.equals(vfrVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ProgressContentViewState(statSelection=" + this.a + ", chart=" + this.b + ")";
    }
}
