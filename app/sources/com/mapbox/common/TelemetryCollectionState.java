package com.mapbox.common;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum TelemetryCollectionState {
    ENABLED("Enabled"),
    TURNSTILE_EVENTS_ONLY("TurnstileEventsOnly"),
    UNKNOWN("Unknown"),
    BACKGROUND_LOCATIONS_DISABLED("BackgroundLocationsDisabled");

    private String str;

    TelemetryCollectionState(String str) {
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
