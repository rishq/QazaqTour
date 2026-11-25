package defpackage;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class wq10 implements Serializable {
    private qx3 calorieInfo;

    @SerializedName("canPurchaseNewSubscription")
    private boolean canPurchaseNewSubscription;
    private int completed;

    @SerializedName("created")
    private String createdDate;

    @SerializedName("devices")
    private List<na9> devices;

    @SerializedName("displaySpeed")
    private boolean displaySpeed;

    @SerializedName("email")
    private String email;
    private int favorites;

    @SerializedName("audiences")
    private List<String> featureAudiences;

    @SerializedName("featureEntitlements")
    private List<String> featureEntitlements;
    private String firstName;
    private Integer followers;
    private Integer following;
    private boolean isMarkedForSync;

    @SerializedName("metric")
    private boolean isMetric;

    @SerializedName("isSpecialPeakPromoEligible")
    private boolean isPlusToPeakDiscountEligible;
    private boolean isPromoEligible;
    private String lastName;
    private int lists;
    private long localId;
    private int maps;

    @SerializedName("locale")
    private String marketingLanguagePreference;

    @SerializedName("phone")
    private String phoneNumber;
    private int photos;
    private g420 privacyPolicy;
    private boolean pro;
    private odr profilePhoto;

    @SerializedName("referralCode")
    private String referralCode;

    @SerializedName("referral_link")
    private String referralLink;

    @SerializedName("reiMemberId")
    private Long reiMemberId;

    @SerializedName("id")
    @iuj
    private long remoteId;

    @Deprecated
    private int reputation;
    private int reviews;

    @SerializedName("previewFeatureEntitlements")
    private List<String> serverPreviewableFeatures;
    private String slug;

    @SerializedName("subscriptionTier")
    private String subscriptionTier;
    private int tracks;

    @SerializedName("trees_planted")
    private int treesPlanted;
    private String username;

    @SerializedName("uuid")
    private String uuid;

    @SerializedName("email_none")
    private boolean isUnsubscribed = false;
    private boolean garminConnected = false;
    private boolean facebookConnected = false;

    @SerializedName("activities")
    private List<ggz> favoriteActivities = Collections.EMPTY_LIST;
    private k8j location = new k8j();
    private cix subscription = new cix();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && (obj instanceof wq10) && this.remoteId == ((wq10) obj).remoteId;
    }

    public qx3 getCalorieInfo() {
        return this.calorieInfo;
    }

    public boolean getCanPurchaseNewSubscription() {
        return this.canPurchaseNewSubscription;
    }

    public int getCompleted() {
        return this.completed;
    }

    public String getCreatedDate() {
        return this.createdDate;
    }

    public List<na9> getDevices() {
        return this.devices != null ? this.devices : Collections.EMPTY_LIST;
    }

    public List<na9> getDevicesOrNull() {
        return this.devices;
    }

    public boolean getDisplaySpeed() {
        return this.displaySpeed;
    }

    public String getEmail() {
        return this.email;
    }

    public List<ggz> getFavoriteActivities() {
        return this.favoriteActivities;
    }

    public int getFavorites() {
        return this.favorites;
    }

    public List<String> getFeatureAudiences() {
        return this.featureAudiences;
    }

    public List<String> getFeatureEntitlements() {
        return this.featureEntitlements != null ? this.featureEntitlements : Collections.EMPTY_LIST;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public Integer getFollowers() {
        return this.followers;
    }

    public Integer getFollowing() {
        return this.following;
    }

    public boolean getIsUnsubscribed() {
        return this.isUnsubscribed;
    }

    public String getLastName() {
        return this.lastName;
    }

    public int getLists() {
        return this.lists;
    }

    public long getLocalId() {
        return this.localId;
    }

    public k8j getLocation() {
        return this.location;
    }

    public int getMaps() {
        return this.maps;
    }

    public String getMarketingLanguagePreference() {
        return this.marketingLanguagePreference;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public int getPhotos() {
        return this.photos;
    }

    public odr getProfilePhoto() {
        return this.profilePhoto;
    }

    public String getReferralCode() {
        return this.referralCode;
    }

    public String getReferralLink() {
        return this.referralLink;
    }

    public Long getReiMemberId() {
        return this.reiMemberId;
    }

    public long getRemoteId() {
        return this.remoteId;
    }

    public int getReputation() {
        return this.reputation;
    }

    public int getReviews() {
        return this.reviews;
    }

    public List<String> getServerPreviewableFeatures() {
        return this.serverPreviewableFeatures != null ? this.serverPreviewableFeatures : Collections.EMPTY_LIST;
    }

    public String getSlug() {
        return this.slug;
    }

    public String getSubscriptionTier() {
        return this.subscriptionTier != null ? this.subscriptionTier : "";
    }

    public onx getSubscriptionTierDomain() {
        inx inxVar = onx.Companion;
        String subscriptionTier = getSubscriptionTier();
        boolean zIsPro = isPro();
        inxVar.getClass();
        return inx.a(subscriptionTier, zIsPro);
    }

    public int getTracks() {
        return this.tracks;
    }

    public int getTreesPlanted() {
        return this.treesPlanted;
    }

    public g420 getUserPrivacyPolicy() {
        return this.privacyPolicy;
    }

    public String getUsername() {
        return this.username;
    }

    public String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return 31 + ((int) (this.remoteId ^ (this.remoteId >>> 32)));
    }

    public boolean isFacebookConnected() {
        return this.facebookConnected;
    }

    public boolean isGarminConnected() {
        return this.garminConnected;
    }

    public boolean isMarkedForSync() {
        return this.isMarkedForSync;
    }

    public boolean isMetric() {
        return this.isMetric;
    }

    public boolean isPlusToPeakDiscountEligible() {
        return this.isPlusToPeakDiscountEligible;
    }

    public boolean isPro() {
        return this.pro;
    }

    public boolean isPromoEligible() {
        return this.isPromoEligible;
    }

    public void setCalorieInfo(qx3 qx3Var) {
        this.calorieInfo = qx3Var;
    }

    public void setCanPurchaseNewSubscription(boolean z) {
        this.canPurchaseNewSubscription = z;
    }

    public void setCompleted(int i) {
        this.completed = i;
    }

    public void setDevices(List<na9> list) {
        this.devices = list;
    }

    public void setDisplaySpeed(boolean z) {
        this.displaySpeed = z;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setFacebookConnected(boolean z) {
        this.facebookConnected = z;
    }

    public void setFavoriteActivities(List<ggz> list) {
        this.favoriteActivities = list;
    }

    public void setFeatureAudiences(List<String> list) {
        this.featureAudiences = list;
    }

    public void setFeatureEntitlements(List<String> list) {
        this.featureEntitlements = list;
    }

    public void setFirstName(String str) {
        this.firstName = str;
    }

    public void setFollowers(Integer num) {
        this.followers = num;
    }

    public void setFollowing(Integer num) {
        this.following = num;
    }

    public void setGarminConnected(boolean z) {
        this.garminConnected = z;
    }

    public void setIsPromoEligible(boolean z) {
        this.isPromoEligible = z;
    }

    public void setLastName(String str) {
        this.lastName = str;
    }

    public void setLists(int i) {
        this.lists = i;
    }

    public void setLocalId(long j) {
        this.localId = j;
    }

    public void setLocation(k8j k8jVar) {
        this.location = k8jVar;
    }

    public void setMaps(int i) {
        this.maps = i;
    }

    public void setMarkedForSync(boolean z) {
        this.isMarkedForSync = z;
    }

    public void setMarketingLanguagePreference(String str) {
        this.marketingLanguagePreference = str;
    }

    public void setMetric(boolean z) {
        this.isMetric = z;
    }

    public void setPhoneNumber(String str) {
        this.phoneNumber = str;
    }

    public void setPhotos(int i) {
        this.photos = i;
    }

    public void setPlusToPeakDiscountEligible(boolean z) {
        this.isPlusToPeakDiscountEligible = z;
    }

    public void setPro(boolean z) {
        this.pro = z;
    }

    public void setReferralCode(String str) {
        this.referralCode = str;
    }

    public void setReferralLink(String str) {
        this.referralLink = str;
    }

    public void setReiMemberId(Long l) {
        this.reiMemberId = l;
    }

    public void setRemoteId(long j) {
        this.remoteId = j;
    }

    public void setReputation(int i) {
        this.reputation = i;
    }

    public void setReviews(int i) {
        this.reviews = i;
    }

    public void setServerPreviewableFeatures(List<String> list) {
        this.serverPreviewableFeatures = list;
    }

    public void setSlug(String str) {
        this.slug = str;
    }

    public void setSubscriptionTier(String str) {
        this.subscriptionTier = str;
    }

    public void setTracks(int i) {
        this.tracks = i;
    }

    public void setTreesPlanted(int i) {
        this.treesPlanted = i;
    }

    public void setUserPrivacyPolicy(g420 g420Var) {
        this.privacyPolicy = g420Var;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("User [remoteId=");
        sb.append(this.remoteId);
        sb.append(", localId=");
        sb.append(this.localId);
        sb.append(", uuid=");
        sb.append(this.uuid);
        sb.append(", isMetric=");
        sb.append(this.isMetric);
        sb.append(", isMarkedForSync=");
        sb.append(this.isMarkedForSync);
        sb.append(", username=");
        sb.append(this.username);
        sb.append(", firstName=");
        sb.append(this.firstName);
        sb.append(", lastName=");
        sb.append(this.lastName);
        sb.append(", reputation=");
        sb.append(this.reputation);
        sb.append(", reviews=");
        sb.append(this.reviews);
        sb.append(", completed=");
        sb.append(this.completed);
        sb.append(", following=");
        sb.append(this.following);
        sb.append(", followers=");
        sb.append(this.followers);
        sb.append(", tracks=");
        sb.append(this.tracks);
        sb.append(", maps=");
        sb.append(this.maps);
        sb.append(", lists=");
        sb.append(this.lists);
        sb.append(", photos=");
        sb.append(this.photos);
        sb.append(", location=");
        sb.append(this.location);
        sb.append(", pro=");
        sb.append(this.pro);
        sb.append(", subscription=");
        sb.append(this.subscription);
        sb.append(", profilePhoto=");
        sb.append(this.profilePhoto);
        sb.append(", favoriteActivities=");
        sb.append(this.favoriteActivities);
        sb.append(", privacyPolicy=");
        sb.append(this.privacyPolicy);
        sb.append(", referralLink=");
        sb.append(this.referralLink);
        sb.append(",\ntreesPlanted=");
        sb.append(this.treesPlanted);
        sb.append(", featureAudiences=");
        sb.append(this.featureAudiences);
        sb.append(", displaySpeed=");
        sb.append(this.displaySpeed);
        sb.append(", referralCode=");
        sb.append(this.referralCode);
        sb.append(", subscriptionTier=");
        sb.append(this.subscriptionTier);
        sb.append(", isPlusToPeakDiscountEligible=");
        sb.append(this.isPlusToPeakDiscountEligible);
        sb.append(", canPurchaseNewSubscription=");
        sb.append(this.canPurchaseNewSubscription);
        sb.append(", featureEntitlements=");
        sb.append(this.featureEntitlements);
        sb.append(", serverPreviewableFeatures=");
        sb.append(this.serverPreviewableFeatures);
        sb.append(", devices=");
        return u.l("]", sb, this.devices);
    }
}
