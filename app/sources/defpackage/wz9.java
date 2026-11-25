package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wz9 {
    public final tfg a;
    public final boolean b;
    public final int c;

    public wz9(tfg tfgVar, boolean z, int i) {
        this.a = tfgVar;
        this.b = z;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wz9)) {
            return false;
        }
        wz9 wz9Var = (wz9) obj;
        return this.a.equals(wz9Var.a) && this.b == wz9Var.b && this.c == wz9Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + jg3.b(this.a.b.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EditorialListsViewState(editorialListTiles=");
        sb.append(this.a);
        sb.append(", isShowMoreButtonVisible=");
        sb.append(this.b);
        sb.append(", visibleTileCount=");
        return d6e.q(sb, ")", this.c);
    }
}
