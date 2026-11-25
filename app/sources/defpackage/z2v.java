package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class z2v {
    public final bpy a;
    public final tfg b;

    public z2v(bpy bpyVar, tfg tfgVar) {
        this.a = bpyVar;
        this.b = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z2v)) {
            return false;
        }
        z2v z2vVar = (z2v) obj;
        return this.a.equals(z2vVar.a) && this.b.equals(z2vVar.b);
    }

    public final int hashCode() {
        return this.b.b.hashCode() + (Integer.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "SearchHint(staticText=" + this.a + ", spinnerText=" + this.b + ")";
    }
}
