package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tu {
    public final bpy a;
    public final tfg b;

    public tu(bpy bpyVar, tfg tfgVar) {
        this.a = bpyVar;
        this.b = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tu)) {
            return false;
        }
        tu tuVar = (tu) obj;
        return this.a.equals(tuVar.a) && this.b.equals(tuVar.b);
    }

    public final int hashCode() {
        return this.b.b.hashCode() + (Integer.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "AdditionalQuestion(title=" + this.a + ", items=" + this.b + ")";
    }
}
