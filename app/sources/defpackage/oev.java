package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class oev implements tev {
    public final pev a;

    public oev(pev pevVar) {
        this.a = pevVar;
    }

    @Override // defpackage.tev
    public final pev c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof oev) && this.a.equals(((oev) obj).a);
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public final String toString() {
        return "BareCoordinate(coordinate=" + this.a + ")";
    }
}
