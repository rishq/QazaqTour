package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vdo {
    public final boolean a;
    public final bpy b;

    public vdo(bpy bpyVar, boolean z) {
        this.a = z;
        this.b = bpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vdo)) {
            return false;
        }
        vdo vdoVar = (vdo) obj;
        return this.a == vdoVar.a && this.b.equals(vdoVar.b);
    }

    public final int hashCode() {
        return Integer.hashCode(this.b.a) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "OutdoorLensFabButtonViewState(isNewBadgeVisible=" + this.a + ", buttonText=" + this.b + ")";
    }
}
