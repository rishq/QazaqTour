package defpackage;

import com.mapbox.maps.MapboxMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class aik implements n6o {
    public final /* synthetic */ cik a;
    public final /* synthetic */ acr b;

    public aik(cik cikVar, acr acrVar) {
        this.a = cikVar;
        this.b = acrVar;
    }

    @Override // defpackage.n6o
    public final void a(m2x m2xVar) {
        m2xVar.getClass();
        MapboxMap mapboxMap = this.a.b;
        if (mapboxMap != null) {
            this.b.mo44trySendJP2dKIU(new a5k(v44.a(mapboxMap.getCameraState(), mapboxMap)));
        }
    }

    @Override // defpackage.n6o
    public final void b(m2x m2xVar) {
        m2xVar.getClass();
        MapboxMap mapboxMap = this.a.b;
        if (mapboxMap != null) {
            this.b.mo44trySendJP2dKIU(new z4k(v44.a(mapboxMap.getCameraState(), mapboxMap)));
        }
    }

    @Override // defpackage.n6o
    public final void c(m2x m2xVar) {
        m2xVar.getClass();
        MapboxMap mapboxMap = this.a.b;
        if (mapboxMap != null) {
            this.b.mo44trySendJP2dKIU(new b5k(v44.a(mapboxMap.getCameraState(), mapboxMap)));
        }
    }
}
