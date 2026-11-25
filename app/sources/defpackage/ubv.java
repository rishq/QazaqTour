package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ubv {
    public final apy a;
    public final rbv b;

    public ubv(apy apyVar, rbv rbvVar) {
        rbvVar.getClass();
        this.a = apyVar;
        this.b = rbvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ubv)) {
            return false;
        }
        ubv ubvVar = (ubv) obj;
        return this.a.equals(ubvVar.a) && this.b == ubvVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "SegmentAlertViewState(message=" + this.a + ", level=" + this.b + ")";
    }
}
