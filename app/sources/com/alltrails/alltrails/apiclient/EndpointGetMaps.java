package com.alltrails.alltrails.apiclient;

import com.alltrails.model.rpc.response.MapCollectionResponse;
import com.google.gson.annotations.SerializedName;
import defpackage.d6y;
import defpackage.lro;
import defpackage.qgn;
import defpackage.sf3;
import defpackage.syx;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001:\u0003\u000e\u000f\u0010J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\u0006\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u000b\u001a\u00020\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u000b\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointGetMaps;", "", "Lcom/alltrails/alltrails/apiclient/EndpointGetMaps$IdArrayDepthRequest;", "idArrayRequest", "Lqgn;", "Lcom/alltrails/model/rpc/response/MapCollectionResponse;", "getMaps", "(Lcom/alltrails/alltrails/apiclient/EndpointGetMaps$IdArrayDepthRequest;)Lqgn;", "Lsyx;", "tag", "(Lcom/alltrails/alltrails/apiclient/EndpointGetMaps$IdArrayDepthRequest;Lsyx;)Lqgn;", "getMapsSuspend", "(Lcom/alltrails/alltrails/apiclient/EndpointGetMaps$IdArrayDepthRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lcom/alltrails/alltrails/apiclient/EndpointGetMaps$IdArrayDepthRequest;Lsyx;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IdArrayDepthRequest", "IdArrayMediumRequest", "IdArrayDeepRequest", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointGetMaps {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bÊ\u0001\f\b\n\u0012\b\b\u000b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\t"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointGetMaps$IdArrayDeepRequest;", "Lcom/alltrails/alltrails/apiclient/EndpointGetMaps$IdArrayDepthRequest;", "idList", "", "", "bundleChildMaps", "", "<init>", "(Ljava/util/List;Z)V", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class IdArrayDeepRequest extends IdArrayDepthRequest {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IdArrayDeepRequest(List<Long> list, boolean z) {
            super(list, "deep", z);
            list.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0014\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0016\u001a\u00020\u0017H\u0096\u0080\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR%\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010Ê\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0018"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointGetMaps$IdArrayDepthRequest;", "", "ids", "", "", "detail", "", "bundleChildMapsForParentTrail", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Z)V", "getIds", "()Ljava/util/List;", "getDetail", "()Ljava/lang/String;", "getBundleChildMapsForParentTrail", "()Z", "Lcom/google/gson/annotations/SerializedName;", "value", "bundle_child_maps_for_parent_trail", "equals", "other", "hashCode", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static class IdArrayDepthRequest {
        public static final int $stable = 0;

        @SerializedName("bundle_child_maps_for_parent_trail")
        private final boolean bundleChildMapsForParentTrail;
        private final String detail;
        private final List<Long> ids;

        public IdArrayDepthRequest(List<Long> list, String str, boolean z) {
            list.getClass();
            str.getClass();
            this.ids = list;
            this.detail = str;
            this.bundleChildMapsForParentTrail = z;
        }

        public boolean equals(Object other) {
            if (other instanceof IdArrayDepthRequest) {
                IdArrayDepthRequest idArrayDepthRequest = (IdArrayDepthRequest) other;
                if (Intrinsics.f(this.ids, idArrayDepthRequest.ids) && Intrinsics.f(this.detail, idArrayDepthRequest.detail) && this.bundleChildMapsForParentTrail == idArrayDepthRequest.bundleChildMapsForParentTrail) {
                    return true;
                }
            }
            return false;
        }

        public final boolean getBundleChildMapsForParentTrail() {
            return this.bundleChildMapsForParentTrail;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final List<Long> getIds() {
            return this.ids;
        }

        public int hashCode() {
            return Boolean.hashCode(this.bundleChildMapsForParentTrail) + this.detail.hashCode() + this.ids.hashCode();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006Ê\u0001\f\b\b\u0012\b\b\t\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0007"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointGetMaps$IdArrayMediumRequest;", "Lcom/alltrails/alltrails/apiclient/EndpointGetMaps$IdArrayDepthRequest;", "idList", "", "", "<init>", "(Ljava/util/List;)V", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class IdArrayMediumRequest extends IdArrayDepthRequest {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IdArrayMediumRequest(List<Long> list) {
            super(list, "medium", false);
            list.getClass();
        }
    }

    @lro("maps/download")
    qgn<MapCollectionResponse> getMaps(@sf3 IdArrayDepthRequest idArrayRequest);

    @lro("maps/download")
    qgn<MapCollectionResponse> getMaps(@sf3 IdArrayDepthRequest idArrayRequest, @d6y syx tag);

    @lro("maps/download")
    Object getMapsSuspend(@sf3 IdArrayDepthRequest idArrayDepthRequest, Continuation<? super MapCollectionResponse> continuation);

    @lro("maps/download")
    Object getMapsSuspend(@sf3 IdArrayDepthRequest idArrayDepthRequest, @d6y syx syxVar, Continuation<? super MapCollectionResponse> continuation);
}
