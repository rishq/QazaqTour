package com.alltrails.alltrails.apiclient;

import com.alltrails.model.rpc.response.TrailConditionsResponse;
import defpackage.c6e;
import defpackage.itr;
import defpackage.k530;
import defpackage.pqp;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JL\u0010\u0002\u001a\u00020\u00032\u0016\b\u0001\u0010\u0004\u001a\u00020\u0005:\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u00042\u0016\b\u0003\u0010\b\u001a\u00020\t:\f\b\n\u0012\b\b\u0007\u0012\u0004\b\b(\bH§@b\f\b\f\u0012\b\b\u0007\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointTrailConditions;", "", "trailConditions", "Lcom/alltrails/model/rpc/response/TrailConditionsResponse;", "trailRemoteId", "", "Lretrofit2/http/Path;", "value", LinkHeader.Parameters.Type, "", "Lretrofit2/http/Query;", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lretrofit2/http/GET;", "trails/{trailRemoteId}/trail_conditions", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointTrailConditions {
    static /* synthetic */ Object trailConditions$default(EndpointTrailConditions endpointTrailConditions, long j, String str, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            k530.o("Super calls with default arguments not supported in this target, function: trailConditions");
            return null;
        }
        if ((i & 2) != 0) {
            str = "TrailReviewCommentCondition";
        }
        return endpointTrailConditions.trailConditions(j, str, continuation);
    }

    @c6e("trails/{trailRemoteId}/trail_conditions")
    Object trailConditions(@pqp("trailRemoteId") long j, @itr(LinkHeader.Parameters.Type) String str, Continuation<? super TrailConditionsResponse> continuation);
}
