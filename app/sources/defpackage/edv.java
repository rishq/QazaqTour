package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class edv {
    public final apy a;
    public final tfg b;

    public edv(apy apyVar, tfg tfgVar) {
        this.a = apyVar;
        this.b = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof edv)) {
            return false;
        }
        edv edvVar = (edv) obj;
        return this.a.equals(edvVar.a) && this.b.equals(edvVar.b);
    }

    public final int hashCode() {
        return this.b.b.hashCode() + (this.a.a.hashCode() * 31);
    }

    public final String toString() {
        return "SegmentSelectorViewState(routeName=" + this.a + ", segments=" + this.b + ")";
    }
}
