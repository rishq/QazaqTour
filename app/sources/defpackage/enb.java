package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.gson.annotations.SerializedName;
import com.mapbox.maps.MapboxMap;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0006\u000f\u0014\u0013\u0016\t\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0011R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0016\u0010\u0011R\"\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\t\u0010\u001bR\"\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u0003\u0010\u001bR\"\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b\u0013\u0010\u001bR\"\u0010$\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u001a\u001a\u0004\b#\u0010\u001bR\"\u0010'\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u001a\u001a\u0004\b \u0010\u001bR\"\u0010*\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u001a\u001a\u0004\b&\u0010\u001bR\"\u0010.\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010\u001a\u001a\u0004\b-\u0010\u001bR\u001c\u00104\u001a\u0004\u0018\u00010/8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u0010:\u001a\u0002058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001c\u0010?\u001a\u0004\u0018\u0001058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lenb;", "", "", "a", "Ljava/lang/Integer;", "getLimit", "()Ljava/lang/Integer;", MapboxMap.QFE_LIMIT, "", "b", "Ljava/lang/Double;", "g", "()Ljava/lang/Double;", "minRating", "Lenb$c;", "c", "Lenb$c;", "()Lenb$c;", "elevationGain", DateTokenConverter.CONVERTER_KEY, "e", "highestPoint", "f", "length", "", "Lcnb;", "Ljava/util/Set;", "()Ljava/util/Set;", "difficulty", "Lanb;", ggz.ACTIVITY, "Ldnb;", "h", ggz.FEATURE, "Lenb$e;", IntegerTokenConverter.CONVERTER_KEY, "suitability", "Lenb$d;", "j", "routeType", "Lenb$f;", "k", "trailTraffic", "Lenb$b;", "l", "getExplicitTrailFilters", "explicitTrailFilters", "Lenb$a;", "m", "Lenb$a;", "getAssociatedTrailsFilter", "()Lenb$a;", "associatedTrailsFilter", "", "n", "Z", "getOnlyPoisWithTrails", "()Z", "onlyPoisWithTrails", "o", "Ljava/lang/Boolean;", "getHasGuides", "()Ljava/lang/Boolean;", "hasGuides", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class enb {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName(MapboxMap.QFE_LIMIT)
    private final Integer limit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("minRating")
    private final Double minRating;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("elevationGain")
    private final c elevationGain;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("highestPoint")
    private final c highestPoint;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName("length")
    private final c length;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @SerializedName("difficulty")
    private final Set<cnb> difficulty;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @SerializedName(ggz.ACTIVITY)
    private final Set<anb> activity;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @SerializedName(ggz.FEATURE)
    private final Set<dnb> feature;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @SerializedName("suitability")
    private final Set<e> suitability;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @SerializedName("routeType")
    private final Set<d> routeType;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @SerializedName("trailTraffic")
    private final Set<f> trailTraffic;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @SerializedName("recordIds")
    private final Set<b> explicitTrailFilters;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @SerializedName("associatedTrails")
    private final a associatedTrailsFilter;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @SerializedName("hasTrails")
    private final boolean onlyPoisWithTrails;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @SerializedName("hasGuides")
    private final Boolean hasGuides;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0004R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lenb$a;", "", "", "", "a", "Ljava/util/Set;", "getTrailRemoteIds", "()Ljava/util/Set;", "trailRemoteIds", "Lenb$a$a;", "b", "Lenb$a$a;", "getMode", "()Lenb$a$a;", RtspHeaders.Values.MODE, "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("ids")
        private final Set<Long> trailRemoteIds;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName(RtspHeaders.Values.MODE)
        private final EnumC0047a mode;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: enb$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lenb$a$a;", "", "Include", "Exclude", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class EnumC0047a {

            @SerializedName("not")
            public static final EnumC0047a Exclude;

            @SerializedName("and")
            public static final EnumC0047a Include;
            public static final /* synthetic */ EnumC0047a[] b;
            public static final /* synthetic */ yra c;

            static {
                EnumC0047a enumC0047a = new EnumC0047a("Include", 0);
                Include = enumC0047a;
                EnumC0047a enumC0047a2 = new EnumC0047a("Exclude", 1);
                Exclude = enumC0047a2;
                EnumC0047a[] enumC0047aArr = {enumC0047a, enumC0047a2};
                b = enumC0047aArr;
                c = new yra(enumC0047aArr);
            }

            public static wra getEntries() {
                return c;
            }

            public static EnumC0047a valueOf(String str) {
                return (EnumC0047a) Enum.valueOf(EnumC0047a.class, str);
            }

            public static EnumC0047a[] values() {
                return (EnumC0047a[]) b.clone();
            }
        }

        public a(HashSet hashSet, EnumC0047a enumC0047a) {
            enumC0047a.getClass();
            this.trailRemoteIds = hashSet;
            this.mode = enumC0047a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.f(this.trailRemoteIds, aVar.trailRemoteIds) && this.mode == aVar.mode;
        }

        public final int hashCode() {
            return this.mode.hashCode() + (this.trailRemoteIds.hashCode() * 31);
        }

        public final String toString() {
            return "AssociatedTrailsFilter(trailRemoteIds=" + this.trailRemoteIds + ", mode=" + this.mode + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0004R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lenb$b;", "", "", "", "a", "Ljava/util/Set;", "getTrailRemoteIds", "()Ljava/util/Set;", "trailRemoteIds", "Lgnb;", "b", "Lgnb;", "getRecordType", "()Lgnb;", "recordType", "Lenb$b$a;", "c", "Lenb$b$a;", "getMode", "()Lenb$b$a;", RtspHeaders.Values.MODE, "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("ids")
        private final Set<Long> trailRemoteIds;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("recordType")
        private final gnb recordType;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @SerializedName(RtspHeaders.Values.MODE)
        private final a mode;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lenb$b$a;", "", "Include", "Exclude", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final class a {

            @SerializedName("not")
            public static final a Exclude;

            @SerializedName("and")
            public static final a Include;
            public static final /* synthetic */ a[] b;
            public static final /* synthetic */ yra c;

            static {
                a aVar = new a("Include", 0);
                Include = aVar;
                a aVar2 = new a("Exclude", 1);
                Exclude = aVar2;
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

        public b(HashSet hashSet, gnb gnbVar, a aVar) {
            this.trailRemoteIds = hashSet;
            this.recordType = gnbVar;
            this.mode = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.f(this.trailRemoteIds, bVar.trailRemoteIds) && this.recordType == bVar.recordType && this.mode == bVar.mode;
        }

        public final int hashCode() {
            return ((((this.trailRemoteIds == null ? 0 : this.trailRemoteIds.hashCode()) * 31) + (this.recordType == null ? 0 : this.recordType.hashCode())) * 31) + (this.mode != null ? this.mode.hashCode() : 0);
        }

        public final String toString() {
            return "ExplicitTrailsFilter(trailRemoteIds=" + this.trailRemoteIds + ", recordType=" + this.recordType + ", mode=" + this.mode + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\t"}, d2 = {"Lenb$c;", "", "", "a", "Ljava/lang/Double;", "b", "()Ljava/lang/Double;", "minMeters", "maxMeters", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("min")
        private final Double minMeters;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("max")
        private final Double maxMeters;

        public c(Double d, Double d2) {
            this.minMeters = d;
            this.maxMeters = d2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Double getMaxMeters() {
            return this.maxMeters;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Double getMinMeters() {
            return this.minMeters;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.f(this.minMeters, cVar.minMeters) && Intrinsics.f(this.maxMeters, cVar.maxMeters);
        }

        public final int hashCode() {
            return ((this.minMeters == null ? 0 : this.minMeters.hashCode()) * 31) + (this.maxMeters != null ? this.maxMeters.hashCode() : 0);
        }

        public final String toString() {
            return "MinOrMax(minMeters=" + this.minMeters + ", maxMeters=" + this.maxMeters + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lenb$d;", "", "OutAndBack", "Loop", "PointToPoint", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class d {

        @SerializedName("L")
        public static final d Loop;

        @SerializedName("O")
        public static final d OutAndBack;

        @SerializedName("P")
        public static final d PointToPoint;
        public static final /* synthetic */ d[] b;
        public static final /* synthetic */ yra c;

        static {
            d dVar = new d("OutAndBack", 0);
            OutAndBack = dVar;
            d dVar2 = new d("Loop", 1);
            Loop = dVar2;
            d dVar3 = new d("PointToPoint", 2);
            PointToPoint = dVar3;
            d[] dVarArr = {dVar, dVar2, dVar3};
            b = dVarArr;
            c = new yra(dVarArr);
        }

        public static wra getEntries() {
            return c;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) b.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lenb$e;", "", "Dogs", "Kids", "Ada", "Strollers", "Paved", "PartiallyPaved", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class e {

        @SerializedName(ggz.ADA)
        public static final e Ada;

        @SerializedName(ggz.DOGS)
        public static final e Dogs;

        @SerializedName(ggz.KIDS)
        public static final e Kids;

        @SerializedName(ggz.PARTIALLY_PAVED)
        public static final e PartiallyPaved;

        @SerializedName(ggz.PAVED)
        public static final e Paved;

        @SerializedName(ggz.STROLLERS)
        public static final e Strollers;
        public static final /* synthetic */ e[] b;
        public static final /* synthetic */ yra c;

        static {
            e eVar = new e("Dogs", 0);
            Dogs = eVar;
            e eVar2 = new e("Kids", 1);
            Kids = eVar2;
            e eVar3 = new e("Ada", 2);
            Ada = eVar3;
            e eVar4 = new e("Strollers", 3);
            Strollers = eVar4;
            e eVar5 = new e("Paved", 4);
            Paved = eVar5;
            e eVar6 = new e("PartiallyPaved", 5);
            PartiallyPaved = eVar6;
            e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5, eVar6};
            b = eVarArr;
            c = new yra(eVarArr);
        }

        public static wra getEntries() {
            return c;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) b.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lenb$f;", "", "Light", "Moderate", "Heavy", "QazaqTour:explore-search-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class f {

        @SerializedName("heavy")
        public static final f Heavy;

        @SerializedName("light")
        public static final f Light;

        @SerializedName("moderate")
        public static final f Moderate;
        public static final /* synthetic */ f[] b;
        public static final /* synthetic */ yra c;

        static {
            f fVar = new f("Light", 0);
            Light = fVar;
            f fVar2 = new f("Moderate", 1);
            Moderate = fVar2;
            f fVar3 = new f("Heavy", 2);
            Heavy = fVar3;
            f[] fVarArr = {fVar, fVar2, fVar3};
            b = fVarArr;
            c = new yra(fVarArr);
        }

        public static wra getEntries() {
            return c;
        }

        public static f valueOf(String str) {
            return (f) Enum.valueOf(f.class, str);
        }

        public static f[] values() {
            return (f[]) b.clone();
        }
    }

    public enb(Integer num, Double d2, c cVar, c cVar2, c cVar3, HashSet hashSet, HashSet hashSet2, Set set, HashSet hashSet3, HashSet hashSet4, HashSet hashSet5, HashSet hashSet6, a aVar, boolean z, Boolean bool) {
        this.limit = num;
        this.minRating = d2;
        this.elevationGain = cVar;
        this.highestPoint = cVar2;
        this.length = cVar3;
        this.difficulty = hashSet;
        this.activity = hashSet2;
        this.feature = set;
        this.suitability = hashSet3;
        this.routeType = hashSet4;
        this.trailTraffic = hashSet5;
        this.explicitTrailFilters = hashSet6;
        this.associatedTrailsFilter = aVar;
        this.onlyPoisWithTrails = z;
        this.hasGuides = bool;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Set getActivity() {
        return this.activity;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Set getDifficulty() {
        return this.difficulty;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final c getElevationGain() {
        return this.elevationGain;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Set getFeature() {
        return this.feature;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final c getHighestPoint() {
        return this.highestPoint;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof enb)) {
            return false;
        }
        enb enbVar = (enb) obj;
        return Intrinsics.f(this.limit, enbVar.limit) && Intrinsics.f(this.minRating, enbVar.minRating) && Intrinsics.f(this.elevationGain, enbVar.elevationGain) && Intrinsics.f(this.highestPoint, enbVar.highestPoint) && Intrinsics.f(this.length, enbVar.length) && Intrinsics.f(this.difficulty, enbVar.difficulty) && Intrinsics.f(this.activity, enbVar.activity) && Intrinsics.f(this.feature, enbVar.feature) && Intrinsics.f(this.suitability, enbVar.suitability) && Intrinsics.f(this.routeType, enbVar.routeType) && Intrinsics.f(this.trailTraffic, enbVar.trailTraffic) && Intrinsics.f(this.explicitTrailFilters, enbVar.explicitTrailFilters) && Intrinsics.f(this.associatedTrailsFilter, enbVar.associatedTrailsFilter) && this.onlyPoisWithTrails == enbVar.onlyPoisWithTrails && Intrinsics.f(this.hasGuides, enbVar.hasGuides);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final c getLength() {
        return this.length;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Double getMinRating() {
        return this.minRating;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Set getRouteType() {
        return this.routeType;
    }

    public final int hashCode() {
        return jg3.b((((((((((((((((((((((((((this.limit == null ? 0 : this.limit.hashCode()) * 31) + (this.minRating == null ? 0 : this.minRating.hashCode())) * 31) + (this.elevationGain == null ? 0 : this.elevationGain.hashCode())) * 31) + (this.highestPoint == null ? 0 : this.highestPoint.hashCode())) * 31) + (this.length == null ? 0 : this.length.hashCode())) * 31) + (this.difficulty == null ? 0 : this.difficulty.hashCode())) * 31) + (this.activity == null ? 0 : this.activity.hashCode())) * 31) + (this.feature == null ? 0 : this.feature.hashCode())) * 31) + (this.suitability == null ? 0 : this.suitability.hashCode())) * 31) + (this.routeType == null ? 0 : this.routeType.hashCode())) * 31) + (this.trailTraffic == null ? 0 : this.trailTraffic.hashCode())) * 31) + (this.explicitTrailFilters == null ? 0 : this.explicitTrailFilters.hashCode())) * 31) + (this.associatedTrailsFilter == null ? 0 : this.associatedTrailsFilter.hashCode())) * 31, 31, this.onlyPoisWithTrails) + (this.hasGuides != null ? this.hasGuides.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Set getSuitability() {
        return this.suitability;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Set getTrailTraffic() {
        return this.trailTraffic;
    }

    public final String toString() {
        return "Filters(limit=" + this.limit + ", minRating=" + this.minRating + ", elevationGain=" + this.elevationGain + ", highestPoint=" + this.highestPoint + ", length=" + this.length + ", difficulty=" + this.difficulty + ", activity=" + this.activity + ", feature=" + this.feature + ", suitability=" + this.suitability + ", routeType=" + this.routeType + ", trailTraffic=" + this.trailTraffic + ", explicitTrailFilters=" + this.explicitTrailFilters + ", associatedTrailsFilter=" + this.associatedTrailsFilter + ", onlyPoisWithTrails=" + this.onlyPoisWithTrails + ", hasGuides=" + this.hasGuides + ")";
    }
}
