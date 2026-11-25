package defpackage;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class nfz implements Serializable {
    public static final int NO_ID = 0;
    private static final long serialVersionUID = 1;
    private String algoliaObjectId;
    private String algoliaQueryId;
    private mgz attributes;
    private int completedCount;

    @SerializedName("defaultActivityStats")
    private ufz defaultActivityStats;
    private b40 defaultMap;
    private long defaultMapLocalId;
    private long defaultMapRemoteId;
    private pd00 defaultPhoto;
    private long defaultPhotoLocalId;
    private int detailLevel;

    @SerializedName("trailGeoStats")
    private c900 geoStats;
    private Boolean hideSummary;
    private long localId;
    private k8j location;
    private i2l metadata;
    private String name;
    private String overview;

    @SerializedName("area")
    private l6p parkArea;

    @SerializedName("photoGallerySectionPresence")
    private x7q photoGallerySectionPresence;
    private double popularity;
    private String profilePhotoUrl;
    private oyr ratingsBreakdown;

    @SerializedName("id")
    private long remoteId;
    private String retrievedAt;
    private int reviewCount;

    @SerializedName("trailReviews")
    @Deprecated
    private List<fet> reviews;
    private w6u routeType;
    private String slug;
    private int trackCount;
    private Set<b40> tracks;
    private ykz trailCounts;
    private dlz trailDetail;

    @SerializedName("photos")
    private Set<pd00> trailPhotos;
    private iy20 weatherForecast;

    public nfz() {
        this.reviewCount = -1;
        this.completedCount = -1;
        this.trackCount = -1;
        this.algoliaObjectId = null;
        this.algoliaQueryId = null;
        this.defaultMapRemoteId = 0L;
        this.metadata = new i2l();
        this.reviews = new ArrayList();
        this.trailPhotos = new LinkedHashSet();
        this.attributes = new mgz();
        this.geoStats = new c900();
        this.defaultActivityStats = new ufz();
        this.tracks = new LinkedHashSet();
        this.trailCounts = new ykz();
        this.ratingsBreakdown = new oyr();
        this.hideSummary = Boolean.FALSE;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.remoteId == ((nfz) obj).remoteId;
    }

    public String getAlgoliaObjectId() {
        return this.algoliaObjectId;
    }

    public String getAlgoliaQueryId() {
        return this.algoliaQueryId;
    }

    public mgz getAttributes() {
        return this.attributes;
    }

    public int getCompletedCount() {
        return this.completedCount;
    }

    public ufz getDefaultActivityStats() {
        return this.defaultActivityStats;
    }

    public b40 getDefaultMap() {
        return this.defaultMap;
    }

    public long getDefaultMapLocalId() {
        return this.defaultMapLocalId;
    }

    public long getDefaultMapRemoteId() {
        return this.defaultMapRemoteId;
    }

    public long getDefaultMapRemoteIdFromDbOrResponse() {
        long j = this.defaultMapRemoteId;
        if (j != 0) {
            return j;
        }
        b40 b40Var = this.defaultMap;
        if (b40Var == null || b40Var.getRemoteId() == 0) {
            return 0L;
        }
        return this.defaultMap.getRemoteId();
    }

    public pd00 getDefaultPhoto() {
        return this.defaultPhoto;
    }

    public long getDefaultPhotoLocalId() {
        return this.defaultPhotoLocalId;
    }

    public int getDetailLevel() {
        return this.detailLevel;
    }

    public c900 getGeoStats() {
        return this.geoStats;
    }

    public Boolean getHideSummary() {
        return this.hideSummary;
    }

    public long getLocalId() {
        return this.localId;
    }

    public k8j getLocation() {
        return this.location;
    }

    public i2l getMetadata() {
        return this.metadata;
    }

    public String getName() {
        return this.name;
    }

    public String getOverview() {
        return this.overview;
    }

    public l6p getParkArea() {
        return this.parkArea;
    }

    public x7q getPhotoGallerySectionPresence() {
        return this.photoGallerySectionPresence;
    }

    public Set<pd00> getPhotos() {
        return this.trailPhotos;
    }

    public double getPopularity() {
        return this.popularity;
    }

    public String getProfilePhotoUrl() {
        return this.profilePhotoUrl;
    }

    public oyr getRatingsBreakdown() {
        return this.ratingsBreakdown;
    }

    public long getRemoteId() {
        return this.remoteId;
    }

    public String getRetrievedAt() {
        return this.retrievedAt;
    }

    public int getReviewCount() {
        return this.reviewCount;
    }

    @Deprecated
    public List<fet> getReviews() {
        return this.reviews;
    }

    public w6u getRouteType() {
        return this.routeType;
    }

    public String getSlug() {
        return this.slug;
    }

    public int getTrackCount() {
        return this.trackCount;
    }

    public Set<b40> getTracks() {
        return this.tracks;
    }

    public ykz getTrailCounts() {
        return this.trailCounts;
    }

    public dlz getTrailDetail() {
        return this.trailDetail;
    }

    public iy20 getWeatherForecast() {
        return this.weatherForecast;
    }

    public int hashCode() {
        return 31 + ((int) (this.remoteId ^ (this.remoteId >>> 32)));
    }

    public void setAlgoliaObjectId(String str) {
        this.algoliaObjectId = str;
    }

    public void setAlgoliaQueryId(String str) {
        this.algoliaQueryId = str;
    }

    public void setAttributes(mgz mgzVar) {
        this.attributes = mgzVar;
    }

    public void setCompletedCount(int i) {
        this.completedCount = i;
    }

    public void setDefaultActivityStats(ufz ufzVar) {
        this.defaultActivityStats = ufzVar;
    }

    public void setDefaultMap(b40 b40Var) {
        this.defaultMap = b40Var;
    }

    public void setDefaultMapLocalId(long j) {
        this.defaultMapLocalId = j;
    }

    public void setDefaultMapRemoteId(long j) {
        this.defaultMapRemoteId = j;
    }

    public void setDefaultPhotoLocalId(long j) {
        this.defaultPhotoLocalId = j;
    }

    public void setDetailLevel(int i) {
        this.detailLevel = i;
    }

    public void setGeoStats(c900 c900Var) {
        this.geoStats = c900Var;
    }

    public void setHideSummary(Boolean bool) {
        this.hideSummary = bool;
    }

    public void setLocalId(long j) {
        this.localId = j;
    }

    public void setLocation(k8j k8jVar) {
        this.location = k8jVar;
    }

    public void setMetadata(i2l i2lVar) {
        this.metadata = i2lVar;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOverview(String str) {
        this.overview = str;
    }

    public void setParkArea(l6p l6pVar) {
        this.parkArea = l6pVar;
    }

    public void setPhotoGallerySectionPresence(x7q x7qVar) {
        this.photoGallerySectionPresence = x7qVar;
    }

    public void setPhotos(Set<pd00> set) {
        this.trailPhotos = set;
    }

    public void setPopularity(double d) {
        this.popularity = d;
    }

    public void setProfilePhotoUrl(String str) {
        this.profilePhotoUrl = str;
    }

    public void setRatingsBreakdown(oyr oyrVar) {
        this.ratingsBreakdown = oyrVar;
    }

    public void setRemoteId(long j) {
        this.remoteId = j;
    }

    public void setRetrievedAt(String str) {
        this.retrievedAt = str;
    }

    public void setReviewCount(int i) {
        this.reviewCount = i;
    }

    @Deprecated
    public void setReviews(List<fet> list) {
        this.reviews = list;
    }

    public void setRouteType(w6u w6uVar) {
        this.routeType = w6uVar;
    }

    public void setSlug(String str) {
        this.slug = str;
    }

    public void setTrackCount(int i) {
        this.trackCount = i;
    }

    public void setTracks(Set<b40> set) {
        this.tracks = set;
    }

    public void setTrailCounts(ykz ykzVar) {
        this.trailCounts = ykzVar;
    }

    public void setTrailDetail(dlz dlzVar) {
        this.trailDetail = dlzVar;
    }

    public void setWeatherForecast(iy20 iy20Var) {
        this.weatherForecast = iy20Var;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Trail [localId=");
        sb.append(this.localId);
        sb.append(", remoteId=");
        sb.append(this.remoteId);
        sb.append(", slug=");
        sb.append(this.slug);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", overview=");
        sb.append(this.overview);
        sb.append(", popularity=");
        sb.append(this.popularity);
        sb.append(", routeType=");
        sb.append(this.routeType);
        sb.append(", location=");
        sb.append(this.location);
        sb.append(", defaultMap=");
        sb.append(this.defaultMap);
        sb.append(", metadata=");
        sb.append(this.metadata);
        sb.append(", defaultActivityStats=");
        sb.append(this.defaultActivityStats);
        sb.append(", geoStats=");
        sb.append(this.geoStats);
        sb.append(", trailPhotos=");
        sb.append(this.trailPhotos);
        sb.append(", reviewCount=");
        sb.append(this.reviewCount);
        sb.append(", reviews=");
        sb.append(this.reviews);
        sb.append(", completedCount=");
        sb.append(this.completedCount);
        sb.append(", attributes=");
        sb.append(this.attributes);
        sb.append(", trackCount=");
        sb.append(this.trackCount);
        sb.append(", tracks=");
        sb.append(this.tracks);
        sb.append(", profilePhotoUrl=");
        sb.append(this.profilePhotoUrl);
        sb.append(", hideSummary=");
        sb.append(this.hideSummary);
        sb.append(", photoGallerySectionPresence=");
        sb.append(this.photoGallerySectionPresence);
        sb.append(", defaultMapLocalId=");
        sb.append(this.defaultMapLocalId);
        sb.append(", defaultMapRemoteId=");
        return d6e.r(sb, "]", this.defaultMapRemoteId);
    }

    public nfz(long j, long j2, String str, String str2, double d, w6u w6uVar, k8j k8jVar, b40 b40Var, i2l i2lVar, ufz ufzVar, c900 c900Var, long j3, Set<pd00> set, List<fet> list, mgz mgzVar, Set<b40> set2) {
        this.reviewCount = -1;
        this.completedCount = -1;
        this.trackCount = -1;
        this.algoliaObjectId = null;
        this.algoliaQueryId = null;
        this.defaultMapRemoteId = 0L;
        this.localId = j;
        this.remoteId = j2;
        this.name = str;
        this.overview = str2;
        this.popularity = d;
        this.routeType = w6uVar;
        this.location = k8jVar;
        this.defaultMap = b40Var;
        this.metadata = i2lVar;
        this.defaultActivityStats = ufzVar;
        this.geoStats = c900Var;
        this.defaultPhotoLocalId = j3;
        this.trailPhotos = set;
        this.reviews = list;
        this.attributes = mgzVar;
        this.tracks = set2;
    }
}
