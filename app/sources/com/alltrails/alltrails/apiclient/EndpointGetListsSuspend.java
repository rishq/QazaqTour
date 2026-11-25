package com.alltrails.alltrails.apiclient;

import com.alltrails.model.rpc.response.UserListCollectionResponse;
import defpackage.lro;
import defpackage.sf3;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\f\b\u0001\u0010\u0004\u001a\u00020\u0005:\u0002\b\u0006H§@b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointGetListsSuspend;", "", "getListsSuspend", "Lcom/alltrails/model/rpc/response/UserListCollectionResponse;", "listDownloadRequest", "Lcom/alltrails/alltrails/apiclient/IAllTrailsService$IdArrayRequest;", "Lretrofit2/http/Body;", "(Lcom/alltrails/alltrails/apiclient/IAllTrailsService$IdArrayRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lretrofit2/http/POST;", "value", "lists/download", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointGetListsSuspend {
    @lro("lists/download")
    Object getListsSuspend(@sf3 IAllTrailsService.IdArrayRequest idArrayRequest, Continuation<? super UserListCollectionResponse> continuation);
}
