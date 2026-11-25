package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zgb {
    public final ygb a;
    public final xgb b;
    public final wgb c;
    public final boolean d;

    public zgb(ygb ygbVar, xgb xgbVar, wgb wgbVar, boolean z) {
        this.a = ygbVar;
        this.b = xgbVar;
        this.c = wgbVar;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zgb)) {
            return false;
        }
        zgb zgbVar = (zgb) obj;
        return this.a.equals(zgbVar.a) && this.b.equals(zgbVar.b) && this.c.equals(zgbVar.c) && this.d == zgbVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Top(layerAnd3dPill=" + this.a + ", compass=" + this.b + ", appliedLayers=" + this.c + ", loadingIndicatorVisible=" + this.d + ")";
    }
}
