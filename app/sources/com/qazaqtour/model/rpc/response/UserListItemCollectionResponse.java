package com.qazaqtour.model.rpc.response;

import com.qazaqtour.model.rpc.Meta;
import com.google.gson.annotations.SerializedName;
import defpackage.y9a;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B#\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\u0002\u0010\tR)\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e\u0092\u0002\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00078F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/qazaqtour/model/rpc/response/UserListItemCollectionResponse;", "Lcom/qazaqtour/model/rpc/response/BaseResponse;", "<init>", "()V", "meta", "Lcom/qazaqtour/model/rpc/Meta;", "items", "", "Lcom/qazaqtour/model/rpc/response/UserListItemResponse;", "(Lcom/qazaqtour/model/rpc/Meta;Ljava/util/List;)V", "Lcom/google/gson/annotations/SerializedName;", "value", "listItems", "userListItems", "getUserListItems", "()Ljava/util/List;", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class UserListItemCollectionResponse extends BaseResponse {

    @SerializedName("listItems")
    private List<UserListItemResponse> items;

    public UserListItemCollectionResponse() {
        super(null, 1, null);
    }

    public final List<UserListItemResponse> getUserListItems() {
        List<UserListItemResponse> list = this.items;
        return list == null ? y9a.b : list;
    }

    public UserListItemCollectionResponse(Meta meta, List<UserListItemResponse> list) {
        super(meta);
        this.items = list;
    }
}
