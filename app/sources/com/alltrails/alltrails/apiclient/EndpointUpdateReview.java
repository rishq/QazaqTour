package com.alltrails.alltrails.apiclient;

import com.alltrails.model.rpc.response.BaseResponse;
import com.google.gson.annotations.SerializedName;
import defpackage.d6y;
import defpackage.fbu;
import defpackage.ggz;
import defpackage.lbt;
import defpackage.mro;
import defpackage.pqp;
import defpackage.qgn;
import defpackage.sf3;
import defpackage.syx;
import defpackage.u;
import defpackage.yjx;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u000fJ;\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\n\u0010\u000bJE\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\n\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointUpdateReview;", "", "", "userRemoteId", "trailReviewRemoteId", "Lcom/alltrails/alltrails/apiclient/EndpointUpdateReview$ReviewRequest;", "reviewRequest", "Lqgn;", "Llbt;", "Lcom/alltrails/model/rpc/response/BaseResponse;", "updateReview", "(JJLcom/alltrails/alltrails/apiclient/EndpointUpdateReview$ReviewRequest;)Lqgn;", "Lsyx;", "tag", "(JJLcom/alltrails/alltrails/apiclient/EndpointUpdateReview$ReviewRequest;Lsyx;)Lqgn;", "ReviewRequest", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointUpdateReview {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bHÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bHÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bHÆ\u0003J\u008e\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010,J\u0014\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00100\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00101\u001a\u00020\u0005HÖ\u0081\u0004R%\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R'\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R'\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R+\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R'\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u0092\u0002\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R-\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R-\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R)\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u0092\u0002\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\f¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR-\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b8\u0006X\u0087\u0004\u0092\u0002\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018Ê\u0001\f\b3\u0012\b\b4\u0012\u0004\b\u0003\u0010\u0002¨\u00062"}, d2 = {"Lcom/alltrails/alltrails/apiclient/EndpointUpdateReview$ReviewRequest;", "", "rating", "", ggz.ACTIVITY, "", "comment", "obstacleUids", "", "activityDate", "trailRatingUids", "trailInfoUids", "difficulty", "difficultyChipUids", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;)V", "getRating", "()I", "Lcom/google/gson/annotations/SerializedName;", "value", "getActivity", "()Ljava/lang/String;", "getComment", "getObstacleUids", "()Ljava/util/List;", "obstacle_uids", "getActivityDate", "activity_date", "getTrailRatingUids", "getTrailInfoUids", "getDifficulty", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDifficultyChipUids", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;)Lcom/alltrails/alltrails/apiclient/EndpointUpdateReview$ReviewRequest;", "equals", "", "other", "hashCode", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class ReviewRequest {
        public static final int $stable = 0;

        @SerializedName(ggz.ACTIVITY)
        private final String activity;

        @SerializedName("activity_date")
        private final String activityDate;

        @SerializedName("comment")
        private final String comment;

        @SerializedName("difficulty")
        private final Integer difficulty;

        @SerializedName("difficultyChipUids")
        private final List<String> difficultyChipUids;

        @SerializedName("obstacle_uids")
        private final List<String> obstacleUids;

        @SerializedName("rating")
        private final int rating;

        @SerializedName("trailInfoUids")
        private final List<String> trailInfoUids;

        @SerializedName("trailRatingUids")
        private final List<String> trailRatingUids;

        public ReviewRequest(int i, String str, String str2, List<String> list, String str3, List<String> list2, List<String> list3, Integer num, List<String> list4) {
            list.getClass();
            this.rating = i;
            this.activity = str;
            this.comment = str2;
            this.obstacleUids = list;
            this.activityDate = str3;
            this.trailRatingUids = list2;
            this.trailInfoUids = list3;
            this.difficulty = num;
            this.difficultyChipUids = list4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ReviewRequest copy$default(ReviewRequest reviewRequest, int i, String str, String str2, List list, String str3, List list2, List list3, Integer num, List list4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = reviewRequest.rating;
            }
            if ((i2 & 2) != 0) {
                str = reviewRequest.activity;
            }
            if ((i2 & 4) != 0) {
                str2 = reviewRequest.comment;
            }
            if ((i2 & 8) != 0) {
                list = reviewRequest.obstacleUids;
            }
            if ((i2 & 16) != 0) {
                str3 = reviewRequest.activityDate;
            }
            if ((i2 & 32) != 0) {
                list2 = reviewRequest.trailRatingUids;
            }
            if ((i2 & 64) != 0) {
                list3 = reviewRequest.trailInfoUids;
            }
            if ((i2 & 128) != 0) {
                num = reviewRequest.difficulty;
            }
            if ((i2 & 256) != 0) {
                list4 = reviewRequest.difficultyChipUids;
            }
            Integer num2 = num;
            List list5 = list4;
            List list6 = list2;
            List list7 = list3;
            String str4 = str3;
            String str5 = str2;
            return reviewRequest.copy(i, str, str5, list, str4, list6, list7, num2, list5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getRating() {
            return this.rating;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getActivity() {
            return this.activity;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getComment() {
            return this.comment;
        }

        public final List<String> component4() {
            return this.obstacleUids;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getActivityDate() {
            return this.activityDate;
        }

        public final List<String> component6() {
            return this.trailRatingUids;
        }

        public final List<String> component7() {
            return this.trailInfoUids;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Integer getDifficulty() {
            return this.difficulty;
        }

        public final List<String> component9() {
            return this.difficultyChipUids;
        }

        public final ReviewRequest copy(int rating, String activity, String comment, List<String> obstacleUids, String activityDate, List<String> trailRatingUids, List<String> trailInfoUids, Integer difficulty, List<String> difficultyChipUids) {
            obstacleUids.getClass();
            return new ReviewRequest(rating, activity, comment, obstacleUids, activityDate, trailRatingUids, trailInfoUids, difficulty, difficultyChipUids);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewRequest)) {
                return false;
            }
            ReviewRequest reviewRequest = (ReviewRequest) other;
            return this.rating == reviewRequest.rating && Intrinsics.f(this.activity, reviewRequest.activity) && Intrinsics.f(this.comment, reviewRequest.comment) && Intrinsics.f(this.obstacleUids, reviewRequest.obstacleUids) && Intrinsics.f(this.activityDate, reviewRequest.activityDate) && Intrinsics.f(this.trailRatingUids, reviewRequest.trailRatingUids) && Intrinsics.f(this.trailInfoUids, reviewRequest.trailInfoUids) && Intrinsics.f(this.difficulty, reviewRequest.difficulty) && Intrinsics.f(this.difficultyChipUids, reviewRequest.difficultyChipUids);
        }

        public final String getActivity() {
            return this.activity;
        }

        public final String getActivityDate() {
            return this.activityDate;
        }

        public final String getComment() {
            return this.comment;
        }

        public final Integer getDifficulty() {
            return this.difficulty;
        }

        public final List<String> getDifficultyChipUids() {
            return this.difficultyChipUids;
        }

        public final List<String> getObstacleUids() {
            return this.obstacleUids;
        }

        public final int getRating() {
            return this.rating;
        }

        public final List<String> getTrailInfoUids() {
            return this.trailInfoUids;
        }

        public final List<String> getTrailRatingUids() {
            return this.trailRatingUids;
        }

        public int hashCode() {
            return ((((((((fbu.b(((((Integer.hashCode(this.rating) * 31) + (this.activity == null ? 0 : this.activity.hashCode())) * 31) + (this.comment == null ? 0 : this.comment.hashCode())) * 31, 31, this.obstacleUids) + (this.activityDate == null ? 0 : this.activityDate.hashCode())) * 31) + (this.trailRatingUids == null ? 0 : this.trailRatingUids.hashCode())) * 31) + (this.trailInfoUids == null ? 0 : this.trailInfoUids.hashCode())) * 31) + (this.difficulty == null ? 0 : this.difficulty.hashCode())) * 31) + (this.difficultyChipUids != null ? this.difficultyChipUids.hashCode() : 0);
        }

        public String toString() {
            int i = this.rating;
            String str = this.activity;
            String str2 = this.comment;
            List<String> list = this.obstacleUids;
            String str3 = this.activityDate;
            List<String> list2 = this.trailRatingUids;
            List<String> list3 = this.trailInfoUids;
            Integer num = this.difficulty;
            List<String> list4 = this.difficultyChipUids;
            StringBuilder sbM = yjx.m(i, "ReviewRequest(rating=", ", activity=", str, ", comment=");
            yjx.w(sbM, str2, ", obstacleUids=", list, ", activityDate=");
            yjx.w(sbM, str3, ", trailRatingUids=", list2, ", trailInfoUids=");
            sbM.append(list3);
            sbM.append(", difficulty=");
            sbM.append(num);
            sbM.append(", difficultyChipUids=");
            return u.l(")", sbM, list4);
        }
    }

    @mro("users/{userRemoteId}/reviews/{trailReviewRemoteId}")
    qgn<lbt<BaseResponse>> updateReview(@pqp("userRemoteId") long userRemoteId, @pqp("trailReviewRemoteId") long trailReviewRemoteId, @sf3 ReviewRequest reviewRequest);

    @mro("users/{userRemoteId}/reviews/{trailReviewRemoteId}")
    qgn<lbt<BaseResponse>> updateReview(@pqp("userRemoteId") long userRemoteId, @pqp("trailReviewRemoteId") long trailReviewRemoteId, @sf3 ReviewRequest reviewRequest, @d6y syx tag);
}
