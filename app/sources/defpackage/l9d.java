package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l9d extends o9d {
    public final d9d b;
    public final m05 c;

    public l9d(d9d d9dVar, m05 m05Var) {
        this.b = d9dVar;
        this.c = m05Var;
    }

    public final d9d b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l9d)) {
            return false;
        }
        l9d l9dVar = (l9d) obj;
        return this.b.equals(l9dVar.b) && this.c.equals(l9dVar.c);
    }

    public final int hashCode() {
        return Integer.hashCode(this.c.b) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Attribution(padding=" + this.b + ", iconColor=" + this.c + ")";
    }
}
