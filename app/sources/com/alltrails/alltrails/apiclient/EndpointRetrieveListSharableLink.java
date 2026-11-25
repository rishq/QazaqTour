package com.alltrails.alltrails.apiclient;

import com.google.gson.annotations.SerializedName;
import defpackage.lro;
import defpackage.pqp;
import defpackage.qgn;
import defpackage.sf3;
import defpackage.w3w;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\nJ+\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointRetrieveListSharableLink;", "", "", "listRemoteId", "Lcom/alltrails/alltrails/apiclient/EndpointRetrieveListSharableLink$UserSpecificShareableLinkRequest;", "shareableLinkRequest", "Lqgn;", "Lw3w;", "retrieveListSharableLink", "(JLcom/alltrails/alltrails/apiclient/EndpointRetrieveListSharableLink$UserSpecificShareableLinkRequest;)Lqgn;", "UserSpecificShareableLinkRequest", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointRetrieveListSharableLink {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R1\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u0092\u0002\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR-\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u0092\u0002\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0013¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012Ê\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0014"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointRetrieveListSharableLink$UserSpecificShareableLinkRequest;", "", "userId", "", "photoId", "<init>", "(Ljava/lang/Long;J)V", "getUserId", "()Ljava/lang/Long;", "setUserId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "Lcom/google/gson/annotations/SerializedName;", "value", "user_id", "getPhotoId", "()J", "setPhotoId", "(J)V", "photo_id", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class UserSpecificShareableLinkRequest {
        public static final int $stable = 8;

        @SerializedName("photo_id")
        private long photoId;

        @SerializedName("user_id")
        private Long userId;

        public UserSpecificShareableLinkRequest(Long l, long j) {
            this.userId = l;
            this.photoId = j;
        }

        public final long getPhotoId() {
            return this.photoId;
        }

        public final Long getUserId() {
            return this.userId;
        }

        public final void setPhotoId(long j) {
            this.photoId = j;
        }

        public final void setUserId(Long l) {
            this.userId = l;
        }
    }

    @lro("v3/lists/{listRemoteId}/shareable_link")
    qgn<w3w> retrieveListSharableLink(@pqp("listRemoteId") long listRemoteId, @sf3 UserSpecificShareableLinkRequest shareableLinkRequest);
}
