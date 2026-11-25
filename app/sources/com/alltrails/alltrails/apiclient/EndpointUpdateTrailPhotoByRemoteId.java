package com.alltrails.alltrails.apiclient;

import com.alltrails.model.rpc.response.BaseResponse;
import defpackage.d6y;
import defpackage.dvc;
import defpackage.mro;
import defpackage.mud;
import defpackage.pqp;
import defpackage.qgn;
import defpackage.syx;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JA\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\n\u0010\u000bJK\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\n\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointUpdateTrailPhotoByRemoteId;", "", "", "trailPhotoRemoteId", "", LinkHeader.Parameters.Title, "latitude", "longitude", "Lqgn;", "Lcom/alltrails/model/rpc/response/BaseResponse;", "updateTrailPhotoByRemoteId", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lqgn;", "Lsyx;", "tag", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsyx;)Lqgn;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointUpdateTrailPhotoByRemoteId {
    @mud
    @mro("photos/{trailPhotoRemoteId}")
    qgn<BaseResponse> updateTrailPhotoByRemoteId(@pqp("trailPhotoRemoteId") long trailPhotoRemoteId, @dvc(LinkHeader.Parameters.Title) String title, @dvc("latitude") String latitude, @dvc("longitude") String longitude);

    @mud
    @mro("photos/{trailPhotoRemoteId}")
    qgn<BaseResponse> updateTrailPhotoByRemoteId(@pqp("trailPhotoRemoteId") long trailPhotoRemoteId, @dvc(LinkHeader.Parameters.Title) String title, @dvc("latitude") String latitude, @dvc("longitude") String longitude, @d6y syx tag);
}
