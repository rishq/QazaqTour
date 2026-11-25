package com.mapbox.common;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public enum PersistentStorageErrorCode {
    KEY_ALREADY_EXISTS,
    KEY_NOT_FOUND,
    CORRUPTED_DATA,
    IOERROR,
    UNKNOWN;

    private int getValue() {
        return ordinal();
    }
}
