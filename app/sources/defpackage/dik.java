package defpackage;

import com.mapbox.maps.MapView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dik extends t5k {
    public final MapView b;
    public o5o c;
    public s5o d;

    public dik(MapView mapView, o5o o5oVar, s5o s5oVar) {
        this.b = mapView;
        this.c = o5oVar;
        this.d = s5oVar;
    }

    @Override // defpackage.t5k
    public final void d(t5k t5kVar) {
        t5kVar.getClass();
        tke tkeVarT0 = ut3.t0(this.b);
        o5o o5oVar = this.c;
        if (o5oVar != null) {
            ((fle) tkeVarT0).n.add(o5oVar);
        }
        s5o s5oVar = this.d;
        if (s5oVar != null) {
            ((fle) tkeVarT0).o.add(s5oVar);
        }
    }

    @Override // defpackage.t5k
    public final void e() {
        tke tkeVarT0 = ut3.t0(this.b);
        o5o o5oVar = this.c;
        if (o5oVar != null) {
            ((fle) tkeVarT0).n.remove(o5oVar);
        }
        s5o s5oVar = this.d;
        if (s5oVar != null) {
            ((fle) tkeVarT0).o.remove(s5oVar);
        }
    }

    @Override // defpackage.t5k
    public final void g(t5k t5kVar) {
        t5kVar.getClass();
        tke tkeVarT0 = ut3.t0(this.b);
        o5o o5oVar = this.c;
        if (o5oVar != null) {
            ((fle) tkeVarT0).n.remove(o5oVar);
        }
        s5o s5oVar = this.d;
        if (s5oVar != null) {
            ((fle) tkeVarT0).o.remove(s5oVar);
        }
    }

    public final String toString() {
        return "MapboxMapNode()";
    }
}
