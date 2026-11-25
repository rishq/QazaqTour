package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class osm extends ul2 {
    public final pd00 a;
    public final String b;

    public osm(pd00 pd00Var, String str) {
        this.a = pd00Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof osm)) {
            return false;
        }
        osm osmVar = (osm) obj;
        return this.a.equals(osmVar.a) && this.b.equals(osmVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "OnCreateTrailPhotoSelectionEvent(trailPhoto=" + this.a + ", selectionKey=" + this.b + ")";
    }
}
