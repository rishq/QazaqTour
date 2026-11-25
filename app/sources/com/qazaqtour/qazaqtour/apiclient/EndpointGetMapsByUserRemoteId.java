package com.qazaqtour.qazaqtour.apiclient;

import com.qazaqtour.model.rpc.response.MapCollectionResponse;
import com.mapbox.maps.MapboxMap;
import defpackage.c6e;
import defpackage.itr;
import defpackage.k530;
import defpackage.pqp;
import defpackage.qgn;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JO\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/EndpointGetMapsByUserRemoteId;", "", "", "userRemoteId", "", "presentationType", "detail", "", MapboxMap.QFE_LIMIT, "nextPageCursor", "Lqgn;", "Lcom/qazaqtour/model/rpc/response/MapCollectionResponse;", "getMapsByUserRemoteId", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lqgn;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointGetMapsByUserRemoteId {
    static /* synthetic */ qgn getMapsByUserRemoteId$default(EndpointGetMapsByUserRemoteId endpointGetMapsByUserRemoteId, long j, String str, String str2, Integer num, String str3, int i, Object obj) {
        if (obj != null) {
            k530.o("Super calls with default arguments not supported in this target, function: getMapsByUserRemoteId");
            return null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        return endpointGetMapsByUserRemoteId.getMapsByUserRemoteId(j, str, str2, num, str3);
    }

    @c6e("users/{userRemoteId}/maps")
    qgn<MapCollectionResponse> getMapsByUserRemoteId(@pqp("userRemoteId") long userRemoteId, @itr("presentation_type") String presentationType, @itr("detail") String detail, @itr(MapboxMap.QFE_LIMIT) Integer limit, @itr("after") String nextPageCursor);
}
