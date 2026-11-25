package com.mapbox.maps.interactions.standard.generated;

import com.mapbox.geojson.Feature;
import com.mapbox.maps.FeaturesetFeatureId;
import com.mapbox.maps.interactions.FeaturesetFeature;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0002\u0010\nR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\rR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/mapbox/maps/interactions/standard/generated/StandardLandmarkIconsFeature;", "Lcom/mapbox/maps/interactions/FeaturesetFeature;", "Lcom/mapbox/maps/interactions/standard/generated/StandardLandmarkIconsState;", "id", "Lcom/mapbox/maps/FeaturesetFeatureId;", "importId", "", "originalFeature", "Lcom/mapbox/geojson/Feature;", "state", "(Lcom/mapbox/maps/FeaturesetFeatureId;Ljava/lang/String;Lcom/mapbox/geojson/Feature;Lcom/mapbox/maps/interactions/standard/generated/StandardLandmarkIconsState;)V", "landmarkId", "getLandmarkId", "()Ljava/lang/String;", "name", "getName", "nameEn", "getNameEn", "shortName", "getShortName", "shortNameEn", "getShortNameEn", LinkHeader.Parameters.Type, "getType", "sdk-base_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class StandardLandmarkIconsFeature extends FeaturesetFeature<StandardLandmarkIconsState> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StandardLandmarkIconsFeature(FeaturesetFeatureId featuresetFeatureId, String str, Feature feature, StandardLandmarkIconsState standardLandmarkIconsState) {
        super(featuresetFeatureId, new StandardLandmarkIcons(str), standardLandmarkIconsState, feature);
        feature.getClass();
        standardLandmarkIconsState.getClass();
    }

    public final String getLandmarkId() {
        return getOriginalFeature().getStringProperty("id");
    }

    public final String getName() {
        return getOriginalFeature().getStringProperty("name");
    }

    public final String getNameEn() {
        return getOriginalFeature().getStringProperty("name_en");
    }

    public final String getShortName() {
        return getOriginalFeature().getStringProperty("short_name");
    }

    public final String getShortNameEn() {
        return getOriginalFeature().getStringProperty("short_name_en");
    }

    public final String getType() {
        return getOriginalFeature().getStringProperty(LinkHeader.Parameters.Type);
    }
}
