package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rux implements sux {
    public final tfg a;
    public final boolean b;

    public rux(tfg tfgVar, boolean z) {
        this.a = tfgVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rux)) {
            return false;
        }
        rux ruxVar = (rux) obj;
        return this.a.equals(ruxVar.a) && this.b == ruxVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "Ready(surfaceTypes=" + this.a + ", showProportionalBar=" + this.b + ")";
    }
}
