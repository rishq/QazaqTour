package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ay6 {
    public final tfg a;
    public final puq b;
    public final puq c;

    public ay6(tfg tfgVar, puq puqVar, puq puqVar2) {
        this.a = tfgVar;
        this.b = puqVar;
        this.c = puqVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ay6)) {
            return false;
        }
        ay6 ay6Var = (ay6) obj;
        return this.a.equals(ay6Var.a) && this.b.equals(ay6Var.b) && this.c.equals(ay6Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "CropRecordingMapViewState(routeHandles=" + this.a + ", polylineViewStateAll=" + this.b + ", polylineViewStateCrop=" + this.c + ")";
    }
}
