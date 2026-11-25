package defpackage;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0002'(B;\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJL\u0010\u0014\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010\u0012R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b&\u0010\u000e¨\u0006)"}, d2 = {"Ldmc;", "", "", "Lgjc;", "links", "Ldmc$a;", "metadata", "Ldmc$b;", "pageInfo", "Lcom/alltrails/alltrails/community/service/feed/models/a;", "sections", "<init>", "(Ljava/util/List;Ldmc$a;Ldmc$b;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "()Ldmc$a;", "component3", "()Ldmc$b;", "component4", "copy", "(Ljava/util/List;Ldmc$a;Ldmc$b;Ljava/util/List;)Ldmc;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getLinks", "Ldmc$a;", "getMetadata", "Ldmc$b;", "getPageInfo", "getSections", "a", "b", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class dmc {
    public static final int $stable = 0;

    @SerializedName("links")
    private final List<gjc> links;

    @SerializedName("metadata")
    private final a metadata;

    @SerializedName("pageInfo")
    private final b pageInfo;

    @SerializedName("sections")
    private final List<com.alltrails.alltrails.community.service.feed.models.a> sections;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0002)*BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015JX\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010\u0013R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010\u0015¨\u0006+"}, d2 = {"Ldmc$a;", "", "", "displayName", "feedId", "prefixText", "errorMessage", "Ldmc$a$a;", "placeResult", "Ldmc$a$b;", "viewProperties", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ldmc$a$a;Ldmc$a$b;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ldmc$a$a;", "component6", "()Ldmc$a$b;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ldmc$a$a;Ldmc$a$b;)Ldmc$a;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDisplayName", "getFeedId", "getPrefixText", "getErrorMessage", "Ldmc$a$a;", "getPlaceResult", "Ldmc$a$b;", "getViewProperties", "a", "b", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {
        public static final int $stable = 0;

        @SerializedName("displayName")
        private final String displayName;

        @SerializedName("errorMessage")
        private final String errorMessage;

        @SerializedName("feedId")
        private final String feedId;

        @SerializedName("placeResult")
        private final C0045a placeResult;

        @SerializedName("prefixText")
        private final String prefixText;

        @SerializedName("viewProperties")
        private final b viewProperties;

        /* JADX INFO: renamed from: dmc$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007¨\u0006\u0014"}, d2 = {"Ldmc$a$a;", "", "", "objectId", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Ldmc$a$a;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getObjectId", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0045a {
            public static final int $stable = 0;

            @SerializedName("objectID")
            private final String objectId;

            public C0045a(String str) {
                this.objectId = str;
            }

            public static /* synthetic */ C0045a copy$default(C0045a c0045a, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = c0045a.objectId;
                }
                return c0045a.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getObjectId() {
                return this.objectId;
            }

            public final C0045a copy(String objectId) {
                return new C0045a(objectId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof C0045a) && Intrinsics.f(this.objectId, ((C0045a) other).objectId);
            }

            public final String getObjectId() {
                return this.objectId;
            }

            public int hashCode() {
                if (this.objectId == null) {
                    return 0;
                }
                return this.objectId.hashCode();
            }

            public String toString() {
                return d6e.B("PlaceResult(objectId=", this.objectId, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t¨\u0006\u001a"}, d2 = {"Ldmc$a$b;", "", "", "feedSearchLocation", "feedSearchLocationId", "feedSearchLocationType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ldmc$a$b;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFeedSearchLocation", "getFeedSearchLocationId", "getFeedSearchLocationType", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class b {
            public static final int $stable = 0;

            @SerializedName("feedSearchLocation")
            private final String feedSearchLocation;

            @SerializedName("feedSearchLocationId")
            private final String feedSearchLocationId;

            @SerializedName("feedSearchLocationType")
            private final String feedSearchLocationType;

            public b(String str, String str2, String str3) {
                this.feedSearchLocation = str;
                this.feedSearchLocationId = str2;
                this.feedSearchLocationType = str3;
            }

            public static /* synthetic */ b copy$default(b bVar, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = bVar.feedSearchLocation;
                }
                if ((i & 2) != 0) {
                    str2 = bVar.feedSearchLocationId;
                }
                if ((i & 4) != 0) {
                    str3 = bVar.feedSearchLocationType;
                }
                return bVar.copy(str, str2, str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getFeedSearchLocation() {
                return this.feedSearchLocation;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getFeedSearchLocationId() {
                return this.feedSearchLocationId;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getFeedSearchLocationType() {
                return this.feedSearchLocationType;
            }

            public final b copy(String feedSearchLocation, String feedSearchLocationId, String feedSearchLocationType) {
                return new b(feedSearchLocation, feedSearchLocationId, feedSearchLocationType);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof b)) {
                    return false;
                }
                b bVar = (b) other;
                return Intrinsics.f(this.feedSearchLocation, bVar.feedSearchLocation) && Intrinsics.f(this.feedSearchLocationId, bVar.feedSearchLocationId) && Intrinsics.f(this.feedSearchLocationType, bVar.feedSearchLocationType);
            }

            public final String getFeedSearchLocation() {
                return this.feedSearchLocation;
            }

            public final String getFeedSearchLocationId() {
                return this.feedSearchLocationId;
            }

            public final String getFeedSearchLocationType() {
                return this.feedSearchLocationType;
            }

            public int hashCode() {
                return ((((this.feedSearchLocation == null ? 0 : this.feedSearchLocation.hashCode()) * 31) + (this.feedSearchLocationId == null ? 0 : this.feedSearchLocationId.hashCode())) * 31) + (this.feedSearchLocationType != null ? this.feedSearchLocationType.hashCode() : 0);
            }

            public String toString() {
                String str = this.feedSearchLocation;
                String str2 = this.feedSearchLocationId;
                return u.p(rr4.w("ViewProperties(feedSearchLocation=", str, ", feedSearchLocationId=", str2, ", feedSearchLocationType="), this.feedSearchLocationType, ")");
            }
        }

        public a(String str, String str2, String str3, String str4, C0045a c0045a, b bVar) {
            this.displayName = str;
            this.feedId = str2;
            this.prefixText = str3;
            this.errorMessage = str4;
            this.placeResult = c0045a;
            this.viewProperties = bVar;
        }

        public static /* synthetic */ a copy$default(a aVar, String str, String str2, String str3, String str4, C0045a c0045a, b bVar, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.displayName;
            }
            if ((i & 2) != 0) {
                str2 = aVar.feedId;
            }
            if ((i & 4) != 0) {
                str3 = aVar.prefixText;
            }
            if ((i & 8) != 0) {
                str4 = aVar.errorMessage;
            }
            if ((i & 16) != 0) {
                c0045a = aVar.placeResult;
            }
            if ((i & 32) != 0) {
                bVar = aVar.viewProperties;
            }
            C0045a c0045a2 = c0045a;
            b bVar2 = bVar;
            return aVar.copy(str, str2, str3, str4, c0045a2, bVar2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFeedId() {
            return this.feedId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPrefixText() {
            return this.prefixText;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final C0045a getPlaceResult() {
            return this.placeResult;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final b getViewProperties() {
            return this.viewProperties;
        }

        public final a copy(String displayName, String feedId, String prefixText, String errorMessage, C0045a placeResult, b viewProperties) {
            return new a(displayName, feedId, prefixText, errorMessage, placeResult, viewProperties);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof a)) {
                return false;
            }
            a aVar = (a) other;
            return Intrinsics.f(this.displayName, aVar.displayName) && Intrinsics.f(this.feedId, aVar.feedId) && Intrinsics.f(this.prefixText, aVar.prefixText) && Intrinsics.f(this.errorMessage, aVar.errorMessage) && Intrinsics.f(this.placeResult, aVar.placeResult) && Intrinsics.f(this.viewProperties, aVar.viewProperties);
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final String getFeedId() {
            return this.feedId;
        }

        public final C0045a getPlaceResult() {
            return this.placeResult;
        }

        public final String getPrefixText() {
            return this.prefixText;
        }

        public final b getViewProperties() {
            return this.viewProperties;
        }

        public int hashCode() {
            return ((((((((((this.displayName == null ? 0 : this.displayName.hashCode()) * 31) + (this.feedId == null ? 0 : this.feedId.hashCode())) * 31) + (this.prefixText == null ? 0 : this.prefixText.hashCode())) * 31) + (this.errorMessage == null ? 0 : this.errorMessage.hashCode())) * 31) + (this.placeResult == null ? 0 : this.placeResult.hashCode())) * 31) + (this.viewProperties != null ? this.viewProperties.hashCode() : 0);
        }

        public String toString() {
            String str = this.displayName;
            String str2 = this.feedId;
            String str3 = this.prefixText;
            String str4 = this.errorMessage;
            C0045a c0045a = this.placeResult;
            b bVar = this.viewProperties;
            StringBuilder sbW = rr4.w("Metadata(displayName=", str, ", feedId=", str2, ", prefixText=");
            rr4.B(sbW, str3, ", errorMessage=", str4, ", placeResult=");
            sbW.append(c0045a);
            sbW.append(", viewProperties=");
            sbW.append(bVar);
            sbW.append(")");
            return sbW.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u000f¨\u0006\u001e"}, d2 = {"Ldmc$b;", "", "", "hasNextPage", "", "itemCount", "", "nextCursor", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;)V", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/Integer;", "component3", "()Ljava/lang/String;", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;)Ldmc$b;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getHasNextPage", "Ljava/lang/Integer;", "getItemCount", "Ljava/lang/String;", "getNextCursor", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class b {
        public static final int $stable = 0;

        @SerializedName("hasNextPage")
        private final Boolean hasNextPage;

        @SerializedName("itemCount")
        private final Integer itemCount;

        @SerializedName("nextCursor")
        private final String nextCursor;

        public b(Boolean bool, Integer num, String str) {
            this.hasNextPage = bool;
            this.itemCount = num;
            this.nextCursor = str;
        }

        public static /* synthetic */ b copy$default(b bVar, Boolean bool, Integer num, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = bVar.hasNextPage;
            }
            if ((i & 2) != 0) {
                num = bVar.itemCount;
            }
            if ((i & 4) != 0) {
                str = bVar.nextCursor;
            }
            return bVar.copy(bool, num, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getHasNextPage() {
            return this.hasNextPage;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getItemCount() {
            return this.itemCount;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getNextCursor() {
            return this.nextCursor;
        }

        public final b copy(Boolean hasNextPage, Integer itemCount, String nextCursor) {
            return new b(hasNextPage, itemCount, nextCursor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return Intrinsics.f(this.hasNextPage, bVar.hasNextPage) && Intrinsics.f(this.itemCount, bVar.itemCount) && Intrinsics.f(this.nextCursor, bVar.nextCursor);
        }

        public final Boolean getHasNextPage() {
            return this.hasNextPage;
        }

        public final Integer getItemCount() {
            return this.itemCount;
        }

        public final String getNextCursor() {
            return this.nextCursor;
        }

        public int hashCode() {
            return ((((this.hasNextPage == null ? 0 : this.hasNextPage.hashCode()) * 31) + (this.itemCount == null ? 0 : this.itemCount.hashCode())) * 31) + (this.nextCursor != null ? this.nextCursor.hashCode() : 0);
        }

        public String toString() {
            Boolean bool = this.hasNextPage;
            Integer num = this.itemCount;
            String str = this.nextCursor;
            StringBuilder sb = new StringBuilder("PageInfo(hasNextPage=");
            sb.append(bool);
            sb.append(", itemCount=");
            sb.append(num);
            sb.append(", nextCursor=");
            return u.p(sb, str, ")");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public dmc(List<gjc> list, a aVar, b bVar, List<? extends com.alltrails.alltrails.community.service.feed.models.a> list2) {
        this.links = list;
        this.metadata = aVar;
        this.pageInfo = bVar;
        this.sections = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ dmc copy$default(dmc dmcVar, List list, a aVar, b bVar, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = dmcVar.links;
        }
        if ((i & 2) != 0) {
            aVar = dmcVar.metadata;
        }
        if ((i & 4) != 0) {
            bVar = dmcVar.pageInfo;
        }
        if ((i & 8) != 0) {
            list2 = dmcVar.sections;
        }
        return dmcVar.copy(list, aVar, bVar, list2);
    }

    public final List<gjc> component1() {
        return this.links;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final a getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final b getPageInfo() {
        return this.pageInfo;
    }

    public final List<com.alltrails.alltrails.community.service.feed.models.a> component4() {
        return this.sections;
    }

    public final dmc copy(List<gjc> links, a metadata, b pageInfo, List<? extends com.alltrails.alltrails.community.service.feed.models.a> sections) {
        return new dmc(links, metadata, pageInfo, sections);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof dmc)) {
            return false;
        }
        dmc dmcVar = (dmc) other;
        return Intrinsics.f(this.links, dmcVar.links) && Intrinsics.f(this.metadata, dmcVar.metadata) && Intrinsics.f(this.pageInfo, dmcVar.pageInfo) && Intrinsics.f(this.sections, dmcVar.sections);
    }

    public final List<gjc> getLinks() {
        return this.links;
    }

    public final a getMetadata() {
        return this.metadata;
    }

    public final b getPageInfo() {
        return this.pageInfo;
    }

    public final List<com.alltrails.alltrails.community.service.feed.models.a> getSections() {
        return this.sections;
    }

    public int hashCode() {
        return ((((((this.links == null ? 0 : this.links.hashCode()) * 31) + (this.metadata == null ? 0 : this.metadata.hashCode())) * 31) + (this.pageInfo == null ? 0 : this.pageInfo.hashCode())) * 31) + (this.sections != null ? this.sections.hashCode() : 0);
    }

    public String toString() {
        return "FeedPageApiModel(links=" + this.links + ", metadata=" + this.metadata + ", pageInfo=" + this.pageInfo + ", sections=" + this.sections + ")";
    }
}
