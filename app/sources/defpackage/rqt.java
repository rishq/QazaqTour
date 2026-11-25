package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rqt {
    public final tfg a;
    public final tfg b;

    public rqt(tfg tfgVar, tfg tfgVar2) {
        this.a = tfgVar;
        this.b = tfgVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rqt)) {
            return false;
        }
        rqt rqtVar = (rqt) obj;
        return this.a.equals(rqtVar.a) && this.b.equals(rqtVar.b);
    }

    public final int hashCode() {
        return this.b.b.hashCode() + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "ReviewTrailConditionViewState(trailConditions=" + this.a + ", selectedTrailConditions=" + this.b + ")";
    }
}
