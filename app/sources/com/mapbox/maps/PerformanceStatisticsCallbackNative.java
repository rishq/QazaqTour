package com.mapbox.maps;

import com.mapbox.bindgen.CleanerService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
final class PerformanceStatisticsCallbackNative implements PerformanceStatisticsCallback {
    private long peer;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    public static class PerformanceStatisticsCallbackPeerCleaner implements Runnable {
        private long peer;

        public PerformanceStatisticsCallbackPeerCleaner(long j) {
            this.peer = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            PerformanceStatisticsCallbackNative.cleanNativePeer(this.peer);
        }
    }

    private PerformanceStatisticsCallbackNative(long j) {
        this.peer = j;
        CleanerService.register(this, new PerformanceStatisticsCallbackPeerCleaner(j));
    }

    public static native void cleanNativePeer(long j);

    @Override // com.mapbox.maps.PerformanceStatisticsCallback
    public native void run(PerformanceStatistics performanceStatistics);
}
