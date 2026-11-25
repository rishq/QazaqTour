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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\nJ)\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointRetrieveTrailSharableLink;", "", "", "trailRemoteId", "Lcom/alltrails/alltrails/apiclient/EndpointRetrieveTrailSharableLink$ShareableLinkRequest;", "shareableLinkRequest", "Lqgn;", "Lw3w;", "retrieveTrailSharableLink", "(JLcom/alltrails/alltrails/apiclient/EndpointRetrieveTrailSharableLink$ShareableLinkRequest;)Lqgn;", "ShareableLinkRequest", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointRetrieveTrailSharableLink {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R-\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u0092\u0002\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012Ê\u0001\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0013"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointRetrieveTrailSharableLink$ShareableLinkRequest;", "", "photoId", "", "units", "", "<init>", "(JLjava/lang/String;)V", "getPhotoId", "()J", "setPhotoId", "(J)V", "Lcom/google/gson/annotations/SerializedName;", "value", "photo_id", "getUnits", "()Ljava/lang/String;", "setUnits", "(Ljava/lang/String;)V", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class ShareableLinkRequest {
        public static final int $stable = 8;

        @SerializedName("photo_id")
        private long photoId;
        private String units;

        public ShareableLinkRequest(long j, String str) {
            this.photoId = j;
            this.units = str;
        }

        public final long getPhotoId() {
            return this.photoId;
        }

        public final String getUnits() {
            return this.units;
        }

        public final void setPhotoId(long j) {
            this.photoId = j;
        }

        public final void setUnits(String str) {
            this.units = str;
        }
    }

    @lro("v3/trails/{trailRemoteId}/shareable_link")
    qgn<w3w> retrieveTrailSharableLink(@pqp("trailRemoteId") long trailRemoteId, @sf3 ShareableLinkRequest shareableLinkRequest);
}
