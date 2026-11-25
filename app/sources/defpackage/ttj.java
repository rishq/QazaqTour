package defpackage;

import com.mapbox.maps.CameraChangedCoalesced;
import com.mapbox.maps.CameraChangedCoalescedCallback;
import com.mapbox.maps.MapController;
import com.mapbox.maps.StyleDataLoaded;
import com.mapbox.maps.StyleDataLoadedCallback;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ttj implements CameraChangedCoalescedCallback, StyleDataLoadedCallback {
    public final /* synthetic */ MapController b;

    public /* synthetic */ ttj(MapController mapController) {
        this.b = mapController;
    }

    @Override // com.mapbox.maps.CameraChangedCoalescedCallback
    public void run(CameraChangedCoalesced cameraChangedCoalesced) {
        MapController._init_$lambda$0(this.b, cameraChangedCoalesced);
    }

    @Override // com.mapbox.maps.StyleDataLoadedCallback
    public void run(StyleDataLoaded styleDataLoaded) {
        MapController._init_$lambda$2(this.b, styleDataLoaded);
    }
}
