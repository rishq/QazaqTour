package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class nif implements rif {
    public final oif a;
    public final float b;

    public nif(oif oifVar, float f) {
        oifVar.getClass();
        this.a = oifVar;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nif)) {
            return false;
        }
        nif nifVar = (nif) obj;
        return this.a == nifVar.a && fp9.b(this.b, nifVar.b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Pan(direction=" + this.a + ", panOffset=" + fp9.c(this.b) + ")";
    }
}
