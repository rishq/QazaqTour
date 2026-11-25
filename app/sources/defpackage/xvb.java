package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xvb {
    public final z7b a;
    public final jv1 b;
    public final ybb c;
    public final ybb d;
    public final uu1 e;

    public xvb(z7b z7bVar, jv1 jv1Var, ybb ybbVar, ybb ybbVar2, uu1 uu1Var) {
        this.a = z7bVar;
        this.b = jv1Var;
        this.c = ybbVar;
        this.d = ybbVar2;
        this.e = uu1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xvb) {
            xvb xvbVar = (xvb) obj;
            return this.a.equals(xvbVar.a) && this.b.equals(xvbVar.b) && this.c == xvbVar.c && this.d == xvbVar.d && this.e == xvbVar.e;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ExploreStickyContentCallbacks(onRecenterMapButtonClick=" + this.a + ", onCustomRouteClick=" + this.b + ", onUpdateTrailCountState=" + this.c + ", onOverlayLegendUiEvent=" + this.d + ", onCardView=" + this.e + ")";
    }
}
