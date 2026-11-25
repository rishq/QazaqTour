package com.mapbox.common;

import com.mapbox.bindgen.CleanerService;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class SettingsService {
    protected long peer;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class SettingsServicePeerCleaner implements Runnable {
        private long peer;

        public SettingsServicePeerCleaner(long j) {
            this.peer = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            SettingsService.cleanNativePeer(this.peer);
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public SettingsService(long j) {
        setPeer(j);
    }

    public static native void cleanNativePeer(long j);

    private void setPeer(long j) {
        this.peer = j;
        if (j == 0) {
            return;
        }
        CleanerService.register(this, new SettingsServicePeerCleaner(j));
    }

    public native Expected<String, None> erase(String str);

    public native Expected<String, Value> get(String str);

    public native Expected<String, Value> get(String str, Value value);

    public native Expected<String, Boolean> has(String str);

    public native int registerObserver(String str, OnValueChanged onValueChanged);

    public native int registerObserverAtSettingsThread(String str, OnValueChanged onValueChanged);

    public native Expected<String, None> set(String str, Value value);

    public native Expected<String, None> setFromFile(String str);

    public native Expected<String, Value> setIfAbsent(String str, Value value);

    public native void unregisterObserver(int i);
}
