package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a5r {
    public final bpy a;

    public a5r(bpy bpyVar) {
        this.a = bpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a5r) && this.a.equals(((a5r) obj).a);
    }

    public final int hashCode() {
        return Integer.hashCode(this.a.a) * 31;
    }

    public final String toString() {
        return "PrimaryButtonState(text=" + this.a + ", icon=null)";
    }
}
