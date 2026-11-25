package com.qazaqtour.infra.network.service.download.area;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import defpackage.d6e;
import defpackage.fbu;
import defpackage.jz4;
import defpackage.k530;
import defpackage.lbt;
import defpackage.lro;
import defpackage.rr4;
import defpackage.sf3;
import defpackage.u;
import defpackage.wra;
import defpackage.yra;
import io.ktor.http.LinkHeader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0003\b\t\u0006J \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary;", "", "Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$a;", "request", "Llbt;", "Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$b;", "a", "(Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "DownloadBoundaryDeserializer", "QazaqTour.infra:infra-network-service-download-area"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EndpointPostAreaDownloadBoundary {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$DownloadBoundaryDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$b$b;", "<init>", "()V", "QazaqTour.infra:infra-network-service-download-area"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class DownloadBoundaryDeserializer implements JsonDeserializer<b.C0035b> {
        public static ArrayList a(JsonArray jsonArray) {
            ArrayList arrayList = new ArrayList(jz4.q(10, jsonArray));
            Iterator<JsonElement> it = jsonArray.iterator();
            while (it.hasNext()) {
                JsonArray asJsonArray = it.next().getAsJsonArray();
                asJsonArray.getClass();
                ArrayList arrayList2 = new ArrayList(jz4.q(10, asJsonArray));
                Iterator<JsonElement> it2 = asJsonArray.iterator();
                while (it2.hasNext()) {
                    JsonArray asJsonArray2 = it2.next().getAsJsonArray();
                    asJsonArray2.getClass();
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, asJsonArray2));
                    for (JsonElement jsonElement : asJsonArray2) {
                        Double dValueOf = null;
                        if (jsonElement.isJsonNull()) {
                            jsonElement = null;
                        }
                        if (jsonElement != null) {
                            dValueOf = Double.valueOf(jsonElement.getAsDouble());
                        }
                        arrayList3.add(dValueOf);
                    }
                    arrayList2.add(arrayList3);
                }
                arrayList.add(arrayList2);
            }
            return arrayList;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0033  */
        @Override // com.google.gson.JsonDeserializer
        public final b.C0035b deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            JsonArray asJsonArray;
            JsonElement jsonElement2;
            JsonArray asJsonArray2;
            jsonElement.getClass();
            type.getClass();
            jsonDeserializationContext.getClass();
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            b.a aVar = (b.a) jsonDeserializationContext.deserialize(asJsonObject.get(LinkHeader.Parameters.Type), b.a.class);
            JsonElement jsonElement3 = asJsonObject.get("coordinates");
            ArrayList arrayListA = null;
            if (jsonElement3 == null) {
                asJsonArray = null;
            } else {
                if (jsonElement3.isJsonNull()) {
                    jsonElement3 = null;
                }
                if (jsonElement3 != null) {
                    asJsonArray = jsonElement3.getAsJsonArray();
                } else {
                    asJsonArray = null;
                }
            }
            int i = aVar == null ? -1 : com.qazaqtour.infra.network.service.download.area.a.a[aVar.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    k530.a();
                    return null;
                }
                if (asJsonArray != null && (jsonElement2 = (JsonElement) CollectionsKt.V(asJsonArray)) != null && (asJsonArray2 = jsonElement2.getAsJsonArray()) != null) {
                    arrayListA = a(asJsonArray2);
                }
            } else if (asJsonArray != null) {
                arrayListA = a(asJsonArray);
            }
            return new b.C0035b(aVar, arrayListA);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$a;", "", "Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$a$a;", "a", "Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$a$a;", "getBounds", "()Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$a$a;", "bounds", "", "", "b", "Ljava/util/List;", "getTrailIds", "()Ljava/util/List;", "trailIds", "QazaqTour.infra:infra-network-service-download-area"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("location")
        private final C0033a bounds;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("trailIds")
        private final List<Long> trailIds;

        /* JADX INFO: renamed from: com.qazaqtour.infra.network.service.download.area.EndpointPostAreaDownloadBoundary$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$a$a;", "", "Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$a$a$a;", "a", "Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$a$a$a;", "getBottomLeft", "()Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$a$a$a;", "bottomLeft", "b", "getTopRight", "topRight", "c", "getTopLeft", "topLeft", DateTokenConverter.CONVERTER_KEY, "getBottomRight", "bottomRight", "QazaqTour.infra:infra-network-service-download-area"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0033a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("bottomLeft")
            private final C0034a bottomLeft;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("topRight")
            private final C0034a topRight;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("topLeft")
            private final C0034a topLeft;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("bottomRight")
            private final C0034a bottomRight;

            /* JADX INFO: renamed from: com.qazaqtour.infra.network.service.download.area.EndpointPostAreaDownloadBoundary$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$a$a$a;", "", "", "a", "D", "getLat", "()D", "lat", "b", "getLng", "lng", "QazaqTour.infra:infra-network-service-download-area"}, k = 1, mv = {2, 4, 0}, xi = 48)
            public static final /* data */ class C0034a {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                @SerializedName("lat")
                private final double lat;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                @SerializedName("lng")
                private final double lng;

                public C0034a(double d, double d2) {
                    this.lat = d;
                    this.lng = d2;
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0034a)) {
                        return false;
                    }
                    C0034a c0034a = (C0034a) obj;
                    return Double.compare(this.lat, c0034a.lat) == 0 && Double.compare(this.lng, c0034a.lng) == 0;
                }

                public final int hashCode() {
                    return Double.hashCode(this.lng) + (Double.hashCode(this.lat) * 31);
                }

                public final String toString() {
                    return d6e.f(this.lng, ")", rr4.t("LatLng(lat=", this.lat, ", lng="));
                }
            }

            public C0033a(C0034a c0034a, C0034a c0034a2, C0034a c0034a3, C0034a c0034a4) {
                this.bottomLeft = c0034a;
                this.topRight = c0034a2;
                this.topLeft = c0034a3;
                this.bottomRight = c0034a4;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0033a)) {
                    return false;
                }
                C0033a c0033a = (C0033a) obj;
                return Intrinsics.f(this.bottomLeft, c0033a.bottomLeft) && Intrinsics.f(this.topRight, c0033a.topRight) && Intrinsics.f(this.topLeft, c0033a.topLeft) && Intrinsics.f(this.bottomRight, c0033a.bottomRight);
            }

            public final int hashCode() {
                return this.bottomRight.hashCode() + ((this.topLeft.hashCode() + ((this.topRight.hashCode() + (this.bottomLeft.hashCode() * 31)) * 31)) * 31);
            }

            public final String toString() {
                return "Bounds(bottomLeft=" + this.bottomLeft + ", topRight=" + this.topRight + ", topLeft=" + this.topLeft + ", bottomRight=" + this.bottomRight + ")";
            }
        }

        public a(C0033a c0033a, List list) {
            list.getClass();
            this.bounds = c0033a;
            this.trailIds = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.bounds, aVar.bounds) && Intrinsics.f(this.trailIds, aVar.trailIds);
        }

        public final int hashCode() {
            return this.trailIds.hashCode() + (this.bounds.hashCode() * 31);
        }

        public final String toString() {
            return "Request(bounds=" + this.bounds + ", trailIds=" + this.trailIds + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\t\u0003R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$b;", "", "Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$b$b;", "a", "Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$b$b;", "()Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$b$b;", "downloadBoundary", "", "", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "trailIds", "excludedTrailIds", "QazaqTour.infra:infra-network-service-download-area"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("downloadBoundary")
        private final C0035b downloadBoundary;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("trailIds")
        private final List<Long> trailIds;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("excludedTrailIds")
        private final List<Long> excludedTrailIds;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$b$a;", "", "Polygon", "MultiPolygon", "QazaqTour.infra:infra-network-service-download-area"}, k = 1, mv = {2, 4, 0}, xi = 48)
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

        /* JADX INFO: renamed from: com.qazaqtour.infra.network.service.download.area.EndpointPostAreaDownloadBoundary$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @JsonAdapter(DownloadBoundaryDeserializer.class)
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/infra/network/service/download/area/EndpointPostAreaDownloadBoundary$b$b;", "", "QazaqTour.infra:infra-network-service-download-area"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0035b {
            public final a a;
            public final List b;

            public C0035b(a aVar, ArrayList arrayList) {
                aVar.getClass();
                this.a = aVar;
                this.b = arrayList;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0035b)) {
                    return false;
                }
                C0035b c0035b = (C0035b) obj;
                return this.a == c0035b.a && Intrinsics.f(this.b, c0035b.b);
            }

            public final int hashCode() {
                int iHashCode = this.a.hashCode() * 31;
                List list = this.b;
                return iHashCode + (list == null ? 0 : list.hashCode());
            }

            public final String toString() {
                return "DownloadBoundary(type=" + this.a + ", coordinates=" + this.b + ")";
            }
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final C0035b getDownloadBoundary() {
            return this.downloadBoundary;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final List getExcludedTrailIds() {
            return this.excludedTrailIds;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final List getTrailIds() {
            return this.trailIds;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.f(this.downloadBoundary, bVar.downloadBoundary) && Intrinsics.f(this.trailIds, bVar.trailIds) && Intrinsics.f(this.excludedTrailIds, bVar.excludedTrailIds);
        }

        public final int hashCode() {
            return fbu.b(this.downloadBoundary.hashCode() * 31, 31, this.trailIds) + (this.excludedTrailIds == null ? 0 : this.excludedTrailIds.hashCode());
        }

        public final String toString() {
            C0035b c0035b = this.downloadBoundary;
            List<Long> list = this.trailIds;
            List<Long> list2 = this.excludedTrailIds;
            StringBuilder sb = new StringBuilder("Response(downloadBoundary=");
            sb.append(c0035b);
            sb.append(", trailIds=");
            sb.append(list);
            sb.append(", excludedTrailIds=");
            return u.l(")", sb, list2);
        }
    }

    @lro("download-boundary-data")
    Object a(@sf3 a aVar, Continuation<? super lbt<b>> continuation);
}
