package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vsu {
    public final tfg a;
    public final boolean b;

    public vsu(tfg tfgVar, boolean z) {
        this.a = tfgVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vsu)) {
            return false;
        }
        vsu vsuVar = (vsu) obj;
        return this.a.equals(vsuVar.a) && this.b == vsuVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "SavedTabViewState(tabs=" + this.a + ", isSearchEnabled=" + this.b + ")";
    }
}
