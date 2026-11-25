package com.mapbox.common;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum UserSKUIdentifier {
    MAPS_MAUS("MapsMAUS"),
    VISION_MAUS("VisionMAUS"),
    VISION_FLEET_MAUS("VisionFleetMAUS"),
    NAV2_SES_MAU("Nav2SesMAU"),
    NAV3_UX_MAU("Nav3UxMAU"),
    NAV3_CORE_MAU("Nav3CoreMAU"),
    GEOFENCING_MAU("GeofencingMAU"),
    UNITY_MAUS("UnityMAUS");

    private String str;

    UserSKUIdentifier(String str) {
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
