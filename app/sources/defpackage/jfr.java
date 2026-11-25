package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jfr {
    public final cpy a;
    public final k5x b;
    public final boolean c;
    public final vgr d;

    public jfr(cpy cpyVar, k5x k5xVar, boolean z, vgr vgrVar) {
        vgrVar.getClass();
        this.a = cpyVar;
        this.b = k5xVar;
        this.c = z;
        this.d = vgrVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jfr)) {
            return false;
        }
        jfr jfrVar = (jfr) obj;
        return this.a.equals(jfrVar.a) && this.b.equals(jfrVar.b) && this.c == jfrVar.c && this.d == jfrVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + jg3.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
    }

    public final String toString() {
        return "Card(label=" + this.a + ", value=" + this.b + ", active=" + this.c + ", stat=" + this.d + ")";
    }
}
