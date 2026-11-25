package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dpc extends xpc {
    public final long b;
    public final rbg c;
    public final y60 d;
    public final lvp e;

    public dpc(long j, rbg rbgVar, y60 y60Var, lvp lvpVar) {
        super(j);
        this.b = j;
        this.c = rbgVar;
        this.d = y60Var;
        this.e = lvpVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dpc)) {
            return false;
        }
        dpc dpcVar = (dpc) obj;
        return this.b == dpcVar.b && this.c.equals(dpcVar.c) && this.d.equals(dpcVar.d) && this.e.equals(dpcVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + (Long.hashCode(this.b) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ImageSliderUiModel(id=" + this.b + ", imageId=" + this.c + ", trailIdentity=" + this.d + ", inListCount=" + this.e + ")";
    }
}
