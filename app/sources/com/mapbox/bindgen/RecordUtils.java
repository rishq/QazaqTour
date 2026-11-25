package com.mapbox.bindgen;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class RecordUtils {
    private RecordUtils() {
    }

    public static String fieldToString(Object obj) {
        if (obj == null) {
            return "";
        }
        return obj instanceof byte[] ? new String((byte[]) obj) : obj.toString();
    }
}
