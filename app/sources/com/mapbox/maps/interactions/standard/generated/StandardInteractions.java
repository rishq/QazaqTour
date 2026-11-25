package com.mapbox.maps.interactions.standard.generated;

import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.maps.ClickInteraction;
import com.mapbox.maps.FeaturesetDescriptor;
import com.mapbox.maps.FeaturesetFeatureId;
import com.mapbox.maps.InteractionContext;
import com.mapbox.maps.LongClickInteraction;
import com.mapbox.maps.MapInteraction;
import com.mapbox.maps.interactions.TypedFeaturesetDescriptor;
import defpackage.ggz;
import defpackage.unh;
import defpackage.y3e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aO\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\nH\u0007¢\u0006\u0002\u0010\u000e\u001aO\u0010\u0000\u001a\u00020\u0001*\u00020\u000f2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\nH\u0007¢\u0006\u0002\u0010\u0011\u001aO\u0010\u0012\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\nH\u0007¢\u0006\u0002\u0010\u000e\u001aO\u0010\u0012\u001a\u00020\u0001*\u00020\u000f2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\nH\u0007¢\u0006\u0002\u0010\u0011\u001aO\u0010\u0014\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\nH\u0007¢\u0006\u0002\u0010\u000e\u001aO\u0010\u0014\u001a\u00020\u0001*\u00020\u000f2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\nH\u0007¢\u0006\u0002\u0010\u0011\u001aO\u0010\u0016\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\nH\u0007¢\u0006\u0002\u0010\u000e\u001aO\u0010\u0016\u001a\u00020\u0001*\u00020\u000f2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\nH\u0007¢\u0006\u0002\u0010\u0011¨\u0006\u0018"}, d2 = {"standardBuildings", "Lcom/mapbox/maps/MapInteraction;", "Lcom/mapbox/maps/ClickInteraction$Companion;", "importId", "", "filter", "Lcom/mapbox/bindgen/Value;", "radius", "", "onClick", "Lkotlin/Function2;", "Lcom/mapbox/maps/interactions/standard/generated/StandardBuildingsFeature;", "Lcom/mapbox/maps/InteractionContext;", "", "(Lcom/mapbox/maps/ClickInteraction$Companion;Ljava/lang/String;Lcom/mapbox/bindgen/Value;Ljava/lang/Double;Lkotlin/jvm/functions/Function2;)Lcom/mapbox/maps/MapInteraction;", "Lcom/mapbox/maps/LongClickInteraction$Companion;", "onLongClick", "(Lcom/mapbox/maps/LongClickInteraction$Companion;Ljava/lang/String;Lcom/mapbox/bindgen/Value;Ljava/lang/Double;Lkotlin/jvm/functions/Function2;)Lcom/mapbox/maps/MapInteraction;", "standardLandmarkIcons", "Lcom/mapbox/maps/interactions/standard/generated/StandardLandmarkIconsFeature;", "standardPlaceLabels", "Lcom/mapbox/maps/interactions/standard/generated/StandardPlaceLabelsFeature;", "standardPoi", "Lcom/mapbox/maps/interactions/standard/generated/StandardPoiFeature;", "sdk-base_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class StandardInteractions {

    /* JADX INFO: renamed from: com.mapbox.maps.interactions.standard.generated.StandardInteractions$standardBuildings$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lcom/mapbox/maps/interactions/standard/generated/StandardBuildingsFeature;", ggz.FEATURE, "Lcom/mapbox/geojson/Feature;", "featuresetFeatureId", "Lcom/mapbox/maps/FeaturesetFeatureId;", "state", "Lcom/mapbox/bindgen/Value;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class AnonymousClass1 extends unh implements y3e {
        final /* synthetic */ String $importId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str) {
            super(3);
            this.$importId = str;
        }

        @Override // defpackage.y3e
        public final StandardBuildingsFeature invoke(Feature feature, FeaturesetFeatureId featuresetFeatureId, Value value) {
            feature.getClass();
            value.getClass();
            return new StandardBuildingsFeature(featuresetFeatureId, this.$importId, feature, new StandardBuildingsState(value));
        }
    }

    /* JADX INFO: renamed from: com.mapbox.maps.interactions.standard.generated.StandardInteractions$standardBuildings$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lcom/mapbox/maps/interactions/standard/generated/StandardBuildingsFeature;", ggz.FEATURE, "Lcom/mapbox/geojson/Feature;", "featuresetFeatureId", "Lcom/mapbox/maps/FeaturesetFeatureId;", "state", "Lcom/mapbox/bindgen/Value;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class AnonymousClass2 extends unh implements y3e {
        final /* synthetic */ String $importId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str) {
            super(3);
            this.$importId = str;
        }

        @Override // defpackage.y3e
        public final StandardBuildingsFeature invoke(Feature feature, FeaturesetFeatureId featuresetFeatureId, Value value) {
            feature.getClass();
            value.getClass();
            return new StandardBuildingsFeature(featuresetFeatureId, this.$importId, feature, new StandardBuildingsState(value));
        }
    }

    /* JADX INFO: renamed from: com.mapbox.maps.interactions.standard.generated.StandardInteractions$standardLandmarkIcons$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lcom/mapbox/maps/interactions/standard/generated/StandardLandmarkIconsFeature;", ggz.FEATURE, "Lcom/mapbox/geojson/Feature;", "featuresetFeatureId", "Lcom/mapbox/maps/FeaturesetFeatureId;", "state", "Lcom/mapbox/bindgen/Value;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C03141 extends unh implements y3e {
        final /* synthetic */ String $importId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03141(String str) {
            super(3);
            this.$importId = str;
        }

        @Override // defpackage.y3e
        public final StandardLandmarkIconsFeature invoke(Feature feature, FeaturesetFeatureId featuresetFeatureId, Value value) {
            feature.getClass();
            value.getClass();
            return new StandardLandmarkIconsFeature(featuresetFeatureId, this.$importId, feature, new StandardLandmarkIconsState(value));
        }
    }

    /* JADX INFO: renamed from: com.mapbox.maps.interactions.standard.generated.StandardInteractions$standardLandmarkIcons$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lcom/mapbox/maps/interactions/standard/generated/StandardLandmarkIconsFeature;", ggz.FEATURE, "Lcom/mapbox/geojson/Feature;", "featuresetFeatureId", "Lcom/mapbox/maps/FeaturesetFeatureId;", "state", "Lcom/mapbox/bindgen/Value;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C03152 extends unh implements y3e {
        final /* synthetic */ String $importId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03152(String str) {
            super(3);
            this.$importId = str;
        }

        @Override // defpackage.y3e
        public final StandardLandmarkIconsFeature invoke(Feature feature, FeaturesetFeatureId featuresetFeatureId, Value value) {
            feature.getClass();
            value.getClass();
            return new StandardLandmarkIconsFeature(featuresetFeatureId, this.$importId, feature, new StandardLandmarkIconsState(value));
        }
    }

    /* JADX INFO: renamed from: com.mapbox.maps.interactions.standard.generated.StandardInteractions$standardPlaceLabels$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lcom/mapbox/maps/interactions/standard/generated/StandardPlaceLabelsFeature;", ggz.FEATURE, "Lcom/mapbox/geojson/Feature;", "featuresetFeatureId", "Lcom/mapbox/maps/FeaturesetFeatureId;", "state", "Lcom/mapbox/bindgen/Value;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C03161 extends unh implements y3e {
        final /* synthetic */ String $importId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03161(String str) {
            super(3);
            this.$importId = str;
        }

        @Override // defpackage.y3e
        public final StandardPlaceLabelsFeature invoke(Feature feature, FeaturesetFeatureId featuresetFeatureId, Value value) {
            feature.getClass();
            value.getClass();
            return new StandardPlaceLabelsFeature(featuresetFeatureId, this.$importId, feature, new StandardPlaceLabelsState(value));
        }
    }

    /* JADX INFO: renamed from: com.mapbox.maps.interactions.standard.generated.StandardInteractions$standardPlaceLabels$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lcom/mapbox/maps/interactions/standard/generated/StandardPlaceLabelsFeature;", ggz.FEATURE, "Lcom/mapbox/geojson/Feature;", "featuresetFeatureId", "Lcom/mapbox/maps/FeaturesetFeatureId;", "state", "Lcom/mapbox/bindgen/Value;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C03172 extends unh implements y3e {
        final /* synthetic */ String $importId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03172(String str) {
            super(3);
            this.$importId = str;
        }

        @Override // defpackage.y3e
        public final StandardPlaceLabelsFeature invoke(Feature feature, FeaturesetFeatureId featuresetFeatureId, Value value) {
            feature.getClass();
            value.getClass();
            return new StandardPlaceLabelsFeature(featuresetFeatureId, this.$importId, feature, new StandardPlaceLabelsState(value));
        }
    }

    /* JADX INFO: renamed from: com.mapbox.maps.interactions.standard.generated.StandardInteractions$standardPoi$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lcom/mapbox/maps/interactions/standard/generated/StandardPoiFeature;", ggz.FEATURE, "Lcom/mapbox/geojson/Feature;", "featuresetFeatureId", "Lcom/mapbox/maps/FeaturesetFeatureId;", "state", "Lcom/mapbox/bindgen/Value;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C03181 extends unh implements y3e {
        final /* synthetic */ String $importId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03181(String str) {
            super(3);
            this.$importId = str;
        }

        @Override // defpackage.y3e
        public final StandardPoiFeature invoke(Feature feature, FeaturesetFeatureId featuresetFeatureId, Value value) {
            feature.getClass();
            value.getClass();
            return new StandardPoiFeature(featuresetFeatureId, this.$importId, feature, new StandardPoiState(value));
        }
    }

    /* JADX INFO: renamed from: com.mapbox.maps.interactions.standard.generated.StandardInteractions$standardPoi$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, d2 = {"<anonymous>", "Lcom/mapbox/maps/interactions/standard/generated/StandardPoiFeature;", ggz.FEATURE, "Lcom/mapbox/geojson/Feature;", "featuresetFeatureId", "Lcom/mapbox/maps/FeaturesetFeatureId;", "state", "Lcom/mapbox/bindgen/Value;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C03192 extends unh implements y3e {
        final /* synthetic */ String $importId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03192(String str) {
            super(3);
            this.$importId = str;
        }

        @Override // defpackage.y3e
        public final StandardPoiFeature invoke(Feature feature, FeaturesetFeatureId featuresetFeatureId, Value value) {
            feature.getClass();
            value.getClass();
            return new StandardPoiFeature(featuresetFeatureId, this.$importId, feature, new StandardPoiState(value));
        }
    }

    public static final MapInteraction standardBuildings(ClickInteraction.Companion companion, String str, Value value, Double d, Function2<? super StandardBuildingsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return new ClickInteraction(new FeaturesetDescriptor(StandardBuildings.FEATURESET_ID, str == null ? TypedFeaturesetDescriptor.DEFAULT_IMPORT_ID : str, null), value, d, function2, new AnonymousClass1(str));
    }

    public static /* synthetic */ MapInteraction standardBuildings$default(ClickInteraction.Companion companion, String str, Value value, Double d, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            value = null;
        }
        if ((i & 4) != 0) {
            d = null;
        }
        return standardBuildings(companion, str, value, d, (Function2<? super StandardBuildingsFeature, ? super InteractionContext, Boolean>) function2);
    }

    public static final MapInteraction standardLandmarkIcons(ClickInteraction.Companion companion, String str, Value value, Double d, Function2<? super StandardLandmarkIconsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return new ClickInteraction(new FeaturesetDescriptor(StandardLandmarkIcons.FEATURESET_ID, str == null ? TypedFeaturesetDescriptor.DEFAULT_IMPORT_ID : str, null), value, d, function2, new C03141(str));
    }

    public static /* synthetic */ MapInteraction standardLandmarkIcons$default(ClickInteraction.Companion companion, String str, Value value, Double d, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            value = null;
        }
        if ((i & 4) != 0) {
            d = null;
        }
        return standardLandmarkIcons(companion, str, value, d, (Function2<? super StandardLandmarkIconsFeature, ? super InteractionContext, Boolean>) function2);
    }

    public static final MapInteraction standardPlaceLabels(ClickInteraction.Companion companion, String str, Value value, Double d, Function2<? super StandardPlaceLabelsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return new ClickInteraction(new FeaturesetDescriptor(StandardPlaceLabels.FEATURESET_ID, str == null ? TypedFeaturesetDescriptor.DEFAULT_IMPORT_ID : str, null), value, d, function2, new C03161(str));
    }

    public static /* synthetic */ MapInteraction standardPlaceLabels$default(ClickInteraction.Companion companion, String str, Value value, Double d, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            value = null;
        }
        if ((i & 4) != 0) {
            d = null;
        }
        return standardPlaceLabels(companion, str, value, d, (Function2<? super StandardPlaceLabelsFeature, ? super InteractionContext, Boolean>) function2);
    }

    public static final MapInteraction standardPoi(ClickInteraction.Companion companion, String str, Value value, Double d, Function2<? super StandardPoiFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return new ClickInteraction(new FeaturesetDescriptor(StandardPoi.FEATURESET_ID, str == null ? TypedFeaturesetDescriptor.DEFAULT_IMPORT_ID : str, null), value, d, function2, new C03181(str));
    }

    public static /* synthetic */ MapInteraction standardPoi$default(ClickInteraction.Companion companion, String str, Value value, Double d, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            value = null;
        }
        if ((i & 4) != 0) {
            d = null;
        }
        return standardPoi(companion, str, value, d, (Function2<? super StandardPoiFeature, ? super InteractionContext, Boolean>) function2);
    }

    public static /* synthetic */ MapInteraction standardBuildings$default(LongClickInteraction.Companion companion, String str, Value value, Double d, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            value = null;
        }
        if ((i & 4) != 0) {
            d = null;
        }
        return standardBuildings(companion, str, value, d, (Function2<? super StandardBuildingsFeature, ? super InteractionContext, Boolean>) function2);
    }

    public static /* synthetic */ MapInteraction standardLandmarkIcons$default(LongClickInteraction.Companion companion, String str, Value value, Double d, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            value = null;
        }
        if ((i & 4) != 0) {
            d = null;
        }
        return standardLandmarkIcons(companion, str, value, d, (Function2<? super StandardLandmarkIconsFeature, ? super InteractionContext, Boolean>) function2);
    }

    public static /* synthetic */ MapInteraction standardPlaceLabels$default(LongClickInteraction.Companion companion, String str, Value value, Double d, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            value = null;
        }
        if ((i & 4) != 0) {
            d = null;
        }
        return standardPlaceLabels(companion, str, value, d, (Function2<? super StandardPlaceLabelsFeature, ? super InteractionContext, Boolean>) function2);
    }

    public static /* synthetic */ MapInteraction standardPoi$default(LongClickInteraction.Companion companion, String str, Value value, Double d, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            value = null;
        }
        if ((i & 4) != 0) {
            d = null;
        }
        return standardPoi(companion, str, value, d, (Function2<? super StandardPoiFeature, ? super InteractionContext, Boolean>) function2);
    }

    public static final MapInteraction standardBuildings(ClickInteraction.Companion companion, String str, Function2<? super StandardBuildingsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardBuildings$default(companion, str, (Value) null, (Double) null, function2, 6, (Object) null);
    }

    public static final MapInteraction standardLandmarkIcons(ClickInteraction.Companion companion, String str, Function2<? super StandardLandmarkIconsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardLandmarkIcons$default(companion, str, (Value) null, (Double) null, function2, 6, (Object) null);
    }

    public static final MapInteraction standardPlaceLabels(ClickInteraction.Companion companion, String str, Function2<? super StandardPlaceLabelsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardPlaceLabels$default(companion, str, (Value) null, (Double) null, function2, 6, (Object) null);
    }

    public static final MapInteraction standardPoi(ClickInteraction.Companion companion, String str, Function2<? super StandardPoiFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardPoi$default(companion, str, (Value) null, (Double) null, function2, 6, (Object) null);
    }

    public static final MapInteraction standardBuildings(ClickInteraction.Companion companion, Function2<? super StandardBuildingsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardBuildings$default(companion, (String) null, (Value) null, (Double) null, function2, 7, (Object) null);
    }

    public static final MapInteraction standardLandmarkIcons(ClickInteraction.Companion companion, Function2<? super StandardLandmarkIconsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardLandmarkIcons$default(companion, (String) null, (Value) null, (Double) null, function2, 7, (Object) null);
    }

    public static final MapInteraction standardPlaceLabels(ClickInteraction.Companion companion, Function2<? super StandardPlaceLabelsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardPlaceLabels$default(companion, (String) null, (Value) null, (Double) null, function2, 7, (Object) null);
    }

    public static final MapInteraction standardPoi(ClickInteraction.Companion companion, Function2<? super StandardPoiFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardPoi$default(companion, (String) null, (Value) null, (Double) null, function2, 7, (Object) null);
    }

    public static final MapInteraction standardBuildings(LongClickInteraction.Companion companion, String str, Value value, Function2<? super StandardBuildingsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardBuildings$default(companion, str, value, (Double) null, function2, 4, (Object) null);
    }

    public static final MapInteraction standardLandmarkIcons(LongClickInteraction.Companion companion, String str, Value value, Function2<? super StandardLandmarkIconsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardLandmarkIcons$default(companion, str, value, (Double) null, function2, 4, (Object) null);
    }

    public static final MapInteraction standardPlaceLabels(LongClickInteraction.Companion companion, String str, Value value, Function2<? super StandardPlaceLabelsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardPlaceLabels$default(companion, str, value, (Double) null, function2, 4, (Object) null);
    }

    public static final MapInteraction standardPoi(LongClickInteraction.Companion companion, String str, Value value, Function2<? super StandardPoiFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardPoi$default(companion, str, value, (Double) null, function2, 4, (Object) null);
    }

    public static final MapInteraction standardBuildings(LongClickInteraction.Companion companion, String str, Function2<? super StandardBuildingsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardBuildings$default(companion, str, (Value) null, (Double) null, function2, 6, (Object) null);
    }

    public static final MapInteraction standardLandmarkIcons(LongClickInteraction.Companion companion, String str, Function2<? super StandardLandmarkIconsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardLandmarkIcons$default(companion, str, (Value) null, (Double) null, function2, 6, (Object) null);
    }

    public static final MapInteraction standardPlaceLabels(LongClickInteraction.Companion companion, String str, Function2<? super StandardPlaceLabelsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardPlaceLabels$default(companion, str, (Value) null, (Double) null, function2, 6, (Object) null);
    }

    public static final MapInteraction standardPoi(LongClickInteraction.Companion companion, String str, Function2<? super StandardPoiFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardPoi$default(companion, str, (Value) null, (Double) null, function2, 6, (Object) null);
    }

    public static final MapInteraction standardBuildings(LongClickInteraction.Companion companion, Function2<? super StandardBuildingsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardBuildings$default(companion, (String) null, (Value) null, (Double) null, function2, 7, (Object) null);
    }

    public static final MapInteraction standardLandmarkIcons(LongClickInteraction.Companion companion, Function2<? super StandardLandmarkIconsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardLandmarkIcons$default(companion, (String) null, (Value) null, (Double) null, function2, 7, (Object) null);
    }

    public static final MapInteraction standardPlaceLabels(LongClickInteraction.Companion companion, Function2<? super StandardPlaceLabelsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardPlaceLabels$default(companion, (String) null, (Value) null, (Double) null, function2, 7, (Object) null);
    }

    public static final MapInteraction standardPoi(LongClickInteraction.Companion companion, Function2<? super StandardPoiFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardPoi$default(companion, (String) null, (Value) null, (Double) null, function2, 7, (Object) null);
    }

    public static final MapInteraction standardBuildings(ClickInteraction.Companion companion, String str, Value value, Function2<? super StandardBuildingsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardBuildings$default(companion, str, value, (Double) null, function2, 4, (Object) null);
    }

    public static final MapInteraction standardLandmarkIcons(ClickInteraction.Companion companion, String str, Value value, Function2<? super StandardLandmarkIconsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardLandmarkIcons$default(companion, str, value, (Double) null, function2, 4, (Object) null);
    }

    public static final MapInteraction standardPlaceLabels(ClickInteraction.Companion companion, String str, Value value, Function2<? super StandardPlaceLabelsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardPlaceLabels$default(companion, str, value, (Double) null, function2, 4, (Object) null);
    }

    public static final MapInteraction standardPoi(ClickInteraction.Companion companion, String str, Value value, Function2<? super StandardPoiFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return standardPoi$default(companion, str, value, (Double) null, function2, 4, (Object) null);
    }

    public static final MapInteraction standardBuildings(LongClickInteraction.Companion companion, String str, Value value, Double d, Function2<? super StandardBuildingsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return new LongClickInteraction(new FeaturesetDescriptor(StandardBuildings.FEATURESET_ID, str == null ? TypedFeaturesetDescriptor.DEFAULT_IMPORT_ID : str, null), value, d, function2, new AnonymousClass2(str));
    }

    public static final MapInteraction standardLandmarkIcons(LongClickInteraction.Companion companion, String str, Value value, Double d, Function2<? super StandardLandmarkIconsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return new LongClickInteraction(new FeaturesetDescriptor(StandardLandmarkIcons.FEATURESET_ID, str == null ? TypedFeaturesetDescriptor.DEFAULT_IMPORT_ID : str, null), value, d, function2, new C03152(str));
    }

    public static final MapInteraction standardPlaceLabels(LongClickInteraction.Companion companion, String str, Value value, Double d, Function2<? super StandardPlaceLabelsFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return new LongClickInteraction(new FeaturesetDescriptor(StandardPlaceLabels.FEATURESET_ID, str == null ? TypedFeaturesetDescriptor.DEFAULT_IMPORT_ID : str, null), value, d, function2, new C03172(str));
    }

    public static final MapInteraction standardPoi(LongClickInteraction.Companion companion, String str, Value value, Double d, Function2<? super StandardPoiFeature, ? super InteractionContext, Boolean> function2) {
        companion.getClass();
        function2.getClass();
        return new LongClickInteraction(new FeaturesetDescriptor(StandardPoi.FEATURESET_ID, str == null ? TypedFeaturesetDescriptor.DEFAULT_IMPORT_ID : str, null), value, d, function2, new C03192(str));
    }
}
