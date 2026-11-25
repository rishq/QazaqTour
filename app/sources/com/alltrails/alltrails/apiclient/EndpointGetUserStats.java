package com.alltrails.alltrails.apiclient;

import com.alltrails.model.rpc.response.UserStatsResponse;
import defpackage.c6e;
import defpackage.pqp;
import defpackage.qgn;
import defpackage.v39;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointGetUserStats;", "", "", "userRemoteId", "Lcom/alltrails/model/rpc/response/UserStatsResponse;", "getUserStatsSuspend", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lqgn;", "getUserStats", "(J)Lqgn;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointGetUserStats {
    @c6e("users/{userRemoteId}/stats")
    @v39
    qgn<UserStatsResponse> getUserStats(@pqp("userRemoteId") long userRemoteId);

    @c6e("users/{userRemoteId}/stats")
    @v39
    Object getUserStatsSuspend(@pqp("userRemoteId") long j, Continuation<? super UserStatsResponse> continuation);
}
