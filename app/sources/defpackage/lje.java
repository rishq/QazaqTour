package defpackage;

import com.mapbox.geojson.Feature;
import com.mapbox.maps.GeoJSONSourceData;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lje {
    public static final lje b = new lje("");
    public final GeoJSONSourceData a;

    /* JADX WARN: Illegal instructions before constructor call */
    public lje(Feature feature) {
        feature.getClass();
        GeoJSONSourceData geoJSONSourceDataValueOf = GeoJSONSourceData.valueOf(feature);
        geoJSONSourceDataValueOf.getClass();
        this(geoJSONSourceDataValueOf);
    }

    public final Object a() {
        GeoJSONSourceData geoJSONSourceData = this.a;
        GeoJSONSourceData.Type typeInfo = geoJSONSourceData.getTypeInfo();
        int i = typeInfo == null ? -1 : kje.a[typeInfo.ordinal()];
        if (i == 1) {
            return geoJSONSourceData.getFeature();
        }
        if (i == 2) {
            return geoJSONSourceData.getGeometry();
        }
        if (i == 3) {
            return geoJSONSourceData.getList();
        }
        if (i != 4) {
            return null;
        }
        return geoJSONSourceData.getString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lje)) {
            return false;
        }
        lje ljeVar = (lje) obj;
        return this.a.getTypeInfo() == ljeVar.a.getTypeInfo() && Intrinsics.f(a(), ljeVar.a());
    }

    public final int hashCode() {
        return Objects.hash(this.a.getTypeInfo(), a());
    }

    public final String toString() {
        GeoJSONSourceData geoJSONSourceData = this.a;
        GeoJSONSourceData.Type typeInfo = geoJSONSourceData.getTypeInfo();
        int i = typeInfo == null ? -1 : kje.a[typeInfo.ordinal()];
        if (i == 1) {
            String json = geoJSONSourceData.getFeature().toJson();
            json.getClass();
            return json;
        }
        if (i == 2) {
            String json2 = geoJSONSourceData.getGeometry().toJson();
            json2.getClass();
            return json2;
        }
        if (i == 3) {
            return geoJSONSourceData.getList().toString();
        }
        if (i != 4) {
            return "unknown";
        }
        String string = geoJSONSourceData.getString();
        string.getClass();
        return string;
    }

    public lje(String str) {
        GeoJSONSourceData geoJSONSourceDataValueOf = GeoJSONSourceData.valueOf(str);
        geoJSONSourceDataValueOf.getClass();
        this.a = geoJSONSourceDataValueOf;
    }

    public lje(GeoJSONSourceData geoJSONSourceData) {
        geoJSONSourceData.getClass();
        this.a = geoJSONSourceData;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public lje(List list) {
        list.getClass();
        GeoJSONSourceData geoJSONSourceDataValueOf = GeoJSONSourceData.valueOf((List<Feature>) list);
        geoJSONSourceDataValueOf.getClass();
        this(geoJSONSourceDataValueOf);
    }
}
