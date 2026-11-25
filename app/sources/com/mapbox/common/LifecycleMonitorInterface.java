package com.mapbox.common;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface LifecycleMonitorInterface {
    void getLifecycleState(GetLifecycleStateCallback getLifecycleStateCallback);

    void getMonitoringState(GetLifecycleMonitoringStateCallback getLifecycleMonitoringStateCallback);

    void registerObserver(LifecycleObserver lifecycleObserver);

    void unregisterObserver(LifecycleObserver lifecycleObserver);
}
