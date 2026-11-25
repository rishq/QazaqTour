package com.mapbox.maps;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public enum OfflineRegionErrorType {
    NOT_FOUND,
    SERVER,
    CONNECTION,
    RATE_LIMIT,
    DISK_FULL,
    TILE_COUNT_LIMIT_EXCEEDED,
    OTHER;

    private int getValue() {
        return ordinal();
    }
}
