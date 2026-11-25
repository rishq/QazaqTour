package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w1t {
    public final String a;
    public final bho b;
    public final pjo c;
    public final double d;
    public final djo e;

    public w1t(String str, bho bhoVar, pjo pjoVar, double d, djo djoVar) {
        this.a = str;
        this.b = bhoVar;
        this.c = pjoVar;
        this.d = d;
        this.e = djoVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w1t) {
            w1t w1tVar = (w1t) obj;
            if (this.a.equals(w1tVar.a) && this.b.equals(w1tVar.b) && this.c.equals(w1tVar.c) && Double.compare(this.d, w1tVar.d) == 0 && this.e.equals(w1tVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + jg3.a(this.d, (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "RenderableOverlay(id=" + iho.a(this.a) + ", definition=" + this.b + ", config=" + this.c + ", opacity=" + qio.a(this.d) + ", parameters=" + this.e + ")";
    }
}
