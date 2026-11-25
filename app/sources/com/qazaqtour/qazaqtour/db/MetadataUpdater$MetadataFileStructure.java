package com.qazaqtour.qazaqtour.db;

import com.google.gson.annotations.SerializedName;
import defpackage.ggz;
import defpackage.rr4;
import defpackage.u;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0018\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0018\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0018\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJ\u008e\u0001\u0010\u0018\u001a\u00020\u00172\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00022\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010\u000fR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b&\u0010\u000fR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b'\u0010\u000fR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u0013R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b*\u0010\u000fR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b+\u0010\u000fR\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b,\u0010\u000f¨\u0006-"}, d2 = {"com/qazaqtour/qazaqtour/db/MetadataUpdater$MetadataFileStructure", "", "", "Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$UidNameItem;", "activities", "features", "obstacles", "Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$MetadataCountry;", "countries", "rating_reasons", ggz.TRAIL_INFO, "condition_options", "<init>", "([Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$UidNameItem;[Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$UidNameItem;[Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$UidNameItem;[Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$MetadataCountry;[Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$UidNameItem;[Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$UidNameItem;[Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$UidNameItem;)V", "component1", "()[Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$UidNameItem;", "component2", "component3", "component4", "()[Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$MetadataCountry;", "component5", "component6", "component7", "Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$MetadataFileStructure;", "copy", "([Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$UidNameItem;[Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$UidNameItem;[Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$UidNameItem;[Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$MetadataCountry;[Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$UidNameItem;[Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$UidNameItem;[Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$UidNameItem;)Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$MetadataFileStructure;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "[Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$UidNameItem;", "getActivities", "getFeatures", "getObstacles", "[Lcom/qazaqtour/qazaqtour/db/MetadataUpdater$MetadataCountry;", "getCountries", "getRating_reasons", "getTrail_info", "getCondition_options", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class MetadataUpdater$MetadataFileStructure {
    public static final int $stable = 8;

    @SerializedName("activities")
    private final MetadataUpdater$UidNameItem[] activities;

    @SerializedName("condition_options")
    private final MetadataUpdater$UidNameItem[] condition_options;

    @SerializedName("countries")
    private final MetadataUpdater$MetadataCountry[] countries;

    @SerializedName("features")
    private final MetadataUpdater$UidNameItem[] features;

    @SerializedName("obstacles")
    private final MetadataUpdater$UidNameItem[] obstacles;

    @SerializedName("rating_reasons")
    private final MetadataUpdater$UidNameItem[] rating_reasons;

    @SerializedName(ggz.TRAIL_INFO)
    private final MetadataUpdater$UidNameItem[] trail_info;

    public MetadataUpdater$MetadataFileStructure(MetadataUpdater$UidNameItem[] metadataUpdater$UidNameItemArr, MetadataUpdater$UidNameItem[] metadataUpdater$UidNameItemArr2, MetadataUpdater$UidNameItem[] metadataUpdater$UidNameItemArr3, MetadataUpdater$MetadataCountry[] metadataUpdater$MetadataCountryArr, MetadataUpdater$UidNameItem[] metadataUpdater$UidNameItemArr4, MetadataUpdater$UidNameItem[] metadataUpdater$UidNameItemArr5, MetadataUpdater$UidNameItem[] metadataUpdater$UidNameItemArr6) {
        this.activities = metadataUpdater$UidNameItemArr;
        this.features = metadataUpdater$UidNameItemArr2;
        this.obstacles = metadataUpdater$UidNameItemArr3;
        this.countries = metadataUpdater$MetadataCountryArr;
        this.rating_reasons = metadataUpdater$UidNameItemArr4;
        this.trail_info = metadataUpdater$UidNameItemArr5;
        this.condition_options = metadataUpdater$UidNameItemArr6;
    }

    public static /* synthetic */ MetadataUpdater$MetadataFileStructure copy$default(MetadataUpdater$MetadataFileStructure metadataUpdater$MetadataFileStructure, MetadataUpdater$UidNameItem[] metadataUpdater$UidNameItemArr, MetadataUpdater$UidNameItem[] metadataUpdater$UidNameItemArr2, MetadataUpdater$UidNameItem[] metadataUpdater$UidNameItemArr3, MetadataUpdater$MetadataCountry[] metadataUpdater$MetadataCountryArr, MetadataUpdater$UidNameItem[] metadataUpdater$UidNameItemArr4, MetadataUpdater$UidNameItem[] metadataUpdater$UidNameItemArr5, MetadataUpdater$UidNameItem[] metadataUpdater$UidNameItemArr6, int i, Object obj) {
        if ((i & 1) != 0) {
            metadataUpdater$UidNameItemArr = metadataUpdater$MetadataFileStructure.activities;
        }
        if ((i & 2) != 0) {
            metadataUpdater$UidNameItemArr2 = metadataUpdater$MetadataFileStructure.features;
        }
        if ((i & 4) != 0) {
            metadataUpdater$UidNameItemArr3 = metadataUpdater$MetadataFileStructure.obstacles;
        }
        if ((i & 8) != 0) {
            metadataUpdater$MetadataCountryArr = metadataUpdater$MetadataFileStructure.countries;
        }
        if ((i & 16) != 0) {
            metadataUpdater$UidNameItemArr4 = metadataUpdater$MetadataFileStructure.rating_reasons;
        }
        if ((i & 32) != 0) {
            metadataUpdater$UidNameItemArr5 = metadataUpdater$MetadataFileStructure.trail_info;
        }
        if ((i & 64) != 0) {
            metadataUpdater$UidNameItemArr6 = metadataUpdater$MetadataFileStructure.condition_options;
        }
        MetadataUpdater$UidNameItem[] metadataUpdater$UidNameItemArr7 = metadataUpdater$UidNameItemArr5;
        MetadataUpdater$UidNameItem[] metadataUpdater$UidNameItemArr8 = metadataUpdater$UidNameItemArr6;
        MetadataUpdater$UidNameItem[] metadataUpdater$UidNameItemArr9 = metadataUpdater$UidNameItemArr4;
        MetadataUpdater$UidNameItem[] metadataUpdater$UidNameItemArr10 = metadataUpdater$UidNameItemArr3;
        return metadataUpdater$MetadataFileStructure.copy(metadataUpdater$UidNameItemArr, metadataUpdater$UidNameItemArr2, metadataUpdater$UidNameItemArr10, metadataUpdater$MetadataCountryArr, metadataUpdater$UidNameItemArr9, metadataUpdater$UidNameItemArr7, metadataUpdater$UidNameItemArr8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MetadataUpdater$UidNameItem[] getActivities() {
        return this.activities;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MetadataUpdater$UidNameItem[] getFeatures() {
        return this.features;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MetadataUpdater$UidNameItem[] getObstacles() {
        return this.obstacles;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MetadataUpdater$MetadataCountry[] getCountries() {
        return this.countries;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MetadataUpdater$UidNameItem[] getRating_reasons() {
        return this.rating_reasons;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MetadataUpdater$UidNameItem[] getTrail_info() {
        return this.trail_info;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MetadataUpdater$UidNameItem[] getCondition_options() {
        return this.condition_options;
    }

    public final MetadataUpdater$MetadataFileStructure copy(MetadataUpdater$UidNameItem[] activities, MetadataUpdater$UidNameItem[] features, MetadataUpdater$UidNameItem[] obstacles, MetadataUpdater$MetadataCountry[] countries, MetadataUpdater$UidNameItem[] rating_reasons, MetadataUpdater$UidNameItem[] trail_info, MetadataUpdater$UidNameItem[] condition_options) {
        return new MetadataUpdater$MetadataFileStructure(activities, features, obstacles, countries, rating_reasons, trail_info, condition_options);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetadataUpdater$MetadataFileStructure)) {
            return false;
        }
        MetadataUpdater$MetadataFileStructure metadataUpdater$MetadataFileStructure = (MetadataUpdater$MetadataFileStructure) other;
        return Intrinsics.f(this.activities, metadataUpdater$MetadataFileStructure.activities) && Intrinsics.f(this.features, metadataUpdater$MetadataFileStructure.features) && Intrinsics.f(this.obstacles, metadataUpdater$MetadataFileStructure.obstacles) && Intrinsics.f(this.countries, metadataUpdater$MetadataFileStructure.countries) && Intrinsics.f(this.rating_reasons, metadataUpdater$MetadataFileStructure.rating_reasons) && Intrinsics.f(this.trail_info, metadataUpdater$MetadataFileStructure.trail_info) && Intrinsics.f(this.condition_options, metadataUpdater$MetadataFileStructure.condition_options);
    }

    public final MetadataUpdater$UidNameItem[] getActivities() {
        return this.activities;
    }

    public final MetadataUpdater$UidNameItem[] getCondition_options() {
        return this.condition_options;
    }

    public final MetadataUpdater$MetadataCountry[] getCountries() {
        return this.countries;
    }

    public final MetadataUpdater$UidNameItem[] getFeatures() {
        return this.features;
    }

    public final MetadataUpdater$UidNameItem[] getObstacles() {
        return this.obstacles;
    }

    public final MetadataUpdater$UidNameItem[] getRating_reasons() {
        return this.rating_reasons;
    }

    public final MetadataUpdater$UidNameItem[] getTrail_info() {
        return this.trail_info;
    }

    public int hashCode() {
        return ((((((((((((this.activities == null ? 0 : Arrays.hashCode(this.activities)) * 31) + (this.features == null ? 0 : Arrays.hashCode(this.features))) * 31) + (this.obstacles == null ? 0 : Arrays.hashCode(this.obstacles))) * 31) + (this.countries == null ? 0 : Arrays.hashCode(this.countries))) * 31) + (this.rating_reasons == null ? 0 : Arrays.hashCode(this.rating_reasons))) * 31) + (this.trail_info == null ? 0 : Arrays.hashCode(this.trail_info))) * 31) + (this.condition_options != null ? Arrays.hashCode(this.condition_options) : 0);
    }

    public String toString() {
        String string = Arrays.toString(this.activities);
        String string2 = Arrays.toString(this.features);
        String string3 = Arrays.toString(this.obstacles);
        String string4 = Arrays.toString(this.countries);
        String string5 = Arrays.toString(this.rating_reasons);
        String string6 = Arrays.toString(this.trail_info);
        String string7 = Arrays.toString(this.condition_options);
        StringBuilder sbW = rr4.w("MetadataFileStructure(activities=", string, ", features=", string2, ", obstacles=");
        rr4.B(sbW, string3, ", countries=", string4, ", rating_reasons=");
        rr4.B(sbW, string5, ", trail_info=", string6, ", condition_options=");
        return u.p(sbW, string7, ")");
    }
}
