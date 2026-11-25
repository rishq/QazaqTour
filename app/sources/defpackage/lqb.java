package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lqb implements sqb {
    public final pqb b;

    public lqb(pqb pqbVar) {
        this.b = pqbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lqb) && this.b.equals(((lqb) obj).b);
    }

    @Override // defpackage.sqb
    public final boolean f() {
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Center(center=" + this.b + ")";
    }
}
