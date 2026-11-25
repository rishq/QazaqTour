package com.alltrails.alltrails.apiclient;

import com.google.gson.annotations.SerializedName;
import defpackage.d6e;
import defpackage.lbt;
import defpackage.lro;
import defpackage.pqp;
import defpackage.qgn;
import defpackage.sf3;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u000bJ/\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointUpdateMapProfilePhoto;", "", "", "mapId", "Lcom/alltrails/alltrails/apiclient/EndpointUpdateMapProfilePhoto$ProfilePhotoBody;", "body", "Lqgn;", "Llbt;", "", "updateMapProfilePhoto", "(JLcom/alltrails/alltrails/apiclient/EndpointUpdateMapProfilePhoto$ProfilePhotoBody;)Lqgn;", "ProfilePhotoBody", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointUpdateMapProfilePhoto {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R%\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointUpdateMapProfilePhoto$ProfilePhotoBody;", "", "photoId", "", "<init>", "(J)V", "getPhotoId", "()J", "Lcom/google/gson/annotations/SerializedName;", "value", "photo_id", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class ProfilePhotoBody {
        public static final int $stable = 0;

        @SerializedName("photo_id")
        private final long photoId;

        public ProfilePhotoBody(long j) {
            this.photoId = j;
        }

        public static /* synthetic */ ProfilePhotoBody copy$default(ProfilePhotoBody profilePhotoBody, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = profilePhotoBody.photoId;
            }
            return profilePhotoBody.copy(j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getPhotoId() {
            return this.photoId;
        }

        public final ProfilePhotoBody copy(long photoId) {
            return new ProfilePhotoBody(photoId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProfilePhotoBody) && this.photoId == ((ProfilePhotoBody) other).photoId;
        }

        public final long getPhotoId() {
            return this.photoId;
        }

        public int hashCode() {
            return Long.hashCode(this.photoId);
        }

        public String toString() {
            return d6e.j(this.photoId, "ProfilePhotoBody(photoId=", ")");
        }
    }

    @lro("maps/{mapId}/profile_photo")
    qgn<lbt<Unit>> updateMapProfilePhoto(@pqp("mapId") long mapId, @sf3 ProfilePhotoBody body);
}
