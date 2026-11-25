package com.mapbox.common.experimental;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.common.MapboxSDKCommonInitializerImpl;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class NetworkStatusUpdaterFactory {
    protected long peer;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class NetworkStatusUpdaterFactoryPeerCleaner implements Runnable {
        private long peer;

        public NetworkStatusUpdaterFactoryPeerCleaner(long j) {
            this.peer = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            NetworkStatusUpdaterFactory.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public NetworkStatusUpdaterFactory(long j) {
        setPeer(j);
    }

    public static native void cleanNativePeer(long j);

    public static native NetworkStatusUpdater getInstance();

    private void setPeer(long j) {
        this.peer = j;
        if (j == 0) {
            return;
        }
        CleanerService.register(this, new NetworkStatusUpdaterFactoryPeerCleaner(j));
    }
}
