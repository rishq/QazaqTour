package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xmu {
    public final ymu a;
    public final bpy b;

    public xmu(ymu ymuVar, bpy bpyVar) {
        ymuVar.getClass();
        this.a = ymuVar;
        this.b = bpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xmu)) {
            return false;
        }
        xmu xmuVar = (xmu) obj;
        return this.a == xmuVar.a && this.b.equals(xmuVar.b);
    }

    public final int hashCode() {
        return Integer.hashCode(this.b.a) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SavedParksSortOption(id=" + this.a + ", label=" + this.b + ")";
    }
}
