package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g65 {
    public final kyo a;
    public final oyo b;
    public final n75 c;

    public g65(kyo kyoVar, oyo oyoVar, n75 n75Var) {
        this.a = kyoVar;
        this.b = oyoVar;
        this.c = n75Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g65)) {
            return false;
        }
        g65 g65Var = (g65) obj;
        return this.a == g65Var.a && this.b == g65Var.b && this.c == g65Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "GroupiePagingItems(pagedItem=" + this.a + ", pagedManagerItem=" + this.b + ", feedPagingExceptionLogger=" + this.c + ")";
    }
}
