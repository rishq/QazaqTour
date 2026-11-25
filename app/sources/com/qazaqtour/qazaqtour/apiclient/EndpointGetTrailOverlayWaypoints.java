package com.qazaqtour.qazaqtour.apiclient;

import com.qazaqtour.model.rpc.response.WaypointCollectionResponse;
import defpackage.c6e;
import defpackage.pqp;
import defpackage.qgn;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/EndpointGetTrailOverlayWaypoints;", "", "", "trailRemoteId", "Lqgn;", "Lcom/qazaqtour/model/rpc/response/WaypointCollectionResponse;", "getTrailOverlayWaypoints", "(J)Lqgn;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointGetTrailOverlayWaypoints {
    @c6e("trails/{trailRemoteId}/waypoints")
    qgn<WaypointCollectionResponse> getTrailOverlayWaypoints(@pqp("trailRemoteId") long trailRemoteId);
}
