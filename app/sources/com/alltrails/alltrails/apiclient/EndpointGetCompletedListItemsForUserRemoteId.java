package com.alltrails.alltrails.apiclient;

import com.alltrails.model.rpc.response.TrailIdCollectionResponse;
import com.mapbox.maps.MapboxMap;
import defpackage.c6e;
import defpackage.itr;
import defpackage.k530;
import defpackage.pqp;
import defpackage.qgn;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J7\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006H'¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointGetCompletedListItemsForUserRemoteId;", "", "", "userRemoteId", "", MapboxMap.QFE_LIMIT, "", "nextPageCursor", "Lqgn;", "Lcom/alltrails/model/rpc/response/TrailIdCollectionResponse;", "getCompletedListItemsForUserRemoteId", "(JLjava/lang/Integer;Ljava/lang/String;)Lqgn;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointGetCompletedListItemsForUserRemoteId {
    static /* synthetic */ qgn getCompletedListItemsForUserRemoteId$default(EndpointGetCompletedListItemsForUserRemoteId endpointGetCompletedListItemsForUserRemoteId, long j, Integer num, String str, int i, Object obj) {
        if (obj != null) {
            k530.o("Super calls with default arguments not supported in this target, function: getCompletedListItemsForUserRemoteId");
            return null;
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return endpointGetCompletedListItemsForUserRemoteId.getCompletedListItemsForUserRemoteId(j, num, str);
    }

    @c6e("users/{userRemoteId}/trails/completed")
    qgn<TrailIdCollectionResponse> getCompletedListItemsForUserRemoteId(@pqp("userRemoteId") long userRemoteId, @itr(MapboxMap.QFE_LIMIT) Integer limit, @itr("after") String nextPageCursor);
}
