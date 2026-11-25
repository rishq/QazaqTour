package com.qazaqtour.qazaqtour.worker.exception;

import defpackage.d6e;
import defpackage.fbu;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/worker/exception/InsufficientSpaceForDownloadException;", "Ljava/lang/Exception;", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class InsufficientSpaceForDownloadException extends Exception {
    public final long b;
    public final long c;

    public InsufficientSpaceForDownloadException(long j, long j2) {
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InsufficientSpaceForDownloadException)) {
            return false;
        }
        InsufficientSpaceForDownloadException insufficientSpaceForDownloadException = (InsufficientSpaceForDownloadException) obj;
        return this.b == insufficientSpaceForDownloadException.b && this.c == insufficientSpaceForDownloadException.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return d6e.r(fbu.p(this.b, "InsufficientSpaceForDownloadException(availableSpace=", ", estimatedSpaceRequired="), ")", this.c);
    }
}
