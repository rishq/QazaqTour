package com.qazaqtour.model.rpc.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/qazaqtour/model/rpc/response/TrailIdCollectionResponse;", "Lcom/qazaqtour/model/rpc/response/BaseResponse;", "trailIds", "", "", "pageInfo", "Lcom/qazaqtour/model/rpc/response/PageInfo;", "<init>", "(Ljava/util/List;Lcom/qazaqtour/model/rpc/response/PageInfo;)V", "getTrailIds", "()Ljava/util/List;", "getPageInfo", "()Lcom/qazaqtour/model/rpc/response/PageInfo;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class TrailIdCollectionResponse extends BaseResponse {
    private final PageInfo pageInfo;
    private final List<Long> trailIds;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrailIdCollectionResponse(List<Long> list, PageInfo pageInfo) {
        super(null, 1, null);
        list.getClass();
        this.trailIds = list;
        this.pageInfo = pageInfo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TrailIdCollectionResponse copy$default(TrailIdCollectionResponse trailIdCollectionResponse, List list, PageInfo pageInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            list = trailIdCollectionResponse.trailIds;
        }
        if ((i & 2) != 0) {
            pageInfo = trailIdCollectionResponse.pageInfo;
        }
        return trailIdCollectionResponse.copy(list, pageInfo);
    }

    public final List<Long> component1() {
        return this.trailIds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PageInfo getPageInfo() {
        return this.pageInfo;
    }

    public final TrailIdCollectionResponse copy(List<Long> trailIds, PageInfo pageInfo) {
        trailIds.getClass();
        return new TrailIdCollectionResponse(trailIds, pageInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrailIdCollectionResponse)) {
            return false;
        }
        TrailIdCollectionResponse trailIdCollectionResponse = (TrailIdCollectionResponse) other;
        return Intrinsics.f(this.trailIds, trailIdCollectionResponse.trailIds) && Intrinsics.f(this.pageInfo, trailIdCollectionResponse.pageInfo);
    }

    public final PageInfo getPageInfo() {
        return this.pageInfo;
    }

    public final List<Long> getTrailIds() {
        return this.trailIds;
    }

    public int hashCode() {
        int iHashCode = this.trailIds.hashCode() * 31;
        PageInfo pageInfo = this.pageInfo;
        return iHashCode + (pageInfo == null ? 0 : pageInfo.hashCode());
    }

    public String toString() {
        return "TrailIdCollectionResponse(trailIds=" + this.trailIds + ", pageInfo=" + this.pageInfo + ")";
    }
}
