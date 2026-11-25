package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z9t implements bat {
    public final urh a;
    public final boolean b;
    public final i1r c;

    public z9t(urh urhVar, boolean z, i1r i1rVar) {
        this.a = urhVar;
        this.b = z;
        this.c = i1rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z9t)) {
            return false;
        }
        z9t z9tVar = (z9t) obj;
        return this.a.equals(z9tVar.a) && this.b == z9tVar.b && this.c == z9tVar.c;
    }

    public final int hashCode() {
        int iB = jg3.b(this.a.hashCode() * 31, 31, this.b);
        i1r i1rVar = this.c;
        return iB + (i1rVar == null ? 0 : i1rVar.hashCode());
    }

    public final String toString() {
        return "Layer(definition=" + this.a + ", isProminent=" + this.b + ", premiumBadge=" + this.c + ")";
    }
}
