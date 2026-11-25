package com.qazaqtour.qazaqtour.apiclient;

import com.qazaqtour.model.rpc.response.MapCollectionResponse;
import com.google.gson.annotations.SerializedName;
import defpackage.d6y;
import defpackage.fbu;
import defpackage.h18;
import defpackage.lro;
import defpackage.pqp;
import defpackage.qgn;
import defpackage.rr4;
import defpackage.sf3;
import defpackage.syx;
import defpackage.yjx;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\rJ+\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004H'¢\u0006\u0004\b\b\u0010\tJ5\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/EndpointUpdateMapMetadata;", "", "", "mapRemoteId", "Lcom/qazaqtour/qazaqtour/apiclient/EndpointUpdateMapMetadata$MapUpdateRequest;", "mapUpdateRequest", "Lqgn;", "Lcom/qazaqtour/model/rpc/response/MapCollectionResponse;", "updateMapMetadata", "(JLcom/qazaqtour/qazaqtour/apiclient/EndpointUpdateMapMetadata$MapUpdateRequest;)Lqgn;", "Lsyx;", "tag", "(JLcom/qazaqtour/qazaqtour/apiclient/EndpointUpdateMapMetadata$MapUpdateRequest;Lsyx;)Lqgn;", "MapUpdateRequest", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointUpdateMapMetadata {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\u0011\u00105\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003J\u0011\u00106\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010)J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u001bJ¸\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010;J\u0014\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010?\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010@\u001a\u00020\u0003HÖ\u0081\u0004R'\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R'\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R)\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u0092\u0002\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001d¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR'\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R'\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b( ¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R%\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\t¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R'\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R+\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f8\u0006X\u0087\u0004\u0092\u0002\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(%¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R-\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f8\u0006X\u0087\u0004\u0092\u0002\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R-\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f8\u0006X\u0087\u0004\u0092\u0002\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u000e¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R)\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004\u0092\u0002\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u000f¢\u0006\n\n\u0002\u0010*\u001a\u0004\b(\u0010)R'\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0011¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0016R)\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u0092\u0002\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0012¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b,\u0010\u001bÊ\u0001\f\bB\u0012\b\bC\u0012\u0004\b\u0003\u0010\u0002¨\u0006A"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/EndpointUpdateMapMetadata$MapUpdateRequest;", "", "name", "", "description", "trailId", "", "rating", "activityUid", "detail", "comment", "obstacleUids", "", "trailRatingUids", "trailInfoUids", "difficulty", "", "contentPrivacy", "liveShareSessionId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;)V", "getName", "()Ljava/lang/String;", "Lcom/google/gson/annotations/SerializedName;", "value", "getDescription", "getTrailId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "trail_id", "getRating", "getActivityUid", "activity_uid", "getDetail", "getComment", "getObstacleUids", "()Ljava/util/List;", "obstacle_uids", "getTrailRatingUids", "getTrailInfoUids", "getDifficulty", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getContentPrivacy", "getLiveShareSessionId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;)Lcom/qazaqtour/qazaqtour/apiclient/EndpointUpdateMapMetadata$MapUpdateRequest;", "equals", "", "other", "hashCode", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class MapUpdateRequest {
        public static final int $stable = 0;

        @SerializedName("activity_uid")
        private final String activityUid;

        @SerializedName("comment")
        private final String comment;

        @SerializedName("contentPrivacy")
        private final String contentPrivacy;

        @SerializedName("description")
        private final String description;

        @SerializedName("detail")
        private final String detail;

        @SerializedName("difficulty")
        private final Integer difficulty;

        @SerializedName("liveShareSessionId")
        private final Long liveShareSessionId;

        @SerializedName("name")
        private final String name;

        @SerializedName("obstacle_uids")
        private final List<String> obstacleUids;

        @SerializedName("rating")
        private final String rating;

        @SerializedName("trail_id")
        private final Long trailId;

        @SerializedName("trailInfoUids")
        private final List<String> trailInfoUids;

        @SerializedName("trailRatingUids")
        private final List<String> trailRatingUids;

        public MapUpdateRequest(String str, String str2, Long l, String str3, String str4, String str5, String str6, List<String> list, List<String> list2, List<String> list3, Integer num, String str7, Long l2) {
            str5.getClass();
            list.getClass();
            this.name = str;
            this.description = str2;
            this.trailId = l;
            this.rating = str3;
            this.activityUid = str4;
            this.detail = str5;
            this.comment = str6;
            this.obstacleUids = list;
            this.trailRatingUids = list2;
            this.trailInfoUids = list3;
            this.difficulty = num;
            this.contentPrivacy = str7;
            this.liveShareSessionId = l2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MapUpdateRequest copy$default(MapUpdateRequest mapUpdateRequest, String str, String str2, Long l, String str3, String str4, String str5, String str6, List list, List list2, List list3, Integer num, String str7, Long l2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mapUpdateRequest.name;
            }
            return mapUpdateRequest.copy(str, (i & 2) != 0 ? mapUpdateRequest.description : str2, (i & 4) != 0 ? mapUpdateRequest.trailId : l, (i & 8) != 0 ? mapUpdateRequest.rating : str3, (i & 16) != 0 ? mapUpdateRequest.activityUid : str4, (i & 32) != 0 ? mapUpdateRequest.detail : str5, (i & 64) != 0 ? mapUpdateRequest.comment : str6, (i & 128) != 0 ? mapUpdateRequest.obstacleUids : list, (i & 256) != 0 ? mapUpdateRequest.trailRatingUids : list2, (i & 512) != 0 ? mapUpdateRequest.trailInfoUids : list3, (i & 1024) != 0 ? mapUpdateRequest.difficulty : num, (i & 2048) != 0 ? mapUpdateRequest.contentPrivacy : str7, (i & 4096) != 0 ? mapUpdateRequest.liveShareSessionId : l2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public final List<String> component10() {
            return this.trailInfoUids;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final Integer getDifficulty() {
            return this.difficulty;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getContentPrivacy() {
            return this.contentPrivacy;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final Long getLiveShareSessionId() {
            return this.liveShareSessionId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Long getTrailId() {
            return this.trailId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getRating() {
            return this.rating;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getActivityUid() {
            return this.activityUid;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getComment() {
            return this.comment;
        }

        public final List<String> component8() {
            return this.obstacleUids;
        }

        public final List<String> component9() {
            return this.trailRatingUids;
        }

        public final MapUpdateRequest copy(String name, String description, Long trailId, String rating, String activityUid, String detail, String comment, List<String> obstacleUids, List<String> trailRatingUids, List<String> trailInfoUids, Integer difficulty, String contentPrivacy, Long liveShareSessionId) {
            detail.getClass();
            obstacleUids.getClass();
            return new MapUpdateRequest(name, description, trailId, rating, activityUid, detail, comment, obstacleUids, trailRatingUids, trailInfoUids, difficulty, contentPrivacy, liveShareSessionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MapUpdateRequest)) {
                return false;
            }
            MapUpdateRequest mapUpdateRequest = (MapUpdateRequest) other;
            return Intrinsics.f(this.name, mapUpdateRequest.name) && Intrinsics.f(this.description, mapUpdateRequest.description) && Intrinsics.f(this.trailId, mapUpdateRequest.trailId) && Intrinsics.f(this.rating, mapUpdateRequest.rating) && Intrinsics.f(this.activityUid, mapUpdateRequest.activityUid) && Intrinsics.f(this.detail, mapUpdateRequest.detail) && Intrinsics.f(this.comment, mapUpdateRequest.comment) && Intrinsics.f(this.obstacleUids, mapUpdateRequest.obstacleUids) && Intrinsics.f(this.trailRatingUids, mapUpdateRequest.trailRatingUids) && Intrinsics.f(this.trailInfoUids, mapUpdateRequest.trailInfoUids) && Intrinsics.f(this.difficulty, mapUpdateRequest.difficulty) && Intrinsics.f(this.contentPrivacy, mapUpdateRequest.contentPrivacy) && Intrinsics.f(this.liveShareSessionId, mapUpdateRequest.liveShareSessionId);
        }

        public final String getActivityUid() {
            return this.activityUid;
        }

        public final String getComment() {
            return this.comment;
        }

        public final String getContentPrivacy() {
            return this.contentPrivacy;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final Integer getDifficulty() {
            return this.difficulty;
        }

        public final Long getLiveShareSessionId() {
            return this.liveShareSessionId;
        }

        public final String getName() {
            return this.name;
        }

        public final List<String> getObstacleUids() {
            return this.obstacleUids;
        }

        public final String getRating() {
            return this.rating;
        }

        public final Long getTrailId() {
            return this.trailId;
        }

        public final List<String> getTrailInfoUids() {
            return this.trailInfoUids;
        }

        public final List<String> getTrailRatingUids() {
            return this.trailRatingUids;
        }

        public int hashCode() {
            return ((((((((fbu.b((fbu.a((((((((((this.name == null ? 0 : this.name.hashCode()) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.trailId == null ? 0 : this.trailId.hashCode())) * 31) + (this.rating == null ? 0 : this.rating.hashCode())) * 31) + (this.activityUid == null ? 0 : this.activityUid.hashCode())) * 31, 31, this.detail) + (this.comment == null ? 0 : this.comment.hashCode())) * 31, 31, this.obstacleUids) + (this.trailRatingUids == null ? 0 : this.trailRatingUids.hashCode())) * 31) + (this.trailInfoUids == null ? 0 : this.trailInfoUids.hashCode())) * 31) + (this.difficulty == null ? 0 : this.difficulty.hashCode())) * 31) + (this.contentPrivacy == null ? 0 : this.contentPrivacy.hashCode())) * 31) + (this.liveShareSessionId != null ? this.liveShareSessionId.hashCode() : 0);
        }

        public String toString() {
            String str = this.name;
            String str2 = this.description;
            Long l = this.trailId;
            String str3 = this.rating;
            String str4 = this.activityUid;
            String str5 = this.detail;
            String str6 = this.comment;
            List<String> list = this.obstacleUids;
            List<String> list2 = this.trailRatingUids;
            List<String> list3 = this.trailInfoUids;
            Integer num = this.difficulty;
            String str7 = this.contentPrivacy;
            Long l2 = this.liveShareSessionId;
            StringBuilder sbW = rr4.w("MapUpdateRequest(name=", str, ", description=", str2, ", trailId=");
            h18.s(sbW, l, ", rating=", str3, ", activityUid=");
            rr4.B(sbW, str4, ", detail=", str5, ", comment=");
            yjx.w(sbW, str6, ", obstacleUids=", list, ", trailRatingUids=");
            rr4.C(sbW, list2, ", trailInfoUids=", list3, ", difficulty=");
            h18.r(sbW, num, ", contentPrivacy=", str7, ", liveShareSessionId=");
            return h18.m(sbW, l2, ")");
        }
    }

    @lro("maps/{mapRemoteId}/metadata")
    qgn<MapCollectionResponse> updateMapMetadata(@pqp("mapRemoteId") long mapRemoteId, @sf3 MapUpdateRequest mapUpdateRequest);

    @lro("maps/{mapRemoteId}/metadata")
    qgn<MapCollectionResponse> updateMapMetadata(@pqp("mapRemoteId") long mapRemoteId, @sf3 MapUpdateRequest mapUpdateRequest, @d6y syx tag);
}
