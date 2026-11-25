package com.qazaqtour.qazaqtour.apiclient;

import com.qazaqtour.model.rpc.response.UserListItemCollectionResponse;
import defpackage.c6e;
import defpackage.pqp;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\u00020\u00032\u0016\b\u0001\u0010\u0004\u001a\u00020\u0005:\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0004H§@b\f\b\t\u0012\b\b\u0007\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/EndpointGetListItemsSuspend;", "", "getListItemsSuspend", "Lcom/qazaqtour/model/rpc/response/UserListItemCollectionResponse;", "listRemoteId", "", "Lretrofit2/http/Path;", "value", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lretrofit2/http/GET;", "v2/lists/{listRemoteId}/items", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointGetListItemsSuspend {
    @c6e("v2/lists/{listRemoteId}/items")
    Object getListItemsSuspend(@pqp("listRemoteId") long j, Continuation<? super UserListItemCollectionResponse> continuation);
}
