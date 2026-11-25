package defpackage;

import com.google.gson.annotations.SerializedName;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0004\bR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\t"}, d2 = {"Lnje;", "", "", "Lnje$a;", "a", "Ljava/util/List;", "()Ljava/util/List;", "features", "b", "QazaqTour.infra:infra-geojson"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class nje {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("features")
    private final List<a> features;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lnje$a;", "", "Lnje$b;", "a", "Lnje$b;", "()Lnje$b;", "geometry", "QazaqTour.infra:infra-geojson"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("geometry")
        private final b geometry;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final b getGeometry() {
            return this.geometry;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.f(this.geometry, ((a) obj).geometry);
        }

        public final int hashCode() {
            if (this.geometry == null) {
                return 0;
            }
            return this.geometry.hashCode();
        }

        public final String toString() {
            return "Feature(geometry=" + this.geometry + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0011\n\u0002\u0010\u0013\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R(\u0010\r\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u0003\u0010\f¨\u0006\u000e"}, d2 = {"Lnje$b;", "", "Lnje$b$a;", "a", "Lnje$b$a;", "b", "()Lnje$b$a;", LinkHeader.Parameters.Type, "", "", "", "Ljava/util/List;", "()Ljava/util/List;", "coordinates", "QazaqTour.infra:infra-geojson"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName(LinkHeader.Parameters.Type)
        private final a type;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("coordinates")
        private final List<double[][]> coordinates;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lnje$b$a;", "", "Polygon", "MultiPolygon", "QazaqTour.infra:infra-geojson"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class a {

            @SerializedName("MultiPolygon")
            public static final a MultiPolygon;

            @SerializedName("Polygon")
            public static final a Polygon;
            public static final /* synthetic */ a[] b;
            public static final /* synthetic */ yra c;

            static {
                a aVar = new a("Polygon", 0);
                Polygon = aVar;
                a aVar2 = new a("MultiPolygon", 1);
                MultiPolygon = aVar2;
                a[] aVarArr = {aVar, aVar2};
                b = aVarArr;
                c = new yra(aVarArr);
            }

            public static wra getEntries() {
                return c;
            }

            public static a valueOf(String str) {
                return (a) Enum.valueOf(a.class, str);
            }

            public static a[] values() {
                return (a[]) b.clone();
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final List getCoordinates() {
            return this.coordinates;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final a getType() {
            return this.type;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.type == bVar.type && Intrinsics.f(this.coordinates, bVar.coordinates);
        }

        public final int hashCode() {
            return ((this.type == null ? 0 : this.type.hashCode()) * 31) + (this.coordinates != null ? this.coordinates.hashCode() : 0);
        }

        public final String toString() {
            return "Geometry(type=" + this.type + ", coordinates=" + this.coordinates + ")";
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getFeatures() {
        return this.features;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nje) && Intrinsics.f(this.features, ((nje) obj).features);
    }

    public final int hashCode() {
        if (this.features == null) {
            return 0;
        }
        return this.features.hashCode();
    }

    public final String toString() {
        return yjx.j("GeoJson(features=", ")", this.features);
    }
}
