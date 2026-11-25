package com.mapbox.maps.interactions;

import com.mapbox.maps.interactions.FeatureState;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mapbox/maps/interactions/FeatureStateCallback;", "FS", "Lcom/mapbox/maps/interactions/FeatureState;", "", "onFeatureState", "", "state", "(Lcom/mapbox/maps/interactions/FeatureState;)V", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface FeatureStateCallback<FS extends FeatureState> {
    void onFeatureState(FS state);
}
