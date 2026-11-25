package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bxs {
    public final dz1 a;
    public final ubd b;
    public final axs c;

    public bxs(dz1 dz1Var, ubd ubdVar, axs axsVar) {
        this.a = dz1Var;
        this.b = ubdVar;
        this.c = axsVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bxs)) {
            return false;
        }
        bxs bxsVar = (bxs) obj;
        return this.a.equals(bxsVar.a) && this.b.equals(bxsVar.b) && this.c.equals(bxsVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "RelativePoiWrapper(poi=" + this.a + ", nodePosition=" + this.b + ", relativeLocation=" + this.c + ")";
    }
}
