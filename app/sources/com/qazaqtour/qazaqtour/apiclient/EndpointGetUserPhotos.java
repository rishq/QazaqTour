package com.qazaqtour.qazaqtour.apiclient;

import com.qazaqtour.model.rpc.response.PhotoCollectionResponsePaged;
import com.mapbox.maps.MapboxMap;
import defpackage.c6e;
import defpackage.itr;
import defpackage.k530;
import defpackage.pqp;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001Jh\u0010\u0002\u001a\u00020\u00032\u0016\b\u0001\u0010\u0004\u001a\u00020\u0005:\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u00042\u0018\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t:\f\b\n\u0012\b\b\u0007\u0012\u0004\b\b(\b2\u0018\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f:\f\b\n\u0012\b\b\u0007\u0012\u0004\b\b(\rH§@b\f\b\u000f\u0012\b\b\u0007\u0012\u0004\b\b(\u0010¢\u0006\u0002\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/EndpointGetUserPhotos;", "", "getUserPhotosSuspend", "Lcom/qazaqtour/model/rpc/response/PhotoCollectionResponsePaged;", "userRemoteId", "", "Lretrofit2/http/Path;", "value", MapboxMap.QFE_LIMIT, "", "Lretrofit2/http/Query;", "nextPageCursor", "", "after", "(JLjava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lretrofit2/http/GET;", "users/{userRemoteId}/photos", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointGetUserPhotos {
    static /* synthetic */ Object getUserPhotosSuspend$default(EndpointGetUserPhotos endpointGetUserPhotos, long j, Integer num, String str, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            k530.o("Super calls with default arguments not supported in this target, function: getUserPhotosSuspend");
            return null;
        }
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return endpointGetUserPhotos.getUserPhotosSuspend(j, num, str, continuation);
    }

    @c6e("users/{userRemoteId}/photos")
    Object getUserPhotosSuspend(@pqp("userRemoteId") long j, @itr(MapboxMap.QFE_LIMIT) Integer num, @itr("after") String str, Continuation<? super PhotoCollectionResponsePaged> continuation);
}
