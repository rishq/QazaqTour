package defpackage;

import com.mapbox.maps.CameraAnimationHint;
import com.mapbox.maps.MapOptions;
import com.mapbox.maps.Size;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface xdk {
    MapOptions getMapOptions();

    Size getSize();

    void setCameraAnimationHint(CameraAnimationHint cameraAnimationHint);

    void setGestureInProgress(boolean z);

    void setUserAnimationInProgress(boolean z);
}
