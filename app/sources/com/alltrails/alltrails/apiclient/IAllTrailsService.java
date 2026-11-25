package com.alltrails.alltrails.apiclient;

import com.alltrails.infra.map.data.EndpointElevationProfile;
import com.google.gson.annotations.SerializedName;
import defpackage.yjx;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\bg\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000f2\u00020\u00102\u00020\u00112\u00020\u00122\u00020\u00132\u00020\u00142\u00020\u00152\u00020\u00162\u00020\u00172\u00020\u00182\u00020\u00192\u00020\u001a2\u00020\u001b2\u00020\u001c2\u00020\u001d2\u00020\u001e2\u00020\u001f2\u00020 2\u00020!2\u00020\"2\u00020#2\u00020$2\u00020%2\u00020&2\u00020'2\u00020(2\u00020)2\u00020*2\u00020+2\u00020,2\u00020-2\u00020.2\u00020/2\u0002002\u0002012\u0002022\u0002032\u0002042\u0002052\u0002062\u0002072\u0002082\u0002092\u00020:2\u00020;2\u00020<2\u00020=2\u00020>2\u00020?2\u00020@2\u00020A:\u0001BÊ\u0001\u0002\bDø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006CÀ\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/IAllTrailsService;", "Lcom/alltrails/alltrails/apiclient/ServiceFacebook;", "Lcom/alltrails/alltrails/apiclient/EndpointGetTrailRecordingsBySortTypeByPage;", "Lcom/alltrails/alltrails/apiclient/EndpointRetrieveTrailSharableLink;", "Lcom/alltrails/alltrails/apiclient/EndpointCreateList;", "Lcom/alltrails/alltrails/apiclient/EndpointReorderLists;", "Lcom/alltrails/alltrails/apiclient/EndpointReorderListItems;", "Lcom/alltrails/alltrails/apiclient/EndpointCopyList;", "Lcom/alltrails/alltrails/apiclient/EndpointGetUser;", "Lcom/alltrails/alltrails/apiclient/EndpointGetUserBySlug;", "Lcom/alltrails/alltrails/apiclient/EndpointGetLists;", "Lcom/alltrails/alltrails/apiclient/EndpointGetListsSuspend;", "Lcom/alltrails/alltrails/apiclient/EndpointGetListBySlug;", "Lcom/alltrails/alltrails/apiclient/EndpointGetListBySlugSuspend;", "Lcom/alltrails/alltrails/apiclient/EndpointDeleteList;", "Lcom/alltrails/alltrails/apiclient/EndpointUpdateList;", "Lcom/alltrails/alltrails/apiclient/EndpointRetrieveListSharableLink;", "Lcom/alltrails/alltrails/apiclient/EndpointSyncLists;", "Lcom/alltrails/alltrails/apiclient/EndpointGetListsForUser;", "Lcom/alltrails/alltrails/apiclient/EndpointCreateListItem;", "Lcom/alltrails/alltrails/apiclient/EndpointGetListItems;", "Lcom/alltrails/alltrails/apiclient/EndpointGetListItemsSuspend;", "Lcom/alltrails/alltrails/apiclient/EndpointGetCompletedListItemsForUserRemoteId;", "Lcom/alltrails/alltrails/apiclient/EndpointDeleteListItem;", "Lcom/alltrails/alltrails/apiclient/EndpointReviewTrail;", "Lcom/alltrails/alltrails/apiclient/EndpointTrailConditions;", "Lcom/alltrails/alltrails/apiclient/EndpointGetTrailOverlayWaypoints;", "Lcom/alltrails/alltrails/apiclient/EndpointGetTrailOverlayPhotos;", "Lcom/alltrails/alltrails/apiclient/EndpointGetTrailOverlayTracks;", "Lcom/alltrails/alltrails/apiclient/EndpointSyncReviews;", "Lcom/alltrails/alltrails/apiclient/EndpointDeleteReview;", "Lcom/alltrails/alltrails/apiclient/EndpointUpdateReview;", "Lcom/alltrails/alltrails/apiclient/EndpointGetReviews;", "Lcom/alltrails/alltrails/apiclient/EndpointGetUserReviewsFirstPage;", "Lcom/alltrails/alltrails/apiclient/EndpointGetUserReviewsPaged;", "Lcom/alltrails/alltrails/apiclient/EndpointGetUserRatingsBreakdown;", "Lcom/alltrails/alltrails/apiclient/EndpointGetUserPhotos;", "Lcom/alltrails/alltrails/apiclient/EndpointValidateEmail;", "Lcom/alltrails/alltrails/apiclient/EndpointObservable;", "Lcom/alltrails/alltrails/apiclient/EndpointMeRawResponse;", "Lcom/alltrails/alltrails/apiclient/EndpointUpdateProfile;", "Lcom/alltrails/alltrails/apiclient/EndpointUpdatePrivacyPolicy;", "Lcom/alltrails/alltrails/apiclient/EndpointSyncMaps;", "Lcom/alltrails/alltrails/apiclient/EndpointGetMapBySlug;", "Lcom/alltrails/alltrails/apiclient/EndpointGetMaps;", "Lcom/alltrails/alltrails/apiclient/EndpointRegenerateStaticMap;", "Lcom/alltrails/alltrails/apiclient/EndpointRetrieveMapSharableLink;", "Lcom/alltrails/alltrails/apiclient/EndpointUpdateMapMetadata;", "Lcom/alltrails/alltrails/apiclient/EndpointDeleteMap;", "Lcom/alltrails/infra/map/data/EndpointElevationProfile;", "Lcom/alltrails/alltrails/apiclient/EndpointGetMapsByUserRemoteId;", "Lcom/alltrails/alltrails/apiclient/EndpointSyncUserPhotos;", "Lcom/alltrails/alltrails/apiclient/EndpointPhotoSuggestDelete;", "Lcom/alltrails/alltrails/apiclient/EndpointUpdateProfilePhoto;", "Lcom/alltrails/alltrails/apiclient/EndpointUpdateTrailPhotoByRemoteId;", "Lcom/alltrails/alltrails/apiclient/EndpointDeleteTrailPhotoByRemoteId;", "Lcom/alltrails/alltrails/apiclient/EndpointGetPhotos;", "Lcom/alltrails/alltrails/apiclient/EndpointCreateMapPhoto;", "Lcom/alltrails/alltrails/apiclient/EndpointCreateTrailPhoto;", "Lcom/alltrails/alltrails/apiclient/EndpointGetUserStats;", "Lcom/alltrails/alltrails/apiclient/EndpointCreateDiagnosticsData;", "Lcom/alltrails/alltrails/apiclient/EndpointUpdateMapProfilePhoto;", "Lcom/alltrails/alltrails/apiclient/EndpointPasswordReset;", "Lcom/alltrails/alltrails/apiclient/EndpointFacebookAuth;", "Lcom/alltrails/alltrails/apiclient/EndpointFacebookUnlink;", "Lcom/alltrails/alltrails/apiclient/EndpointCropMap;", "IdArrayRequest", "app", "Lkotlin/jvm/JvmSuppressWildcards;"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface IAllTrailsService extends ServiceFacebook, EndpointGetTrailRecordingsBySortTypeByPage, EndpointRetrieveTrailSharableLink, EndpointCreateList, EndpointReorderLists, EndpointReorderListItems, EndpointCopyList, EndpointGetUser, EndpointGetUserBySlug, EndpointGetLists, EndpointGetListsSuspend, EndpointGetListBySlug, EndpointGetListBySlugSuspend, EndpointDeleteList, EndpointUpdateList, EndpointRetrieveListSharableLink, EndpointSyncLists, EndpointGetListsForUser, EndpointCreateListItem, EndpointGetListItems, EndpointGetListItemsSuspend, EndpointGetCompletedListItemsForUserRemoteId, EndpointDeleteListItem, EndpointReviewTrail, EndpointTrailConditions, EndpointGetTrailOverlayWaypoints, EndpointGetTrailOverlayPhotos, EndpointGetTrailOverlayTracks, EndpointSyncReviews, EndpointDeleteReview, EndpointUpdateReview, EndpointGetReviews, EndpointGetUserReviewsFirstPage, EndpointGetUserReviewsPaged, EndpointGetUserRatingsBreakdown, EndpointGetUserPhotos, EndpointValidateEmail, EndpointObservable, EndpointMeRawResponse, EndpointUpdateProfile, EndpointUpdatePrivacyPolicy, EndpointSyncMaps, EndpointGetMapBySlug, EndpointGetMaps, EndpointRegenerateStaticMap, EndpointRetrieveMapSharableLink, EndpointUpdateMapMetadata, EndpointDeleteMap, EndpointElevationProfile, EndpointGetMapsByUserRemoteId, EndpointSyncUserPhotos, EndpointPhotoSuggestDelete, EndpointUpdateProfilePhoto, EndpointUpdateTrailPhotoByRemoteId, EndpointDeleteTrailPhotoByRemoteId, EndpointGetPhotos, EndpointCreateMapPhoto, EndpointCreateTrailPhoto, EndpointGetUserStats, EndpointCreateDiagnosticsData, EndpointUpdateMapProfilePhoto, EndpointPasswordReset, EndpointFacebookAuth, EndpointFacebookUnlink, EndpointCropMap {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\bJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R+\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nÊ\u0001\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0017"}, d2 = {"Lcom/alltrails/alltrails/apiclient/IAllTrailsService$IdArrayRequest;", "", "idList", "", "", "<init>", "(Ljava/util/List;)V", "id", "(J)V", "getIdList", "()Ljava/util/List;", "Lcom/google/gson/annotations/SerializedName;", "value", "ids", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class IdArrayRequest {
        public static final int $stable = 8;

        @SerializedName("ids")
        private final List<Long> idList;

        public IdArrayRequest(long j) {
            this((List<Long>) a.c(Long.valueOf(j)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ IdArrayRequest copy$default(IdArrayRequest idArrayRequest, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = idArrayRequest.idList;
            }
            return idArrayRequest.copy(list);
        }

        public final List<Long> component1() {
            return this.idList;
        }

        public final IdArrayRequest copy(List<Long> idList) {
            idList.getClass();
            return new IdArrayRequest(idList);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IdArrayRequest) && Intrinsics.f(this.idList, ((IdArrayRequest) other).idList);
        }

        public final List<Long> getIdList() {
            return this.idList;
        }

        public int hashCode() {
            return this.idList.hashCode();
        }

        public String toString() {
            return yjx.j("IdArrayRequest(idList=", ")", this.idList);
        }

        public IdArrayRequest(List<Long> list) {
            list.getClass();
            this.idList = list;
        }
    }
}
