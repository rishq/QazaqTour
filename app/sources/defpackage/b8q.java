package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b8q {
    public final lyo a;
    public final oyo b;

    public b8q(lyo lyoVar, oyo oyoVar) {
        this.a = lyoVar;
        this.b = oyoVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b8q)) {
            return false;
        }
        b8q b8qVar = (b8q) obj;
        return this.a == b8qVar.a && this.b == b8qVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GroupiePagingItems(pagedItem=" + this.a + ", pagedManagerItem=" + this.b + ")";
    }
}
