package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w5y implements y5y {
    public final rcg a;
    public final x5y b;
    public final v5y c;
    public final o7l d;

    public w5y(rcg rcgVar, x5y x5yVar, v5y v5yVar, o7l o7lVar) {
        o7lVar.getClass();
        this.a = rcgVar;
        this.b = x5yVar;
        this.c = v5yVar;
        this.d = o7lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w5y)) {
            return false;
        }
        w5y w5yVar = (w5y) obj;
        return this.a.equals(w5yVar.a) && this.b.equals(w5yVar.b) && this.c.equals(w5yVar.c) && this.d.equals(w5yVar.d);
    }

    public final int hashCode() {
        return (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31;
    }

    public final String toString() {
        return "ImageAsync(imageRequest=" + this.a + ", errorImage=" + this.b + ", loadingShimmer=" + this.c + ", modifier=" + this.d + ", contentDescription=null)";
    }
}
