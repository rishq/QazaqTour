package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yil {
    public final bpy a;
    public final bpy b;

    public yil(bpy bpyVar, bpy bpyVar2) {
        this.a = bpyVar;
        this.b = bpyVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yil)) {
            return false;
        }
        yil yilVar = (yil) obj;
        return this.a.equals(yilVar.a) && this.b.equals(yilVar.b);
    }

    public final int hashCode() {
        return Integer.hashCode(this.b.a) + (Integer.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "RequestErrorDialog(title=" + this.a + ", description=" + this.b + ")";
    }
}
