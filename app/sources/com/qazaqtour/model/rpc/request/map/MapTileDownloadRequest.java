package com.qazaqtour.model.rpc.request.map;

import defpackage.d6e;
import defpackage.fbu;
import defpackage.jg3;
import defpackage.u;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\"#B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006$"}, d2 = {"Lcom/qazaqtour/model/rpc/request/map/MapTileDownloadRequest;", "", "layerUID", "", "scale", "", "mapRemoteId", "", "mapLocalId", "strategy", "metric", "<init>", "(Ljava/lang/String;IJLjava/lang/String;Ljava/lang/String;I)V", "getLayerUID", "()Ljava/lang/String;", "getScale", "()I", "getMapRemoteId", "()J", "getMapLocalId", "getStrategy", "getMetric", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "Strategies", "TileRange", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class MapTileDownloadRequest {
    private final String layerUID;
    private final String mapLocalId;
    private final long mapRemoteId;
    private final int metric;
    private final int scale;
    private final String strategy;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/qazaqtour/model/rpc/request/map/MapTileDownloadRequest$Strategies;", "", "<init>", "()V", Strategies.shallowPlusPolyline, "", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Strategies {
        public static final Strategies INSTANCE = new Strategies();
        public static final String shallowPlusPolyline = "shallowPlusPolyline";

        private Strategies() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0011\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/qazaqtour/model/rpc/request/map/MapTileDownloadRequest$TileRange;", "", "zoomLevel", "", "x", "Lcom/qazaqtour/model/rpc/request/map/MapTileDownloadRequest$TileRange$Range;", "y", "<init>", "(ILcom/qazaqtour/model/rpc/request/map/MapTileDownloadRequest$TileRange$Range;Lcom/qazaqtour/model/rpc/request/map/MapTileDownloadRequest$TileRange$Range;)V", "getZoomLevel", "()I", "getX", "()Lcom/qazaqtour/model/rpc/request/map/MapTileDownloadRequest$TileRange$Range;", "getY", "equals", "", "other", "hashCode", "component1", "component2", "component3", "copy", "toString", "", "Range", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class TileRange {
        private final Range x;
        private final Range y;
        private final int zoomLevel;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\r\u001a\u00020\u0003H\u0096\u0080\u0004J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/qazaqtour/model/rpc/request/map/MapTileDownloadRequest$TileRange$Range;", "", "min", "", "max", "<init>", "(II)V", "getMin", "()I", "getMax", "equals", "", "other", "hashCode", "component1", "component2", "copy", "toString", "", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class Range {
            private final int max;
            private final int min;

            public Range(int i, int i2) {
                this.min = i;
                this.max = i2;
            }

            public static /* synthetic */ Range copy$default(Range range, int i, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    i = range.min;
                }
                if ((i3 & 2) != 0) {
                    i2 = range.max;
                }
                return range.copy(i, i2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getMin() {
                return this.min;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getMax() {
                return this.max;
            }

            public final Range copy(int min, int max) {
                return new Range(min, max);
            }

            public boolean equals(Object other) {
                return (other instanceof Range) && hashCode() == ((Range) other).hashCode();
            }

            public final int getMax() {
                return this.max;
            }

            public final int getMin() {
                return this.min;
            }

            public int hashCode() {
                return ((this.min + 37) * 37) + this.max;
            }

            public String toString() {
                return fbu.e(this.min, this.max, "Range(min=", ", max=", ")");
            }
        }

        public TileRange(int i, Range range, Range range2) {
            range.getClass();
            range2.getClass();
            this.zoomLevel = i;
            this.x = range;
            this.y = range2;
        }

        public static /* synthetic */ TileRange copy$default(TileRange tileRange, int i, Range range, Range range2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = tileRange.zoomLevel;
            }
            if ((i2 & 2) != 0) {
                range = tileRange.x;
            }
            if ((i2 & 4) != 0) {
                range2 = tileRange.y;
            }
            return tileRange.copy(i, range, range2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getZoomLevel() {
            return this.zoomLevel;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Range getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Range getY() {
            return this.y;
        }

        public final TileRange copy(int zoomLevel, Range x, Range y) {
            x.getClass();
            y.getClass();
            return new TileRange(zoomLevel, x, y);
        }

        public boolean equals(Object other) {
            return (other instanceof TileRange) && hashCode() == ((TileRange) other).hashCode();
        }

        public final Range getX() {
            return this.x;
        }

        public final Range getY() {
            return this.y;
        }

        public final int getZoomLevel() {
            return this.zoomLevel;
        }

        public int hashCode() {
            return this.x.hashCode() + ((this.y.hashCode() + ((this.zoomLevel + 37) * 37)) * 37);
        }

        public String toString() {
            return "TileRange(zoomLevel=" + this.zoomLevel + ", x=" + this.x + ", y=" + this.y + ")";
        }
    }

    public MapTileDownloadRequest(String str, int i, long j, String str2, String str3, int i2) {
        d6e.y(str, str2, str3);
        this.layerUID = str;
        this.scale = i;
        this.mapRemoteId = j;
        this.mapLocalId = str2;
        this.strategy = str3;
        this.metric = i2;
    }

    public static /* synthetic */ MapTileDownloadRequest copy$default(MapTileDownloadRequest mapTileDownloadRequest, String str, int i, long j, String str2, String str3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mapTileDownloadRequest.layerUID;
        }
        if ((i3 & 2) != 0) {
            i = mapTileDownloadRequest.scale;
        }
        if ((i3 & 4) != 0) {
            j = mapTileDownloadRequest.mapRemoteId;
        }
        if ((i3 & 8) != 0) {
            str2 = mapTileDownloadRequest.mapLocalId;
        }
        if ((i3 & 16) != 0) {
            str3 = mapTileDownloadRequest.strategy;
        }
        if ((i3 & 32) != 0) {
            i2 = mapTileDownloadRequest.metric;
        }
        int i4 = i2;
        String str4 = str2;
        long j2 = j;
        return mapTileDownloadRequest.copy(str, i, j2, str4, str3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLayerUID() {
        return this.layerUID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getScale() {
        return this.scale;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getMapRemoteId() {
        return this.mapRemoteId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMapLocalId() {
        return this.mapLocalId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStrategy() {
        return this.strategy;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMetric() {
        return this.metric;
    }

    public final MapTileDownloadRequest copy(String layerUID, int scale, long mapRemoteId, String mapLocalId, String strategy, int metric) {
        layerUID.getClass();
        mapLocalId.getClass();
        strategy.getClass();
        return new MapTileDownloadRequest(layerUID, scale, mapRemoteId, mapLocalId, strategy, metric);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapTileDownloadRequest)) {
            return false;
        }
        MapTileDownloadRequest mapTileDownloadRequest = (MapTileDownloadRequest) other;
        return Intrinsics.f(this.layerUID, mapTileDownloadRequest.layerUID) && this.scale == mapTileDownloadRequest.scale && this.mapRemoteId == mapTileDownloadRequest.mapRemoteId && Intrinsics.f(this.mapLocalId, mapTileDownloadRequest.mapLocalId) && Intrinsics.f(this.strategy, mapTileDownloadRequest.strategy) && this.metric == mapTileDownloadRequest.metric;
    }

    public final String getLayerUID() {
        return this.layerUID;
    }

    public final String getMapLocalId() {
        return this.mapLocalId;
    }

    public final long getMapRemoteId() {
        return this.mapRemoteId;
    }

    public final int getMetric() {
        return this.metric;
    }

    public final int getScale() {
        return this.scale;
    }

    public final String getStrategy() {
        return this.strategy;
    }

    public int hashCode() {
        return Integer.hashCode(this.metric) + fbu.a(fbu.a(u.b(d6e.a(this.scale, this.layerUID.hashCode() * 31, 31), 31, this.mapRemoteId), 31, this.mapLocalId), 31, this.strategy);
    }

    public String toString() {
        String str = this.layerUID;
        int i = this.scale;
        long j = this.mapRemoteId;
        String str2 = this.mapLocalId;
        String str3 = this.strategy;
        int i2 = this.metric;
        StringBuilder sbS = u.s(i, "MapTileDownloadRequest(layerUID=", str, ", scale=", ", mapRemoteId=");
        jg3.j(j, ", mapLocalId=", str2, sbS);
        sbS.append(", strategy=");
        sbS.append(str3);
        sbS.append(", metric=");
        sbS.append(i2);
        sbS.append(")");
        return sbS.toString();
    }
}
