package com.mapbox.common;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public enum MemoryMonitorState {
    OK("Ok"),
    APP_RUNNING_IN_BACKGROUND("AppRunningInBackground"),
    MEMORY_THRESHOLD_REACHED("MemoryThresholdReached"),
    SYSTEM_MEMORY_WARNING_RECEIVED("SystemMemoryWarningReceived");

    private String str;

    MemoryMonitorState(String str) {
        this.str = str;
    }

    private int getValue() {
        return ordinal();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.str;
    }
}
