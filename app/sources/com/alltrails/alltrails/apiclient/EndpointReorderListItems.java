package com.alltrails.alltrails.apiclient;

import com.alltrails.model.rpc.response.UserListCollectionResponse;
import com.google.gson.annotations.SerializedName;
import defpackage.mro;
import defpackage.pqp;
import defpackage.qgn;
import defpackage.sf3;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\nJ+\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointReorderListItems;", "", "", "listRemoteId", "Lcom/alltrails/alltrails/apiclient/EndpointReorderListItems$ListItemReorderRequest;", "listItemReorderRequest", "Lqgn;", "Lcom/alltrails/model/rpc/response/UserListCollectionResponse;", "reorderListItems", "(JLcom/alltrails/alltrails/apiclient/EndpointReorderListItems$ListItemReorderRequest;)Lqgn;", "ListItemReorderRequest", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointReorderListItems {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R3\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e\u0092\u0002\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006Ê\u0001\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\r"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointReorderListItems$ListItemReorderRequest;", "", "orderedListItemIds", "", "", "<init>", "(Ljava/util/List;)V", "getOrderedListItemIds", "()Ljava/util/List;", "setOrderedListItemIds", "Lcom/google/gson/annotations/SerializedName;", "value", "ordered_list_item_ids", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class ListItemReorderRequest {
        public static final int $stable = 8;

        @SerializedName("ordered_list_item_ids")
        private List<Long> orderedListItemIds;

        public ListItemReorderRequest(List<Long> list) {
            list.getClass();
            this.orderedListItemIds = list;
        }

        public final List<Long> getOrderedListItemIds() {
            return this.orderedListItemIds;
        }

        public final void setOrderedListItemIds(List<Long> list) {
            list.getClass();
            this.orderedListItemIds = list;
        }
    }

    @mro("v2/lists/{listRemoteId}/reorder")
    qgn<UserListCollectionResponse> reorderListItems(@pqp("listRemoteId") long listRemoteId, @sf3 ListItemReorderRequest listItemReorderRequest);
}
