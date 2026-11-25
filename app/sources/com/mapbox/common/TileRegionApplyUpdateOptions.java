package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.geojson.Point;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class TileRegionApplyUpdateOptions {
    protected long peer;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class TileRegionApplyUpdateOptionsPeerCleaner implements Runnable {
        private long peer;

        public TileRegionApplyUpdateOptionsPeerCleaner(long j) {
            this.peer = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            TileRegionApplyUpdateOptions.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public TileRegionApplyUpdateOptions(long j) {
        setPeer(j);
    }

    public static native void cleanNativePeer(long j);

    public static native TileRegionApplyUpdateOptions make();

    private native NetworkRestriction nativeGetNetworkRestriction();

    private native Integer nativeGetPriorityRadius();

    private native TileRegionCallback nativeGetPriorityRadiusCallback();

    private native Point nativeGetStartLocation();

    private native void nativeSetNetworkRestriction(NetworkRestriction networkRestriction);

    private native void nativeSetPriorityRadius(Integer num);

    private native void nativeSetPriorityRadiusCallback(TileRegionCallback tileRegionCallback);

    private native void nativeSetStartLocation(Point point);

    private void setPeer(long j) {
        this.peer = j;
        if (j == 0) {
            return;
        }
        CleanerService.register(this, new TileRegionApplyUpdateOptionsPeerCleaner(j));
    }

    public NetworkRestriction getNetworkRestriction() {
        return nativeGetNetworkRestriction();
    }

    public Integer getPriorityRadius() {
        return nativeGetPriorityRadius();
    }

    public TileRegionCallback getPriorityRadiusCallback() {
        return nativeGetPriorityRadiusCallback();
    }

    public Point getStartLocation() {
        return nativeGetStartLocation();
    }

    public void setNetworkRestriction(NetworkRestriction networkRestriction) {
        nativeSetNetworkRestriction(networkRestriction);
    }

    public void setPriorityRadius(Integer num) {
        nativeSetPriorityRadius(num);
    }

    public void setPriorityRadiusCallback(TileRegionCallback tileRegionCallback) {
        nativeSetPriorityRadiusCallback(tileRegionCallback);
    }

    public void setStartLocation(Point point) {
        nativeSetStartLocation(point);
    }
}
