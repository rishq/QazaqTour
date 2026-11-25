package com.qazaqtour.qazaqtour.apiclient;

import com.qazaqtour.model.rpc.response.BaseResponse;
import com.qazaqtour.model.rpc.response.MapCollectionResponse;
import com.qazaqtour.model.rpc.response.TileCacheAreaCollectionResponse;
import com.qazaqtour.model.rpc.response.WaypointCollectionResponse;
import com.google.gson.annotations.SerializedName;
import com.mapbox.common.MapboxServices;
import defpackage.b40;
import defpackage.cx7;
import defpackage.d6y;
import defpackage.dvc;
import defpackage.iuj;
import defpackage.lro;
import defpackage.mro;
import defpackage.mud;
import defpackage.pqp;
import defpackage.qgn;
import defpackage.sf3;
import defpackage.syx;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface IQazaqTourMapCreationService {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class MapCreationEnvelope {

        @iuj
        public String data_uid;

        @iuj
        public String detail = "deep";

        @iuj
        public Long lifeline_session_id;

        @iuj
        public b40 map;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class TileCacheAreaRequest {

        @SerializedName("bounds_polyline")
        public String boundsPolyline;

        @SerializedName("tile_layer_uid")
        public String tileLayerUid;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes2.dex */
    public static class WaypointCreationRequestApi {

        @iuj
        public String contentPrivacy;

        @iuj
        public String description;

        @iuj
        public boolean isGlobal;

        @iuj
        public double latitude;

        @iuj
        public double longitude;

        @iuj
        public String name;

        @iuj
        public Long waypointCategoryId;
    }

    @lro(MapboxServices.MAPS)
    qgn<MapCollectionResponse> createMap(@sf3 MapCreationEnvelope mapCreationEnvelope);

    @lro(MapboxServices.MAPS)
    qgn<MapCollectionResponse> createMap(@sf3 MapCreationEnvelope mapCreationEnvelope, @d6y syx syxVar);

    @lro("maps/{mapRemoteId}/tile_cache_area")
    qgn<TileCacheAreaCollectionResponse> createTileCacheArea(@pqp("mapRemoteId") long j, @sf3 TileCacheAreaRequest tileCacheAreaRequest);

    @lro("maps/{mapRemoteId}/tile_cache_area")
    qgn<TileCacheAreaCollectionResponse> createTileCacheArea(@pqp("mapRemoteId") long j, @sf3 TileCacheAreaRequest tileCacheAreaRequest, @d6y syx syxVar);

    @lro("maps/{mapRemoteId}/waypoints")
    qgn<WaypointCollectionResponse> createWaypoint(@pqp("mapRemoteId") long j, @sf3 WaypointCreationRequestApi waypointCreationRequestApi);

    @lro("maps/{mapRemoteId}/waypoints")
    qgn<WaypointCollectionResponse> createWaypoint(@pqp("mapRemoteId") long j, @sf3 WaypointCreationRequestApi waypointCreationRequestApi, @d6y syx syxVar);

    @cx7("maps/{mapRemoteId}/waypoints/{waypointRemoteId}")
    qgn<BaseResponse> deleteWaypoint(@pqp("mapRemoteId") long j, @pqp("waypointRemoteId") long j2);

    @cx7("maps/{mapRemoteId}/waypoints/{waypointRemoteId}")
    qgn<BaseResponse> deleteWaypoint(@pqp("mapRemoteId") long j, @pqp("waypointRemoteId") long j2, @d6y syx syxVar);

    @mro("maps/{mapRemoteId}/tile_cache_area/{tileCacheAreaId}")
    qgn<TileCacheAreaCollectionResponse> updateTileCacheArea(@pqp("mapRemoteId") long j, @pqp("tileCacheAreaId") long j2, @sf3 TileCacheAreaRequest tileCacheAreaRequest);

    @mro("maps/{mapRemoteId}/tile_cache_area/{tileCacheAreaId}")
    qgn<TileCacheAreaCollectionResponse> updateTileCacheArea(@pqp("mapRemoteId") long j, @pqp("tileCacheAreaId") long j2, @sf3 TileCacheAreaRequest tileCacheAreaRequest, @d6y syx syxVar);

    @mud
    @mro("maps/{mapRemoteId}/waypoints/{waypointRemoteId}")
    qgn<WaypointCollectionResponse> updateWaypoint(@pqp("mapRemoteId") long j, @pqp("waypointRemoteId") long j2, @dvc("name") String str, @dvc("description") String str2, @dvc("latitude") double d, @dvc("longitude") double d2, @dvc("showTitle") boolean z, @dvc("waypointCategoryId") Long l, @dvc("contentPrivacy") String str3, @dvc("isGlobal") boolean z2);

    @mud
    @mro("maps/{mapRemoteId}/waypoints/{waypointRemoteId}")
    qgn<WaypointCollectionResponse> updateWaypoint(@pqp("mapRemoteId") long j, @pqp("waypointRemoteId") long j2, @dvc("name") String str, @dvc("description") String str2, @dvc("latitude") double d, @dvc("longitude") double d2, @dvc("showTitle") boolean z, @dvc("waypointCategoryId") Long l, @dvc("contentPrivacy") String str3, @dvc("isGlobal") boolean z2, @d6y syx syxVar);
}
