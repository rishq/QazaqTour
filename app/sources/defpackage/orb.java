package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.maps.interactions.standard.generated.StandardPoi;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0004\n\u000f\u0004\u0015R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\r\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0004\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u000f\u0010\u0017R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\n\u0010\u001cR\u001c\u0010!\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b\u0019\u0010 ¨\u0006\""}, d2 = {"Lorb;", "", "", "Lorb$c;", "a", "Ljava/util/List;", "f", "()Ljava/util/List;", "searchResults", "Lorb$a;", "b", "Lorb$a;", "()Lorb$a;", "boundingBox", "Lorb$d;", "c", "Lorb$d;", "g", "()Lorb$d;", "summary", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "()Ljava/lang/String;", "queryId", "e", "placeGeometry", "Lorb$c;", "()Lorb$c;", "place", "Lorb$b;", "Lorb$b;", "()Lorb$b;", "searchConfig", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class orb {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("searchResults")
    private final List<c> searchResults;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("boundingBox")
    private final a boundingBox;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("summary")
    private final d summary;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("queryId")
    private final String queryId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("placeGeometry")
    private final String placeGeometry;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("place")
    private final c place;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @SerializedName("searchConfig")
    private final b searchConfig;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\r"}, d2 = {"Lorb$a;", "", "Lfnb;", "a", "Lfnb;", DateTokenConverter.CONVERTER_KEY, "()Lfnb;", "topRight", "b", "bottomLeft", "c", "topLeft", "bottomRight", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("topRight")
        private final fnb topRight;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("bottomLeft")
        private final fnb bottomLeft;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("topLeft")
        private final fnb topLeft;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("bottomRight")
        private final fnb bottomRight;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final fnb getBottomLeft() {
            return this.bottomLeft;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final fnb getBottomRight() {
            return this.bottomRight;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final fnb getTopLeft() {
            return this.topLeft;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final fnb getTopRight() {
            return this.topRight;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.topRight, aVar.topRight) && Intrinsics.f(this.bottomLeft, aVar.bottomLeft) && Intrinsics.f(this.topLeft, aVar.topLeft) && Intrinsics.f(this.bottomRight, aVar.bottomRight);
        }

        public final int hashCode() {
            return ((((((this.topRight == null ? 0 : this.topRight.hashCode()) * 31) + (this.bottomLeft == null ? 0 : this.bottomLeft.hashCode())) * 31) + (this.topLeft == null ? 0 : this.topLeft.hashCode())) * 31) + (this.bottomRight != null ? this.bottomRight.hashCode() : 0);
        }

        public final String toString() {
            return "BoundingBox(topRight=" + this.topRight + ", bottomLeft=" + this.bottomLeft + ", topLeft=" + this.topLeft + ", bottomRight=" + this.bottomRight + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\b\u0010\u000f¨\u0006\u0011"}, d2 = {"Lorb$b;", "", "Lenb;", "a", "Lenb;", "()Lenb;", "filters", "", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "sort", "", "Ljava/util/List;", "()Ljava/util/List;", "recordTypesToReturn", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("filters")
        private final enb filters;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("sort")
        private final String sort;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("recordTypesToReturn")
        private final List<String> recordTypesToReturn;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final enb getFilters() {
            return this.filters;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final List getRecordTypesToReturn() {
            return this.recordTypesToReturn;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getSort() {
            return this.sort;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.f(this.filters, bVar.filters) && Intrinsics.f(this.sort, bVar.sort) && Intrinsics.f(this.recordTypesToReturn, bVar.recordTypesToReturn);
        }

        public final int hashCode() {
            return ((((this.filters == null ? 0 : this.filters.hashCode()) * 31) + (this.sort == null ? 0 : this.sort.hashCode())) * 31) + (this.recordTypesToReturn != null ? this.recordTypesToReturn.hashCode() : 0);
        }

        public final String toString() {
            enb enbVar = this.filters;
            String str = this.sort;
            List<String> list = this.recordTypesToReturn;
            StringBuilder sb = new StringBuilder("SearchConfig(filters=");
            sb.append(enbVar);
            sb.append(", sort=");
            sb.append(str);
            sb.append(", recordTypesToReturn=");
            return u.l(")", sb, list);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\b\u0012\u001d\u0003\u000e\u001a \t\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0018\u0010\fR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006R\u001c\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0004\u001a\u0004\b!\u0010\u0006R\u001c\u0010%\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006R\u001c\u0010(\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u0004\u001a\u0004\b'\u0010\u0006R\u001c\u0010+\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u0004\u001a\u0004\b*\u0010\u0006R\u001c\u00100\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b\u0003\u0010/R\u001c\u00103\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010\u0004\u001a\u0004\b2\u0010\u0006R\u001c\u00105\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010:\u001a\u0004\u0018\u0001068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b\u000e\u00109R\u001c\u0010=\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010.\u001a\u0004\b<\u0010/R\u001c\u0010?\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b>\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006R\u001c\u0010B\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b@\u0010\u0004\u001a\u0004\bA\u0010\u0006R\u001c\u0010E\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bC\u0010\u0004\u001a\u0004\bD\u0010\u0006R\u001c\u0010H\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bF\u0010.\u001a\u0004\bG\u0010/R\u001c\u0010K\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bI\u0010\u0004\u001a\u0004\bJ\u0010\u0006R\u001c\u0010N\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bL\u0010\u0004\u001a\u0004\bM\u0010\u0006R\u001c\u0010P\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\bO\u0010/R\u001c\u0010R\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bQ\u0010\u0004\u001a\u0004\b \u0010\u0006R\u001c\u0010U\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bS\u0010\u0004\u001a\u0004\bT\u0010\u0006R\u001c\u0010Y\u001a\u0004\u0018\u00010V8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010W\u001a\u0004\b-\u0010XR\u001c\u0010\\\u001a\u0004\u0018\u00010V8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bZ\u0010W\u001a\u0004\b[\u0010XR\u001c\u0010a\u001a\u0004\u0018\u00010]8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\bF\u0010`R\u001c\u0010b\u001a\u0004\u0018\u00010]8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010_\u001a\u0004\b\u001d\u0010`R\u001c\u0010d\u001a\u0004\u0018\u00010V8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bc\u0010W\u001a\u0004\bQ\u0010XR\u001c\u0010f\u001a\u0004\u0018\u00010V8\u0006X\u0087\u0004¢\u0006\f\n\u0004\be\u0010W\u001a\u0004\b@\u0010XR\u001c\u0010g\u001a\u0004\u0018\u00010V8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b[\u0010W\u001a\u0004\b>\u0010XR\u001c\u0010j\u001a\u0004\u0018\u00010V8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bh\u0010W\u001a\u0004\bi\u0010XR\u001c\u0010o\u001a\u0004\u0018\u00010k8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bl\u0010nR\u001c\u0010q\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u0004\u001a\u0004\bp\u0010\u0006R\u001c\u0010r\u001a\u0004\u0018\u00010V8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bJ\u0010W\u001a\u0004\b\u0012\u0010XR\u001c\u0010w\u001a\u0004\u0018\u00010s8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\b#\u0010vR\"\u0010{\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bx\u0010.\u0012\u0004\by\u0010z\u001a\u0004\b&\u0010/R\u001c\u0010}\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b|\u0010\fR'\u0010\u0084\u0001\u001a\n\u0012\u0004\u0012\u00020\u007f\u0018\u00010~8\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R(\u0010\u0088\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0085\u0001\u0018\u00010~8\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0081\u0001\u001a\u0006\b\u0087\u0001\u0010\u0083\u0001R\u001e\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b|\u0010\u0004\u001a\u0005\b\u0089\u0001\u0010\u0006R\u001e\u0010\u008c\u0001\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u008b\u0001\u0010.\u001a\u0004\b^\u0010/R\u001f\u0010\u008f\u0001\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010.\u001a\u0005\b\u008e\u0001\u0010/R\"\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001f\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0096\u0001\u0010\u0004\u001a\u0005\b\u0097\u0001\u0010\u0006R\"\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010\u0092\u0001\u001a\u0006\b\u008b\u0001\u0010\u0094\u0001R\"\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u0092\u0001\u001a\u0006\b\u009c\u0001\u0010\u0094\u0001R\u001e\u0010\u009e\u0001\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u009d\u0001\u0010.\u001a\u0004\bZ\u0010/R\u001e\u0010 \u0001\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u009f\u0001\u0010\u0004\u001a\u0004\bh\u0010\u0006R\u001f\u0010£\u0001\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b¡\u0001\u0010.\u001a\u0005\b¢\u0001\u0010/R'\u0010¦\u0001\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010~8\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b¤\u0001\u0010\u0081\u0001\u001a\u0006\b¥\u0001\u0010\u0083\u0001R'\u0010©\u0001\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010~8\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b§\u0001\u0010\u0081\u0001\u001a\u0006\b¨\u0001\u0010\u0083\u0001R'\u0010¬\u0001\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010~8\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\bª\u0001\u0010\u0081\u0001\u001a\u0006\b«\u0001\u0010\u0083\u0001R'\u0010¯\u0001\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010~8\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b\u00ad\u0001\u0010\u0081\u0001\u001a\u0006\b®\u0001\u0010\u0083\u0001R'\u0010²\u0001\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010~8\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b°\u0001\u0010\u0081\u0001\u001a\u0006\b±\u0001\u0010\u0083\u0001R\u001e\u0010´\u0001\u001a\u0004\u0018\u00010V8\u0006X\u0087\u0004¢\u0006\r\n\u0005\b³\u0001\u0010W\u001a\u0004\b4\u0010XR\u001e\u0010¶\u0001\u001a\u0004\u0018\u00010V8\u0006X\u0087\u0004¢\u0006\r\n\u0005\bµ\u0001\u0010W\u001a\u0004\b;\u0010XR\u001e\u0010¸\u0001\u001a\u0004\u0018\u00010V8\u0006X\u0087\u0004¢\u0006\r\n\u0005\b·\u0001\u0010W\u001a\u0004\b7\u0010XR\u001e\u0010º\u0001\u001a\u0004\u0018\u00010V8\u0006X\u0087\u0004¢\u0006\r\n\u0005\b¹\u0001\u0010W\u001a\u0004\b1\u0010XR\u001f\u0010¼\u0001\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b»\u0001\u0010\u0004\u001a\u0005\b\u0080\u0001\u0010\u0006R\u001e\u0010¾\u0001\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0005\b½\u0001\u0010\u0004\u001a\u0004\bS\u0010\u0006R\"\u0010À\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\b¿\u0001\u0010\u0092\u0001\u001a\u0006\b\u008d\u0001\u0010\u0094\u0001R!\u0010Â\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0006X\u0087\u0004¢\u0006\u000f\n\u0006\bÁ\u0001\u0010\u0092\u0001\u001a\u0005\bL\u0010\u0094\u0001R'\u0010Å\u0001\u001a\u000b\u0012\u0005\u0012\u00030Ã\u0001\u0018\u00010~8\u0006X\u0087\u0004¢\u0006\u000f\n\u0006\bÄ\u0001\u0010\u0081\u0001\u001a\u0005\b)\u0010\u0083\u0001R\u001e\u0010Ç\u0001\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\r\n\u0005\bÆ\u0001\u0010.\u001a\u0004\bx\u0010/R!\u0010Ì\u0001\u001a\u0005\u0018\u00010È\u00018\u0006X\u0087\u0004¢\u0006\u000f\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0005\bc\u0010Ë\u0001R\u001e\u0010Î\u0001\u001a\u0004\u0018\u00010,8\u0006X\u0087\u0004¢\u0006\r\n\u0005\bÍ\u0001\u0010.\u001a\u0004\be\u0010/R\u001e\u0010Ð\u0001\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0005\bÏ\u0001\u0010\u0004\u001a\u0004\bC\u0010\u0006R\u001e\u0010Ò\u0001\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0005\bÑ\u0001\u0010\u0004\u001a\u0004\bt\u0010\u0006R\"\u0010×\u0001\u001a\u0005\u0018\u00010Ó\u00018\u0006X\u0087\u0004¢\u0006\u0010\n\u0006\bÔ\u0001\u0010Õ\u0001\u001a\u0006\b\u0086\u0001\u0010Ö\u0001R!\u0010Ü\u0001\u001a\u0005\u0018\u00010Ø\u00018\u0006X\u0087\u0004¢\u0006\u000f\n\u0006\bÙ\u0001\u0010Ú\u0001\u001a\u0005\b\u0017\u0010Û\u0001R'\u0010ß\u0001\u001a\u000b\u0012\u0005\u0012\u00030Ý\u0001\u0018\u00010~8\u0006X\u0087\u0004¢\u0006\u000f\n\u0006\bÞ\u0001\u0010\u0081\u0001\u001a\u0005\bI\u0010\u0083\u0001¨\u0006à\u0001"}, d2 = {"Lorb$c;", "", "", "a", "Ljava/lang/String;", "C", "()Ljava/lang/String;", "objectId", "", "b", "Ljava/lang/Long;", "w", "()Ljava/lang/Long;", "id", "c", "getIndexedAt", "indexedAt", "Lorb$c$g;", DateTokenConverter.CONVERTER_KEY, "Lorb$c$g;", "M", "()Lorb$c$g;", LinkHeader.Parameters.Type, "e", "getCreatedAt", "createdAt", "f", "getSlug", "slug", "g", "z", "name", "h", "getNameSource", "nameSource", IntegerTokenConverter.CONVERTER_KEY, "I", "shortName", "j", "getDescription", "description", "k", "getDescriptionSource", "descriptionSource", "", "l", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "areaId", "m", "getAreaSlug", "areaSlug", "n", "areaName", "Lorb$c$a;", "o", "Lorb$c$a;", "()Lorb$c$a;", "areaType", "p", "getCityId", "cityId", "q", "cityName", "r", "getCityNameSource", "cityNameSource", "s", "getCityUrl", "cityUrl", "t", "getStateId", "stateId", "u", "J", "stateName", "v", "getStateNameSource", "stateNameSource", "getCountryId", "countryId", "x", "countryName", "y", "getCountryNameSource", "countryNameSource", "", "Ljava/lang/Double;", "()Ljava/lang/Double;", "durationMinutes", "A", "F", "popularity", "Lorb$c$d;", "B", "Lorb$c$d;", "()Lorb$c$d;", "geoLocation", "clusterGeoLocation", "D", "lengthInMeters", "E", "elevationMeters", "elevationGainMeters", "G", "getHighestPoint", "highestPoint", "Lenb$d;", "H", "Lenb$d;", "()Lenb$d;", "routeType", "getVisitorUsage", "visitorUsage", "avgRating", "Lcnb;", "K", "Lcnb;", "()Lcnb;", "difficulty", "L", "getDifficultyRating$annotations", "()V", "difficultyRating", "P", "verifiedMapId", "", "Ldnb;", "N", "Ljava/util/List;", "getFeatures", "()Ljava/util/List;", "features", "Lanb;", "O", "getActivities", "activities", "getProfilePhotoData", "profilePhotoData", "Q", "numReviews", "R", "getNumTextReviews", "numTextReviews", "", "S", "Ljava/lang/Boolean;", "getHasProfilePhoto", "()Ljava/lang/Boolean;", "hasProfilePhoto", "T", "getUnits", "units", "U", "isClosed", "V", "isPrivateProperty", "W", "numPhotos", "X", "profilePhotoUrl", "Y", "getNumFeaturedPhotos", "numFeaturedPhotos", "Z", "getFeaturedPhotoIds", "featuredPhotoIds", "a0", "getGroupIds", "groupIds", "b0", "getAlertIds", "alertIds", "c0", "getAlertTypes", "alertTypes", "d0", "getPoiIds", "poiIds", "e0", "durationMinutesHiking", "f0", "durationMinutesTrailRunning", "g0", "durationMinutesMountainBiking", "h0", "durationMinutesCycling", "i0", "typeLabel", "j0", "locationLabel", "k0", "isInteractive", "l0", "hasApplicableTrails", "Lorb$c$c;", "m0", "displayLocations", "n0", "trailsCount", "Lorb$c$f;", "o0", "Lorb$c$f;", "()Lorb$c$f;", "parkDownload", "p0", "photosCount", "q0", "encodedPolyline", "r0", "subType", "Lorb$c$h;", "s0", "Lorb$c$h;", "()Lorb$c$h;", "ugcLabel", "Lorb$c$b;", "t0", "Lorb$c$b;", "()Lorb$c$b;", "badge", "Lorb$c$e;", "u0", "guides", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class c {

        /* JADX INFO: renamed from: A, reason: from kotlin metadata */
        @SerializedName("popularity")
        private final Double popularity;

        /* JADX INFO: renamed from: B, reason: from kotlin metadata */
        @SerializedName("_geoloc")
        private final d geoLocation;

        /* JADX INFO: renamed from: C, reason: from kotlin metadata */
        @SerializedName("_cluster_geoloc")
        private final d clusterGeoLocation;

        /* JADX INFO: renamed from: D, reason: from kotlin metadata */
        @SerializedName("length")
        private final Double lengthInMeters;

        /* JADX INFO: renamed from: E, reason: from kotlin metadata */
        @SerializedName("elevation_meters")
        private final Double elevationMeters;

        /* JADX INFO: renamed from: F, reason: from kotlin metadata */
        @SerializedName("elevation_gain")
        private final Double elevationGainMeters;

        /* JADX INFO: renamed from: G, reason: from kotlin metadata */
        @SerializedName("highest_point")
        private final Double highestPoint;

        /* JADX INFO: renamed from: H, reason: from kotlin metadata */
        @SerializedName("route_type")
        private final enb.d routeType;

        /* JADX INFO: renamed from: I, reason: from kotlin metadata */
        @SerializedName("visitor_usage")
        private final String visitorUsage;

        /* JADX INFO: renamed from: J, reason: from kotlin metadata */
        @SerializedName("avg_rating")
        private final Double avgRating;

        /* JADX INFO: renamed from: K, reason: from kotlin metadata */
        @SerializedName("difficulty")
        private final cnb difficulty;

        /* JADX INFO: renamed from: L, reason: from kotlin metadata */
        @SerializedName("difficulty_rating")
        private final Integer difficultyRating;

        /* JADX INFO: renamed from: M, reason: from kotlin metadata */
        @SerializedName("verified_map_id")
        private final Long verifiedMapId;

        /* JADX INFO: renamed from: N, reason: from kotlin metadata */
        @SerializedName("features")
        private final List<dnb> features;

        /* JADX INFO: renamed from: O, reason: from kotlin metadata */
        @SerializedName("activities")
        private final List<anb> activities;

        /* JADX INFO: renamed from: P, reason: from kotlin metadata */
        @SerializedName("profile_photo_data")
        private final String profilePhotoData;

        /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
        @SerializedName("num_reviews")
        private final Integer numReviews;

        /* JADX INFO: renamed from: R, reason: from kotlin metadata */
        @SerializedName("num_text_reviews")
        private final Integer numTextReviews;

        /* JADX INFO: renamed from: S, reason: from kotlin metadata */
        @SerializedName("has_profile_photo")
        private final Boolean hasProfilePhoto;

        /* JADX INFO: renamed from: T, reason: from kotlin metadata */
        @SerializedName("units")
        private final String units;

        /* JADX INFO: renamed from: U, reason: from kotlin metadata */
        @SerializedName("is_closed")
        private final Boolean isClosed;

        /* JADX INFO: renamed from: V, reason: from kotlin metadata */
        @SerializedName("is_private_property")
        private final Boolean isPrivateProperty;

        /* JADX INFO: renamed from: W, reason: from kotlin metadata */
        @SerializedName("num_photos")
        private final Integer numPhotos;

        /* JADX INFO: renamed from: X, reason: from kotlin metadata */
        @SerializedName("profile_photo_url")
        private final String profilePhotoUrl;

        /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
        @SerializedName("num_featured_photos")
        private final Integer numFeaturedPhotos;

        /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
        @SerializedName("featured_photo_ids")
        private final List<Integer> featuredPhotoIds;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("objectID")
        private final String objectId;

        /* JADX INFO: renamed from: a0, reason: from kotlin metadata */
        @SerializedName("group_ids")
        private final List<Integer> groupIds;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("ID")
        private final Long id;

        /* JADX INFO: renamed from: b0, reason: from kotlin metadata */
        @SerializedName("alert_ids")
        private final List<Integer> alertIds;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("indexed_at")
        private final Long indexedAt;

        /* JADX INFO: renamed from: c0, reason: from kotlin metadata */
        @SerializedName("alert_types")
        private final List<String> alertTypes;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName(LinkHeader.Parameters.Type)
        private final g type;

        /* JADX INFO: renamed from: d0, reason: from kotlin metadata */
        @SerializedName("poi_ids")
        private final List<Integer> poiIds;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        @SerializedName("created_at")
        private final Long createdAt;

        /* JADX INFO: renamed from: e0, reason: from kotlin metadata */
        @SerializedName("duration_minutes_hiking")
        private final Double durationMinutesHiking;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        @SerializedName("slug")
        private final String slug;

        /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
        @SerializedName("duration_minutes_trail_running")
        private final Double durationMinutesTrailRunning;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        @SerializedName("name")
        private final String name;

        /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
        @SerializedName("duration_minutes_mountain_biking")
        private final Double durationMinutesMountainBiking;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        @SerializedName("name_source")
        private final String nameSource;

        /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
        @SerializedName("duration_minutes_cycling")
        private final Double durationMinutesCycling;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @SerializedName("short_name")
        private final String shortName;

        /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
        @SerializedName("type_label")
        private final String typeLabel;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @SerializedName("description")
        private final String description;

        /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
        @SerializedName("location_label")
        private final String locationLabel;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        @SerializedName("description_source")
        private final String descriptionSource;

        /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
        @SerializedName("is_interactive")
        private final Boolean isInteractive;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        @SerializedName("area_id")
        private final Integer areaId;

        /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
        @SerializedName("has_applicable_trails")
        private final Boolean hasApplicableTrails;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        @SerializedName("area_slug")
        private final String areaSlug;

        /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
        @SerializedName("display_locations")
        private final List<EnumC0087c> displayLocations;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        @SerializedName("area_name")
        private final String areaName;

        /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
        @SerializedName("trails_count")
        private final Integer trailsCount;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        @SerializedName("area_type")
        private final a areaType;

        /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
        @SerializedName("park_download")
        private final f parkDownload;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        @SerializedName("city_id")
        private final Integer cityId;

        /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
        @SerializedName("photos_count")
        private final Integer photosCount;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        @SerializedName("city_name")
        private final String cityName;

        /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
        @SerializedName("polyline")
        private final String encodedPolyline;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        @SerializedName("city_name_source")
        private final String cityNameSource;

        /* JADX INFO: renamed from: r0, reason: from kotlin metadata */
        @SerializedName("subtype")
        private final String subType;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        @SerializedName("city_url")
        private final String cityUrl;

        /* JADX INFO: renamed from: s0, reason: from kotlin metadata */
        @SerializedName("ugc_label")
        private final h ugcLabel;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata */
        @SerializedName("state_id")
        private final Integer stateId;

        /* JADX INFO: renamed from: t0, reason: from kotlin metadata */
        @SerializedName("badge")
        private final b badge;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata */
        @SerializedName("state_name")
        private final String stateName;

        /* JADX INFO: renamed from: u0, reason: from kotlin metadata */
        @SerializedName("guides")
        private final List<e> guides;

        /* JADX INFO: renamed from: v, reason: from kotlin metadata */
        @SerializedName("state_name_source")
        private final String stateNameSource;

        /* JADX INFO: renamed from: w, reason: from kotlin metadata */
        @SerializedName("country_id")
        private final Integer countryId;

        /* JADX INFO: renamed from: x, reason: from kotlin metadata */
        @SerializedName("country_name")
        private final String countryName;

        /* JADX INFO: renamed from: y, reason: from kotlin metadata */
        @SerializedName("country_name_source")
        private final String countryNameSource;

        /* JADX INFO: renamed from: z, reason: from kotlin metadata */
        @SerializedName("duration_minutes")
        private final Double durationMinutes;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002¨\u0006\u0003"}, d2 = {"Lorb$c$a;", "", "National", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class a {

            @SerializedName("N")
            public static final a National;
            public static final /* synthetic */ a[] b;
            public static final /* synthetic */ yra c;

            static {
                a aVar = new a("National", 0);
                National = aVar;
                a[] aVarArr = {aVar};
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

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u0003\u0010\f¨\u0006\u000e"}, d2 = {"Lorb$c$b;", "", "", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "ugcType", "b", "displayName", "", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "count", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("ugc_type")
            private final String ugcType;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("display_name")
            private final String displayName;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("count")
            private final Integer count;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Integer getCount() {
                return this.count;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getDisplayName() {
                return this.displayName;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getUgcType() {
                return this.ugcType;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.f(this.ugcType, bVar.ugcType) && Intrinsics.f(this.displayName, bVar.displayName) && Intrinsics.f(this.count, bVar.count);
            }

            public final int hashCode() {
                return ((((this.ugcType == null ? 0 : this.ugcType.hashCode()) * 31) + (this.displayName == null ? 0 : this.displayName.hashCode())) * 31) + (this.count != null ? this.count.hashCode() : 0);
            }

            public final String toString() {
                String str = this.ugcType;
                String str2 = this.displayName;
                return jwo.l(rr4.w("Badge(ugcType=", str, ", displayName=", str2, ", count="), this.count, ")");
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: orb$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lorb$c$c;", "", "List", "Map", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class EnumC0087c {

            @SerializedName("list")
            public static final EnumC0087c List;

            @SerializedName(b40.PRESENTATION_TYPE_MAP)
            public static final EnumC0087c Map;
            public static final /* synthetic */ EnumC0087c[] b;
            public static final /* synthetic */ yra c;

            static {
                EnumC0087c enumC0087c = new EnumC0087c("List", 0);
                List = enumC0087c;
                EnumC0087c enumC0087c2 = new EnumC0087c("Map", 1);
                Map = enumC0087c2;
                EnumC0087c[] enumC0087cArr = {enumC0087c, enumC0087c2};
                b = enumC0087cArr;
                c = new yra(enumC0087cArr);
            }

            public static wra getEntries() {
                return c;
            }

            public static EnumC0087c valueOf(String str) {
                return (EnumC0087c) Enum.valueOf(EnumC0087c.class, str);
            }

            public static EnumC0087c[] values() {
                return (EnumC0087c[]) b.clone();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0007\u0010\u0005¨\u0006\t"}, d2 = {"Lorb$c$d;", "", "", "a", "Ljava/lang/Double;", "()Ljava/lang/Double;", "lat", "b", "lng", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("lat")
            private final Double lat;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("lng")
            private final Double lng;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Double getLat() {
                return this.lat;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final Double getLng() {
                return this.lng;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return Intrinsics.f(this.lat, dVar.lat) && Intrinsics.f(this.lng, dVar.lng);
            }

            public final int hashCode() {
                return ((this.lat == null ? 0 : this.lat.hashCode()) * 31) + (this.lng != null ? this.lng.hashCode() : 0);
            }

            public final String toString() {
                return "GeoLocation(lat=" + this.lat + ", lng=" + this.lng + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001a¨\u0006\u001c"}, d2 = {"Lorb$c$e;", "", "", "a", "Ljava/lang/String;", "getObjectId", "()Ljava/lang/String;", "objectId", "", "b", "Ljava/lang/Long;", "()Ljava/lang/Long;", "id", "c", "f", "slug", DateTokenConverter.CONVERTER_KEY, "name", "e", "nameWithFormatting", "backgroundColor", "g", "photoUrl", "", "h", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "trailCount", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class e {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("objectID")
            private final String objectId;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("ID")
            private final Long id;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("slug")
            private final String slug;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("name")
            private final String name;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @SerializedName("name_with_formatting")
            private final String nameWithFormatting;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @SerializedName("background_color")
            private final String backgroundColor;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            @SerializedName("photo_url")
            private final String photoUrl;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            @SerializedName("trail_count")
            private final Integer trailCount;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getBackgroundColor() {
                return this.backgroundColor;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final Long getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getName() {
                return this.name;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getNameWithFormatting() {
                return this.nameWithFormatting;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final String getPhotoUrl() {
                return this.photoUrl;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof e)) {
                    return false;
                }
                e eVar = (e) obj;
                return Intrinsics.f(this.objectId, eVar.objectId) && Intrinsics.f(this.id, eVar.id) && Intrinsics.f(this.slug, eVar.slug) && Intrinsics.f(this.name, eVar.name) && Intrinsics.f(this.nameWithFormatting, eVar.nameWithFormatting) && Intrinsics.f(this.backgroundColor, eVar.backgroundColor) && Intrinsics.f(this.photoUrl, eVar.photoUrl) && Intrinsics.f(this.trailCount, eVar.trailCount);
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final String getSlug() {
                return this.slug;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final Integer getTrailCount() {
                return this.trailCount;
            }

            public final int hashCode() {
                return ((((((((((((((this.objectId == null ? 0 : this.objectId.hashCode()) * 31) + (this.id == null ? 0 : this.id.hashCode())) * 31) + (this.slug == null ? 0 : this.slug.hashCode())) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.nameWithFormatting == null ? 0 : this.nameWithFormatting.hashCode())) * 31) + (this.backgroundColor == null ? 0 : this.backgroundColor.hashCode())) * 31) + (this.photoUrl == null ? 0 : this.photoUrl.hashCode())) * 31) + (this.trailCount != null ? this.trailCount.hashCode() : 0);
            }

            public final String toString() {
                String str = this.objectId;
                Long l = this.id;
                String str2 = this.slug;
                String str3 = this.name;
                String str4 = this.nameWithFormatting;
                String str5 = this.backgroundColor;
                String str6 = this.photoUrl;
                Integer num = this.trailCount;
                StringBuilder sbH = hza.h("Guide(objectId=", str, ", id=", l, ", slug=");
                rr4.B(sbH, str2, ", name=", str3, ", nameWithFormatting=");
                rr4.B(sbH, str4, ", backgroundColor=", str5, ", photoUrl=");
                sbH.append(str6);
                sbH.append(", trailCount=");
                sbH.append(num);
                sbH.append(")");
                return sbH.toString();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\b\u0010\fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, d2 = {"Lorb$c$f;", "", "", "a", "Ljava/lang/Long;", "c", "()Ljava/lang/Long;", "serverDownloadEstimate", "b", "boundaryLastUpdatedTimestamp", "", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "downloadTrailsCount", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "isInteractive", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class f {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("server_download_estimate")
            private final Long serverDownloadEstimate;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("download_updated_at")
            private final Long boundaryLastUpdatedTimestamp;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("download_trails_count")
            private final Integer downloadTrailsCount;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("is_interactive")
            private final Boolean isInteractive;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final Long getBoundaryLastUpdatedTimestamp() {
                return this.boundaryLastUpdatedTimestamp;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final Integer getDownloadTrailsCount() {
                return this.downloadTrailsCount;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final Long getServerDownloadEstimate() {
                return this.serverDownloadEstimate;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final Boolean getIsInteractive() {
                return this.isInteractive;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof f)) {
                    return false;
                }
                f fVar = (f) obj;
                return Intrinsics.f(this.serverDownloadEstimate, fVar.serverDownloadEstimate) && Intrinsics.f(this.boundaryLastUpdatedTimestamp, fVar.boundaryLastUpdatedTimestamp) && Intrinsics.f(this.downloadTrailsCount, fVar.downloadTrailsCount) && Intrinsics.f(this.isInteractive, fVar.isInteractive);
            }

            public final int hashCode() {
                return ((((((this.serverDownloadEstimate == null ? 0 : this.serverDownloadEstimate.hashCode()) * 31) + (this.boundaryLastUpdatedTimestamp == null ? 0 : this.boundaryLastUpdatedTimestamp.hashCode())) * 31) + (this.downloadTrailsCount == null ? 0 : this.downloadTrailsCount.hashCode())) * 31) + (this.isInteractive != null ? this.isInteractive.hashCode() : 0);
            }

            public final String toString() {
                Long l = this.serverDownloadEstimate;
                Long l2 = this.boundaryLastUpdatedTimestamp;
                Integer num = this.downloadTrailsCount;
                Boolean bool = this.isInteractive;
                StringBuilder sbD = phd.d("ParkDownload(serverDownloadEstimate=", l, ", boundaryLastUpdatedTimestamp=", l2, ", downloadTrailsCount=");
                sbD.append(num);
                sbD.append(", isInteractive=");
                sbD.append(bool);
                sbD.append(")");
                return sbD.toString();
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lorb$c$g;", "", "Area", "Trail", "Poi", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class g {

            @SerializedName("area")
            public static final g Area;

            @SerializedName(StandardPoi.FEATURESET_ID)
            public static final g Poi;

            @SerializedName("trail")
            public static final g Trail;
            public static final /* synthetic */ g[] b;
            public static final /* synthetic */ yra c;

            static {
                g gVar = new g("Area", 0);
                Area = gVar;
                g gVar2 = new g("Trail", 1);
                Trail = gVar2;
                g gVar3 = new g("Poi", 2);
                Poi = gVar3;
                g[] gVarArr = {gVar, gVar2, gVar3};
                b = gVarArr;
                c = new yra(gVarArr);
            }

            public static wra getEntries() {
                return c;
            }

            public static g valueOf(String str) {
                return (g) Enum.valueOf(g.class, str);
            }

            public static g[] values() {
                return (g[]) b.clone();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\b\u0010\u0014¨\u0006\u0016"}, d2 = {"Lorb$c$h;", "", "", "a", "Ljava/lang/String;", "getUgcName", "()Ljava/lang/String;", "ugcName", "b", "displayName", "", "c", "Ljava/lang/Integer;", "getCount", "()Ljava/lang/Integer;", "count", "", "", DateTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "()Ljava/util/List;", "userIds", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class h {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("ugc_name")
            private final String ugcName;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("display_name")
            private final String displayName;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @SerializedName("count")
            private final Integer count;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @SerializedName("user_ids")
            private final List<Long> userIds;

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getDisplayName() {
                return this.displayName;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final List getUserIds() {
                return this.userIds;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof h)) {
                    return false;
                }
                h hVar = (h) obj;
                return Intrinsics.f(this.ugcName, hVar.ugcName) && Intrinsics.f(this.displayName, hVar.displayName) && Intrinsics.f(this.count, hVar.count) && Intrinsics.f(this.userIds, hVar.userIds);
            }

            public final int hashCode() {
                return ((((((this.ugcName == null ? 0 : this.ugcName.hashCode()) * 31) + (this.displayName == null ? 0 : this.displayName.hashCode())) * 31) + (this.count == null ? 0 : this.count.hashCode())) * 31) + (this.userIds != null ? this.userIds.hashCode() : 0);
            }

            public final String toString() {
                String str = this.ugcName;
                String str2 = this.displayName;
                Integer num = this.count;
                List<Long> list = this.userIds;
                StringBuilder sbW = rr4.w("UgcLabel(ugcName=", str, ", displayName=", str2, ", count=");
                sbW.append(num);
                sbW.append(", userIds=");
                sbW.append(list);
                sbW.append(")");
                return sbW.toString();
            }
        }

        /* JADX INFO: renamed from: A, reason: from getter */
        public final Integer getNumPhotos() {
            return this.numPhotos;
        }

        /* JADX INFO: renamed from: B, reason: from getter */
        public final Integer getNumReviews() {
            return this.numReviews;
        }

        /* JADX INFO: renamed from: C, reason: from getter */
        public final String getObjectId() {
            return this.objectId;
        }

        /* JADX INFO: renamed from: D, reason: from getter */
        public final f getParkDownload() {
            return this.parkDownload;
        }

        /* JADX INFO: renamed from: E, reason: from getter */
        public final Integer getPhotosCount() {
            return this.photosCount;
        }

        /* JADX INFO: renamed from: F, reason: from getter */
        public final Double getPopularity() {
            return this.popularity;
        }

        /* JADX INFO: renamed from: G, reason: from getter */
        public final String getProfilePhotoUrl() {
            return this.profilePhotoUrl;
        }

        /* JADX INFO: renamed from: H, reason: from getter */
        public final enb.d getRouteType() {
            return this.routeType;
        }

        /* JADX INFO: renamed from: I, reason: from getter */
        public final String getShortName() {
            return this.shortName;
        }

        /* JADX INFO: renamed from: J, reason: from getter */
        public final String getStateName() {
            return this.stateName;
        }

        /* JADX INFO: renamed from: K, reason: from getter */
        public final String getSubType() {
            return this.subType;
        }

        /* JADX INFO: renamed from: L, reason: from getter */
        public final Integer getTrailsCount() {
            return this.trailsCount;
        }

        /* JADX INFO: renamed from: M, reason: from getter */
        public final g getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: N, reason: from getter */
        public final String getTypeLabel() {
            return this.typeLabel;
        }

        /* JADX INFO: renamed from: O, reason: from getter */
        public final h getUgcLabel() {
            return this.ugcLabel;
        }

        /* JADX INFO: renamed from: P, reason: from getter */
        public final Long getVerifiedMapId() {
            return this.verifiedMapId;
        }

        /* JADX INFO: renamed from: Q, reason: from getter */
        public final Boolean getIsClosed() {
            return this.isClosed;
        }

        /* JADX INFO: renamed from: R, reason: from getter */
        public final Boolean getIsInteractive() {
            return this.isInteractive;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Integer getAreaId() {
            return this.areaId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getAreaName() {
            return this.areaName;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final a getAreaType() {
            return this.areaType;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Double getAvgRating() {
            return this.avgRating;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final b getBadge() {
            return this.badge;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.f(this.objectId, cVar.objectId) && Intrinsics.f(this.id, cVar.id) && Intrinsics.f(this.indexedAt, cVar.indexedAt) && this.type == cVar.type && Intrinsics.f(this.createdAt, cVar.createdAt) && Intrinsics.f(this.slug, cVar.slug) && Intrinsics.f(this.name, cVar.name) && Intrinsics.f(this.nameSource, cVar.nameSource) && Intrinsics.f(this.shortName, cVar.shortName) && Intrinsics.f(this.description, cVar.description) && Intrinsics.f(this.descriptionSource, cVar.descriptionSource) && Intrinsics.f(this.areaId, cVar.areaId) && Intrinsics.f(this.areaSlug, cVar.areaSlug) && Intrinsics.f(this.areaName, cVar.areaName) && this.areaType == cVar.areaType && Intrinsics.f(this.cityId, cVar.cityId) && Intrinsics.f(this.cityName, cVar.cityName) && Intrinsics.f(this.cityNameSource, cVar.cityNameSource) && Intrinsics.f(this.cityUrl, cVar.cityUrl) && Intrinsics.f(this.stateId, cVar.stateId) && Intrinsics.f(this.stateName, cVar.stateName) && Intrinsics.f(this.stateNameSource, cVar.stateNameSource) && Intrinsics.f(this.countryId, cVar.countryId) && Intrinsics.f(this.countryName, cVar.countryName) && Intrinsics.f(this.countryNameSource, cVar.countryNameSource) && Intrinsics.f(this.durationMinutes, cVar.durationMinutes) && Intrinsics.f(this.popularity, cVar.popularity) && Intrinsics.f(this.geoLocation, cVar.geoLocation) && Intrinsics.f(this.clusterGeoLocation, cVar.clusterGeoLocation) && Intrinsics.f(this.lengthInMeters, cVar.lengthInMeters) && Intrinsics.f(this.elevationMeters, cVar.elevationMeters) && Intrinsics.f(this.elevationGainMeters, cVar.elevationGainMeters) && Intrinsics.f(this.highestPoint, cVar.highestPoint) && this.routeType == cVar.routeType && Intrinsics.f(this.visitorUsage, cVar.visitorUsage) && Intrinsics.f(this.avgRating, cVar.avgRating) && this.difficulty == cVar.difficulty && Intrinsics.f(this.difficultyRating, cVar.difficultyRating) && Intrinsics.f(this.verifiedMapId, cVar.verifiedMapId) && Intrinsics.f(this.features, cVar.features) && Intrinsics.f(this.activities, cVar.activities) && Intrinsics.f(this.profilePhotoData, cVar.profilePhotoData) && Intrinsics.f(this.numReviews, cVar.numReviews) && Intrinsics.f(this.numTextReviews, cVar.numTextReviews) && Intrinsics.f(this.hasProfilePhoto, cVar.hasProfilePhoto) && Intrinsics.f(this.units, cVar.units) && Intrinsics.f(this.isClosed, cVar.isClosed) && Intrinsics.f(this.isPrivateProperty, cVar.isPrivateProperty) && Intrinsics.f(this.numPhotos, cVar.numPhotos) && Intrinsics.f(this.profilePhotoUrl, cVar.profilePhotoUrl) && Intrinsics.f(this.numFeaturedPhotos, cVar.numFeaturedPhotos) && Intrinsics.f(this.featuredPhotoIds, cVar.featuredPhotoIds) && Intrinsics.f(this.groupIds, cVar.groupIds) && Intrinsics.f(this.alertIds, cVar.alertIds) && Intrinsics.f(this.alertTypes, cVar.alertTypes) && Intrinsics.f(this.poiIds, cVar.poiIds) && Intrinsics.f(this.durationMinutesHiking, cVar.durationMinutesHiking) && Intrinsics.f(this.durationMinutesTrailRunning, cVar.durationMinutesTrailRunning) && Intrinsics.f(this.durationMinutesMountainBiking, cVar.durationMinutesMountainBiking) && Intrinsics.f(this.durationMinutesCycling, cVar.durationMinutesCycling) && Intrinsics.f(this.typeLabel, cVar.typeLabel) && Intrinsics.f(this.locationLabel, cVar.locationLabel) && Intrinsics.f(this.isInteractive, cVar.isInteractive) && Intrinsics.f(this.hasApplicableTrails, cVar.hasApplicableTrails) && Intrinsics.f(this.displayLocations, cVar.displayLocations) && Intrinsics.f(this.trailsCount, cVar.trailsCount) && Intrinsics.f(this.parkDownload, cVar.parkDownload) && Intrinsics.f(this.photosCount, cVar.photosCount) && Intrinsics.f(this.encodedPolyline, cVar.encodedPolyline) && Intrinsics.f(this.subType, cVar.subType) && Intrinsics.f(this.ugcLabel, cVar.ugcLabel) && Intrinsics.f(this.badge, cVar.badge) && Intrinsics.f(this.guides, cVar.guides);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getCityName() {
            return this.cityName;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final d getClusterGeoLocation() {
            return this.clusterGeoLocation;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getCountryName() {
            return this.countryName;
        }

        public final int hashCode() {
            return ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.objectId == null ? 0 : this.objectId.hashCode()) * 31) + (this.id == null ? 0 : this.id.hashCode())) * 31) + (this.indexedAt == null ? 0 : this.indexedAt.hashCode())) * 31) + (this.type == null ? 0 : this.type.hashCode())) * 31) + (this.createdAt == null ? 0 : this.createdAt.hashCode())) * 31) + (this.slug == null ? 0 : this.slug.hashCode())) * 31) + (this.name == null ? 0 : this.name.hashCode())) * 31) + (this.nameSource == null ? 0 : this.nameSource.hashCode())) * 31) + (this.shortName == null ? 0 : this.shortName.hashCode())) * 31) + (this.description == null ? 0 : this.description.hashCode())) * 31) + (this.descriptionSource == null ? 0 : this.descriptionSource.hashCode())) * 31) + (this.areaId == null ? 0 : this.areaId.hashCode())) * 31) + (this.areaSlug == null ? 0 : this.areaSlug.hashCode())) * 31) + (this.areaName == null ? 0 : this.areaName.hashCode())) * 31) + (this.areaType == null ? 0 : this.areaType.hashCode())) * 31) + (this.cityId == null ? 0 : this.cityId.hashCode())) * 31) + (this.cityName == null ? 0 : this.cityName.hashCode())) * 31) + (this.cityNameSource == null ? 0 : this.cityNameSource.hashCode())) * 31) + (this.cityUrl == null ? 0 : this.cityUrl.hashCode())) * 31) + (this.stateId == null ? 0 : this.stateId.hashCode())) * 31) + (this.stateName == null ? 0 : this.stateName.hashCode())) * 31) + (this.stateNameSource == null ? 0 : this.stateNameSource.hashCode())) * 31) + (this.countryId == null ? 0 : this.countryId.hashCode())) * 31) + (this.countryName == null ? 0 : this.countryName.hashCode())) * 31) + (this.countryNameSource == null ? 0 : this.countryNameSource.hashCode())) * 31) + (this.durationMinutes == null ? 0 : this.durationMinutes.hashCode())) * 31) + (this.popularity == null ? 0 : this.popularity.hashCode())) * 31) + (this.geoLocation == null ? 0 : this.geoLocation.hashCode())) * 31) + (this.clusterGeoLocation == null ? 0 : this.clusterGeoLocation.hashCode())) * 31) + (this.lengthInMeters == null ? 0 : this.lengthInMeters.hashCode())) * 31) + (this.elevationMeters == null ? 0 : this.elevationMeters.hashCode())) * 31) + (this.elevationGainMeters == null ? 0 : this.elevationGainMeters.hashCode())) * 31) + (this.highestPoint == null ? 0 : this.highestPoint.hashCode())) * 31) + (this.routeType == null ? 0 : this.routeType.hashCode())) * 31) + (this.visitorUsage == null ? 0 : this.visitorUsage.hashCode())) * 31) + (this.avgRating == null ? 0 : this.avgRating.hashCode())) * 31) + (this.difficulty == null ? 0 : this.difficulty.hashCode())) * 31) + (this.difficultyRating == null ? 0 : this.difficultyRating.hashCode())) * 31) + (this.verifiedMapId == null ? 0 : this.verifiedMapId.hashCode())) * 31) + (this.features == null ? 0 : this.features.hashCode())) * 31) + (this.activities == null ? 0 : this.activities.hashCode())) * 31) + (this.profilePhotoData == null ? 0 : this.profilePhotoData.hashCode())) * 31) + (this.numReviews == null ? 0 : this.numReviews.hashCode())) * 31) + (this.numTextReviews == null ? 0 : this.numTextReviews.hashCode())) * 31) + (this.hasProfilePhoto == null ? 0 : this.hasProfilePhoto.hashCode())) * 31) + (this.units == null ? 0 : this.units.hashCode())) * 31) + (this.isClosed == null ? 0 : this.isClosed.hashCode())) * 31) + (this.isPrivateProperty == null ? 0 : this.isPrivateProperty.hashCode())) * 31) + (this.numPhotos == null ? 0 : this.numPhotos.hashCode())) * 31) + (this.profilePhotoUrl == null ? 0 : this.profilePhotoUrl.hashCode())) * 31) + (this.numFeaturedPhotos == null ? 0 : this.numFeaturedPhotos.hashCode())) * 31) + (this.featuredPhotoIds == null ? 0 : this.featuredPhotoIds.hashCode())) * 31) + (this.groupIds == null ? 0 : this.groupIds.hashCode())) * 31) + (this.alertIds == null ? 0 : this.alertIds.hashCode())) * 31) + (this.alertTypes == null ? 0 : this.alertTypes.hashCode())) * 31) + (this.poiIds == null ? 0 : this.poiIds.hashCode())) * 31) + (this.durationMinutesHiking == null ? 0 : this.durationMinutesHiking.hashCode())) * 31) + (this.durationMinutesTrailRunning == null ? 0 : this.durationMinutesTrailRunning.hashCode())) * 31) + (this.durationMinutesMountainBiking == null ? 0 : this.durationMinutesMountainBiking.hashCode())) * 31) + (this.durationMinutesCycling == null ? 0 : this.durationMinutesCycling.hashCode())) * 31) + (this.typeLabel == null ? 0 : this.typeLabel.hashCode())) * 31) + (this.locationLabel == null ? 0 : this.locationLabel.hashCode())) * 31) + (this.isInteractive == null ? 0 : this.isInteractive.hashCode())) * 31) + (this.hasApplicableTrails == null ? 0 : this.hasApplicableTrails.hashCode())) * 31) + (this.displayLocations == null ? 0 : this.displayLocations.hashCode())) * 31) + (this.trailsCount == null ? 0 : this.trailsCount.hashCode())) * 31) + (this.parkDownload == null ? 0 : this.parkDownload.hashCode())) * 31) + (this.photosCount == null ? 0 : this.photosCount.hashCode())) * 31) + (this.encodedPolyline == null ? 0 : this.encodedPolyline.hashCode())) * 31) + (this.subType == null ? 0 : this.subType.hashCode())) * 31) + (this.ugcLabel == null ? 0 : this.ugcLabel.hashCode())) * 31) + (this.badge == null ? 0 : this.badge.hashCode())) * 31) + (this.guides != null ? this.guides.hashCode() : 0);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final cnb getDifficulty() {
            return this.difficulty;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final Integer getDifficultyRating() {
            return this.difficultyRating;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final List getDisplayLocations() {
            return this.displayLocations;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final Double getDurationMinutes() {
            return this.durationMinutes;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final Double getDurationMinutesCycling() {
            return this.durationMinutesCycling;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final Double getDurationMinutesHiking() {
            return this.durationMinutesHiking;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final Double getDurationMinutesMountainBiking() {
            return this.durationMinutesMountainBiking;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final Double getDurationMinutesTrailRunning() {
            return this.durationMinutesTrailRunning;
        }

        /* JADX INFO: renamed from: q, reason: from getter */
        public final Double getElevationGainMeters() {
            return this.elevationGainMeters;
        }

        /* JADX INFO: renamed from: r, reason: from getter */
        public final Double getElevationMeters() {
            return this.elevationMeters;
        }

        /* JADX INFO: renamed from: s, reason: from getter */
        public final String getEncodedPolyline() {
            return this.encodedPolyline;
        }

        /* JADX INFO: renamed from: t, reason: from getter */
        public final d getGeoLocation() {
            return this.geoLocation;
        }

        public final String toString() {
            String str = this.objectId;
            Long l = this.id;
            Long l2 = this.indexedAt;
            g gVar = this.type;
            Long l3 = this.createdAt;
            String str2 = this.slug;
            String str3 = this.name;
            String str4 = this.nameSource;
            String str5 = this.shortName;
            String str6 = this.description;
            String str7 = this.descriptionSource;
            Integer num = this.areaId;
            String str8 = this.areaSlug;
            String str9 = this.areaName;
            a aVar = this.areaType;
            Integer num2 = this.cityId;
            String str10 = this.cityName;
            String str11 = this.cityNameSource;
            String str12 = this.cityUrl;
            Integer num3 = this.stateId;
            String str13 = this.stateName;
            String str14 = this.stateNameSource;
            Integer num4 = this.countryId;
            String str15 = this.countryName;
            String str16 = this.countryNameSource;
            Double d2 = this.durationMinutes;
            Double d3 = this.popularity;
            d dVar = this.geoLocation;
            d dVar2 = this.clusterGeoLocation;
            Double d4 = this.lengthInMeters;
            Double d5 = this.elevationMeters;
            Double d6 = this.elevationGainMeters;
            Double d7 = this.highestPoint;
            enb.d dVar3 = this.routeType;
            String str17 = this.visitorUsage;
            Double d8 = this.avgRating;
            cnb cnbVar = this.difficulty;
            Integer num5 = this.difficultyRating;
            Long l4 = this.verifiedMapId;
            List<dnb> list = this.features;
            List<anb> list2 = this.activities;
            String str18 = this.profilePhotoData;
            Integer num6 = this.numReviews;
            Integer num7 = this.numTextReviews;
            Boolean bool = this.hasProfilePhoto;
            String str19 = this.units;
            Boolean bool2 = this.isClosed;
            Boolean bool3 = this.isPrivateProperty;
            Integer num8 = this.numPhotos;
            String str20 = this.profilePhotoUrl;
            Integer num9 = this.numFeaturedPhotos;
            List<Integer> list3 = this.featuredPhotoIds;
            List<Integer> list4 = this.groupIds;
            List<Integer> list5 = this.alertIds;
            List<String> list6 = this.alertTypes;
            List<Integer> list7 = this.poiIds;
            Double d9 = this.durationMinutesHiking;
            Double d10 = this.durationMinutesTrailRunning;
            Double d11 = this.durationMinutesMountainBiking;
            Double d12 = this.durationMinutesCycling;
            String str21 = this.typeLabel;
            String str22 = this.locationLabel;
            Boolean bool4 = this.isInteractive;
            Boolean bool5 = this.hasApplicableTrails;
            List<EnumC0087c> list8 = this.displayLocations;
            Integer num10 = this.trailsCount;
            f fVar = this.parkDownload;
            Integer num11 = this.photosCount;
            String str23 = this.encodedPolyline;
            String str24 = this.subType;
            h hVar = this.ugcLabel;
            b bVar = this.badge;
            List<e> list9 = this.guides;
            StringBuilder sbH = hza.h("SearchResult(objectId=", str, ", id=", l, ", indexedAt=");
            sbH.append(l2);
            sbH.append(", type=");
            sbH.append(gVar);
            sbH.append(", createdAt=");
            h18.s(sbH, l3, ", slug=", str2, ", name=");
            rr4.B(sbH, str3, ", nameSource=", str4, ", shortName=");
            rr4.B(sbH, str5, ", description=", str6, ", descriptionSource=");
            h18.u(sbH, str7, ", areaId=", num, ", areaSlug=");
            rr4.B(sbH, str8, ", areaName=", str9, ", areaType=");
            sbH.append(aVar);
            sbH.append(", cityId=");
            sbH.append(num2);
            sbH.append(", cityName=");
            rr4.B(sbH, str10, ", cityNameSource=", str11, ", cityUrl=");
            h18.u(sbH, str12, ", stateId=", num3, ", stateName=");
            rr4.B(sbH, str13, ", stateNameSource=", str14, ", countryId=");
            h18.r(sbH, num4, ", countryName=", str15, ", countryNameSource=");
            phd.o(sbH, str16, ", durationMinutes=", d2, ", popularity=");
            sbH.append(d3);
            sbH.append(", geoLocation=");
            sbH.append(dVar);
            sbH.append(", clusterGeoLocation=");
            sbH.append(dVar2);
            sbH.append(", lengthInMeters=");
            sbH.append(d4);
            sbH.append(", elevationMeters=");
            phd.n(sbH, d5, ", elevationGainMeters=", d6, ", highestPoint=");
            sbH.append(d7);
            sbH.append(", routeType=");
            sbH.append(dVar3);
            sbH.append(", visitorUsage=");
            phd.o(sbH, str17, ", avgRating=", d8, ", difficulty=");
            sbH.append(cnbVar);
            sbH.append(", difficultyRating=");
            sbH.append(num5);
            sbH.append(", verifiedMapId=");
            sbH.append(l4);
            sbH.append(", features=");
            sbH.append(list);
            sbH.append(", activities=");
            sbH.append(list2);
            sbH.append(", profilePhotoData=");
            sbH.append(str18);
            sbH.append(", numReviews=");
            sh5.x(sbH, num6, ", numTextReviews=", num7, ", hasProfilePhoto=");
            phd.m(sbH, bool, ", units=", str19, ", isClosed=");
            coi.s(sbH, bool2, ", isPrivateProperty=", bool3, ", numPhotos=");
            h18.r(sbH, num8, ", profilePhotoUrl=", str20, ", numFeaturedPhotos=");
            sbH.append(num9);
            sbH.append(", featuredPhotoIds=");
            sbH.append(list3);
            sbH.append(", groupIds=");
            rr4.C(sbH, list4, ", alertIds=", list5, ", alertTypes=");
            rr4.C(sbH, list6, ", poiIds=", list7, ", durationMinutesHiking=");
            phd.n(sbH, d9, ", durationMinutesTrailRunning=", d10, ", durationMinutesMountainBiking=");
            phd.n(sbH, d11, ", durationMinutesCycling=", d12, ", typeLabel=");
            rr4.B(sbH, str21, ", locationLabel=", str22, ", isInteractive=");
            coi.s(sbH, bool4, ", hasApplicableTrails=", bool5, ", displayLocations=");
            sbH.append(list8);
            sbH.append(", trailsCount=");
            sbH.append(num10);
            sbH.append(", parkDownload=");
            sbH.append(fVar);
            sbH.append(", photosCount=");
            sbH.append(num11);
            sbH.append(", encodedPolyline=");
            rr4.B(sbH, str23, ", subType=", str24, ", ugcLabel=");
            sbH.append(hVar);
            sbH.append(", badge=");
            sbH.append(bVar);
            sbH.append(", guides=");
            return u.l(")", sbH, list9);
        }

        /* JADX INFO: renamed from: u, reason: from getter */
        public final List getGuides() {
            return this.guides;
        }

        /* JADX INFO: renamed from: v, reason: from getter */
        public final Boolean getHasApplicableTrails() {
            return this.hasApplicableTrails;
        }

        /* JADX INFO: renamed from: w, reason: from getter */
        public final Long getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: x, reason: from getter */
        public final Double getLengthInMeters() {
            return this.lengthInMeters;
        }

        /* JADX INFO: renamed from: y, reason: from getter */
        public final String getLocationLabel() {
            return this.locationLabel;
        }

        /* JADX INFO: renamed from: z, reason: from getter */
        public final String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, d2 = {"Lorb$d;", "", "", "a", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "count", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "displayText", "", "c", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "isExpandable", DateTokenConverter.CONVERTER_KEY, "isPlaceInBounds", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("count")
        private final Integer count;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("displayText")
        private final String displayText;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName("expandable")
        private final Boolean isExpandable;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @SerializedName("isPlaceInBounds")
        private final Boolean isPlaceInBounds;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Integer getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDisplayText() {
            return this.displayText;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Boolean getIsExpandable() {
            return this.isExpandable;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final Boolean getIsPlaceInBounds() {
            return this.isPlaceInBounds;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.f(this.count, dVar.count) && Intrinsics.f(this.displayText, dVar.displayText) && Intrinsics.f(this.isExpandable, dVar.isExpandable) && Intrinsics.f(this.isPlaceInBounds, dVar.isPlaceInBounds);
        }

        public final int hashCode() {
            return ((((((this.count == null ? 0 : this.count.hashCode()) * 31) + (this.displayText == null ? 0 : this.displayText.hashCode())) * 31) + (this.isExpandable == null ? 0 : this.isExpandable.hashCode())) * 31) + (this.isPlaceInBounds != null ? this.isPlaceInBounds.hashCode() : 0);
        }

        public final String toString() {
            return "Summary(count=" + this.count + ", displayText=" + this.displayText + ", isExpandable=" + this.isExpandable + ", isPlaceInBounds=" + this.isPlaceInBounds + ")";
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getBoundingBox() {
        return this.boundingBox;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final c getPlace() {
        return this.place;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getPlaceGeometry() {
        return this.placeGeometry;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getQueryId() {
        return this.queryId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final b getSearchConfig() {
        return this.searchConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof orb)) {
            return false;
        }
        orb orbVar = (orb) obj;
        return Intrinsics.f(this.searchResults, orbVar.searchResults) && Intrinsics.f(this.boundingBox, orbVar.boundingBox) && Intrinsics.f(this.summary, orbVar.summary) && Intrinsics.f(this.queryId, orbVar.queryId) && Intrinsics.f(this.placeGeometry, orbVar.placeGeometry) && Intrinsics.f(this.place, orbVar.place) && Intrinsics.f(this.searchConfig, orbVar.searchConfig);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getSearchResults() {
        return this.searchResults;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final d getSummary() {
        return this.summary;
    }

    public final int hashCode() {
        return ((((((((((((this.searchResults == null ? 0 : this.searchResults.hashCode()) * 31) + (this.boundingBox == null ? 0 : this.boundingBox.hashCode())) * 31) + (this.summary == null ? 0 : this.summary.hashCode())) * 31) + (this.queryId == null ? 0 : this.queryId.hashCode())) * 31) + (this.placeGeometry == null ? 0 : this.placeGeometry.hashCode())) * 31) + (this.place == null ? 0 : this.place.hashCode())) * 31) + (this.searchConfig != null ? this.searchConfig.hashCode() : 0);
    }

    public final String toString() {
        return "ExploreSearchResponseApiModel(searchResults=" + this.searchResults + ", boundingBox=" + this.boundingBox + ", summary=" + this.summary + ", queryId=" + this.queryId + ", placeGeometry=" + this.placeGeometry + ", place=" + this.place + ", searchConfig=" + this.searchConfig + ")";
    }
}
