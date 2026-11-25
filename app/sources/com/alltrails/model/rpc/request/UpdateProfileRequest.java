package com.alltrails.model.rpc.request;

import com.google.gson.annotations.SerializedName;
import defpackage.d6e;
import defpackage.fbu;
import defpackage.g420;
import defpackage.h18;
import defpackage.jg3;
import defpackage.qx3;
import defpackage.rr4;
import defpackage.u;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001:\u0002EFB\u008f\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0018J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0018J\u0010\u0010\u001e\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0018J\u0018\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u0018Jª\u0001\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010\u0018J\u0010\u0010.\u001a\u00020-HÖ\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00101\u001a\u00020\t2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b1\u00102R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00103\u001a\u0004\b5\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00103\u001a\u0004\b6\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00103\u001a\u0004\b7\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00103\u001a\u0004\b8\u0010\u0018R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00103\u001a\u0004\b\b\u0010\u0018R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\b:\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00103\u001a\u0004\b;\u0010\u0018R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010<\u001a\u0004\b=\u0010\"R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010>\u001a\u0004\b?\u0010$R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010@\u001a\u0004\bA\u0010&R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010B\u001a\u0004\bC\u0010(R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00103\u001a\u0004\bD\u0010\u0018¨\u0006G"}, d2 = {"Lcom/alltrails/model/rpc/request/UpdateProfileRequest;", "", "", "firstName", "lastName", "emailAddress", "locationObjectId", "metric", "isUnsubscribed", "", "displaySpeed", "marketingLanguagePreference", "", "favoriteActivityUids", "Lcom/alltrails/model/rpc/request/UpdateProfileRequest$UpdateCalorieRequest;", "calorieInfo", "Lg420;", "userPrivacyPolicy", "Lcom/alltrails/model/rpc/request/UpdateProfileRequest$UpdateAgeRestrictionInfo;", "ageRestrictionInfo", "phoneNumber", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Lcom/alltrails/model/rpc/request/UpdateProfileRequest$UpdateCalorieRequest;Lg420;Lcom/alltrails/model/rpc/request/UpdateProfileRequest$UpdateAgeRestrictionInfo;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Z", "component8", "component9", "()Ljava/util/List;", "component10", "()Lcom/alltrails/model/rpc/request/UpdateProfileRequest$UpdateCalorieRequest;", "component11", "()Lg420;", "component12", "()Lcom/alltrails/model/rpc/request/UpdateProfileRequest$UpdateAgeRestrictionInfo;", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Lcom/alltrails/model/rpc/request/UpdateProfileRequest$UpdateCalorieRequest;Lg420;Lcom/alltrails/model/rpc/request/UpdateProfileRequest$UpdateAgeRestrictionInfo;Ljava/lang/String;)Lcom/alltrails/model/rpc/request/UpdateProfileRequest;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFirstName", "getLastName", "getEmailAddress", "getLocationObjectId", "getMetric", "Z", "getDisplaySpeed", "getMarketingLanguagePreference", "Ljava/util/List;", "getFavoriteActivityUids", "Lcom/alltrails/model/rpc/request/UpdateProfileRequest$UpdateCalorieRequest;", "getCalorieInfo", "Lg420;", "getUserPrivacyPolicy", "Lcom/alltrails/model/rpc/request/UpdateProfileRequest$UpdateAgeRestrictionInfo;", "getAgeRestrictionInfo", "getPhoneNumber", "UpdateCalorieRequest", "UpdateAgeRestrictionInfo", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class UpdateProfileRequest {

    @SerializedName("ageRestrictionInfo")
    private final UpdateAgeRestrictionInfo ageRestrictionInfo;
    private final UpdateCalorieRequest calorieInfo;

    @SerializedName("display_speed")
    private final boolean displaySpeed;

    @SerializedName("email")
    private final String emailAddress;

    @SerializedName("activities")
    private final List<String> favoriteActivityUids;

    @SerializedName("first_name")
    private final String firstName;

    @SerializedName("email_none")
    private final String isUnsubscribed;

    @SerializedName("last_name")
    private final String lastName;

    @SerializedName("algolia_location_object_id")
    private final String locationObjectId;

    @SerializedName("marketingLangPreference")
    private final String marketingLanguagePreference;

    @SerializedName("metric")
    private final String metric;

    @SerializedName("phoneNumber")
    private final String phoneNumber;

    @SerializedName("privacyPolicy")
    private final g420 userPrivacyPolicy;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JJ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/alltrails/model/rpc/request/UpdateProfileRequest$UpdateAgeRestrictionInfo;", "", "installId", "", "minimumAge", "", "maximumAge", "declarationStatus", "mostRecentApprovalDate", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getInstallId", "()Ljava/lang/String;", "getMinimumAge", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaximumAge", "getDeclarationStatus", "getMostRecentApprovalDate", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/alltrails/model/rpc/request/UpdateProfileRequest$UpdateAgeRestrictionInfo;", "equals", "", "other", "hashCode", "toString", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class UpdateAgeRestrictionInfo {
        private final String declarationStatus;
        private final String installId;
        private final Integer maximumAge;
        private final Integer minimumAge;
        private final String mostRecentApprovalDate;

        public UpdateAgeRestrictionInfo(String str, Integer num, Integer num2, String str2, String str3) {
            this.installId = str;
            this.minimumAge = num;
            this.maximumAge = num2;
            this.declarationStatus = str2;
            this.mostRecentApprovalDate = str3;
        }

        public static /* synthetic */ UpdateAgeRestrictionInfo copy$default(UpdateAgeRestrictionInfo updateAgeRestrictionInfo, String str, Integer num, Integer num2, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = updateAgeRestrictionInfo.installId;
            }
            if ((i & 2) != 0) {
                num = updateAgeRestrictionInfo.minimumAge;
            }
            if ((i & 4) != 0) {
                num2 = updateAgeRestrictionInfo.maximumAge;
            }
            if ((i & 8) != 0) {
                str2 = updateAgeRestrictionInfo.declarationStatus;
            }
            if ((i & 16) != 0) {
                str3 = updateAgeRestrictionInfo.mostRecentApprovalDate;
            }
            String str4 = str3;
            Integer num3 = num2;
            return updateAgeRestrictionInfo.copy(str, num, num3, str2, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInstallId() {
            return this.installId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getMinimumAge() {
            return this.minimumAge;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getMaximumAge() {
            return this.maximumAge;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDeclarationStatus() {
            return this.declarationStatus;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getMostRecentApprovalDate() {
            return this.mostRecentApprovalDate;
        }

        public final UpdateAgeRestrictionInfo copy(String installId, Integer minimumAge, Integer maximumAge, String declarationStatus, String mostRecentApprovalDate) {
            return new UpdateAgeRestrictionInfo(installId, minimumAge, maximumAge, declarationStatus, mostRecentApprovalDate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateAgeRestrictionInfo)) {
                return false;
            }
            UpdateAgeRestrictionInfo updateAgeRestrictionInfo = (UpdateAgeRestrictionInfo) other;
            return Intrinsics.f(this.installId, updateAgeRestrictionInfo.installId) && Intrinsics.f(this.minimumAge, updateAgeRestrictionInfo.minimumAge) && Intrinsics.f(this.maximumAge, updateAgeRestrictionInfo.maximumAge) && Intrinsics.f(this.declarationStatus, updateAgeRestrictionInfo.declarationStatus) && Intrinsics.f(this.mostRecentApprovalDate, updateAgeRestrictionInfo.mostRecentApprovalDate);
        }

        public final String getDeclarationStatus() {
            return this.declarationStatus;
        }

        public final String getInstallId() {
            return this.installId;
        }

        public final Integer getMaximumAge() {
            return this.maximumAge;
        }

        public final Integer getMinimumAge() {
            return this.minimumAge;
        }

        public final String getMostRecentApprovalDate() {
            return this.mostRecentApprovalDate;
        }

        public int hashCode() {
            String str = this.installId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.minimumAge;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.maximumAge;
            int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str2 = this.declarationStatus;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.mostRecentApprovalDate;
            return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            String str = this.installId;
            Integer num = this.minimumAge;
            Integer num2 = this.maximumAge;
            String str2 = this.declarationStatus;
            String str3 = this.mostRecentApprovalDate;
            StringBuilder sb = new StringBuilder("UpdateAgeRestrictionInfo(installId=");
            sb.append(str);
            sb.append(", minimumAge=");
            sb.append(num);
            sb.append(", maximumAge=");
            h18.r(sb, num2, ", declarationStatus=", str2, ", mostRecentApprovalDate=");
            return u.p(sb, str3, ")");
        }
    }

    public /* synthetic */ UpdateProfileRequest(String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7, List list, UpdateCalorieRequest updateCalorieRequest, g420 g420Var, UpdateAgeRestrictionInfo updateAgeRestrictionInfo, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, z, str7, (i & 256) != 0 ? null : list, updateCalorieRequest, (i & 1024) != 0 ? null : g420Var, (i & 2048) != 0 ? null : updateAgeRestrictionInfo, (i & 4096) != 0 ? null : str8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UpdateProfileRequest copy$default(UpdateProfileRequest updateProfileRequest, String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7, List list, UpdateCalorieRequest updateCalorieRequest, g420 g420Var, UpdateAgeRestrictionInfo updateAgeRestrictionInfo, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = updateProfileRequest.firstName;
        }
        return updateProfileRequest.copy(str, (i & 2) != 0 ? updateProfileRequest.lastName : str2, (i & 4) != 0 ? updateProfileRequest.emailAddress : str3, (i & 8) != 0 ? updateProfileRequest.locationObjectId : str4, (i & 16) != 0 ? updateProfileRequest.metric : str5, (i & 32) != 0 ? updateProfileRequest.isUnsubscribed : str6, (i & 64) != 0 ? updateProfileRequest.displaySpeed : z, (i & 128) != 0 ? updateProfileRequest.marketingLanguagePreference : str7, (i & 256) != 0 ? updateProfileRequest.favoriteActivityUids : list, (i & 512) != 0 ? updateProfileRequest.calorieInfo : updateCalorieRequest, (i & 1024) != 0 ? updateProfileRequest.userPrivacyPolicy : g420Var, (i & 2048) != 0 ? updateProfileRequest.ageRestrictionInfo : updateAgeRestrictionInfo, (i & 4096) != 0 ? updateProfileRequest.phoneNumber : str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final UpdateCalorieRequest getCalorieInfo() {
        return this.calorieInfo;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final g420 getUserPrivacyPolicy() {
        return this.userPrivacyPolicy;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final UpdateAgeRestrictionInfo getAgeRestrictionInfo() {
        return this.ageRestrictionInfo;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEmailAddress() {
        return this.emailAddress;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLocationObjectId() {
        return this.locationObjectId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMetric() {
        return this.metric;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIsUnsubscribed() {
        return this.isUnsubscribed;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getDisplaySpeed() {
        return this.displaySpeed;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMarketingLanguagePreference() {
        return this.marketingLanguagePreference;
    }

    public final List<String> component9() {
        return this.favoriteActivityUids;
    }

    public final UpdateProfileRequest copy(String firstName, String lastName, String emailAddress, String locationObjectId, String metric, String isUnsubscribed, boolean displaySpeed, String marketingLanguagePreference, List<String> favoriteActivityUids, UpdateCalorieRequest calorieInfo, g420 userPrivacyPolicy, UpdateAgeRestrictionInfo ageRestrictionInfo, String phoneNumber) {
        metric.getClass();
        isUnsubscribed.getClass();
        marketingLanguagePreference.getClass();
        return new UpdateProfileRequest(firstName, lastName, emailAddress, locationObjectId, metric, isUnsubscribed, displaySpeed, marketingLanguagePreference, favoriteActivityUids, calorieInfo, userPrivacyPolicy, ageRestrictionInfo, phoneNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateProfileRequest)) {
            return false;
        }
        UpdateProfileRequest updateProfileRequest = (UpdateProfileRequest) other;
        return Intrinsics.f(this.firstName, updateProfileRequest.firstName) && Intrinsics.f(this.lastName, updateProfileRequest.lastName) && Intrinsics.f(this.emailAddress, updateProfileRequest.emailAddress) && Intrinsics.f(this.locationObjectId, updateProfileRequest.locationObjectId) && Intrinsics.f(this.metric, updateProfileRequest.metric) && Intrinsics.f(this.isUnsubscribed, updateProfileRequest.isUnsubscribed) && this.displaySpeed == updateProfileRequest.displaySpeed && Intrinsics.f(this.marketingLanguagePreference, updateProfileRequest.marketingLanguagePreference) && Intrinsics.f(this.favoriteActivityUids, updateProfileRequest.favoriteActivityUids) && Intrinsics.f(this.calorieInfo, updateProfileRequest.calorieInfo) && Intrinsics.f(this.userPrivacyPolicy, updateProfileRequest.userPrivacyPolicy) && Intrinsics.f(this.ageRestrictionInfo, updateProfileRequest.ageRestrictionInfo) && Intrinsics.f(this.phoneNumber, updateProfileRequest.phoneNumber);
    }

    public final UpdateAgeRestrictionInfo getAgeRestrictionInfo() {
        return this.ageRestrictionInfo;
    }

    public final UpdateCalorieRequest getCalorieInfo() {
        return this.calorieInfo;
    }

    public final boolean getDisplaySpeed() {
        return this.displaySpeed;
    }

    public final String getEmailAddress() {
        return this.emailAddress;
    }

    public final List<String> getFavoriteActivityUids() {
        return this.favoriteActivityUids;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getLocationObjectId() {
        return this.locationObjectId;
    }

    public final String getMarketingLanguagePreference() {
        return this.marketingLanguagePreference;
    }

    public final String getMetric() {
        return this.metric;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final g420 getUserPrivacyPolicy() {
        return this.userPrivacyPolicy;
    }

    public int hashCode() {
        int iA = (fbu.a(jg3.b(fbu.a(fbu.a((((((((this.firstName == null ? 0 : this.firstName.hashCode()) * 31) + (this.lastName == null ? 0 : this.lastName.hashCode())) * 31) + (this.emailAddress == null ? 0 : this.emailAddress.hashCode())) * 31) + (this.locationObjectId == null ? 0 : this.locationObjectId.hashCode())) * 31, 31, this.metric), 31, this.isUnsubscribed), 31, this.displaySpeed), 31, this.marketingLanguagePreference) + (this.favoriteActivityUids == null ? 0 : this.favoriteActivityUids.hashCode())) * 31;
        UpdateCalorieRequest updateCalorieRequest = this.calorieInfo;
        return ((((((iA + (updateCalorieRequest == null ? 0 : updateCalorieRequest.hashCode())) * 31) + (this.userPrivacyPolicy == null ? 0 : this.userPrivacyPolicy.hashCode())) * 31) + (this.ageRestrictionInfo == null ? 0 : this.ageRestrictionInfo.hashCode())) * 31) + (this.phoneNumber != null ? this.phoneNumber.hashCode() : 0);
    }

    public final String isUnsubscribed() {
        return this.isUnsubscribed;
    }

    public String toString() {
        String str = this.firstName;
        String str2 = this.lastName;
        String str3 = this.emailAddress;
        String str4 = this.locationObjectId;
        String str5 = this.metric;
        String str6 = this.isUnsubscribed;
        boolean z = this.displaySpeed;
        String str7 = this.marketingLanguagePreference;
        List<String> list = this.favoriteActivityUids;
        UpdateCalorieRequest updateCalorieRequest = this.calorieInfo;
        g420 g420Var = this.userPrivacyPolicy;
        UpdateAgeRestrictionInfo updateAgeRestrictionInfo = this.ageRestrictionInfo;
        String str8 = this.phoneNumber;
        StringBuilder sbW = rr4.w("UpdateProfileRequest(firstName=", str, ", lastName=", str2, ", emailAddress=");
        rr4.B(sbW, str3, ", locationObjectId=", str4, ", metric=");
        rr4.B(sbW, str5, ", isUnsubscribed=", str6, ", displaySpeed=");
        jg3.n(", marketingLanguagePreference=", str7, ", favoriteActivityUids=", sbW, z);
        sbW.append(list);
        sbW.append(", calorieInfo=");
        sbW.append(updateCalorieRequest);
        sbW.append(", userPrivacyPolicy=");
        sbW.append(g420Var);
        sbW.append(", ageRestrictionInfo=");
        sbW.append(updateAgeRestrictionInfo);
        sbW.append(", phoneNumber=");
        return u.p(sbW, str8, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J@\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000eJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b\"\u0010\u0011¨\u0006#"}, d2 = {"Lcom/alltrails/model/rpc/request/UpdateProfileRequest$UpdateCalorieRequest;", "", "", "sex", "birthday", "", "height", "weight", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V", "Lqx3;", "calorieInfo", "(Lqx3;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Double;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)Lcom/alltrails/model/rpc/request/UpdateProfileRequest$UpdateCalorieRequest;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSex", "getBirthday", "Ljava/lang/Double;", "getHeight", "getWeight", "base"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class UpdateCalorieRequest {
        private final String birthday;
        private final Double height;
        private final String sex;
        private final Double weight;

        /* JADX WARN: Illegal instructions before constructor call */
        public UpdateCalorieRequest(qx3 qx3Var) {
            qx3Var.getClass();
            qx3.b sexEnum = qx3Var.getSexEnum();
            this(sexEnum != null ? sexEnum.getIndicator() : null, qx3Var.getBirthday(), qx3Var.getHeightDoubleCM(), qx3Var.getWeightDoubleKG());
        }

        public static /* synthetic */ UpdateCalorieRequest copy$default(UpdateCalorieRequest updateCalorieRequest, String str, String str2, Double d, Double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = updateCalorieRequest.sex;
            }
            if ((i & 2) != 0) {
                str2 = updateCalorieRequest.birthday;
            }
            if ((i & 4) != 0) {
                d = updateCalorieRequest.height;
            }
            if ((i & 8) != 0) {
                d2 = updateCalorieRequest.weight;
            }
            return updateCalorieRequest.copy(str, str2, d, d2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSex() {
            return this.sex;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBirthday() {
            return this.birthday;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Double getHeight() {
            return this.height;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Double getWeight() {
            return this.weight;
        }

        public final UpdateCalorieRequest copy(String sex, String birthday, Double height, Double weight) {
            return new UpdateCalorieRequest(sex, birthday, height, weight);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateCalorieRequest)) {
                return false;
            }
            UpdateCalorieRequest updateCalorieRequest = (UpdateCalorieRequest) other;
            return Intrinsics.f(this.sex, updateCalorieRequest.sex) && Intrinsics.f(this.birthday, updateCalorieRequest.birthday) && Intrinsics.f(this.height, updateCalorieRequest.height) && Intrinsics.f(this.weight, updateCalorieRequest.weight);
        }

        public final String getBirthday() {
            return this.birthday;
        }

        public final Double getHeight() {
            return this.height;
        }

        public final String getSex() {
            return this.sex;
        }

        public final Double getWeight() {
            return this.weight;
        }

        public int hashCode() {
            String str = this.sex;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.birthday;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Double d = this.height;
            int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
            Double d2 = this.weight;
            return iHashCode3 + (d2 != null ? d2.hashCode() : 0);
        }

        public String toString() {
            String str = this.sex;
            String str2 = this.birthday;
            Double d = this.height;
            Double d2 = this.weight;
            StringBuilder sbW = rr4.w("UpdateCalorieRequest(sex=", str, ", birthday=", str2, ", height=");
            sbW.append(d);
            sbW.append(", weight=");
            sbW.append(d2);
            sbW.append(")");
            return sbW.toString();
        }

        public UpdateCalorieRequest(String str, String str2, Double d, Double d2) {
            this.sex = str;
            this.birthday = str2;
            this.height = d;
            this.weight = d2;
        }
    }

    public UpdateProfileRequest(String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7, List<String> list, UpdateCalorieRequest updateCalorieRequest, g420 g420Var, UpdateAgeRestrictionInfo updateAgeRestrictionInfo, String str8) {
        d6e.y(str5, str6, str7);
        this.firstName = str;
        this.lastName = str2;
        this.emailAddress = str3;
        this.locationObjectId = str4;
        this.metric = str5;
        this.isUnsubscribed = str6;
        this.displaySpeed = z;
        this.marketingLanguagePreference = str7;
        this.favoriteActivityUids = list;
        this.calorieInfo = updateCalorieRequest;
        this.userPrivacyPolicy = g420Var;
        this.ageRestrictionInfo = updateAgeRestrictionInfo;
        this.phoneNumber = str8;
    }
}
