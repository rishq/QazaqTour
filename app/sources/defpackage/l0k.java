package defpackage;

import com.mapbox.common.Cancelable;
import com.mapbox.maps.MapInteraction;
import com.mapbox.maps.PlatformEventInfo;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public interface l0k {
    Cancelable addInteraction(MapInteraction mapInteraction);

    void dispatch(PlatformEventInfo platformEventInfo);
}
