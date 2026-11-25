package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uux {
    public final cuq a;
    public final cuq b;
    public final vux c;

    public uux(cuq cuqVar, cuq cuqVar2, vux vuxVar) {
        this.a = cuqVar;
        this.b = cuqVar2;
        this.c = vuxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uux)) {
            return false;
        }
        uux uuxVar = (uux) obj;
        return this.a.equals(uuxVar.a) && this.b.equals(uuxVar.b) && this.c.equals(uuxVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Segment(polyline=" + this.a + ", elevationData=" + this.b + ", surfaceType=" + this.c + ")";
    }
}
