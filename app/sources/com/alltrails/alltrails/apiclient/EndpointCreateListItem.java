package com.alltrails.alltrails.apiclient;

import com.alltrails.model.rpc.response.UserListItemCollectionResponse;
import defpackage.d6y;
import defpackage.dvc;
import defpackage.lro;
import defpackage.mud;
import defpackage.pqp;
import defpackage.qgn;
import defpackage.r020;
import defpackage.syx;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J=\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointCreateListItem;", "", "", "listRemoteId", "", "itemType", r020.ITEM_REMOTE_ID_COLUMN, "Lsyx;", "tag", "Lqgn;", "Lcom/alltrails/model/rpc/response/UserListItemCollectionResponse;", "createListItem", "(JLjava/lang/String;JLsyx;)Lqgn;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointCreateListItem {
    @mud
    @lro("v2/lists/{listRemoteId}/items")
    qgn<UserListItemCollectionResponse> createListItem(@pqp("listRemoteId") long listRemoteId, @dvc(LinkHeader.Parameters.Type) String itemType, @dvc("object_id") long itemRemoteId, @d6y syx tag);
}
