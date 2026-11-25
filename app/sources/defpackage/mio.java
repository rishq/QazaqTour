package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mio {
    public final qlo a;
    public final i1r b;

    public mio(qlo qloVar, i1r i1rVar) {
        qloVar.getClass();
        this.a = qloVar;
        this.b = i1rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mio)) {
            return false;
        }
        mio mioVar = (mio) obj;
        return this.a == mioVar.a && this.b == mioVar.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        i1r i1rVar = this.b;
        return iHashCode + (i1rVar == null ? 0 : i1rVar.hashCode());
    }

    public final String toString() {
        return "OverlayMenuOption(overlayType=" + this.a + ", premiumBadge=" + this.b + ")";
    }
}
