package defpackage;

import com.mapbox.maps.MapLoaded;
import com.mapbox.maps.MapLoadedCallback;
import com.mapbox.maps.SourceDataLoaded;
import com.mapbox.maps.SourceDataLoadedCallback;
import com.mapbox.maps.StyleLoaded;
import com.mapbox.maps.StyleLoadedCallback;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rvj implements SourceDataLoadedCallback, MapLoadedCallback, StyleLoadedCallback {
    public final /* synthetic */ gxj b;

    public /* synthetic */ rvj(gxj gxjVar) {
        this.b = gxjVar;
    }

    @Override // com.mapbox.maps.SourceDataLoadedCallback
    public void run(SourceDataLoaded sourceDataLoaded) {
        Object value;
        Object next;
        sourceDataLoaded.getClass();
        gxj gxjVar = this.b;
        e6x e6xVar = gxjVar.O;
        ofy ofyVar = gxjVar.n;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, sjk.i((Map) value, new Pair(sourceDataLoaded.getSourceId(), sourceDataLoaded.getLoaded()))));
        String dataId = sourceDataLoaded.getDataId();
        if (dataId != null) {
            Iterator<E> it = dgc.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.f(((dgc) next).getId(), dataId));
            dgc dgcVar = (dgc) next;
            if (dgcVar == null) {
                dgcVar = dgc.Undefined;
            }
            int i = vvj.a[dgcVar.ordinal()];
            if (i == 1) {
                ofyVar.c(ykb.TrailPinSelectionToPolylineDrawn);
            } else if (i == 2) {
                ofyVar.c(ykb.TrailMiniCardDisplayedToPolylineDrawn);
            } else {
                if (i == 3) {
                    return;
                }
                k530.a();
            }
        }
    }

    @Override // com.mapbox.maps.MapLoadedCallback
    public void run(MapLoaded mapLoaded) {
        mapLoaded.getClass();
        gxj gxjVar = this.b;
        ln1.f0(a930.G(gxjVar), null, null, new xvj(gxjVar, null, (byte) 4), 3);
    }

    @Override // com.mapbox.maps.StyleLoadedCallback
    public void run(StyleLoaded styleLoaded) {
        styleLoaded.getClass();
        gxj gxjVar = this.b;
        ln1.f0(a930.G(gxjVar), null, null, new cwj(gxjVar, null, (byte) 1), 3);
    }
}
