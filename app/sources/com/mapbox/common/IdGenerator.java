package com.mapbox.common;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
class IdGenerator {
    private static final AtomicLong counter = new AtomicLong();

    public static long getNewId() {
        return counter.incrementAndGet();
    }
}
