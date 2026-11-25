package com.qazaqtour.model.rpc.response;

import com.qazaqtour.model.rpc.Meta;
import com.google.gson.annotations.SerializedName;
import defpackage.rr4;
import defpackage.u;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\n\u0010\u0016\u001a\u00020\u0017H\u0096\u0080\u0004R-\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR-\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR5\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e\u0092\u0002\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0015¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/qazaqtour/model/rpc/response/SyncStatusResponse;", "Lcom/qazaqtour/model/rpc/response/BaseResponse;", "meta", "Lcom/qazaqtour/model/rpc/Meta;", "newIds", "", "", "updatedIds", "deletedIds", "<init>", "(Lcom/qazaqtour/model/rpc/Meta;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getNewIds", "()Ljava/util/List;", "Lcom/google/gson/annotations/SerializedName;", "value", "new_ids", "getUpdatedIds", "updated_ids", "getDeletedIds", "setDeletedIds", "(Ljava/util/List;)V", "deleted_ids", "toString", "", "Companion", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SyncStatusResponse extends BaseResponse {
    public static final SyncStatusResponse NONE = new SyncStatusResponse(null, null, null, null);

    @SerializedName("deleted_ids")
    private List<Long> deletedIds;

    @SerializedName("new_ids")
    private final List<Long> newIds;

    @SerializedName("updated_ids")
    private final List<Long> updatedIds;

    public SyncStatusResponse(Meta meta, List<Long> list, List<Long> list2, List<Long> list3) {
        super(meta);
        this.newIds = list;
        this.updatedIds = list2;
        this.deletedIds = list3;
    }

    public final List<Long> getDeletedIds() {
        return this.deletedIds;
    }

    public final List<Long> getNewIds() {
        return this.newIds;
    }

    public final List<Long> getUpdatedIds() {
        return this.updatedIds;
    }

    public final void setDeletedIds(List<Long> list) {
        this.deletedIds = list;
    }

    public String toString() {
        List<Long> list = this.newIds;
        List<Long> list2 = this.updatedIds;
        return u.l("]", rr4.x("SyncStatusResponse [newIds=", ", updatedIds=", ", deletedIds=", list, list2), this.deletedIds);
    }
}
