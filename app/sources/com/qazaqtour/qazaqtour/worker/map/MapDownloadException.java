package com.qazaqtour.qazaqtour.worker.map;

import defpackage.d6e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0006\u0003\u0004\u0005\u0006\u0007\b\u0082\u0001\u0006\t\n\u000b\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/qazaqtour/qazaqtour/worker/map/MapDownloadException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "MapboxDownloadCancelled", "MapboxTileCountLimitExceeded", "MapboxDiskFull", "MapboxResourcesMissing", "MapboxResponseError", "MapboxGetOfflineRegions", "Lcom/qazaqtour/qazaqtour/worker/map/MapDownloadException$MapboxDiskFull;", "Lcom/qazaqtour/qazaqtour/worker/map/MapDownloadException$MapboxDownloadCancelled;", "Lcom/qazaqtour/qazaqtour/worker/map/MapDownloadException$MapboxGetOfflineRegions;", "Lcom/qazaqtour/qazaqtour/worker/map/MapDownloadException$MapboxResourcesMissing;", "Lcom/qazaqtour/qazaqtour/worker/map/MapDownloadException$MapboxResponseError;", "Lcom/qazaqtour/qazaqtour/worker/map/MapDownloadException$MapboxTileCountLimitExceeded;", "infra-map-data-offline"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class MapDownloadException extends RuntimeException {
    public final String b;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/worker/map/MapDownloadException$MapboxDiskFull;", "Lcom/qazaqtour/qazaqtour/worker/map/MapDownloadException;", "infra-map-data-offline"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class MapboxDiskFull extends MapDownloadException {
        public final String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapboxDiskFull(String str) {
            super(str);
            str.getClass();
            this.c = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MapboxDiskFull) && Intrinsics.f(this.c, ((MapboxDiskFull) obj).c);
        }

        @Override // com.qazaqtour.qazaqtour.worker.map.MapDownloadException, java.lang.Throwable
        public final String getMessage() {
            return this.c;
        }

        public final int hashCode() {
            return this.c.hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return d6e.B("MapboxDiskFull(message=", this.c, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/worker/map/MapDownloadException$MapboxDownloadCancelled;", "Lcom/qazaqtour/qazaqtour/worker/map/MapDownloadException;", "<init>", "()V", "infra-map-data-offline"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class MapboxDownloadCancelled extends MapDownloadException {
        public static final MapboxDownloadCancelled c = new MapboxDownloadCancelled();

        private MapboxDownloadCancelled() {
            super("Download Cancelled");
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MapboxDownloadCancelled);
        }

        public final int hashCode() {
            return -606594228;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return "MapboxDownloadCancelled";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/worker/map/MapDownloadException$MapboxGetOfflineRegions;", "Lcom/qazaqtour/qazaqtour/worker/map/MapDownloadException;", "infra-map-data-offline"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class MapboxGetOfflineRegions extends MapDownloadException {
        public final String c;

        public MapboxGetOfflineRegions(String str) {
            super(str);
            this.c = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MapboxGetOfflineRegions) && this.c.equals(((MapboxGetOfflineRegions) obj).c);
        }

        @Override // com.qazaqtour.qazaqtour.worker.map.MapDownloadException, java.lang.Throwable
        public final String getMessage() {
            return this.c;
        }

        public final int hashCode() {
            return this.c.hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return d6e.B("MapboxGetOfflineRegions(message=", this.c, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/worker/map/MapDownloadException$MapboxResourcesMissing;", "Lcom/qazaqtour/qazaqtour/worker/map/MapDownloadException;", "infra-map-data-offline"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class MapboxResourcesMissing extends MapDownloadException {
        public final String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapboxResourcesMissing(String str) {
            super(str);
            str.getClass();
            this.c = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MapboxResourcesMissing) && Intrinsics.f(this.c, ((MapboxResourcesMissing) obj).c);
        }

        @Override // com.qazaqtour.qazaqtour.worker.map.MapDownloadException, java.lang.Throwable
        public final String getMessage() {
            return this.c;
        }

        public final int hashCode() {
            return this.c.hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return d6e.B("MapboxResourcesMissing(message=", this.c, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/worker/map/MapDownloadException$MapboxResponseError;", "Lcom/qazaqtour/qazaqtour/worker/map/MapDownloadException;", "infra-map-data-offline"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class MapboxResponseError extends MapDownloadException {
        public final String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapboxResponseError(String str) {
            super(str);
            str.getClass();
            this.c = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MapboxResponseError) && Intrinsics.f(this.c, ((MapboxResponseError) obj).c);
        }

        @Override // com.qazaqtour.qazaqtour.worker.map.MapDownloadException, java.lang.Throwable
        public final String getMessage() {
            return this.c;
        }

        public final int hashCode() {
            return this.c.hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return d6e.B("MapboxResponseError(message=", this.c, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/worker/map/MapDownloadException$MapboxTileCountLimitExceeded;", "Lcom/qazaqtour/qazaqtour/worker/map/MapDownloadException;", "infra-map-data-offline"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class MapboxTileCountLimitExceeded extends MapDownloadException {
        public final String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapboxTileCountLimitExceeded(String str) {
            super(str);
            str.getClass();
            this.c = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MapboxTileCountLimitExceeded) && Intrinsics.f(this.c, ((MapboxTileCountLimitExceeded) obj).c);
        }

        @Override // com.qazaqtour.qazaqtour.worker.map.MapDownloadException, java.lang.Throwable
        public final String getMessage() {
            return this.c;
        }

        public final int hashCode() {
            return this.c.hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return d6e.B("MapboxTileCountLimitExceeded(message=", this.c, ")");
        }
    }

    public MapDownloadException(String str) {
        super(str);
        this.b = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.b;
    }
}
