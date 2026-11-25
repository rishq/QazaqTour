package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j8s implements m8s {
    public final bpy a;
    public final ris b = ris.Medium;

    public j8s(bpy bpyVar) {
        this.a = bpyVar;
    }

    @Override // defpackage.m8s
    public final cpy a() {
        return this.a;
    }

    @Override // defpackage.m8s
    public final ris b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j8s) && this.a.equals(((j8s) obj).a);
    }

    public final int hashCode() {
        return Integer.hashCode(this.a.a);
    }

    public final String toString() {
        return "Completed(textToSpeak=" + this.a + ")";
    }
}
