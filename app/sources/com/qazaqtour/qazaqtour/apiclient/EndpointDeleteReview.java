package com.qazaqtour.qazaqtour.apiclient;

import com.qazaqtour.model.rpc.response.BaseResponse;
import defpackage.cx7;
import defpackage.d6y;
import defpackage.lbt;
import defpackage.pqp;
import defpackage.qgn;
import defpackage.syx;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J;\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/EndpointDeleteReview;", "", "", "userRemoteId", "trailReviewRemoteId", "Lsyx;", "tag", "Lqgn;", "Llbt;", "Lcom/qazaqtour/model/rpc/response/BaseResponse;", "deleteReview", "(JJLsyx;)Lqgn;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointDeleteReview {
    @cx7("users/{userRemoteId}/reviews/{trailReviewRemoteId}")
    qgn<lbt<BaseResponse>> deleteReview(@pqp("userRemoteId") long userRemoteId, @pqp("trailReviewRemoteId") long trailReviewRemoteId, @d6y syx tag);
}
