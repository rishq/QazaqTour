package com.alltrails.alltrails.worker.exception;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class TrailNotAvailableException extends UnloggedException {
    public final long b;

    public TrailNotAvailableException(long j) {
        this.b = j;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return String.format("Trail %d - %s was not found or is no longer available", Long.valueOf(this.b), null);
    }
}
