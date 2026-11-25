package com.mapbox.common;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Geometry;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface TileStoreObserver {
    void onRegionGeometryChanged(String str, Geometry geometry);

    void onRegionLoadFinished(String str, Expected<TileRegionError, TileRegion> expected);

    void onRegionLoadProgress(String str, TileRegionLoadProgress tileRegionLoadProgress);

    void onRegionMetadataChanged(String str, Value value);

    void onRegionRemoved(String str);
}
