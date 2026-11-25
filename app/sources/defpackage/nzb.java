package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nzb implements rzb {
    public final joq a;
    public final boolean b;

    public nzb(joq joqVar, boolean z) {
        this.a = joqVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nzb) {
            nzb nzbVar = (nzb) obj;
            if (this.a == nzbVar.a && this.b == nzbVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DeselectPoi(poiPin=" + this.a + ", fromPinTap=" + this.b + ")";
    }
}
