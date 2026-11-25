package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bav implements dav {
    public final b9v a;

    public bav(b9v b9vVar) {
        this.a = b9vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bav) && this.a == ((bav) obj).a;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(3) * 31;
        b9v b9vVar = this.a;
        return iHashCode + (b9vVar == null ? 0 : b9vVar.hashCode());
    }

    public final String toString() {
        return "TileGrid(columns=3, infoAction=" + this.a + ")";
    }
}
