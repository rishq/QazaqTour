package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gyw {
    public final bpy a;
    public final tfg b;

    public gyw(bpy bpyVar, tfg tfgVar) {
        this.a = bpyVar;
        this.b = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gyw)) {
            return false;
        }
        gyw gywVar = (gyw) obj;
        return this.a.equals(gywVar.a) && this.b.equals(gywVar.b);
    }

    public final int hashCode() {
        return this.b.b.hashCode() + (Integer.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "SplitsOverlayViewState(distanceHeader=" + this.a + ", rows=" + this.b + ")";
    }
}
