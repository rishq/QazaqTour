package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fyw {
    public final apy a;
    public final apy b;
    public final float c;
    public final uoy d;

    public fyw(apy apyVar, apy apyVar2, float f, uoy uoyVar) {
        this.a = apyVar;
        this.b = apyVar2;
        this.c = f;
        this.d = uoyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fyw)) {
            return false;
        }
        fyw fywVar = (fyw) obj;
        return this.a.equals(fywVar.a) && this.b.equals(fywVar.b) && Float.compare(this.c, fywVar.c) == 0 && this.d.equals(fywVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + h18.b(cy3.b(this.a.a.hashCode() * 31, 31, this.b.a), this.c, 31);
    }

    public final String toString() {
        return "SplitRow(distance=" + this.a + ", pace=" + this.b + ", paceBarFraction=" + this.c + ", elevationGain=" + this.d + ")";
    }
}
