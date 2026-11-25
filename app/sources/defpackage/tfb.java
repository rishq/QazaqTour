package defpackage;

import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tfb {
    public final uad a;
    public final q3c b;
    public final hvb c;
    public final iek d;
    public final rhl e;
    public final io6 f;
    public final acb g;
    public final acb h;
    public final acb i;

    public tfb(uad uadVar, q3c q3cVar, hvb hvbVar, iek iekVar, m4w m4wVar, io6 io6Var, acb acbVar, acb acbVar2, acb acbVar3) {
        uadVar.getClass();
        q3cVar.getClass();
        hvbVar.getClass();
        iekVar.getClass();
        m4wVar.getClass();
        io6Var.getClass();
        this.a = uadVar;
        this.b = q3cVar;
        this.c = hvbVar;
        this.d = iekVar;
        this.e = m4wVar;
        this.f = io6Var;
        this.g = acbVar;
        this.h = acbVar2;
        this.i = acbVar3;
    }

    public final rie a(eek eekVar) {
        MapboxMap mapboxMapDeprecated;
        MapView mapView = (MapView) this.h.invoke();
        if (mapView == null || (mapboxMapDeprecated = mapView.getMapboxMapDeprecated()) == null) {
            return null;
        }
        return vbh.k(mapboxMapDeprecated, eekVar);
    }
}
