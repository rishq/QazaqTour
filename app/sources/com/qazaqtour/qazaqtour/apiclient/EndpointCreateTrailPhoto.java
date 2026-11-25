package com.qazaqtour.qazaqtour.apiclient;

import com.qazaqtour.model.rpc.response.TrailPhotoCollectionResponse;
import defpackage.d6y;
import defpackage.ipp;
import defpackage.kpp;
import defpackage.lro;
import defpackage.pqp;
import defpackage.qgn;
import defpackage.syx;
import defpackage.t6t;
import defpackage.xfl;
import defpackage.yfl;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001JA\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\bH'¢\u0006\u0004\b\f\u0010\rJK\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0014\b\u0001\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000f\u001a\u00020\u000eH'¢\u0006\u0004\b\f\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/EndpointCreateTrailPhoto;", "", "", "trailRemoteId", "", "", "Lt6t;", "parameters", "Lyfl;", "imagePart", "Lqgn;", "Lcom/qazaqtour/model/rpc/response/TrailPhotoCollectionResponse;", "createTrailPhoto", "(JLjava/util/Map;Lyfl;)Lqgn;", "Lsyx;", "tag", "(JLjava/util/Map;Lyfl;Lsyx;)Lqgn;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointCreateTrailPhoto {
    @xfl
    @lro("trails/{trailRemoteId}/photos")
    qgn<TrailPhotoCollectionResponse> createTrailPhoto(@pqp("trailRemoteId") long trailRemoteId, @kpp Map<String, t6t> parameters, @ipp yfl imagePart);

    @xfl
    @lro("trails/{trailRemoteId}/photos")
    qgn<TrailPhotoCollectionResponse> createTrailPhoto(@pqp("trailRemoteId") long trailRemoteId, @kpp Map<String, t6t> parameters, @ipp yfl imagePart, @d6y syx tag);
}
