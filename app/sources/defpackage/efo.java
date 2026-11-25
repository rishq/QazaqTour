package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class efo {
    public final bpy a;
    public final e9g b = c9g.b;

    public efo(bpy bpyVar) {
        this.a = bpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof efo)) {
            return false;
        }
        efo efoVar = (efo) obj;
        return this.a.equals(efoVar.a) && this.b.equals(efoVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((fx8.F.hashCode() + (Integer.hashCode(this.a.a) * 31)) * 31);
    }

    public final String toString() {
        return "OverflowMenuButtonViewState(text=" + this.a + ", iconSource=" + fx8.F + ", iconStyle=" + this.b + ")";
    }
}
