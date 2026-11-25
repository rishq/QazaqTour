package com.alltrails.alltrails.apiclient;

import defpackage.c6e;
import defpackage.g520;
import defpackage.pqp;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointGetUserRatingsBreakdown;", "", "", "userRemoteId", "Lg520;", "getUserRatingsBreakdown", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointGetUserRatingsBreakdown {
    @c6e("users/{userRemoteId}/reviews/ratings")
    Object getUserRatingsBreakdown(@pqp("userRemoteId") long j, Continuation<? super g520> continuation);
}
