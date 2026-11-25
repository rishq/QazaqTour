package com.qazaqtour.model.rpc.response;

import com.qazaqtour.model.rpc.Meta;
import com.google.gson.annotations.SerializedName;
import defpackage.zq20;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR$\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/qazaqtour/model/rpc/response/WaypointCollectionResponse;", "Lcom/qazaqtour/model/rpc/response/BaseResponse;", "", "Lzq20;", "waypoints", "Lcom/qazaqtour/model/rpc/Meta;", "meta", "<init>", "(Ljava/util/List;Lcom/qazaqtour/model/rpc/Meta;)V", "Ljava/util/List;", "getWaypoints", "()Ljava/util/List;", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class WaypointCollectionResponse extends BaseResponse {

    @SerializedName("waypoints")
    private final List<zq20> waypoints;

    /* JADX WARN: Multi-variable type inference failed */
    public WaypointCollectionResponse(List<? extends zq20> list, Meta meta) {
        super(meta);
        this.waypoints = list;
    }

    public final List<zq20> getWaypoints() {
        return this.waypoints;
    }
}
