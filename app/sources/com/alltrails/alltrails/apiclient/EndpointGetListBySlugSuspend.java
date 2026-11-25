package com.alltrails.alltrails.apiclient;

import com.alltrails.model.rpc.response.UserListCollectionResponse;
import defpackage.c6e;
import defpackage.pqp;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\u00020\u00032\u0016\b\u0001\u0010\u0004\u001a\u00020\u0005:\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\bH§@b\f\b\n\u0012\b\b\u0007\u0012\u0004\b\b(\u000b¢\u0006\u0002\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointGetListBySlugSuspend;", "", "getListBySlugSuspend", "Lcom/alltrails/model/rpc/response/UserListCollectionResponse;", "listSlug", "", "Lretrofit2/http/Path;", "value", "slug", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lretrofit2/http/GET;", "lists/{slug}?slug=true", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointGetListBySlugSuspend {
    @c6e("lists/{slug}?slug=true")
    Object getListBySlugSuspend(@pqp("slug") String str, Continuation<? super UserListCollectionResponse> continuation);
}
