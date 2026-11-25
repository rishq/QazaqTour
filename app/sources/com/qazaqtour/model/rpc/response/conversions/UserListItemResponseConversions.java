package com.qazaqtour.model.rpc.response.conversions;

import com.qazaqtour.model.rpc.response.UserListItemResponse;
import defpackage.i2l;
import defpackage.mri;
import defpackage.r020;
import java.time.Instant;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/model/rpc/response/UserListItemResponse;", "Lr020;", "toUserListItem2", "(Lcom/qazaqtour/model/rpc/response/UserListItemResponse;)Lr020;", "base"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class UserListItemResponseConversions {
    public static final r020 toUserListItem2(UserListItemResponse userListItemResponse) {
        userListItemResponse.getClass();
        Long remoteId = userListItemResponse.getRemoteId();
        r020.b type = userListItemResponse.getType();
        Long itemRemoteId = userListItemResponse.getItemRemoteId();
        Long itemLocalId = userListItemResponse.getItemLocalId();
        long sortOrder = userListItemResponse.getSortOrder();
        i2l metadata = userListItemResponse.getMetadata();
        Instant instantP = mri.P(metadata != null ? metadata.getCreatedAt() : null);
        i2l metadata2 = userListItemResponse.getMetadata();
        return new r020(0L, remoteId, 0L, type, itemRemoteId, itemLocalId, sortOrder, false, false, instantP, mri.P(metadata2 != null ? metadata2.getUpdatedAt() : null), 384, null);
    }
}
