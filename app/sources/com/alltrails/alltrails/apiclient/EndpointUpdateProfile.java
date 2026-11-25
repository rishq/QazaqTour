package com.alltrails.alltrails.apiclient;

import com.alltrails.model.rpc.request.UpdateProfileRequest;
import com.alltrails.model.rpc.response.UserCollectionResponse;
import defpackage.d6y;
import defpackage.lbt;
import defpackage.mro;
import defpackage.qgn;
import defpackage.sf3;
import defpackage.syx;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ*\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\tH§@¢\u0006\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointUpdateProfile;", "", "Lcom/alltrails/model/rpc/request/UpdateProfileRequest;", "updateProfileRequest", "Lqgn;", "Llbt;", "Lcom/alltrails/model/rpc/response/UserCollectionResponse;", "updateProfile", "(Lcom/alltrails/model/rpc/request/UpdateProfileRequest;)Lqgn;", "Lsyx;", "tag", "(Lcom/alltrails/model/rpc/request/UpdateProfileRequest;Lsyx;)Lqgn;", "updateProfileSuspend", "(Lcom/alltrails/model/rpc/request/UpdateProfileRequest;Lsyx;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointUpdateProfile {
    @mro("me")
    qgn<lbt<UserCollectionResponse>> updateProfile(@sf3 UpdateProfileRequest updateProfileRequest);

    @mro("me")
    qgn<lbt<UserCollectionResponse>> updateProfile(@sf3 UpdateProfileRequest updateProfileRequest, @d6y syx tag);

    @mro("me")
    Object updateProfileSuspend(@sf3 UpdateProfileRequest updateProfileRequest, @d6y syx syxVar, Continuation<? super lbt<UserCollectionResponse>> continuation);
}
