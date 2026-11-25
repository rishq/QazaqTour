package defpackage;

import com.mapbox.common.location.GetLocationCallback;
import com.mapbox.common.location.Location;
import com.mapbox.maps.SourceDataLoaded;
import com.mapbox.maps.SourceDataLoadedCallback;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ro8 implements GetLocationCallback, SourceDataLoadedCallback {
    public final /* synthetic */ acr b;

    @Override // com.mapbox.maps.SourceDataLoadedCallback
    public void run(SourceDataLoaded sourceDataLoaded) {
        String sourceId = sourceDataLoaded.getSourceId();
        sourceId.getClass();
        this.b.mo44trySendJP2dKIU(new g5k(sourceId, sourceDataLoaded.getLoaded()));
    }

    @Override // com.mapbox.common.location.GetLocationCallback
    public void run(Location location) {
        if (location != null) {
            this.b.mo44trySendJP2dKIU(location);
        }
    }
}
