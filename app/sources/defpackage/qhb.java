package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qhb {
    public final jv1 a;
    public final acb b;
    public final ybb c;
    public final z7b d;
    public final vi7 e;
    public final vi7 f;
    public final acb g;
    public final ybb h;
    public final z7b i;
    public final z7b j;
    public final z7b k;
    public final acb l;
    public final vi7 m;
    public final ybb n;
    public final vi7 o;

    public qhb(jv1 jv1Var, acb acbVar, ybb ybbVar, z7b z7bVar, vi7 vi7Var, vi7 vi7Var2, acb acbVar2, ybb ybbVar2, z7b z7bVar2, z7b z7bVar3, z7b z7bVar4, acb acbVar3, vi7 vi7Var3, ybb ybbVar3, vi7 vi7Var4) {
        this.a = jv1Var;
        this.b = acbVar;
        this.c = ybbVar;
        this.d = z7bVar;
        this.e = vi7Var;
        this.f = vi7Var2;
        this.g = acbVar2;
        this.h = ybbVar2;
        this.i = z7bVar2;
        this.j = z7bVar3;
        this.k = z7bVar4;
        this.l = acbVar3;
        this.m = vi7Var3;
        this.n = ybbVar3;
        this.o = vi7Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qhb) {
            qhb qhbVar = (qhb) obj;
            if (this.a.equals(qhbVar.a) && this.b == qhbVar.b && this.c == qhbVar.c && this.d.equals(qhbVar.d) && this.e.equals(qhbVar.e) && this.f.equals(qhbVar.f) && this.g == qhbVar.g && this.h == qhbVar.h && this.i.equals(qhbVar.i) && this.j.equals(qhbVar.j) && this.k.equals(qhbVar.k) && this.l == qhbVar.l && this.m.equals(qhbVar.m) && this.n == qhbVar.n && this.o.equals(qhbVar.o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ExploreMapLayerCallbacks(onNewSheetScopeState=" + this.a + ", onMapReady=" + this.b + ", onSetMapView=" + this.c + ", createFlexMapBoundsChangeFlow=" + this.d + ", onShowLandBoundariesDetail=" + this.e + ", onHideResultsBottomSheet=" + this.f + ", onDownloadAreaZoomIn=" + this.g + ", onLayerClick=" + this.h + ", on2dClick=" + this.i + ", on3dClick=" + this.j + ", onCompassButtonClick=" + this.k + ", onSatelliteIamDismiss=" + this.l + ", onSetSatelliteIamDismissType=" + this.m + ", onRemoveOverlay=" + this.n + ", onOverlayCardShowingChange=" + this.o + ")";
    }
}
