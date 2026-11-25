package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oqb implements sqb {
    public final long b;
    public final nqb c;

    public oqb(long j, nqb nqbVar) {
        nqbVar.getClass();
        this.b = j;
        this.c = nqbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oqb)) {
            return false;
        }
        oqb oqbVar = (oqb) obj;
        return c0f.B(this.b, oqbVar.b) && this.c == oqbVar.c;
    }

    @Override // defpackage.sqb
    public final boolean f() {
        return true;
    }

    public final int hashCode() {
        return this.c.hashCode() + (c0f.H(this.b) * 31);
    }

    public final String toString() {
        return "Place(id=" + c0f.O(this.b) + ", type=" + this.c + ")";
    }
}
