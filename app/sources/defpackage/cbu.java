package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cbu {
    public final tfg a;
    public final tfg b;
    public final tfg c;
    public final boolean d;

    public cbu(tfg tfgVar, tfg tfgVar2, tfg tfgVar3, boolean z) {
        this.a = tfgVar;
        this.b = tfgVar2;
        this.c = tfgVar3;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cbu)) {
            return false;
        }
        cbu cbuVar = (cbu) obj;
        return this.a.equals(cbuVar.a) && this.b.equals(cbuVar.b) && this.c.equals(cbuVar.c) && this.d == cbuVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + fbu.b(fbu.b(this.a.b.hashCode() * 31, 31, this.b.b), 31, this.c.b);
    }

    public final String toString() {
        return "RoutingOptionsViewState(optimizeFor=" + this.a + ", elevationGain=" + this.b + ", surfaceTypes=" + this.c + ", applyToNewEditsOnly=" + this.d + ")";
    }
}
