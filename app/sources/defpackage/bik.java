package defpackage;

import com.mapbox.maps.MapboxMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bik implements p6o {
    public final /* synthetic */ cik a;
    public final /* synthetic */ acr b;

    public bik(cik cikVar, acr acrVar) {
        this.a = cikVar;
        this.b = acrVar;
    }

    @Override // defpackage.p6o
    public final void a(p9w p9wVar) {
        MapboxMap mapboxMap = this.a.b;
        if (mapboxMap != null) {
            this.b.mo44trySendJP2dKIU(new e5k(v44.a(mapboxMap.getCameraState(), mapboxMap)));
        }
    }

    @Override // defpackage.p6o
    public final void c(p9w p9wVar) {
        MapboxMap mapboxMap = this.a.b;
        if (mapboxMap != null) {
            this.b.mo44trySendJP2dKIU(new d5k(v44.a(mapboxMap.getCameraState(), mapboxMap)));
        }
    }

    @Override // defpackage.p6o
    public final void b(p9w p9wVar) {
    }
}
