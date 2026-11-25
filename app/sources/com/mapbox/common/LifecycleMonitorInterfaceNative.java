package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
final class LifecycleMonitorInterfaceNative implements LifecycleMonitorInterface {
    protected long peer;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    public static class LifecycleMonitorInterfacePeerCleaner implements Runnable {
        private long peer;

        public LifecycleMonitorInterfacePeerCleaner(long j) {
            this.peer = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            LifecycleMonitorInterfaceNative.cleanNativePeer(this.peer);
        }
    }

    public LifecycleMonitorInterfaceNative(long j) {
        this.peer = j;
        CleanerService.register(this, new LifecycleMonitorInterfacePeerCleaner(j));
    }

    public static native void cleanNativePeer(long j);

    @Override // com.mapbox.common.LifecycleMonitorInterface
    public native void getLifecycleState(GetLifecycleStateCallback getLifecycleStateCallback);

    @Override // com.mapbox.common.LifecycleMonitorInterface
    public native void getMonitoringState(GetLifecycleMonitoringStateCallback getLifecycleMonitoringStateCallback);

    @Override // com.mapbox.common.LifecycleMonitorInterface
    public native void registerObserver(LifecycleObserver lifecycleObserver);

    @Override // com.mapbox.common.LifecycleMonitorInterface
    public native void unregisterObserver(LifecycleObserver lifecycleObserver);
}
