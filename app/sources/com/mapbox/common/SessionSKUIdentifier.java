package com.mapbox.common;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum SessionSKUIdentifier {
    NAV2_SES_TRIP("Nav2SesTrip"),
    NAV2_SES_FDTRIP("Nav2SesFDTrip"),
    NAV3_SES_UX_AGTRIP("Nav3SesUxAGTrip"),
    NAV3_SES_UX_FDTRIP("Nav3SesUxFDTrip"),
    NAV3_SES_CORE_AGTRIP("Nav3SesCoreAGTrip"),
    NAV3_SES_CORE_FDTRIP("Nav3SesCoreFDTrip");

    private String str;

    SessionSKUIdentifier(String str) {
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
