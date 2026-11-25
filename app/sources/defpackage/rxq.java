package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rxq implements sxq {
    public final bpy a;
    public final nxq b;
    public final x8g c;

    public rxq(bpy bpyVar, nxq nxqVar, x8g x8gVar) {
        this.a = bpyVar;
        this.b = nxqVar;
        this.c = x8gVar;
    }

    @Override // defpackage.sxq
    public final nxq a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rxq)) {
            return false;
        }
        rxq rxqVar = (rxq) obj;
        return this.a.equals(rxqVar.a) && this.b.equals(rxqVar.b) && this.c.equals(rxqVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a.a) * 31)) * 31);
    }

    public final String toString() {
        return "Regular(text=" + this.a + ", action=" + this.b + ", iconSource=" + this.c + ")";
    }
}
