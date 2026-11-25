package defpackage;

import com.mapbox.maps.MapLoadingError;
import com.mapbox.maps.MapLoadingErrorCallback;
import com.mapbox.maps.NativeObserver;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zll implements MapLoadingErrorCallback {
    @Override // com.mapbox.maps.MapLoadingErrorCallback
    public final void run(MapLoadingError mapLoadingError) {
        NativeObserver.addOnMapLoadErrorListener$lambda$5(null, mapLoadingError);
    }
}
