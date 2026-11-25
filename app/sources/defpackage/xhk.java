package defpackage;

import com.mapbox.maps.MapboxMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xhk implements u5o {
    public final /* synthetic */ cik a;
    public final /* synthetic */ acr b;

    public xhk(cik cikVar, acr acrVar) {
        this.a = cikVar;
        this.b = acrVar;
    }

    @Override // defpackage.u5o
    public final void a(hcl hclVar) {
        MapboxMap mapboxMap = this.a.b;
        if (mapboxMap != null) {
            this.b.mo44trySendJP2dKIU(new u4k(v44.a(mapboxMap.getCameraState(), mapboxMap)));
        }
    }

    @Override // defpackage.u5o
    public final void c(hcl hclVar) {
        MapboxMap mapboxMap = this.a.b;
        if (mapboxMap != null) {
            this.b.mo44trySendJP2dKIU(new t4k(v44.a(mapboxMap.getCameraState(), mapboxMap)));
        }
    }

    @Override // defpackage.u5o
    public final void b(hcl hclVar) {
    }
}
